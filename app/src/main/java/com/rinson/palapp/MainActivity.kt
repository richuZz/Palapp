package com.rinson.palapp

import android.Manifest
import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.print.PrintAttributes
import android.print.PrintManager
import android.webkit.JavascriptInterface
import android.webkit.WebView
import android.webkit.WebViewClient

class MainActivity : Activity() {

    private lateinit var web: WebView

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        web = WebView(this)
        setContentView(web)

        web.settings.javaScriptEnabled = true
        // Needed so localStorage (where the milk records are saved) works.
        web.settings.domStorageEnabled = true
        web.webViewClient = WebViewClient()
        // Lets the web page call window.Android.exportPdf() to save the statement as PDF.
        web.addJavascriptInterface(PdfBridge(), "Android")
        web.loadUrl("file:///android_asset/index.html")

        // Android 13+ needs permission before notifications can be shown.
        if (Build.VERSION.SDK_INT >= 33 &&
            checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS), 1)
        }

        // Daily 7 PM reminder.
        ReminderScheduler.schedule(this)
    }

    private fun printStatement() {
        val pm = getSystemService(Context.PRINT_SERVICE) as PrintManager
        pm.print("palapp-statement", web.createPrintDocumentAdapter("palapp-statement"),
            PrintAttributes.Builder().build())
    }

    inner class PdfBridge {
        @JavascriptInterface
        fun exportPdf() {
            runOnUiThread { printStatement() }
        }
    }

    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        if (web.canGoBack()) web.goBack() else super.onBackPressed()
    }
}
