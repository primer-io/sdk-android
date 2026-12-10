package io.primer.paymentMethodCoreUi.core.ui.webview

import android.content.Intent
import android.net.Uri
import io.mockk.every
import io.mockk.mockk
import io.mockk.mockkStatic
import io.mockk.unmockkAll
import io.mockk.verify
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.Assertions.assertNotNull
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertSame
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class BaseWebViewClientTest {
    private val activity = mockk<WebViewActivity>(relaxed = true) { every { packageName } returns "com.merchant" }
    private val webViewClient =
        object : BaseWebViewClient(activity, "https://example.com", "https://return.example.com") {
            override fun getUrlState(url: String) = UrlState.PROCESSING

            override fun getCaptureUrl(url: String?) = url
        }

    @BeforeEach
    fun setUp() {
        mockkStatic(Intent::class)
    }

    @AfterEach
    fun tearDown() {
        unmockkAll()
    }

    @Test
    fun `getIntentFromUri sanitises the intent parsed from an intent link`() {
        val link = "intent://pay#Intent;scheme=bank;component=com.merchant/.InternalActivity;end"
        val parsedIntent = mockk<Intent>(relaxed = true) { every { `package` } returns null }
        every { Intent.parseUri(link, Intent.URI_INTENT_SCHEME) } returns parsedIntent

        val intent = webViewClient.getIntentFromUri(uri(scheme = "intent", value = link))

        assertSame(parsedIntent, intent)
        verify { parsedIntent.component = null }
    }

    @Test
    fun `getIntentFromUri does not parse a custom scheme link`() {
        val intent = webViewClient.getIntentFromUri(uri(scheme = "bank", value = "bank://pay"))

        assertNotNull(intent)
        verify(exactly = 0) { Intent.parseUri(any(), any()) }
    }

    @Test
    fun `getIntentFromUri returns null when there is no link`() {
        assertNull(webViewClient.getIntentFromUri(null))
    }

    private fun uri(
        scheme: String,
        value: String,
    ) = mockk<Uri> {
        every { this@mockk.scheme } returns scheme
        every { this@mockk.toString() } returns value
    }
}
