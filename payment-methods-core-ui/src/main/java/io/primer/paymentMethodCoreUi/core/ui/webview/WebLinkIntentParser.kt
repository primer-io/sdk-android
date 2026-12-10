package io.primer.paymentMethodCoreUi.core.ui.webview

import android.content.Intent
import android.content.pm.PackageManager
import android.util.Log
import androidx.lifecycle.lifecycleScope
import io.primer.android.analytics.data.models.MessageType
import io.primer.android.analytics.data.models.Severity
import io.primer.android.analytics.domain.AnalyticsInteractor
import io.primer.android.analytics.domain.models.MessageAnalyticsParams
import io.primer.android.core.di.extensions.resolve
import kotlinx.coroutines.launch
import java.net.URISyntaxException
import java.util.UUID

/**
 * Turns an `intent://` link from a page in the payment WebView into an intent that is safe to start.
 * The page controls every field of the link, so the parsed intent is restricted to what a browser
 * would allow, and a link that is malformed or can open a non-exported activity of the host app is
 * ignored and reported.
 */
internal class WebLinkIntentParser(
    private val hostPackage: String,
    private val packageManager: PackageManager,
    private val onLinkIgnored: (message: String) -> Unit,
) {
    // The link is left out of the report: it is page-controlled and can carry payment data, and
    // both exceptions repeat it in their message.
    @Suppress("SwallowedException")
    fun parse(link: String): Intent? =
        try {
            Intent.parseUri(link, Intent.URI_INTENT_SCHEME)
                .sanitise()
                .takeUnless { it.targetsNonExportedHostActivity() }
        } catch (e: URISyntaxException) {
            ignored("malformed, URISyntaxException")
        } catch (e: NumberFormatException) {
            // Intent.parseUri does not wrap this one (for example a non-numeric launchFlags value).
            ignored("malformed, NumberFormatException")
        }

    // Without this the page could name any activity of the host app, including non-exported ones,
    // or ask for access to the host app's content URIs.
    private fun Intent.sanitise(): Intent =
        apply {
            component = null
            selector = null
            addCategory(Intent.CATEGORY_BROWSABLE)
            flags = flags and URI_GRANT_FLAGS.inv()
        }

    // The SDK starts the intent from the host app's process, where an intent also resolves to the
    // host app's non-exported browsable activities, which a browser could not open.
    private fun Intent.targetsNonExportedHostActivity(): Boolean =
        packageManager.queryIntentActivities(this, PackageManager.MATCH_DEFAULT_ONLY)
            .map { it.activityInfo }
            .any { it.packageName == hostPackage && !it.exported }
            .also { targetsNonExported ->
                if (targetsNonExported) ignored("targets a non-exported activity of the host app")
            }

    private fun ignored(reason: String): Intent? {
        onLinkIgnored("Ignored an intent:// link ($reason)")
        return null
    }

    companion object {
        private const val TAG = "WebLinkIntentParser"

        private const val URI_GRANT_FLAGS =
            Intent.FLAG_GRANT_READ_URI_PERMISSION or
                Intent.FLAG_GRANT_WRITE_URI_PERMISSION or
                Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION or
                Intent.FLAG_GRANT_PREFIX_URI_PERMISSION

        fun from(activity: WebViewActivity) =
            WebLinkIntentParser(
                hostPackage = activity.packageName,
                packageManager = activity.packageManager,
            ) { message ->
                Log.e(TAG, message)
                activity.reportToAnalytics(message)
            }

        private fun WebViewActivity.reportToAnalytics(message: String) {
            val paymentMethodType = intent?.extras?.getString(WebViewActivity.PAYMENT_METHOD_TYPE_KEY).orEmpty()
            lifecycleScope.launch {
                runCatching { resolve<AnalyticsInteractor>() }.getOrNull()?.invoke(
                    MessageAnalyticsParams(
                        messageType = MessageType.ERROR,
                        message = "$paymentMethodType: $message",
                        severity = Severity.ERROR,
                        diagnosticsId = UUID.randomUUID().toString(),
                    ),
                )
            }
        }
    }
}
