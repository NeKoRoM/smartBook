package com.p346my.target;

import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import io.github.mytargetsdk.CertData;
import io.github.mytargetsdk.SslErrorVerifier;

/* JADX INFO: renamed from: com.my.target.f6 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC17792f6 extends WebViewClient {
    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        String str;
        CertData certDataM117204a = AbstractC17889l1.m117204a();
        if (certDataM117204a == null) {
            str = "MyTargetWebViewClient: can't verify ssl Error – certData is null";
        } else {
            if (SslErrorVerifier.m146079a(sslError, certDataM117204a.f166346c)) {
                sslErrorHandler.proceed();
                return;
            }
            str = "MyTargetWebViewClient: ssl error not verified";
        }
        AbstractC17864ja.m117087a(str);
        sslErrorHandler.cancel();
    }
}
