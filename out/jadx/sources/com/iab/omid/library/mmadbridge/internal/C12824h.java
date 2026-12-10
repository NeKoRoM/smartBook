package com.iab.omid.library.mmadbridge.internal;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.mmadbridge.adsession.ErrorType;
import com.iab.omid.library.mmadbridge.utils.C12837d;
import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.internal.h */
/* JADX INFO: loaded from: classes8.dex */
public class C12824h {

    /* JADX INFO: renamed from: a */
    private static C12824h f95076a = new C12824h();

    /* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.internal.h$a */
    /* JADX INFO: loaded from: classes14.dex */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ WebView f95077a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f95078b;

        a(WebView webView, String str) {
            this.f95077a = webView;
            this.f95078b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C12824h.this.m90214c(this.f95077a, this.f95078b);
        }
    }

    private C12824h() {
    }

    /* JADX INFO: renamed from: a */
    public static final C12824h m90198a() {
        return f95076a;
    }

    /* JADX INFO: renamed from: a */
    public void m90199a(WebView webView, String str) {
        m90206a(webView, "finishSession", str);
    }

    /* JADX INFO: renamed from: a */
    public void m90200a(WebView webView, String str, float f3) {
        m90206a(webView, "setDeviceVolume", Float.valueOf(f3), str);
    }

    /* JADX INFO: renamed from: a */
    public void m90201a(WebView webView, String str, ErrorType errorType, String str2) {
        m90206a(webView, "error", errorType.toString(), str2, str);
    }

    /* JADX INFO: renamed from: a */
    public void m90202a(WebView webView, String str, String str2) {
        m90206a(webView, "setDeviceLockState", str2);
    }

    /* JADX INFO: renamed from: a */
    public void m90203a(WebView webView, String str, String str2, @Nullable JSONObject jSONObject) {
        m90206a(webView, "publishMediaEvent", str2, jSONObject, str);
    }

    /* JADX INFO: renamed from: a */
    public void m90204a(WebView webView, String str, JSONObject jSONObject) {
        m90206a(webView, C14170v8.a.f103990e, jSONObject, str);
    }

    /* JADX INFO: renamed from: a */
    public void m90205a(WebView webView, String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        m90206a(webView, "startSession", str, jSONObject, jSONObject2, jSONObject3);
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    void m90206a(WebView webView, String str, Object... objArr) {
        if (webView == null) {
            C12837d.m90291a("The WebView is null for " + str);
            return;
        }
        StringBuilder sb = new StringBuilder(128);
        sb.append("if(window.omidBridge!==undefined){omidBridge.");
        sb.append(str);
        sb.append("(");
        m90209a(sb, objArr);
        sb.append(")}");
        m90207a(webView, sb);
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    void m90207a(WebView webView, StringBuilder sb) {
        String string = sb.toString();
        Handler handler = webView.getHandler();
        if (handler == null || Looper.myLooper() == handler.getLooper()) {
            m90214c(webView, string);
        } else {
            handler.post(new a(webView, string));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m90208a(WebView webView, @NonNull JSONObject jSONObject) {
        m90206a(webView, "setLastActivity", jSONObject);
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    void m90209a(StringBuilder sb, Object[] objArr) {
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
    public void m90210b(WebView webView, String str) {
        m90206a(webView, "publishImpressionEvent", str);
    }

    /* JADX INFO: renamed from: b */
    public void m90211b(WebView webView, String str, String str2) {
        m90206a(webView, "setNativeViewHierarchy", str2, str);
    }

    /* JADX INFO: renamed from: b */
    public void m90212b(WebView webView, String str, @Nullable JSONObject jSONObject) {
        m90206a(webView, "publishLoadedEvent", jSONObject, str);
    }

    /* JADX INFO: renamed from: c */
    public void m90213c(WebView webView, String str, String str2) {
        m90206a(webView, "setState", str2, str);
    }

    /* JADX INFO: renamed from: c */
    public boolean m90214c(WebView webView, String str) {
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

    /* JADX INFO: renamed from: d */
    public void m90215d(WebView webView, String str, String str2) {
        if (str == null || TextUtils.isEmpty(str2)) {
            return;
        }
        m90214c(webView, "(function() {this.omidVerificationProperties = this.omidVerificationProperties || {};Object.defineProperty(this.omidVerificationProperties, 'injectionId', {get: function() {var currentScript = document && document.currentScript;return currentScript && currentScript.getAttribute('data-injection-id');}, configurable: true});var script = document.createElement('script');script.setAttribute(\"type\",\"text/javascript\");script.setAttribute(\"src\",\"%SCRIPT_SRC%\");script.setAttribute(\"data-injection-id\",\"%INJECTION_ID%\");document.body.appendChild(script);})();".replace("%SCRIPT_SRC%", str).replace("%INJECTION_ID%", str2));
    }
}
