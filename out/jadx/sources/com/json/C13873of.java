package com.json;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.drive.DriveFile;
import com.json.mediationsdk.logger.IronLog;
import com.json.sdk.controller.InterfaceC14046k;
import com.json.sdk.controller.OpenUrlActivity;
import com.json.sdk.utils.Logger;
import com.unity3d.services.UnityAdsConstants;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.of */
/* JADX INFO: loaded from: classes7.dex */
public class C13873of implements InterfaceC13552hg {

    /* JADX INFO: renamed from: g */
    private static final String f102407g = "loadWithUrl | webView is not null";

    /* JADX INFO: renamed from: h */
    private static final String f102408h = "of";

    /* JADX INFO: renamed from: i */
    private static final String f102409i = "file://";

    /* JADX INFO: renamed from: a */
    private final String f102410a;

    /* JADX INFO: renamed from: b */
    private String f102411b;

    /* JADX INFO: renamed from: c */
    private WebView f102412c;

    /* JADX INFO: renamed from: d */
    private C13799mf f102413d;

    /* JADX INFO: renamed from: e */
    private C13551hf f102414e;

    /* JADX INFO: renamed from: f */
    private Context f102415f;

    /* JADX INFO: renamed from: com.ironsource.of$a */
    /* JADX INFO: loaded from: classes6.dex */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f102416a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ JSONObject f102417b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f102418c;

