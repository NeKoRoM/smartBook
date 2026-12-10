package com.mbridge.msdk.mbsignalcommon.windvane;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.RequiresApi;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.same.p256c.C16403a;
import com.mbridge.msdk.foundation.same.p256c.C16404b;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.mbsignalcommon.base.C16592b;

/* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.windvane.l */
/* JADX INFO: loaded from: classes13.dex */
public final class C16638l extends C16592b {

    /* JADX INFO: renamed from: b */
    public static boolean f124183b = true;

    /* JADX INFO: renamed from: a */
    protected String f124184a = null;

    /* JADX INFO: renamed from: c */
    private int f124185c = 0;

    /* JADX INFO: renamed from: d */
    private InterfaceC16630d f124186d;

    @RequiresApi
    /* JADX INFO: renamed from: a */
    private WebResourceResponse m113570a(String str) {
        try {
            if (TextUtils.isEmpty(str) || !C16636j.m113566d(str)) {
                return null;
            }
            C16489af.m112969c("WindVaneWebViewClient", "is image " + str);
            Bitmap bitmapM112517a = C16404b.m112516a(C16315c.m112030m().m111984c()).m112517a(str);
            C16489af.m112969c("WindVaneWebViewClient", "find image from cache " + str);
            if (bitmapM112517a == null || bitmapM112517a.isRecycled()) {
                return null;
            }
            return new WebResourceResponse(C16636j.m113567e(str), C13832nb.f102272N, C16403a.m112515a(bitmapM112517a));
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        this.f124184a = str;
        InterfaceC16630d interfaceC16630d = this.f124186d;
        if (interfaceC16630d != null) {
            interfaceC16630d.mo113444a(webView, str, bitmap);
        }
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(11)
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        WebResourceResponse webResourceResponseM113570a = m113570a(str);
        if (webResourceResponseM113570a == null) {
            return super.shouldInterceptRequest(webView, str);
        }
        C16489af.m112969c("WindVaneWebViewClient", "find WebResourceResponse url is " + str);
        return webResourceResponseM113570a;
    }
}
