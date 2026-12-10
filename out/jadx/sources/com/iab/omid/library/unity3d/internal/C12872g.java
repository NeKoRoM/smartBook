package com.iab.omid.library.unity3d.internal;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.unity3d.adsession.ErrorType;
import com.iab.omid.library.unity3d.utils.C12884d;
import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.unity3d.internal.g */
/* JADX INFO: loaded from: classes13.dex */
public class C12872g {

    /* JADX INFO: renamed from: a */
    private static C12872g f95210a = new C12872g();

    /* JADX INFO: renamed from: com.iab.omid.library.unity3d.internal.g$a */
    /* JADX INFO: loaded from: classes5.dex */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ WebView f95211a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f95212b;

        a(WebView webView, String str) {
            this.f95211a = webView;
            this.f95212b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C12872g.this.m90463c(this.f95211a, this.f95212b);
        }
    }

    private C12872g() {
    }

    /* JADX INFO: renamed from: a */
    public static final C12872g m90447a() {
        return f95210a;
    }

    /* JADX INFO: renamed from: a */
    public void m90448a(WebView webView, String str) {
        m90455a(webView, "finishSession", str);
    }

    /* JADX INFO: renamed from: a */
    public void m90449a(WebView webView, String str, float f3) {
        m90455a(webView, "setDeviceVolume", Float.valueOf(f3), str);
    }

    /* JADX INFO: renamed from: a */
    public void m90450a(WebView webView, String str, ErrorType errorType, String str2) {
        m90455a(webView, "error", errorType.toString(), str2, str);
    }

    /* JADX INFO: renamed from: a */
    public void m90451a(WebView webView, String str, String str2) {
        m90455a(webView, "setNativeViewHierarchy", str2, str);
    }

    /* JADX INFO: renamed from: a */
    public void m90452a(WebView webView, String str, String str2, @Nullable JSONObject jSONObject) {
        m90455a(webView, "publishMediaEvent", str2, jSONObject, str);
    }

    /* JADX INFO: renamed from: a */
    public void m90453a(WebView webView, String str, JSONObject jSONObject) {
        m90455a(webView, C14170v8.a.f103990e, jSONObject, str);
    }

    /* JADX INFO: renamed from: a */
    public void m90454a(WebView webView, String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        m90455a(webView, "startSession", str, jSONObject, jSONObject2, jSONObject3);
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    void m90455a(WebView webView, String str, Object... objArr) {
        if (webView == null) {
            C12884d.m90531a("The WebView is null for " + str);
            return;
        }
        StringBuilder sb = new StringBuilder(128);
        sb.append("if(window.omidBridge!==undefined){omidBridge.");
        sb.append(str);
        sb.append("(");
        m90458a(sb, objArr);
        sb.append(")}");
        m90456a(webView, sb);
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    void m90456a(WebView webView, StringBuilder sb) {
        String string = sb.toString();
        Handler handler = webView.getHandler();
        if (handler == null || Looper.myLooper() == handler.getLooper()) {
            m90463c(webView, string);
        } else {
            handler.post(new a(webView, string));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m90457a(WebView webView, @NonNull JSONObject jSONObject) {
        m90455a(webView, "setLastActivity", jSONObject);
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    void m90458a(StringBuilder sb, Object[] objArr) {
        String string;
        if (objArr == null || objArr.length <= 0) {
            return;
        }
        for (Object obj : objArr) {
            if (obj == null) {
                string = "null";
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

    /* JADX INFO: renamed from: b */
    public void m90459b(WebView webView, String str) {
        m90455a(webView, "publishImpressionEvent", str);
    }

    /* JADX INFO: renamed from: b */
    public void m90460b(WebView webView, String str, String str2) {
        m90455a(webView, "setState", str2, str);
    }

    /* JADX INFO: renamed from: b */
    public void m90461b(WebView webView, String str, @Nullable JSONObject jSONObject) {
        m90455a(webView, "publishLoadedEvent", jSONObject, str);
    }

    /* JADX INFO: renamed from: c */
    public void m90462c(WebView webView, String str, String str2) {
        if (str == null || TextUtils.isEmpty(str2)) {
            return;
        }
        m90463c(webView, "(function() {this.omidVerificationProperties = this.omidVerificationProperties || {};Object.defineProperty(this.omidVerificationProperties, 'injectionId', {get: function() {var currentScript = document && document.currentScript;return currentScript && currentScript.getAttribute('data-injection-id');}, configurable: true});var script = document.createElement('script');script.setAttribute(\"type\",\"text/javascript\");script.setAttribute(\"src\",\"%SCRIPT_SRC%\");script.setAttribute(\"data-injection-id\",\"%INJECTION_ID%\");document.body.appendChild(script);})();".replace("%SCRIPT_SRC%", str).replace("%INJECTION_ID%", str2));
    }

    /* JADX INFO: renamed from: c */
    public boolean m90463c(WebView webView, String str) {
        if (webView == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            webView.evaluateJavascript(str, null);
            return true;
        } catch (IllegalStateException unused) {
            webView.loadUrl("javascript: " + str);
            return true;
        }
    }
}
