package com.iab.omid.library.applovin.internal;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.applovin.adsession.ErrorType;
import com.iab.omid.library.applovin.utils.C12652d;
import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.applovin.internal.h */
/* JADX INFO: loaded from: classes.dex */
public class C12640h {

    /* JADX INFO: renamed from: a */
    private static C12640h f94583a = new C12640h();

    /* JADX INFO: renamed from: com.iab.omid.library.applovin.internal.h$a */
    /* JADX INFO: loaded from: classes3.dex */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ WebView f94584a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f94585b;

        a(WebView webView, String str) {
            this.f94584a = webView;
            this.f94585b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C12640h.this.m89294c(this.f94584a, this.f94585b);
        }
    }

    private C12640h() {
    }

    /* JADX INFO: renamed from: a */
    public static final C12640h m89278a() {
        return f94583a;
    }

    /* JADX INFO: renamed from: a */
    public void m89279a(WebView webView, String str) {
        m89286a(webView, "finishSession", str);
    }

    /* JADX INFO: renamed from: a */
    public void m89280a(WebView webView, String str, float f3) {
        m89286a(webView, "setDeviceVolume", Float.valueOf(f3), str);
    }

    /* JADX INFO: renamed from: a */
    public void m89281a(WebView webView, String str, ErrorType errorType, String str2) {
        m89286a(webView, "error", errorType.toString(), str2, str);
    }

    /* JADX INFO: renamed from: a */
    public void m89282a(WebView webView, String str, String str2) {
        m89286a(webView, "setNativeViewHierarchy", str2, str);
    }

    /* JADX INFO: renamed from: a */
    public void m89283a(WebView webView, String str, String str2, @Nullable JSONObject jSONObject) {
        m89286a(webView, "publishMediaEvent", str2, jSONObject, str);
    }

    /* JADX INFO: renamed from: a */
    public void m89284a(WebView webView, String str, JSONObject jSONObject) {
        m89286a(webView, C14170v8.a.f103990e, jSONObject, str);
    }

    /* JADX INFO: renamed from: a */
    public void m89285a(WebView webView, String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        m89286a(webView, "startSession", str, jSONObject, jSONObject2, jSONObject3);
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    void m89286a(WebView webView, String str, Object... objArr) {
        if (webView == null) {
            C12652d.m89362a("The WebView is null for " + str);
            return;
        }
        StringBuilder sb = new StringBuilder(128);
        sb.append("if(window.omidBridge!==undefined){omidBridge.");
        sb.append(str);
        sb.append("(");
        m89289a(sb, objArr);
        sb.append(")}");
        m89287a(webView, sb);
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    void m89287a(WebView webView, StringBuilder sb) {
        String string = sb.toString();
        Handler handler = webView.getHandler();
        if (handler == null || Looper.myLooper() == handler.getLooper()) {
            m89294c(webView, string);
        } else {
            handler.post(new a(webView, string));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m89288a(WebView webView, @NonNull JSONObject jSONObject) {
        m89286a(webView, "setLastActivity", jSONObject);
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    void m89289a(StringBuilder sb, Object[] objArr) {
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
    public void m89290b(WebView webView, String str) {
        m89286a(webView, "publishImpressionEvent", str);
    }

    /* JADX INFO: renamed from: b */
    public void m89291b(WebView webView, String str, String str2) {
        m89286a(webView, "setState", str2, str);
    }

    /* JADX INFO: renamed from: b */
    public void m89292b(WebView webView, String str, @Nullable JSONObject jSONObject) {
        m89286a(webView, "publishLoadedEvent", jSONObject, str);
    }

    /* JADX INFO: renamed from: c */
    public void m89293c(WebView webView, String str, String str2) {
        if (str == null || TextUtils.isEmpty(str2)) {
            return;
        }
        m89294c(webView, "(function() {this.omidVerificationProperties = this.omidVerificationProperties || {};Object.defineProperty(this.omidVerificationProperties, 'injectionId', {get: function() {var currentScript = document && document.currentScript;return currentScript && currentScript.getAttribute('data-injection-id');}, configurable: true});var script = document.createElement('script');script.setAttribute(\"type\",\"text/javascript\");script.setAttribute(\"src\",\"%SCRIPT_SRC%\");script.setAttribute(\"data-injection-id\",\"%INJECTION_ID%\");document.body.appendChild(script);})();".replace("%SCRIPT_SRC%", str).replace("%INJECTION_ID%", str2));
    }

    /* JADX INFO: renamed from: c */
    public boolean m89294c(WebView webView, String str) {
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
