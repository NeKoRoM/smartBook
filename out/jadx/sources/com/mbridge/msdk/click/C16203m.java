package com.mbridge.msdk.click;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.same.report.C16465h;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p229c.C16182i;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.click.m */
/* JADX INFO: loaded from: classes5.dex */
public class C16203m {

    /* JADX INFO: renamed from: a */
    public static long f122037a = 0;

    /* JADX INFO: renamed from: d */
    private static final String f122038d = "m";

    /* JADX INFO: renamed from: b */
    boolean f122039b;

    /* JADX INFO: renamed from: c */
    boolean f122040c;

    /* JADX INFO: renamed from: e */
    private int f122041e;

    /* JADX INFO: renamed from: f */
    private int f122042f;

    /* JADX INFO: renamed from: h */
    private C16180g f122044h;

    /* JADX INFO: renamed from: i */
    private a f122045i;

    /* JADX INFO: renamed from: j */
    private String f122046j;

    /* JADX INFO: renamed from: k */
    private String f122047k;

    /* JADX INFO: renamed from: l */
    private WebView f122048l;

    /* JADX INFO: renamed from: m */
    private boolean f122049m;

    /* JADX INFO: renamed from: n */
    private String f122050n;

    /* JADX INFO: renamed from: o */
    private int f122051o;

    /* JADX INFO: renamed from: q */
    private boolean f122053q;

    /* JADX INFO: renamed from: p */
    private boolean f122052p = false;

    /* JADX INFO: renamed from: r */
    private final Runnable f122054r = new Runnable() { // from class: com.mbridge.msdk.click.m.4
        @Override // java.lang.Runnable
        public final void run() {
            C16203m.this.f122052p = true;
            C16203m.this.f122051o = 1;
            C16203m.m111679m(C16203m.this);
        }
    };

    /* JADX INFO: renamed from: s */
    private final Runnable f122055s = new Runnable() { // from class: com.mbridge.msdk.click.m.5
        @Override // java.lang.Runnable
        public final void run() {
            C16203m.this.f122052p = true;
            C16203m.this.f122051o = 2;
            C16203m.m111679m(C16203m.this);
        }
    };

    /* JADX INFO: renamed from: g */
    private Handler f122043g = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.mbridge.msdk.click.m$a */
    /* JADX INFO: loaded from: classes11.dex */
    interface a {
        /* JADX INFO: renamed from: a */
        void mo111646a(int i3, String str, String str2, String str3);

        /* JADX INFO: renamed from: a */
        void mo111647a(String str, boolean z2, String str2);

        /* JADX INFO: renamed from: a */
        boolean mo111648a(String str);

        /* JADX INFO: renamed from: b */
        boolean mo111649b(String str);

        /* JADX INFO: renamed from: c */
        boolean mo111650c(String str);
    }

