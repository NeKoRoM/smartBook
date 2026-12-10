package com.applovin.impl;

import android.content.Intent;
import android.webkit.ConsoleMessage;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.applovin.impl.adview.C4133a;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.f0 */
/* JADX INFO: loaded from: classes10.dex */
public class C4346f0 extends WebChromeClient {

    /* JADX INFO: renamed from: a */
    private final C5018j f54350a;

    /* JADX INFO: renamed from: b */
    private final C5030n f54351b;

    /* JADX INFO: renamed from: c */
    private final C4133a f54352c;

    public C4346f0(C4133a c4133a, C5018j c5018j) {
        this.f54350a = c5018j;
        this.f54351b = c5018j.m52003I();
        this.f54352c = c4133a;
    }

    /* JADX INFO: renamed from: a */
    private void m47754a(ConsoleMessage consoleMessage) {
        AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.al_onPoststitialShow_evaluation_error"), null);
        AbstractC4963b abstractC4963bM45945i = this.f54352c.m45945i();
        if (abstractC4963bM45945i != null) {
            String str = consoleMessage.messageLevel() + ": " + consoleMessage.sourceId() + ": " + consoleMessage.lineNumber();
            Map mapM49483a = C4577la.m49483a(abstractC4963bM45945i);
            mapM49483a.put("source", "AdWebView:onPoststitialShowEvaluationError");
            mapM49483a.put("top_main_method", str);
            mapM49483a.put("error_message", consoleMessage.message());
            this.f54350a.m51997D().m49512a(C4540ka.f55760b0, mapM49483a);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onConsoleMessage(String str, int i3, String str2) {
        if (C5030n.m52216a()) {
            this.f54351b.m52234k("AdWebView", "console.log[" + i3 + "] :" + str);
        }
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        String str = consoleMessage.messageLevel() + ": " + consoleMessage.sourceId() + ": " + consoleMessage.lineNumber() + ": " + consoleMessage.message();
        if (C5030n.m52216a()) {
            this.f54351b.m52227a("AdWebView", str);
        }
        if (consoleMessage.messageLevel() != ConsoleMessage.MessageLevel.ERROR) {
            return true;
        }
        if (!consoleMessage.message().contains("al_onPoststitialShow") && !consoleMessage.message().contains("al_showPostitial")) {
            return true;
        }
        m47754a(consoleMessage);
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        if (!C5030n.m52216a()) {
            return true;
        }
        this.f54351b.m52234k("AdWebView", "Alert attempted: " + str2);
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
        if (!C5030n.m52216a()) {
            return true;
        }
        this.f54351b.m52234k("AdWebView", "JS onBeforeUnload attempted: " + str2);
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        if (!C5030n.m52216a()) {
            return true;
        }
        this.f54351b.m52234k("AdWebView", "JS confirm attempted: " + str2);
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i3) {
        C4133a c4133a;
        if (i3 != 100 || (c4133a = this.f54352c) == null) {
            return;
        }
        c4133a.m45940c(webView);
    }
}
