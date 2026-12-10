package com.mbridge.msdk.mbsignalcommon.windvane;

import android.text.TextUtils;
import android.webkit.ConsoleMessage;
import android.webkit.JsPromptResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.tools.C16489af;

/* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.windvane.k */
/* JADX INFO: loaded from: classes11.dex */
public final class C16637k extends WebChromeClient {

    /* JADX INFO: renamed from: a */
    WindVaneWebView f124181a;

    /* JADX INFO: renamed from: b */
    private InterfaceC16630d f124182b;

    public C16637k(WindVaneWebView windVaneWebView) {
        this.f124181a = windVaneWebView;
    }

    /* JADX INFO: renamed from: a */
    public final void m113569a(InterfaceC16630d interfaceC16630d) {
        this.f124182b = interfaceC16630d;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        if (consoleMessage.messageLevel() != ConsoleMessage.MessageLevel.LOG) {
            return super.onConsoleMessage(consoleMessage);
        }
        InterfaceC16629c signalCommunication = this.f124181a.getSignalCommunication();
        if (signalCommunication != null) {
            String strMessage = consoleMessage.message();
            if (TextUtils.isEmpty(strMessage) || !strMessage.startsWith("mv://")) {
                return false;
            }
            C16489af.m112964a("H5_ENTRY", "onConsoleMessage: message.length() = " + strMessage.length() + " " + strMessage);
            if (strMessage.contains("wv_hybrid:") && signalCommunication.mo113548a("wv_hybrid:")) {
                String strSubstring = strMessage.substring(0, strMessage.lastIndexOf(" ") + 1);
                C16489af.m112964a("H5_ENTRY", "message = " + strSubstring);
                signalCommunication.mo113549b(strSubstring);
                return true;
            }
        }
        return super.onConsoleMessage(consoleMessage);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        C16489af.m112967b("H5_ENTRY", str2 + "");
        InterfaceC16629c signalCommunication = this.f124181a.getSignalCommunication();
        if (signalCommunication == null || str3 == null || !signalCommunication.mo113548a(str3)) {
            return false;
        }
        signalCommunication.mo113549b(str2);
        jsPromptResult.confirm("");
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i3) {
        super.onProgressChanged(webView, i3);
        InterfaceC16630d interfaceC16630d = this.f124182b;
        if (interfaceC16630d != null) {
            interfaceC16630d.mo113448b(webView, i3);
        }
    }
}