    public C16203m() {
        this.f122041e = DefaultLoadControl.DEFAULT_MIN_BUFFER_MS;
        this.f122042f = 3000;
        C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
        this.f122044h = c16180gM111490b;
        if (c16180gM111490b == null) {
            C16181h.m111482a();
            this.f122044h = C16182i.m111503a();
        }
        this.f122049m = this.f122044h.m111301aJ();
        this.f122041e = (int) this.f122044h.m111321ar();
        this.f122042f = (int) this.f122044h.m111321ar();
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    /* JADX INFO: renamed from: a */
    private void m111659a(final Context context, final String str, final String str2) {
        WebView webView = new WebView(context);
        this.f122048l = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f122048l.getSettings().setCacheMode(2);
        this.f122048l.getSettings().setLoadsImagesAutomatically(false);
        this.f122048l.setWebViewClient(new WebViewClient() { // from class: com.mbridge.msdk.click.m.2
            @Override // android.webkit.WebViewClient
            public final void onPageFinished(WebView webView2, String str3) {
                super.onPageFinished(webView2, str3);
                try {
                    webView2.loadUrl("javascript:window.navigator.vibrate([]);");
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onPageStarted(WebView webView2, String str3, Bitmap bitmap) {
                try {
                    webView2.loadUrl("javascript:window.navigator.vibrate([]);");
                    if (C16203m.this.f122053q) {
                        C16203m.this.f122051o = 0;
                        C16203m.m111668c(C16203m.this);
                        return;
                    }
                    C16203m.this.f122040c = false;
                    if (webView2.getTag() == null) {
                        webView2.setTag("has_first_started");
                    } else {
                        C16203m.this.f122039b = true;
                    }
                    synchronized (C16203m.f122038d) {
                        try {
                            C16203m.this.f122046j = str3;
                            if (C16203m.this.f122045i == null || !C16203m.this.f122045i.mo111648a(str3)) {
                                C16203m.m111671e(C16203m.this);
                            } else {
                                C16203m.this.f122053q = true;
                                C16203m.m111668c(C16203m.this);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView2, int i3, String str3, String str4) {
                synchronized (C16203m.f122038d) {
                    C16203m.this.f122053q = true;
                    C16203m.this.m111664b();
                    C16203m.m111668c(C16203m.this);
                }
                if (C16203m.this.f122045i != null) {
                    C16203m.this.f122045i.mo111646a(i3, webView2.getUrl(), str3, C16203m.this.f122050n);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedSslError(WebView webView2, SslErrorHandler sslErrorHandler, SslError sslError) {
                try {
                    if (MBridgeConstans.IS_SP_CBT_CF && sslErrorHandler != null) {
                        sslErrorHandler.cancel();
                    }
                    if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
                        return;
                    }
                    new C16465h(context);
                    String str3 = str;
                    String str4 = str2;
                    String url = webView2.getUrl();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("click_type", "1");
                        jSONObject.put(BidResponsedEx.KEY_CID, str3);
                        jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str4);
                        jSONObject.put(C14170v8.h.f104159W, "2000027");
                        jSONObject.put("http_url", url);
                        C16457d.m112733a().m112748a(jSONObject);
                    } catch (Exception e3) {
                        C16489af.m112967b(C16465h.f123432a, e3.getMessage());
                    }
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
            }

            @Override // android.webkit.WebViewClient
            public final boolean onRenderProcessGone(WebView webView2, RenderProcessGoneDetail renderProcessGoneDetail) {
                try {
                    synchronized (C16203m.f122038d) {
                        C16203m.this.f122053q = true;
                        C16203m.this.m111664b();
                        C16203m.m111668c(C16203m.this);
                    }
                    if (C16203m.this.f122045i != null) {
                        C16203m.this.f122045i.mo111646a(-1, webView2.getUrl(), "WebView render process crash.", C16203m.this.f122050n);
                    }
                    if (webView2 != null) {
                        webView2.destroy();
                    }
                    return true;
                } catch (Throwable th) {
                    C16489af.m112967b(C16203m.f122038d, th.getMessage());
                    return true;
                }
            }

            @Override // android.webkit.WebViewClient
            public final boolean shouldOverrideUrlLoading(WebView webView2, String str3) {
                synchronized (C16203m.f122038d) {
                    try {
                        C16203m c16203m = C16203m.this;
                        c16203m.f122040c = true;
                        c16203m.m111670d();
                        if (C16203m.this.f122053q) {
                            C16203m.this.m111667c();
                            C16203m.m111668c(C16203m.this);
                            return true;
                        }
                        C16203m.this.f122046j = str3;
                        if (C16203m.this.f122045i != null && C16203m.this.f122045i.mo111649b(str3)) {
                            C16203m.this.f122053q = true;
                            C16203m.this.m111667c();
                            C16203m.m111668c(C16203m.this);
                            return true;
                        }
                        if (C16203m.this.f122049m) {
                            HashMap map = new HashMap();
                            if (C16203m.this.f122048l.getUrl() != null) {
                                map.put("Referer", C16203m.this.f122048l.getUrl());
                            }
                            C16203m.this.f122048l.loadUrl(str3, map);
                        } else {
                            C16203m.this.f122048l.loadUrl(str3);
                        }
                        return true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
        this.f122048l.setWebChromeClient(new WebChromeClient() { // from class: com.mbridge.msdk.click.m.3
            @Override // android.webkit.WebChromeClient
            public final boolean onJsAlert(WebView webView2, String str3, String str4, JsResult jsResult) {
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public final boolean onJsConfirm(WebView webView2, String str3, String str4, JsResult jsResult) {
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public final boolean onJsPrompt(WebView webView2, String str3, String str4, String str5, JsPromptResult jsPromptResult) {
                return true;
            }

            @Override // android.webkit.WebChromeClient
            public final void onProgressChanged(WebView webView2, int i3) {
                if (i3 == 100) {
                    try {
                        webView2.loadUrl("javascript:window.navigator.vibrate([]);");
                        if (!C16203m.this.f122053q) {
                            C16203m c16203m = C16203m.this;
                            if (!c16203m.f122040c) {
                                C16203m.m111678l(c16203m);
                            }
                        }
                        if (C16203m.this.f122045i != null) {
                            C16203m.this.f122045i.mo111650c(webView2.getUrl());
                        }
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private void m111661a(final String str, final String str2, final Context context) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            m111662a(str, str2, context, this.f122046j);
        } else {
            this.f122043g.post(new Runnable() { // from class: com.mbridge.msdk.click.m.1
                @Override // java.lang.Runnable
                public final void run() {
                    C16203m c16203m = C16203m.this;
                    c16203m.m111662a(str, str2, context, c16203m.f122046j);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m111662a(String str, String str2, Context context, String str3) {
        try {
            m111659a(context, str, str2);
            if (!TextUtils.isEmpty(this.f122047k)) {
                this.f122048l.getSettings().setDefaultTextEncodingName(C13832nb.f102272N);
                this.f122042f = 2000;
                this.f122041e = 2000;
                C16489af.m112969c(f122038d, this.f122047k);
                this.f122048l.loadDataWithBaseURL(str3, this.f122047k, "*/*", C13832nb.f102272N, str3);
                return;
            }
            if (!this.f122049m) {
                this.f122048l.loadUrl(str3);
                return;
            }
            HashMap map = new HashMap();
            if (this.f122048l.getUrl() != null) {
                map.put("Referer", this.f122048l.getUrl());
            }
            this.f122048l.loadUrl(str3, map);
        } catch (Throwable th) {
            try {
                a aVar = this.f122045i;
                if (aVar != null) {
                    aVar.mo111646a(0, this.f122046j, th.getMessage(), this.f122050n);
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m111664b() {
        m111670d();
        m111667c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m111667c() {
        this.f122043g.removeCallbacks(this.f122055s);
    }

    /* JADX INFO: renamed from: c */
    static /* synthetic */ void m111668c(C16203m c16203m) {
        synchronized (f122038d) {
            try {
                try {
                    try {
                        c16203m.m111664b();
                        a aVar = c16203m.f122045i;
                        if (aVar != null) {
                            aVar.mo111647a(c16203m.f122046j, c16203m.f122052p, c16203m.f122050n);
                        }
                    } catch (Throwable th) {
                        C16489af.m112967b(f122038d, th.getMessage());
                    }
                } catch (Exception e3) {
                    C16489af.m112967b(f122038d, e3.getMessage());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m111670d() {
        this.f122043g.removeCallbacks(this.f122054r);
    }

    /* JADX INFO: renamed from: e */
    static /* synthetic */ void m111671e(C16203m c16203m) {
        c16203m.m111667c();
        c16203m.f122043g.postDelayed(c16203m.f122055s, c16203m.f122041e);
    }

    /* JADX INFO: renamed from: l */
    static /* synthetic */ void m111678l(C16203m c16203m) {
        c16203m.m111670d();
        c16203m.f122043g.postDelayed(c16203m.f122054r, c16203m.f122042f);
    }

    /* JADX INFO: renamed from: m */
    static /* synthetic */ void m111679m(C16203m c16203m) {
        synchronized (f122038d) {
            try {
                try {
                    c16203m.m111664b();
                    c16203m.f122048l.destroy();
                    a aVar = c16203m.f122045i;
                    if (aVar != null) {
                        aVar.mo111647a(c16203m.f122046j, c16203m.f122052p, c16203m.f122050n);
                    }
                } catch (Exception e3) {
                    C16489af.m112967b(f122038d, e3.getMessage());
                } catch (Throwable th) {
                    C16489af.m112967b(f122038d, th.getMessage());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m111680a(String str, String str2, Context context, String str3, a aVar) {
        if (aVar == null) {
            throw new NullPointerException("OverrideUrlLoadingListener can not be null");
        }
        this.f122046j = str3;
        this.f122045i = aVar;
        m111661a(str, str2, context);
    }

    /* JADX INFO: renamed from: a */
    public final void m111681a(String str, String str2, Context context, String str3, String str4, a aVar) {
        if (aVar == null) {
            throw new NullPointerException("OverrideUrlLoadingListener can not be null");
        }
        this.f122047k = str4;
        this.f122046j = str3;
        this.f122045i = aVar;
        m111661a(str, str2, context);
    }
}
