package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class rg2 {
    private rg2() {
    }

    /* JADX INFO: renamed from: a */
    public static void m140324a(WebView webView) {
        m140329a(webView, "finishSession", new Object[0]);
    }

    /* JADX INFO: renamed from: a */
    public static void m140325a(WebView webView, float f3) {
        m140329a(webView, "setDeviceVolume", Float.valueOf(f3));
    }

    /* JADX INFO: renamed from: a */
    public static void m140326a(WebView webView, String str) {
        m140329a(webView, "setNativeViewHierarchy", str);
    }

    /* JADX INFO: renamed from: a */
    public static void m140327a(WebView webView, String str, JSONObject jSONObject) {
        if (jSONObject != null) {
            m140329a(webView, "publishMediaEvent", str, jSONObject);
        } else {
            m140329a(webView, "publishMediaEvent", str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m140328a(WebView webView, String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        m140329a(webView, "startSession", str, jSONObject, jSONObject2, jSONObject3);
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    static void m140329a(WebView webView, String str, Object... objArr) {
        String string;
        if (webView != null) {
            StringBuilder sb = new StringBuilder(128);
            sb.append("javascript: if(window.omidBridge!==undefined){omidBridge.");
            sb.append(str);
            sb.append("(");
            if (objArr.length > 0) {
                for (Object obj : objArr) {
                    if (obj == null) {
                        string = "\"\"";
                    } else {
                        if (obj instanceof String) {
                            string = obj.toString();
                            if (!string.startsWith("{")) {
                                sb.append('\"');
                                sb.append(string);
                                sb.append('\"');
                            }
                        } else {
                            sb.append(obj);
                        }
                        sb.append(StringUtils.COMMA);
                    }
                    sb.append(string);
                    sb.append(StringUtils.COMMA);
                }
                sb.setLength(sb.length() - 1);
            }
            sb.append(")}");
            String string2 = sb.toString();
            Handler handler = webView.getHandler();
            if (handler == null || Looper.myLooper() == handler.getLooper()) {
                webView.loadUrl(string2);
            } else {
                handler.post(new qg2(webView, string2));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m140330a(WebView webView, JSONObject jSONObject) {
        m140329a(webView, C14170v8.a.f103990e, jSONObject);
    }

    /* JADX INFO: renamed from: b */
    public static void m140331b(WebView webView) {
        m140329a(webView, "publishImpressionEvent", new Object[0]);
    }

    /* JADX INFO: renamed from: b */
    public static void m140332b(WebView webView, String str) {
        m140329a(webView, "setState", str);
    }

    /* JADX INFO: renamed from: b */
    public static void m140333b(WebView webView, @NonNull JSONObject jSONObject) {
        m140329a(webView, "publishLoadedEvent", jSONObject);
    }
}
