package com.iab.omid.library.ironsrc.internal;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.ironsrc.adsession.ErrorType;
import com.iab.omid.library.ironsrc.utils.C12787d;
import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.ironsrc.internal.g */
/* JADX INFO: loaded from: classes.dex */
public class C12775g {

    /* JADX INFO: renamed from: a */
    private static C12775g f94950a = new C12775g();

    /* JADX INFO: renamed from: com.iab.omid.library.ironsrc.internal.g$a */
    /* JADX INFO: loaded from: classes4.dex */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ WebView f94951a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f94952b;

        a(C12775g c12775g, WebView webView, String str) {
            this.f94951a = webView;
            this.f94952b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f94951a.loadUrl(this.f94952b);
        }
    }

    private C12775g() {
    }

    /* JADX INFO: renamed from: a */
    public static final C12775g m89959a() {
        return f94950a;
    }

    /* JADX INFO: renamed from: a */
    public void m89960a(WebView webView) {
        m89967a(webView, "finishSession", new Object[0]);
    }

    /* JADX INFO: renamed from: a */
    public void m89961a(WebView webView, float f3) {
        m89967a(webView, "setDeviceVolume", Float.valueOf(f3));
    }

    /* JADX INFO: renamed from: a */
    public void m89962a(WebView webView, ErrorType errorType, String str) {
        m89967a(webView, "error", errorType.toString(), str);
    }

    /* JADX INFO: renamed from: a */
    public void m89963a(WebView webView, String str) {
        m89967a(webView, "setNativeViewHierarchy", str);
    }

    /* JADX INFO: renamed from: a */
    public void m89964a(WebView webView, String str, String str2) {
        if (str == null || TextUtils.isEmpty(str2)) {
            return;
        }
        m89976c(webView, "(function() {this.omidVerificationProperties = this.omidVerificationProperties || {};Object.defineProperty(this.omidVerificationProperties, 'injectionId', {get: function() {var currentScript = document && document.currentScript;return currentScript && currentScript.getAttribute('data-injection-id');}, configurable: true});var script = document.createElement('script');script.setAttribute(\"type\",\"text/javascript\");script.setAttribute(\"src\",\"%SCRIPT_SRC%\");script.setAttribute(\"data-injection-id\",\"%INJECTION_ID%\");document.body.appendChild(script);})();".replace("%SCRIPT_SRC%", str).replace("%INJECTION_ID%", str2));
    }

    /* JADX INFO: renamed from: a */
    public void m89965a(WebView webView, String str, JSONObject jSONObject) {
        if (jSONObject != null) {
            m89967a(webView, "publishMediaEvent", str, jSONObject);
        } else {
            m89967a(webView, "publishMediaEvent", str);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m89966a(WebView webView, String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        m89967a(webView, "startSession", str, jSONObject, jSONObject2, jSONObject3);
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    void m89967a(WebView webView, String str, Object... objArr) {
        if (webView == null) {
            C12787d.m90044a("The WebView is null for " + str);
            return;
        }
        StringBuilder sb = new StringBuilder(128);
        sb.append("javascript: if(window.omidBridge!==undefined){omidBridge.");
        sb.append(str);
        sb.append("(");
        m89970a(sb, objArr);
        sb.append(")}");
        m89968a(webView, sb);
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    void m89968a(WebView webView, StringBuilder sb) {
        String string = sb.toString();
        Handler handler = webView.getHandler();
        if (handler == null || Looper.myLooper() == handler.getLooper()) {
            webView.loadUrl(string);
        } else {
            handler.post(new a(this, webView, string));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m89969a(WebView webView, JSONObject jSONObject) {
        m89967a(webView, C14170v8.a.f103990e, jSONObject);
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    void m89970a(StringBuilder sb, Object[] objArr) {
        if (objArr == null || objArr.length <= 0) {
            return;
        }
        for (Object obj : objArr) {
            if (obj == null) {
                sb.append('\"');
            } else {
                if (obj instanceof String) {
                    String string = obj.toString();
                    if (string.startsWith("{")) {
                        sb.append(string);
                    } else {
                        sb.append('\"');
                        sb.append(string);
                    }
                } else {
                    sb.append(obj);
                }
                sb.append(StringUtils.COMMA);
            }
            sb.append('\"');
            sb.append(StringUtils.COMMA);
        }
        sb.setLength(sb.length() - 1);
    }

    /* JADX INFO: renamed from: b */
    public void m89971b(WebView webView) {
        m89967a(webView, "publishImpressionEvent", new Object[0]);
    }

    /* JADX INFO: renamed from: b */
    public void m89972b(WebView webView, String str) {
        m89967a(webView, "setState", str);
    }

    /* JADX INFO: renamed from: b */
    public void m89973b(WebView webView, @NonNull JSONObject jSONObject) {
        m89967a(webView, "publishLoadedEvent", jSONObject);
    }

    /* JADX INFO: renamed from: c */
    public void m89974c(WebView webView) {
        m89967a(webView, "publishLoadedEvent", new Object[0]);
    }

    /* JADX INFO: renamed from: c */
    public void m89975c(WebView webView, @NonNull JSONObject jSONObject) {
        m89967a(webView, "setLastActivity", jSONObject);
    }

    /* JADX INFO: renamed from: c */
    public boolean m89976c(WebView webView, String str) {
        if (webView == null || TextUtils.isEmpty(str)) {
            return false;
        }
        webView.loadUrl("javascript: " + str);
        return true;
    }
}
