package com.iab.omid.library.corpmailru.p204b;

import android.os.Handler;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.annotation.VisibleForTesting;
import android.text.TextUtils;
import android.webkit.WebView;
import com.iab.omid.library.corpmailru.adsession.ErrorType;
import com.iab.omid.library.corpmailru.p206d.C12739c;
import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.corpmailru.b.e */
/* JADX INFO: loaded from: classes7.dex */
public class C12730e {

    /* JADX INFO: renamed from: a */
    private static C12730e f94823a = new C12730e();

    private C12730e() {
    }

    /* JADX INFO: renamed from: a */
    public static final C12730e m89733a() {
        return f94823a;
    }

    /* JADX INFO: renamed from: a */
    public void m89734a(WebView webView) {
        m89740a(webView, "finishSession", new Object[0]);
    }

    /* JADX INFO: renamed from: a */
    public void m89735a(WebView webView, float f3) {
        m89740a(webView, "setDeviceVolume", Float.valueOf(f3));
    }

    /* JADX INFO: renamed from: a */
    public void m89736a(WebView webView, ErrorType errorType, String str) {
        m89740a(webView, "error", errorType.toString(), str);
    }

    /* JADX INFO: renamed from: a */
    public void m89737a(WebView webView, String str, String str2) {
        if (str == null || TextUtils.isEmpty(str2)) {
            return;
        }
        m89744a(webView, "(function() {this.omidVerificationProperties = this.omidVerificationProperties || {};this.omidVerificationProperties.injectionId = '%INJECTION_ID%';var script=document.createElement('script');script.setAttribute(\"type\",\"text/javascript\");script.setAttribute(\"src\",\"%SCRIPT_SRC%\");document.body.appendChild(script);})();".replace("%SCRIPT_SRC%", str).replace("%INJECTION_ID%", str2));
    }

    /* JADX INFO: renamed from: a */
    public void m89738a(WebView webView, String str, JSONObject jSONObject) {
        if (jSONObject != null) {
            m89740a(webView, "publishMediaEvent", str, jSONObject);
        } else {
            m89740a(webView, "publishMediaEvent", str);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m89739a(WebView webView, String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        m89740a(webView, "startSession", str, jSONObject, jSONObject2, jSONObject3);
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public void m89740a(WebView webView, String str, Object... objArr) {
        if (webView == null) {
            C12739c.m89790a("The WebView is null for " + str);
            return;
        }
        StringBuilder sb = new StringBuilder(128);
        sb.append("javascript: if(window.omidBridge!==undefined){omidBridge.");
        sb.append(str);
        sb.append("(");
        m89743a(sb, objArr);
        sb.append(")}");
        m89741a(webView, sb);
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public void m89741a(final WebView webView, StringBuilder sb) {
        final String string = sb.toString();
        Handler handler = webView.getHandler();
        if (handler == null || Looper.myLooper() == handler.getLooper()) {
            webView.loadUrl(string);
        } else {
            handler.post(new Runnable() { // from class: com.iab.omid.library.corpmailru.b.e.1
                @Override // java.lang.Runnable
                public void run() {
                    webView.loadUrl(string);
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public void m89742a(WebView webView, JSONObject jSONObject) {
        m89740a(webView, C14170v8.a.f103990e, jSONObject);
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public void m89743a(StringBuilder sb, Object[] objArr) {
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

    /* JADX INFO: renamed from: a */
    public boolean m89744a(WebView webView, String str) {
        if (webView == null || TextUtils.isEmpty(str)) {
            return false;
        }
        webView.loadUrl("javascript: " + str);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m89745b(WebView webView) {
        m89740a(webView, "publishImpressionEvent", new Object[0]);
    }

    /* JADX INFO: renamed from: b */
    public void m89746b(WebView webView, String str) {
        m89740a(webView, "setNativeViewHierarchy", str);
    }

    /* JADX INFO: renamed from: b */
    public void m89747b(WebView webView, @NonNull JSONObject jSONObject) {
        m89740a(webView, "publishLoadedEvent", jSONObject);
    }

    /* JADX INFO: renamed from: c */
    public void m89748c(WebView webView) {
        m89740a(webView, "publishLoadedEvent", new Object[0]);
    }

    /* JADX INFO: renamed from: c */
    public void m89749c(WebView webView, String str) {
        m89740a(webView, "setState", str);
    }
}
