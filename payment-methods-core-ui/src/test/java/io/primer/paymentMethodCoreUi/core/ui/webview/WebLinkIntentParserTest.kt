package io.primer.paymentMethodCoreUi.core.ui.webview

import android.content.Intent
import android.content.pm.ActivityInfo
import android.content.pm.PackageManager
import android.content.pm.ResolveInfo
import io.mockk.every
import io.mockk.mockk
import io.mockk.mockkStatic
import io.mockk.unmockkAll
import io.mockk.verify
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertSame
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource
import java.net.URISyntaxException

class WebLinkIntentParserTest {
    private val reportedMessages = mutableListOf<String>()
    private val parsedIntent = mockk<Intent>(relaxed = true)
    private val packageManager = mockk<PackageManager>()
    private val parser =
        WebLinkIntentParser(
            hostPackage = HOST_PACKAGE,
            packageManager = packageManager,
        ) { reportedMessages += it }

    @BeforeEach
    fun setUp() {
        mockkStatic(Intent::class)
        every { Intent.parseUri(LINK, Intent.URI_INTENT_SCHEME) } returns parsedIntent
        activitiesThatCanOpenTheLink(activity("com.bank", exported = true))
    }

    @AfterEach
    fun tearDown() {
        unmockkAll()
    }

    @Test
    fun `parse returns the parsed intent without reporting`() {
        assertSame(parsedIntent, parser.parse(LINK))
        assertEquals(emptyList<String>(), reportedMessages)
    }

    @Test
    fun `parse clears the explicit component and the selector`() {
        parser.parse(LINK)

        verify {
            parsedIntent.component = null
            parsedIntent.selector = null
        }
    }

    @Test
    fun `parse adds the browsable category`() {
        parser.parse(LINK)

        verify { parsedIntent.addCategory(Intent.CATEGORY_BROWSABLE) }
    }

    @ParameterizedTest
    @ValueSource(
        ints = [
            Intent.FLAG_GRANT_READ_URI_PERMISSION,
            Intent.FLAG_GRANT_WRITE_URI_PERMISSION,
            Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION,
            Intent.FLAG_GRANT_PREFIX_URI_PERMISSION,
        ],
    )
    fun `parse strips a URI grant flag and keeps the other flags`(grantFlag: Int) {
        every { parsedIntent.flags } returns (grantFlag or Intent.FLAG_ACTIVITY_NEW_TASK)

        parser.parse(LINK)

        verify { parsedIntent.flags = Intent.FLAG_ACTIVITY_NEW_TASK }
    }

    @Test
    fun `parse strips all URI grant flags together`() {
        every { parsedIntent.flags } returns
            (
                Intent.FLAG_GRANT_READ_URI_PERMISSION or
                    Intent.FLAG_GRANT_WRITE_URI_PERMISSION or
                    Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION or
                    Intent.FLAG_GRANT_PREFIX_URI_PERMISSION or
                    Intent.FLAG_ACTIVITY_CLEAR_TOP
            )

        parser.parse(LINK)

        verify { parsedIntent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP }
    }

    @Test
    fun `parse keeps a link that opens an exported activity of the host app`() {
        activitiesThatCanOpenTheLink(activity(HOST_PACKAGE, exported = true))

        assertSame(parsedIntent, parser.parse(LINK))
        assertEquals(emptyList<String>(), reportedMessages)
    }

    @Test
    fun `parse keeps a link that opens a non-exported activity of another app`() {
        activitiesThatCanOpenTheLink(activity("com.bank", exported = false))

        assertSame(parsedIntent, parser.parse(LINK))
        assertEquals(emptyList<String>(), reportedMessages)
    }

    @Test
    fun `parse ignores and reports a link that can open a non-exported activity of the host app`() {
        activitiesThatCanOpenTheLink(
            activity("com.bank", exported = true),
            activity(HOST_PACKAGE, exported = false),
        )

        assertNull(parser.parse(LINK))
        assertEquals(
            listOf("Ignored an intent:// link (targets a non-exported activity of the host app)"),
            reportedMessages,
        )
    }

    @Test
    fun `parse ignores and reports a link that does not parse`() {
        every { Intent.parseUri(LINK, Intent.URI_INTENT_SCHEME) } throws
            URISyntaxException(LINK, "uri end not found")

        assertNull(parser.parse(LINK))
        assertEquals(listOf("Ignored an intent:// link (malformed, URISyntaxException)"), reportedMessages)
    }

    @Test
    fun `parse ignores and reports a link with a non-numeric value`() {
        every { Intent.parseUri(LINK, Intent.URI_INTENT_SCHEME) } throws NumberFormatException(LINK)

        assertNull(parser.parse(LINK))
        assertEquals(listOf("Ignored an intent:// link (malformed, NumberFormatException)"), reportedMessages)
    }

    private fun activitiesThatCanOpenTheLink(vararg activities: ActivityInfo) {
        every {
            packageManager.queryIntentActivities(parsedIntent, PackageManager.MATCH_DEFAULT_ONLY)
        } returns activities.map { mockk<ResolveInfo>().apply { activityInfo = it } }
    }

    private fun activity(
        packageName: String,
        exported: Boolean,
    ) = mockk<ActivityInfo>().apply {
        this.packageName = packageName
        this.exported = exported
    }

    private companion object {
        const val HOST_PACKAGE = "com.merchant"
        const val LINK = "intent://pay#Intent;scheme=bank;component=com.merchant/.InternalActivity;end"
    }
}
