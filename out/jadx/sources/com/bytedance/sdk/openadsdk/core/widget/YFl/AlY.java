package com.bytedance.sdk.openadsdk.core.widget.YFl;

import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AlY.C6244eT;
import com.bytedance.sdk.openadsdk.common.C6461tN;
import com.bytedance.sdk.openadsdk.core.C6706hQ;
import com.bytedance.sdk.openadsdk.core.pDU;
import com.bytedance.sdk.openadsdk.utils.rkt;

/* JADX INFO: loaded from: classes11.dex */
public class AlY extends WebChromeClient {
    private static final String YFl = WebChromeClient.class.getSimpleName();
    private C6461tN AlY;

    /* JADX INFO: renamed from: Sg */
    private final C6706hQ f67090Sg;

    /* JADX INFO: renamed from: tN */
    private C6244eT f67091tN;

    public AlY(C6706hQ c6706hQ) {
        this.f67090Sg = c6706hQ;
    }

    public AlY(C6706hQ c6706hQ, C6244eT c6244eT) {
        this.f67090Sg = c6706hQ;
        this.f67091tN = c6244eT;
    }

    public AlY(C6706hQ c6706hQ, C6244eT c6244eT, C6461tN c6461tN) {
        this(c6706hQ, c6244eT);
        this.AlY = c6461tN;
    }

    private boolean YFl(@NonNull final String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            if (str.regionMatches(true, 0, "bytedance:", 0, 10)) {
                pDU.m59523tN().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.widget.YFl.AlY.1
                    @Override // java.lang.Runnable
                    public void run() {
                        rkt.YFl(Uri.parse(str), AlY.this.f67090Sg);
                    }
                });
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    @Override // android.webkit.WebChromeClient
    public void onConsoleMessage(String str, int i3, String str2) {
        if (!TextUtils.isEmpty(str)) {
            YFl(str);
        }
        super.onConsoleMessage(str, i3, str2);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        if (consoleMessage == null || TextUtils.isEmpty(consoleMessage.message()) || !YFl(consoleMessage.message())) {
            return super.onConsoleMessage(consoleMessage);
        }
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i3) {
        super.onProgressChanged(webView, i3);
        C6244eT c6244eT = this.f67091tN;
        if (c6244eT != null) {
            c6244eT.YFl(webView, i3);
        }
        C6461tN c6461tN = this.AlY;
        if (c6461tN != null) {
            c6461tN.YFl(webView, i3);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        super.onShowCustomView(view, customViewCallback);
    }
}
