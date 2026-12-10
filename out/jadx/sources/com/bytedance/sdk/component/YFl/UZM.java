package com.bytedance.sdk.component.YFl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes3.dex */
public class UZM extends YFl {

    /* JADX INFO: renamed from: nc */
    static final /* synthetic */ boolean f64035nc = true;
    protected WebView NjR;
    protected String qsH;

    private void YFl(String str, final String str2) {
        if (this.f64041vc || TextUtils.isEmpty(str2)) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.YFl.UZM.1
            @Override // java.lang.Runnable
            public void run() {
                if (UZM.this.f64041vc) {
                    return;
                }
                try {
                    UZM.this.NjR.evaluateJavascript(str2, null);
                } catch (Throwable unused) {
                }
            }
        };
        if (Looper.myLooper() != Looper.getMainLooper()) {
            this.AlY.post(runnable);
        } else {
            runnable.run();
        }
    }

    protected void AlY() {
        this.NjR.removeJavascriptInterface(this.qsH);
    }

    @Override // com.bytedance.sdk.component.YFl.YFl
    /* JADX INFO: renamed from: Sg */
    protected void mo56870Sg() {
        super.mo56870Sg();
        AlY();
    }

    @Override // com.bytedance.sdk.component.YFl.YFl
    @SuppressLint({"JavascriptInterface", "AddJavascriptInterface"})
    /* JADX INFO: renamed from: Sg */
    protected void mo56871Sg(C5969nc c5969nc) {
        this.NjR = c5969nc.YFl;
        this.qsH = c5969nc.f64056tN;
        if (c5969nc.pDU) {
            return;
        }
        mo56872tN();
    }

    @Override // com.bytedance.sdk.component.YFl.YFl
    protected Context YFl(C5969nc c5969nc) {
        Context context = c5969nc.f64058wN;
        if (context != null) {
            return context;
        }
        WebView webView = c5969nc.YFl;
        if (webView != null) {
            return webView.getContext();
        }
        throw new IllegalStateException("WebView cannot be null!");
    }

    @Override // com.bytedance.sdk.component.YFl.YFl
    protected String YFl() {
        return this.NjR.getUrl();
    }

    @Override // com.bytedance.sdk.component.YFl.YFl
    protected void YFl(String str) {
        YFl(str, "javascript:" + this.qsH + "._handleMessageFromToutiao(" + str + ")");
    }

    @Override // com.bytedance.sdk.component.YFl.YFl
    protected void YFl(String str, rkt rktVar) {
        if (rktVar == null || TextUtils.isEmpty(rktVar.qsH)) {
            super.YFl(str, rktVar);
            return;
        }
        String str2 = rktVar.qsH;
        YFl(str, String.format("javascript:(function(){   const iframe = document.querySelector(atob('%s'));   if (iframe && iframe.contentWindow) {        iframe.contentWindow.postMessage(%s, atob('%s'));   }})()", Base64.encodeToString(String.format("iframe[src=\"%s\"", str2).getBytes(), 2), str, Base64.encodeToString(str2.getBytes(), 2)));
    }

    @Override // com.bytedance.sdk.component.YFl.YFl
    @JavascriptInterface
    public void invokeMethod(String str) {
        super.invokeMethod(str);
    }

    @SuppressLint({"AddJavascriptInterface"})
    /* JADX INFO: renamed from: tN */
    protected void mo56872tN() {
        if (!f64035nc && this.NjR == null) {
            throw new AssertionError();
        }
        this.NjR.addJavascriptInterface(this, this.qsH);
    }
}