        a(String str, JSONObject jSONObject, String str2) {
            this.f102416a = str;
            this.f102417b = jSONObject;
            this.f102418c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C13873of.this.f102412c != null) {
                C14251xf.m98941a(C14187vp.f104360q, new C14066sf().m98233a(C13832nb.f102259A, C13873of.f102407g).m98234a());
            }
            try {
                C13873of.this.m97250b(this.f102416a);
                C13873of.this.f102412c.loadUrl(C13873of.this.m97246a(this.f102417b.getString("urlForWebView")));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("adViewId", C13873of.this.f102410a);
                C13873of.this.f102413d.m96948a(this.f102418c, jSONObject);
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                C13873of.this.m97257b(this.f102416a, e3.getMessage());
                C14251xf.m98941a(C14187vp.f104360q, new C14066sf().m98233a(C13832nb.f102259A, e3.getMessage()).m98234a());
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.of$b */
    class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f102420a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f102421b;

        b(String str, String str2) {
            this.f102420a = str;
            this.f102421b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (C13873of.this.f102412c != null) {
                    C13873of.this.f102412c.destroy();
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("adViewId", C13873of.this.f102410a);
                if (C13873of.this.f102413d != null) {
                    C13873of.this.f102413d.m96948a(this.f102420a, jSONObject);
                    C13873of.this.f102413d.m96951b();
                }
                C13873of.this.f102413d = null;
                C13873of.this.f102415f = null;
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                Log.e(C13873of.f102408h, "performCleanup | could not destroy ISNAdView webView ID: " + C13873of.this.f102410a);
                C14251xf.m98941a(C14187vp.f104361r, new C14066sf().m98233a(C13832nb.f102259A, e3.getMessage()).m98234a());
                C13873of.this.m97257b(this.f102421b, e3.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.of$c */
    /* JADX INFO: loaded from: classes5.dex */
    class c implements InterfaceC13552hg.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f102423a;

        c(String str) {
            this.f102423a = str;
        }

        @Override // com.json.InterfaceC13552hg.a
        /* JADX INFO: renamed from: a */
        public void mo95170a(String str) {
            Logger.m98226i(C13873of.f102408h, "ISNAdViewWebPresenter | WebViewClient | reportOnError: " + str);
            C13873of.this.m97257b(this.f102423a, str);
        }

        @Override // com.json.InterfaceC13552hg.a
        /* JADX INFO: renamed from: b */
        public void mo95171b(String str) {
            Logger.m98226i(C13873of.f102408h, "ISNAdViewWebPresenter | WebViewClient | onRenderProcessGone: " + str);
            try {
                ((ViewGroup) C13873of.this.f102412c.getParent()).removeView(C13873of.this.f102412c);
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                IronLog.INTERNAL.error(e3.toString());
            }
            C13873of.this.m97255e();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.of$d */
    /* JADX INFO: loaded from: classes13.dex */
    private class d extends WebChromeClient {
        private d() {
        }

        /* synthetic */ d(C13873of c13873of, a aVar) {
            this();
        }

        @Override // android.webkit.WebChromeClient
        public boolean onCreateWindow(WebView webView, boolean z2, boolean z3, Message message) {
            WebView webView2 = new WebView(webView.getContext());
            webView2.setWebChromeClient(C13873of.this.new d());
            webView2.setWebViewClient(new e(C13873of.this, null));
            ((WebView.WebViewTransport) message.obj).setWebView(webView2);
            message.sendToTarget();
            Logger.m98226i("onCreateWindow", "onCreateWindow");
            return true;
        }
    }

    /* JADX INFO: renamed from: com.ironsource.of$e */
    /* JADX INFO: loaded from: classes10.dex */
    private class e extends WebViewClient {
        private e() {
        }

        /* synthetic */ e(C13873of c13873of, a aVar) {
            this();
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(26)
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            Logger.m98224e(C13873of.f102408h, "Chromium process crashed - detail.didCrash(): " + renderProcessGoneDetail.didCrash());
            return true;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Context context = webView.getContext();
            Intent intentM97878a = new OpenUrlActivity.C14029e(new InterfaceC14046k.b()).m97880a(str).m97882b(false).m97878a(context);
            intentM97878a.addFlags(DriveFile.MODE_READ_ONLY);
            context.startActivity(intentM97878a);
            return true;
        }
    }

    public C13873of(InterfaceC13661kf interfaceC13661kf, Context context, String str, C13551hf c13551hf) {
        this.f102415f = context;
        C13799mf c13799mf = new C13799mf();
        this.f102413d = c13799mf;
        c13799mf.m96957g(str);
        this.f102410a = str;
        this.f102413d.m96944a(interfaceC13661kf);
        this.f102414e = c13551hf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public String m97246a(String str) {
        if (!m97252c(str)) {
            return str;
        }
        return f102409i + this.f102411b + m97253d(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"AddJavascriptInterface"})
    /* JADX INFO: renamed from: b */
    public void m97250b(String str) {
        Logger.m98226i(f102408h, "ISNAdViewWebPresenter | createWebView");
        WebView webView = new WebView(this.f102415f);
        this.f102412c = webView;
        webView.addJavascriptInterface(new C13698lf(this), C13588if.f100683e);
        this.f102412c.setWebViewClient(new C13836nf(new c(str)));
        this.f102412c.setWebChromeClient(new d(this, null));
        C14303yu.m99093a(this.f102412c);
        this.f102413d.m96943a(this.f102412c);
    }

    /* JADX INFO: renamed from: c */
    private boolean m97252c(String str) {
        return str.startsWith(".");
    }

    /* JADX INFO: renamed from: d */
    private String m97253d(String str) {
        String strSubstring = str.substring(str.indexOf(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH) + 1);
        return strSubstring.substring(strSubstring.indexOf(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public synchronized void m97255e() {
        mo95165a("", "");
    }

    @Override // com.json.InterfaceC13552hg
    /* JADX INFO: renamed from: a */
    public synchronized void mo95165a(String str, String str2) {
        if (this.f102415f == null) {
            return;
        }
        Logger.m98226i(f102408h, "performCleanup");
        C14176ve.f104298a.m98660d(new b(str, str2));
    }

    @Override // com.json.InterfaceC13552hg
    /* JADX INFO: renamed from: a */
    public void mo95166a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            m97257b(str3, C14170v8.c.f104014D);
            return;
        }
        Logger.m98226i(f102408h, "trying to perform WebView Action: " + str);
        try {
            if (str.equals(C14170v8.h.f104201t0)) {
                this.f102412c.onPause();
            } else {
                if (!str.equals(C14170v8.h.f104203u0)) {
                    m97257b(str3, C14170v8.c.f104013C);
                    return;
                }
                this.f102412c.onResume();
            }
            this.f102413d.m96956f(str2);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            m97257b(str3, C14170v8.c.f104015E);
        }
    }

    @Override // com.json.InterfaceC13552hg
    /* JADX INFO: renamed from: a */
    public void mo95167a(JSONObject jSONObject, String str, String str2) {
        try {
            this.f102413d.m96955e(str);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            Logger.m98226i(f102408h, "sendHandleGetViewVisibility fail with reason: " + e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    public String m97256b() {
        return this.f102410a;
    }

    /* JADX INFO: renamed from: b */
    public void m97257b(String str, String str2) {
        C13799mf c13799mf = this.f102413d;
        if (c13799mf != null) {
            c13799mf.m96946a(str, str2);
        }
    }

    @Override // com.json.InterfaceC13552hg
    /* JADX INFO: renamed from: b */
    public void mo95168b(JSONObject jSONObject, String str, String str2) {
        C14176ve.f104298a.m98660d(new a(str2, jSONObject, str));
    }

    /* JADX INFO: renamed from: c */
    public C13799mf m97258c() {
        return this.f102413d;
    }

    @Override // com.json.InterfaceC13552hg
    /* JADX INFO: renamed from: c */
    public void mo95169c(JSONObject jSONObject, String str, String str2) throws Exception {
        try {
            this.f102413d.m96947a(jSONObject.getString("params"), str, str2);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            Logger.m98226i(f102408h, "sendMessageToAd fail message: " + e3.getMessage());
            throw e3;
        }
    }

    /* JADX INFO: renamed from: d */
    public C13551hf m97259d() {
        return this.f102414e;
    }

    /* JADX INFO: renamed from: e */
    public void m97260e(String str) {
        this.f102411b = str;
    }

    @Override // com.json.InterfaceC13552hg
    public WebView getPresentingView() {
        return this.f102412c;
    }

    @JavascriptInterface
    public void handleMessageFromAd(String str) {
        this.f102413d.m96953c(str);
    }
}
