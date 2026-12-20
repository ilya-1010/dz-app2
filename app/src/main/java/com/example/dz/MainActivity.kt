package com.example.dz

import android.app.Activity
import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebSettings

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val web = WebView(this)
        web.settings.javaScriptEnabled = true
        web.settings.cacheMode = WebSettings.LOAD_DEFAULT
        setContentView(web)
        web.loadUrl("https://ilya-1010.github.io/dz-board/")
    }
}
