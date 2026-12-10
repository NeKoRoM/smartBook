package com.iab.omid.library.bytedance2.internal;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.bytedance2.adsession.ErrorType;
import com.iab.omid.library.bytedance2.utils.C12699d;
import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.bytedance2.internal.g */
/* JADX INFO: loaded from: classes.dex */
public class C12687g {

    /* JADX INFO: renamed from: a */
    private static C12687g f94711a = new C12687g();

    /* JADX INFO: renamed from: com.iab.omid.library.bytedance2.internal.g$a */
    /* JADX INFO: loaded from: classes10.dex */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ WebView f94712a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f94713b;

        a(WebView webView, String str) {
            this.f94712a = webView;
            this.f94713b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C12687g.this.m89532c(this.f94712a, this.f94713b);
        }
    }

    private C12687g() {
    }

    /* JADX INFO: renamed from: a */
    public static final C12687g m89515a() {
        return f94711a;
    }

    /* JADX INFO: renamed from: a */
    public void m89516a(WebView webView) {
        m89523a(webView, "finishSession", new Object[0]);
    }

    /* JADX INFO: renamed from: a */
    public void m89517a(WebView webView, float f3) {
        m89523a(webView, "setDeviceVolume", Float.valueOf(f3));
    }

    /* JADX INFO: renamed from: a */
    public void m89518a(WebView webView, ErrorType errorType, String str) {
        m89523a(webView, "error", errorType.toString(), str);
    }

    /* JADX INFO: renamed from: a */
    public void m89519a(WebView webView, String str) {
        m89523a(webView, "setNativeViewHierarchy", str);
    }

    /* JADX INFO: renamed from: a */
    public void m89520a(WebView webView, String str, String str2) {
        if (str == null || TextUtils.isEmpty(str2)) {
            return;
        }
        m89532c(webView, "(function() {this.omidVerificationProperties = this.omidVerificationProperties || {};Object.defineProperty(this.omidVerificationProperties, 'injectionId', {get: function() {var currentScript = document && document.currentScript;return currentScript && currentScript.getAttribute('data-injection-id');}, configurable: true});var script = document.createElement('script');script.setAttribute(\"type\",\"text/javascript\");script.setAttribute(\"src\",\"%SCRIPT_SRC%\");script.setAttribute(\"data-injection-id\",\"%INJECTION_ID%\");document.body.appendChild(script);})();".replace("%SCRIPT_SRC%", str).replace("%INJECTION_ID%", str2));
    }

    /* JADX INFO: renamed from: a */
    public void m89521a(WebView webView, String str, JSONObject jSONObject) {
        if (jSONObject != null) {
            m89523a(webView, "publishMediaEvent", str, jSONObject);
        } else {
            m89523a(webView, "publishMediaEvent", str);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m89522a(WebView webView, String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        m89523a(webView, "startSession", str, jSONObject, jSONObject2, jSONObject3);
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    void m89523a(WebView webView, String str, Object... objArr) {
        if (webView == null) {
            C12699d.m89600a("The WebView is null for ".concat(String.valueOf(str)));
            return;
        }
        StringBuilder sb = new StringBuilder(128);
        sb.append("if(window.omidBridge!==undefined){omidBridge.");
        sb.append(str);
        sb.append("(");
        m89526a(sb, objArr);
        sb.append(")}");
        m89524a(webView, sb);
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    void m89524a(WebView webView, StringBuilder sb) {
        String string = sb.toString();
        Handler handler = webView.getHandler();
        if (handler == null || Looper.myLooper() == handler.getLooper()) {
            m89532c(webView, string);
        } else {
            handler.post(new a(webView, string));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m89525a(WebView webView, JSONObject jSONObject) {
        m89523a(webView, C14170v8.a.f103990e, jSONObject);
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    void m89526a(StringBuilder sb, Object[] objArr) {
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
    public void m89527b(WebView webView) {
        m89523a(webView, "publishImpressionEvent", new Object[0]);
    }

    /* JADX INFO: renamed from: b */
    public void m89528b(WebView webView, String str) {
        m89523a(webView, "setState", str);
    }

    /* JADX INFO: renamed from: b */
    public void m89529b(WebView webView, @NonNull JSONObject jSONObject) {
        m89523a(webView, "publishLoadedEvent", jSONObject);
    }

    /* JADX INFO: renamed from: c */
    public void m89530c(WebView webView) {
        m89523a(webView, "publishLoadedEvent", new Object[0]);
    }

    /* JADX INFO: renamed from: c */
    public void m89531c(WebView webView, @NonNull JSONObject jSONObject) {
        m89523a(webView, "setLastActivity", jSONObject);
    }

    /* JADX INFO: renamed from: c */
    public boolean m89532c(WebView webView, String str) {
        if (webView == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            webView.evaluateJavascript(str, null);
            return true;
        } catch (IllegalStateException unused) {
            webView.loadUrl("javascript: ".concat(String.valueOf(str)));
            return true;
        }
    }
}
