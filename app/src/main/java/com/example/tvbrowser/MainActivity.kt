\
package com.example.tvbrowser

import android.annotation.SuppressLint
import android.content.pm.ActivityInfo
import android.graphics.PointF
import android.os.Bundle
import android.view.KeyEvent
import android.view.MotionEvent
import android.view.View
import android.webkit.CookieManager
import android.webkit.WebChromeClient
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var webView: WebView
    private lateinit var cursorView: View

    private var cursorPos = PointF(200f, 200f)
    private var portraitMode = false

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        webView = findViewById(R.id.webview)
        cursorView = findViewById(R.id.cursorView)

        // WebView setup
        webView.settings.javaScriptEnabled = true
        webView.settings.domStorageEnabled = true
        webView.settings.mixedContentMode = WebSettings.MIXED_CONTENT_COMPATIBILITY_MODE
        webView.settings.userAgentString = webView.settings.userAgentString + " TVBrowser/1.0"
        CookieManager.getInstance().setAcceptCookie(true)
        CookieManager.getInstance().setAcceptThirdPartyCookies(webView, true)

        webView.webViewClient = object: WebViewClient() {
            override fun shouldOverrideUrlLoading(view: WebView?, url: String?): Boolean {
                return false
            }
        }
        webView.webChromeClient = object: WebChromeClient() {}

        // Start page
        webView.loadUrl("https://www.google.com")

        // Place cursor initial position
        cursorView.post { updateCursorPosition() }
    }

    private fun updateCursorPosition() {
        cursorView.translationX = cursorPos.x
        cursorView.translationY = cursorPos.y
    }

    private fun moveCursor(dx: Float, dy: Float) {
        cursorPos.x = (cursorPos.x + dx).coerceIn(0f, (webView.width - cursorView.width).toFloat())
        cursorPos.y = (cursorPos.y + dy).coerceIn(0f, (webView.height - cursorView.height).toFloat())
        updateCursorPosition()
    }

    private fun clickAtCursor() {
        val x = (cursorPos.x + cursorView.width / 2f)
        val y = (cursorPos.y + cursorView.height / 2f)
        val downTime = System.currentTimeMillis()
        val eventTime = System.currentTimeMillis()

        val down = MotionEvent.obtain(downTime, eventTime, MotionEvent.ACTION_DOWN, x, y, 0)
        val up = MotionEvent.obtain(downTime, eventTime + 50, MotionEvent.ACTION_UP, x, y, 0)

        webView.dispatchTouchEvent(down)
        webView.dispatchTouchEvent(up)

        down.recycle()
        up.recycle()
    }

    override fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
        when (keyCode) {
            KeyEvent.KEYCODE_DPAD_LEFT -> { moveCursor(-40f, 0f); return true }
            KeyEvent.KEYCODE_DPAD_RIGHT -> { moveCursor(40f, 0f); return true }
            KeyEvent.KEYCODE_DPAD_UP -> { moveCursor(0f, -40f); return true }
            KeyEvent.KEYCODE_DPAD_DOWN -> { moveCursor(0f, 40f); return true }
            KeyEvent.KEYCODE_DPAD_CENTER, KeyEvent.KEYCODE_ENTER -> { clickAtCursor(); return true }
            KeyEvent.KEYCODE_BACK -> {
                if (webView.canGoBack()) { webView.goBack(); return true }
            }
            KeyEvent.KEYCODE_MENU -> { togglePortrait(); return true }
        }
        return super.onKeyDown(keyCode, event)
    }

    private fun togglePortrait() {
        portraitMode = !portraitMode
        requestedOrientation = if (portraitMode)
            ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
        else
            ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE
    }
}
