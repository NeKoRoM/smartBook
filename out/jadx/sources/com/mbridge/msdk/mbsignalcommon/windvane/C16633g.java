package com.mbridge.msdk.mbsignalcommon.windvane;

import android.text.TextUtils;
import android.util.Base64;
import android.webkit.WebView;
import com.mbridge.msdk.mbsignalcommon.base.C16595e;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.windvane.g */
/* JADX INFO: loaded from: classes10.dex */
public final class C16633g {

    /* JADX INFO: renamed from: a */
    private static C16633g f124165a = new C16633g();

    private C16633g() {
    }

    /* JADX INFO: renamed from: a */
    public static C16633g m113557a() {
        return f124165a;
    }

    /* JADX INFO: renamed from: a */
    public final void m113558a(WebView webView) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("api_version", "1.0.0");
            f124165a.m113559a(webView, C16595e.f124041j, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception unused) {
            f124165a.m113559a(webView, C16595e.f124041j, "");
        } catch (Throwable unused2) {
            f124165a.m113559a(webView, C16595e.f124041j, "");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m113559a(WebView webView, String str, String str2) {
        String str3 = TextUtils.isEmpty(str2) ? String.format("javascript:window.WindVane.fireEvent('%s', '');", str) : String.format("javascript:window.WindVane.fireEvent('%s','%s');", str, C16636j.m113565c(str2));
        if (webView != null) {
            if ((webView instanceof WindVaneWebView) && ((WindVaneWebView) webView).isDestoryed()) {
                return;
            }
            try {
                webView.loadUrl(str3);
            } catch (Exception e3) {
                e3.printStackTrace();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m113560a(Object obj, String str) {
        if (obj instanceof C16627a) {
            C16627a c16627a = (C16627a) obj;
            String str2 = TextUtils.isEmpty(str) ? String.format("javascript:window.WindVane.onSuccess(%s,'');", c16627a.f124148g) : String.format("javascript:window.WindVane.onSuccess(%s,'%s');", c16627a.f124148g, C16636j.m113565c(str));
            WindVaneWebView windVaneWebView = c16627a.f124143b;
            if (windVaneWebView == null || windVaneWebView.isDestoryed()) {
                return;
            }
            try {
                c16627a.f124143b.loadUrl(str2);
            } catch (Exception e3) {
                e3.printStackTrace();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m113561a(Object obj, String str, String str2) {
        if (obj instanceof C16627a) {
            C16627a c16627a = (C16627a) obj;
            String str3 = TextUtils.isEmpty(str2) ? String.format("javascript:window.WindVane.fireEvent('%s', '');", str) : String.format("javascript:window.WindVane.fireEvent('%s','%s');", str, C16636j.m113565c(str2));
            WindVaneWebView windVaneWebView = c16627a.f124143b;
            if (windVaneWebView == null || windVaneWebView.isDestoryed()) {
                return;
            }
            try {
                c16627a.f124143b.loadUrl(str3);
            } catch (Exception e3) {
                e3.printStackTrace();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m113562b(Object obj, String str) {
        if (obj instanceof C16627a) {
            C16627a c16627a = (C16627a) obj;
            if (TextUtils.isEmpty(str)) {
                String.format("javascript:window.WindVane.onFailure(%s,'');", c16627a.f124148g);
            } else {
                str = C16636j.m113565c(str);
            }
            String str2 = String.format("javascript:window.WindVane.onFailure(%s,'%s');", c16627a.f124148g, str);
            WindVaneWebView windVaneWebView = c16627a.f124143b;
            if (windVaneWebView == null || windVaneWebView.isDestoryed()) {
                return;
            }
            try {
                c16627a.f124143b.loadUrl(str2);
            } catch (Exception e3) {
                e3.printStackTrace();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
