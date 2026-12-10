package com.json.sdk.controller;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.CountDownTimer;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.DownloadListener;
import android.webkit.JavascriptInterface;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import com.google.android.gms.drive.DriveFile;
import com.json.AbstractC13339bv;
import com.json.AbstractC13533gy;
import com.json.AbstractC13903p8;
import com.json.C12918ad;
import com.json.C13353c9;
import com.json.C13400dj;
import com.json.C13439el;
import com.json.C13471f9;
import com.json.C13481fj;
import com.json.C13500g1;
import com.json.C13546ha;
import com.json.C13573i0;
import com.json.C13582i9;
import com.json.C13583ia;
import com.json.C13624jf;
import com.json.C13686l3;
import com.json.C13693la;
import com.json.C13832nb;
import com.json.C13910pf;
import com.json.C13947qf;
import com.json.C13977r8;
import com.json.C13979ra;
import com.json.C13984rf;
import com.json.C14008s2;
import com.json.C14014s8;
import com.json.C14066sf;
import com.json.C14090t2;
import com.json.C14148un;
import com.json.C14165v3;
import com.json.C14170v8;
import com.json.C14176ve;
import com.json.C14177vf;
import com.json.C14185vn;
import com.json.C14187vp;
import com.json.C14191vt;
import com.json.C14224wp;
import com.json.C14244x8;
import com.json.C14251xf;
import com.json.C14281y8;
import com.json.C14299yq;
import com.json.C14303yu;
import com.json.C14325zf;
import com.json.InterfaceC13317b9;
import com.json.InterfaceC13358ce;
import com.json.InterfaceC13374cu;
import com.json.InterfaceC13559hn;
import com.json.InterfaceC13622jd;
import com.json.InterfaceC13655k9;
import com.json.InterfaceC13669kn;
import com.json.InterfaceC13736m9;
import com.json.InterfaceC13740md;
import com.json.InterfaceC13803mj;
import com.json.InterfaceC13830n9;
import com.json.InterfaceC13834nd;
import com.json.InterfaceC13867o9;
import com.json.InterfaceC13904p9;
import com.json.InterfaceC13951qj;
import com.json.InterfaceC14266xu;
import com.json.MessageToNative;
import com.json.OpenUrl;
import com.json.OpenUrlConfigurations;
import com.json.mediationsdk.logger.IronLog;
import com.json.sdk.utils.IronSourceStorageUtils;
import com.json.sdk.utils.Logger;
import com.json.sdk.utils.SDKUtils;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.sdk.controller.v */
/* JADX INFO: loaded from: classes6.dex */
public class C14057v implements InterfaceC14047l, InterfaceC13559hn, DownloadListener {

    /* JADX INFO: renamed from: a0 */
    private static final String f103310a0 = "about:blank";

    /* JADX INFO: renamed from: b0 */
    public static int f103311b0 = 0;

    /* JADX INFO: renamed from: c0 */
    public static String f103312c0 = "is_store";

    /* JADX INFO: renamed from: d0 */
    public static String f103313d0 = "external_url";

    /* JADX INFO: renamed from: e0 */
    public static String f103314e0 = "secondary_web_view";

    /* JADX INFO: renamed from: f0 */
    private static String f103315f0 = "success";

    /* JADX INFO: renamed from: g0 */
    private static String f103316g0 = "fail";

    /* JADX INFO: renamed from: A */
    private String f103317A;

    /* JADX INFO: renamed from: B */
    private C14036d f103318B;

    /* JADX INFO: renamed from: C */
    private InterfaceC13374cu f103319C;

    /* JADX INFO: renamed from: D */
    private C14090t2 f103320D;

    /* JADX INFO: renamed from: G */
    private C13583ia f103323G;

    /* JADX INFO: renamed from: H */
    private C14050o f103324H;

    /* JADX INFO: renamed from: I */
    private C14052q f103325I;

    /* JADX INFO: renamed from: J */
    private C14056u f103326J;

    /* JADX INFO: renamed from: K */
    private C14044i f103327K;

    /* JADX INFO: renamed from: L */
    private C14030a f103328L;

    /* JADX INFO: renamed from: M */
    private C14045j f103329M;

    /* JADX INFO: renamed from: N */
    private C13686l3 f103330N;

    /* JADX INFO: renamed from: O */
    private InterfaceC14266xu f103331O;

    /* JADX INFO: renamed from: P */
    private InterfaceC14034c f103332P;

    /* JADX INFO: renamed from: Q */
    private AbstractC13903p8 f103333Q;

    /* JADX INFO: renamed from: R */
    private JSONObject f103334R;

    /* JADX INFO: renamed from: S */
    private InterfaceC14047l.a f103335S;

    /* JADX INFO: renamed from: T */
    private InterfaceC14047l.b f103336T;

    /* JADX INFO: renamed from: U */
    private C13471f9 f103337U;

    /* JADX INFO: renamed from: V */
    private boolean f103338V;

    /* JADX INFO: renamed from: X */
    C14281y8 f103340X;

    /* JADX INFO: renamed from: Y */
    final C13481fj f103341Y;

    /* JADX INFO: renamed from: Z */
    private InterfaceC13669kn f103342Z;

    /* JADX INFO: renamed from: a */
    private final C14176ve f103343a;

    /* JADX INFO: renamed from: b */
    private InterfaceC13317b9 f103344b;

    /* JADX INFO: renamed from: f */
    private String f103348f;

    /* JADX INFO: renamed from: g */
    private String f103349g;

    /* JADX INFO: renamed from: h */
    private final C13979ra f103350h;

    /* JADX INFO: renamed from: i */
    private boolean f103351i;

    /* JADX INFO: renamed from: j */
    private p f103352j;

    /* JADX INFO: renamed from: k */
    private boolean f103353k;

    /* JADX INFO: renamed from: l */
    private CountDownTimer f103354l;

    /* JADX INFO: renamed from: m */
    public CountDownTimer f103355m;

    /* JADX INFO: renamed from: q */
    private final o f103359q;

    /* JADX INFO: renamed from: r */
    private View f103360r;

    /* JADX INFO: renamed from: s */
    private FrameLayout f103361s;

    /* JADX INFO: renamed from: t */
    private WebChromeClient.CustomViewCallback f103362t;

    /* JADX INFO: renamed from: u */
    private FrameLayout f103363u;

    /* JADX INFO: renamed from: v */
    private u f103364v;

    /* JADX INFO: renamed from: w */
    private String f103365w;

    /* JADX INFO: renamed from: x */
    private InterfaceC13904p9 f103366x;

    /* JADX INFO: renamed from: y */
    private InterfaceC13867o9 f103367y;

    /* JADX INFO: renamed from: z */
    private InterfaceC13830n9 f103368z;

    /* JADX INFO: renamed from: c */
    private String f103345c = C14057v.class.getSimpleName();

    /* JADX INFO: renamed from: d */
    private String f103346d = "IronSource";

    /* JADX INFO: renamed from: e */
    private final String f103347e = "We're sorry, some error occurred. we will investigate it";

    /* JADX INFO: renamed from: n */
    private int f103356n = 50;

    /* JADX INFO: renamed from: o */
    private int f103357o = 50;

    /* JADX INFO: renamed from: p */
    private String f103358p = C14170v8.e.f104057b;

    /* JADX INFO: renamed from: E */
    private Object f103321E = new Object();

    /* JADX INFO: renamed from: F */
    private boolean f103322F = false;

    /* JADX INFO: renamed from: W */
    private final InterfaceC13358ce f103339W = C13439el.m94407N().mo94422f();

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$a */
    /* JADX INFO: loaded from: classes2.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C14057v.this.m98155a(1);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$b */
    /* JADX INFO: loaded from: classes13.dex */
    class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C13984rf f103370a;

        b(C13984rf c13984rf) {
            this.f103370a = c13984rf;
        }

        @Override // java.lang.Runnable
        public void run() {
            C14057v.this.f103332P.mo97890b("controller html - failed to download - " + this.f103370a.m97735b());
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$c */
    /* JADX INFO: loaded from: classes3.dex */
    class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f103372a;

        c(Context context) {
            this.f103372a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            C14057v.this.m98104e(this.f103372a);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$d */
    /* JADX INFO: loaded from: classes11.dex */
    class d implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f103374a;

        d(Context context) {
            this.f103374a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            C14057v.this.m98110f(this.f103374a);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$e */
    /* JADX INFO: loaded from: classes5.dex */
    class e implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C13947qf.e f103376a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f103377b;

        e(C13947qf.e eVar, String str) {
            this.f103376a = eVar;
            this.f103377b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC13736m9 interfaceC13736m9M98053a;
            C13947qf.e eVar = this.f103376a;
            if ((eVar == C13947qf.e.RewardedVideo || eVar == C13947qf.e.Interstitial) && (interfaceC13736m9M98053a = C14057v.this.m98053a(eVar)) != null) {
                interfaceC13736m9M98053a.mo96148a(this.f103376a, this.f103377b);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$f */
    /* JADX INFO: loaded from: classes12.dex */
    class f extends AbstractC13903p8 {
        f(JSONObject jSONObject, Context context) {
            super(jSONObject, context);
        }

        @Override // com.json.AbstractC13903p8, com.json.InterfaceC14323zd
        /* JADX INFO: renamed from: a */
        public void mo97384a() {
            if (C14057v.this.f103351i) {
                C14057v.this.m98182m("none");
            }
        }

        @Override // com.json.AbstractC13903p8, com.json.InterfaceC14323zd
        /* JADX INFO: renamed from: a */
        public void mo97385a(String str, JSONObject jSONObject) {
            if (C14057v.this.f103351i) {
                C14057v.this.m98182m(str);
            }
        }

        @Override // com.json.AbstractC13903p8, com.json.InterfaceC14323zd
        /* JADX INFO: renamed from: b */
        public void mo97388b(String str, JSONObject jSONObject) {
            if (jSONObject == null || !C14057v.this.f103351i) {
                return;
            }
            try {
                jSONObject.put(C14170v8.i.f104277t, str);
                C14057v.this.m98178e(jSONObject);
            } catch (JSONException e3) {
                C13582i9.m95343d().m95345a(e3);
                IronLog.INTERNAL.error(e3.toString());
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$g */
    /* JADX INFO: loaded from: classes2.dex */
    class g implements InterfaceC14266xu {
        g() {
        }

        @Override // com.json.InterfaceC14266xu
        /* JADX INFO: renamed from: a */
        public void mo98195a(String str, JSONObject jSONObject) {
            C14057v.this.m98119i(C14057v.this.m98103e(str, jSONObject.toString()));
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$h */
    /* JADX INFO: loaded from: classes3.dex */
    class h implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ JSONObject f103381a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ WebView f103382b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f103383c;

        h(JSONObject jSONObject, WebView webView, String str) {
            this.f103381a = jSONObject;
            this.f103382b = webView;
            this.f103383c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C14057v.this.m98077a(this.f103381a, this.f103382b);
            C14057v.this.m98126l("about:blank");
            C14057v.this.m98126l(this.f103383c);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$i */
    /* JADX INFO: loaded from: classes11.dex */
    class i extends CountDownTimer {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f103385a;

        /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$i$a */
        /* JADX INFO: loaded from: classes13.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C14057v.this.f103332P.mo97890b(C14170v8.c.f104026j);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(long j3, long j4, int i3) {
            super(j3, j4);
            this.f103385a = i3;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            Logger.m98226i(C14057v.this.f103345c, "Loading Controller Timer Finish");
            int i3 = this.f103385a;
            if (i3 == 3) {
                C14057v.this.m98172b(new a());
            } else {
                C14057v.this.m98155a(i3 + 1);
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j3) {
            Logger.m98226i(C14057v.this.f103345c, "Loading Controller Timer Tick " + j3);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$j */
    /* JADX INFO: loaded from: classes.dex */
    class j implements s {
        j() {
        }

        @Override // com.json.sdk.controller.C14057v.s
        /* JADX INFO: renamed from: a */
        public void mo98196a(String str, C13947qf.e eVar, C13546ha c13546ha) {
            C14057v.this.m98074a(str, eVar, c13546ha);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$k */
    /* JADX INFO: loaded from: classes5.dex */
    class k implements s {
        k() {
        }

        @Override // com.json.sdk.controller.C14057v.s
        /* JADX INFO: renamed from: a */
        public void mo98196a(String str, C13947qf.e eVar, C13546ha c13546ha) {
            C14057v.this.m98074a(str, eVar, c13546ha);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$l */
    /* JADX INFO: loaded from: classes10.dex */
    class l implements s {
        l() {
        }

        @Override // com.json.sdk.controller.C14057v.s
        /* JADX INFO: renamed from: a */
        public void mo98196a(String str, C13947qf.e eVar, C13546ha c13546ha) {
            C14057v.this.m98074a(str, eVar, c13546ha);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$m */
    /* JADX INFO: loaded from: classes13.dex */
    class m implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C13947qf.e f103391a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C13546ha f103392b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f103393c;

        m(C13947qf.e eVar, C13546ha c13546ha, String str) {
            this.f103391a = eVar;
            this.f103392b = c13546ha;
            this.f103393c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C13546ha c13546ha;
            C13947qf.e eVar = C13947qf.e.RewardedVideo;
            C13947qf.e eVar2 = this.f103391a;
            if ((eVar != eVar2 && C13947qf.e.Interstitial != eVar2 && C13947qf.e.Banner != eVar2) || (c13546ha = this.f103392b) == null || TextUtils.isEmpty(c13546ha.m95107h())) {
                return;
            }
            InterfaceC13736m9 interfaceC13736m9M98053a = C14057v.this.m98053a(this.f103391a);
            Log.d(C14057v.this.f103345c, "onAdProductInitFailed (message:" + this.f103393c + ")(" + this.f103391a + ")");
            if (interfaceC13736m9M98053a != null) {
                interfaceC13736m9M98053a.mo96150a(this.f103391a, this.f103392b.m95107h(), this.f103393c);
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$n */
    /* JADX INFO: loaded from: classes2.dex */
    class n implements Runnable {
        n() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C14057v.this.m98155a(1);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$o */
    /* JADX INFO: loaded from: classes5.dex */
    private class o extends WebChromeClient {
        private o() {
        }

        /* synthetic */ o(C14057v c14057v, f fVar) {
            this();
        }

        @Override // android.webkit.WebChromeClient
        public View getVideoLoadingProgressView() {
            FrameLayout frameLayout = new FrameLayout(C14057v.this.f103341Y.getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            return frameLayout;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            Logger.m98226i("MyApplication", consoleMessage.message() + " -- From line " + consoleMessage.lineNumber() + " of " + consoleMessage.sourceId());
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onCreateWindow(WebView webView, boolean z2, boolean z3, Message message) {
            WebView webView2 = new WebView(webView.getContext());
            webView2.setWebChromeClient(this);
            webView2.setWebViewClient(new q(C14057v.this, null));
            ((WebView.WebViewTransport) message.obj).setWebView(webView2);
            message.sendToTarget();
            Logger.m98226i("onCreateWindow", "onCreateWindow");
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onHideCustomView() {
            Logger.m98226i("Test", "onHideCustomView");
            if (C14057v.this.f103360r == null) {
                return;
            }
            C14057v.this.f103360r.setVisibility(8);
            C14057v.this.f103361s.removeView(C14057v.this.f103360r);
            C14057v.this.f103360r = null;
            C14057v.this.f103361s.setVisibility(8);
            C14057v.this.f103362t.onCustomViewHidden();
            C14057v.this.f103341Y.setVisibility(0);
        }

        @Override // android.webkit.WebChromeClient
        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
            Logger.m98226i("Test", "onShowCustomView");
            C14057v.this.f103341Y.setVisibility(8);
            if (C14057v.this.f103360r != null) {
                Logger.m98226i("Test", "mCustomView != null");
                customViewCallback.onCustomViewHidden();
                return;
            }
            Logger.m98226i("Test", "mCustomView == null");
            C14057v.this.f103361s.addView(view);
            C14057v.this.f103360r = view;
            C14057v.this.f103362t = customViewCallback;
            C14057v.this.f103361s.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$p */
    /* JADX INFO: loaded from: classes3.dex */
    static class p {

        /* JADX INFO: renamed from: a */
        C13947qf.e f103397a;

        /* JADX INFO: renamed from: b */
        String f103398b;

        public p(C13947qf.e eVar, String str) {
            this.f103397a = eVar;
            this.f103398b = str;
        }

        /* JADX INFO: renamed from: a */
        String m98197a() {
            return this.f103398b;
        }

        /* JADX INFO: renamed from: b */
        C13947qf.e m98198b() {
            return this.f103397a;
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$q */
    /* JADX INFO: loaded from: classes10.dex */
    private class q extends WebViewClient {
        private q() {
        }

        /* synthetic */ q(C14057v c14057v, f fVar) {
            this();
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(26)
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            Logger.m98224e(C14057v.this.f103345c, "Chromium process crashed - detail.didCrash(): " + renderProcessGoneDetail.didCrash());
            return true;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Context contextM98185q = C14057v.this.m98185q();
            contextM98185q.startActivity(new OpenUrlActivity.C14029e(new InterfaceC14046k.b()).m97880a(str).m97882b(false).m97878a(contextM98185q));
            return true;
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$r */
    /* JADX INFO: loaded from: classes10.dex */
    public class r {

        /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$r$a */
        /* JADX INFO: loaded from: classes.dex */
        class a implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ String f103401a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ String f103402b;

            a(String str, String str2) {
                this.f103401a = str;
                this.f103402b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.f103401a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                Log.d(C14057v.this.f103345c, "onRVShowFail(message:" + this.f103401a + ")");
                C14057v.this.f103366x.mo97392d(this.f103402b, str);
            }
        }

        /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$r$b */
        /* JADX INFO: loaded from: classes12.dex */
        class b implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ String f103404a;

            b(String str) {
                this.f103404a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                Log.d(C14057v.this.f103345c, "onInterstitialInitSuccess()");
                C14057v.this.f103367y.mo96149a(C13947qf.e.Interstitial, this.f103404a, (C14008s2) null);
            }
        }

        /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$r$c */
        /* JADX INFO: loaded from: classes2.dex */
        class c implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ String f103406a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ String f103407b;

            c(String str, String str2) {
                this.f103406a = str;
                this.f103407b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.f103406a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                Log.d(C14057v.this.f103345c, "onInterstitialInitFail(message:" + str + ")");
                C14057v.this.f103367y.mo96150a(C13947qf.e.Interstitial, this.f103407b, str);
            }
        }

        /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$r$d */
        /* JADX INFO: loaded from: classes3.dex */
        class d implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ InterfaceC13736m9 f103409a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ C13947qf.e f103410b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ String f103411c;

            d(InterfaceC13736m9 interfaceC13736m9, C13947qf.e eVar, String str) {
                this.f103409a = interfaceC13736m9;
                this.f103410b = eVar;
                this.f103411c = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f103409a.mo96153c(this.f103410b, this.f103411c);
            }
        }

        /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$r$e */
        /* JADX INFO: loaded from: classes7.dex */
        class e implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ String f103413a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ JSONObject f103414b;

            e(String str, JSONObject jSONObject) {
                this.f103413a = str;
                this.f103414b = jSONObject;
            }

            @Override // java.lang.Runnable
            public void run() {
                C14057v.this.f103367y.mo97206a(this.f103413a, this.f103414b);
            }
        }

        /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$r$f */
        /* JADX INFO: loaded from: classes11.dex */
        class f implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ String f103416a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ String f103417b;

            f(String str, String str2) {
                this.f103416a = str;
                this.f103417b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.f103416a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                C14057v.this.f103367y.mo97209c(this.f103417b, str);
            }
        }

        /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$r$g */
        /* JADX INFO: loaded from: classes4.dex */
        class g implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ String f103419a;

            g(String str) {
                this.f103419a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                Log.d(C14057v.this.f103345c, "onBannerInitSuccess()");
                C14057v.this.f103368z.mo96149a(C13947qf.e.Banner, this.f103419a, (C14008s2) null);
            }
        }

        /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$r$h */
        /* JADX INFO: loaded from: classes13.dex */
        class h implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ String f103421a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ String f103422b;

            h(String str, String str2) {
                this.f103421a = str;
                this.f103422b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.f103421a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                Log.d(C14057v.this.f103345c, "onBannerInitFail(message:" + str + ")");
                C14057v.this.f103368z.mo96150a(C13947qf.e.Banner, this.f103422b, str);
            }
        }

        /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$r$i */
        /* JADX INFO: loaded from: classes.dex */
        class i implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ String f103424a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ C13624jf f103425b;

            i(String str, C13624jf c13624jf) {
                this.f103424a = str;
                this.f103425b = c13624jf;
            }

            @Override // java.lang.Runnable
            public void run() {
                Log.d(C14057v.this.f103345c, "onBannerLoadSuccess()");
                C14057v.this.f103368z.mo97092a(this.f103424a, this.f103425b);
            }
        }

        /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$r$j */
        /* JADX INFO: loaded from: classes11.dex */
        class j implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ String f103427a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ String f103428b;

            j(String str, String str2) {
                this.f103427a = str;
                this.f103428b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                Log.d(C14057v.this.f103345c, "onLoadBannerFail()");
                String str = this.f103427a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                C14057v.this.f103368z.mo97093a(this.f103428b, str);
            }
        }

        /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$r$k */
        /* JADX INFO: loaded from: classes2.dex */
        class k implements Runnable {
            k() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C14057v.this.m98153F();
            }
        }

        /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$r$l */
        /* JADX INFO: loaded from: classes12.dex */
        class l implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ String f103431a;

            l(String str) {
                this.f103431a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (new JSONObject(this.f103431a).has(InterfaceC14040f.b.MSG_ID)) {
                        C14057v.this.f103335S.mo94145a(InterfaceC14040f.CallbackToNative.m97968a(this.f103431a));
                    } else {
                        C14057v.this.f103336T.mo93606a(MessageToNative.m94919a(this.f103431a));
                    }
                } catch (JSONException e3) {
                    C13582i9.m95343d().m95345a(e3);
                    Logger.m98224e(C14057v.this.f103345c, "failed to parse received message");
                    IronLog.INTERNAL.error(e3.toString());
                }
            }
        }

        /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$r$m */
        /* JADX INFO: loaded from: classes3.dex */
        class m implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C13947qf.e f103433a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ String f103434b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ String f103435c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ JSONObject f103436d;

            m(C13947qf.e eVar, String str, String str2, JSONObject jSONObject) {
                this.f103433a = eVar;
                this.f103434b = str;
                this.f103435c = str2;
                this.f103436d = jSONObject;
            }

            @Override // java.lang.Runnable
            public void run() {
                InterfaceC13736m9 interfaceC13736m9M98053a;
                C13947qf.e eVar = this.f103433a;
                if ((eVar == C13947qf.e.Interstitial || eVar == C13947qf.e.RewardedVideo || eVar == C13947qf.e.Banner) && (interfaceC13736m9M98053a = C14057v.this.m98053a(eVar)) != null) {
                    interfaceC13736m9M98053a.mo96151a(this.f103433a, this.f103434b, this.f103435c, this.f103436d);
                }
            }
        }

        /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$r$n */
        /* JADX INFO: loaded from: classes7.dex */
        class n implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ String f103438a;

            n(String str) {
                this.f103438a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    Logger.m98226i(C14057v.this.f103345c, "omidAPI(" + this.f103438a + ")");
                    C14057v.this.f103324H.m98011a(new C14224wp(this.f103438a).toString(), r.this.new w());
                } catch (Exception e3) {
                    C13582i9.m95343d().m95345a(e3);
                    IronLog.INTERNAL.error(e3.toString());
                    Logger.m98226i(C14057v.this.f103345c, "omidAPI failed with exception " + e3.getMessage());
                }
            }
        }

        /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$r$o */
        /* JADX INFO: loaded from: classes4.dex */
        class o implements Runnable {
            o() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C14057v.this.m98149B();
            }
        }

        /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$r$p */
        class p implements Runnable {
            p() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C14057v.this.f103341Y.removeJavascriptInterface(C14170v8.f103966e);
            }
        }

        /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$r$q */
        /* JADX INFO: loaded from: classes13.dex */
        class q implements Runnable {
            q() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C14057v.this.f103341Y.getSettings().setMixedContentMode(0);
            }
        }

        /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$r$r, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes.dex */
        class RunnableC28357r implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ int f103443a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ String f103444b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ C14008s2 f103445c;

            RunnableC28357r(int i3, String str, C14008s2 c14008s2) {
                this.f103443a = i3;
                this.f103444b = str;
                this.f103445c = c14008s2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f103443a <= 0) {
                    C14057v.this.f103366x.mo97391c(this.f103444b);
                } else {
                    Log.d(C14057v.this.f103345c, "onRVInitSuccess()");
                    C14057v.this.f103366x.mo96149a(C13947qf.e.RewardedVideo, this.f103444b, this.f103445c);
                }
            }
        }

        /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$r$s */
        /* JADX INFO: loaded from: classes2.dex */
        class s implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ String f103447a;

            s(String str) {
                this.f103447a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    C14057v.this.f103329M.m98006a(new JSONObject(this.f103447a), r.this.new w());
                } catch (Exception e3) {
                    C13582i9.m95343d().m95345a(e3);
                    IronLog.INTERNAL.error(e3.toString());
                    Logger.m98226i(C14057v.this.f103345c, "fileSystemAPI failed with exception " + e3.getMessage());
                }
            }
        }

        /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$r$t */
        /* JADX INFO: loaded from: classes11.dex */
        class t implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ String f103449a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ String f103450b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ int f103451c;

            t(String str, String str2, int i3) {
                this.f103449a = str;
                this.f103450b = str2;
                this.f103451c = i3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f103449a.equalsIgnoreCase(C13947qf.e.RewardedVideo.toString())) {
                    C14057v.this.f103366x.mo97390a(this.f103450b, this.f103451c);
                }
            }
        }

        /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$r$u */
        /* JADX INFO: loaded from: classes3.dex */
        class u implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ String f103453a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ int f103454b;

            u(String str, int i3) {
                this.f103453a = str;
                this.f103454b = i3;
            }

            @Override // java.lang.Runnable
            public void run() {
                C14057v.this.f103367y.onInterstitialAdRewarded(this.f103453a, this.f103454b);
            }
        }

        /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$r$v */
        /* JADX INFO: loaded from: classes4.dex */
        class v implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ String f103456a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ String f103457b;

            v(String str, String str2) {
                this.f103456a = str;
                this.f103457b = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                String str = this.f103456a;
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                Log.d(C14057v.this.f103345c, "onRVInitFail(message:" + str + ")");
                C14057v.this.f103366x.mo96150a(C13947qf.e.RewardedVideo, this.f103457b, str);
            }
        }

        /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$r$w */
        /* JADX INFO: loaded from: classes7.dex */
        public class w implements InterfaceC13803mj {
            public w() {
            }

            @Override // com.json.InterfaceC13803mj
            /* JADX INFO: renamed from: a */
            public void mo96976a(boolean z2, @NotNull String str, C14224wp c14224wp) {
                c14224wp.m98795b(z2 ? C14057v.f103315f0 : C14057v.f103316g0, str);
                C14057v.this.m98076a(c14224wp.toString(), z2, (String) null, (String) null);
            }

            @Override // com.json.InterfaceC13803mj
            /* JADX INFO: renamed from: a */
            public void mo96977a(boolean z2, @NotNull String str, @NotNull String str2) {
                C14224wp c14224wp = new C14224wp();
                c14224wp.m98795b(z2 ? C14057v.f103315f0 : C14057v.f103316g0, str);
                c14224wp.m98795b("data", str2);
                C14057v.this.m98076a(c14224wp.toString(), z2, (String) null, (String) null);
            }

            @Override // com.json.InterfaceC13803mj
            /* JADX INFO: renamed from: a */
            public void mo96978a(boolean z2, @NotNull String str, JSONObject jSONObject) {
                try {
                    jSONObject.put(z2 ? C14057v.f103315f0 : C14057v.f103316g0, str);
                    C14057v.this.m98076a(jSONObject.toString(), z2, (String) null, (String) null);
                } catch (JSONException e3) {
                    C13582i9.m95343d().m95345a(e3);
                    IronLog.INTERNAL.error(e3.toString());
                }
            }
        }

        public r() {
        }

        /* JADX INFO: renamed from: a */
        private void m98200a(String str, int i3) {
            C13546ha c13546haM95352a;
            C14057v c14057v = C14057v.this;
            C13947qf.e eVar = C13947qf.e.Interstitial;
            if (c14057v.m98138q(eVar.toString()) && (c13546haM95352a = C14057v.this.f103323G.m95352a(eVar, str)) != null && c13546haM95352a.m95110k()) {
                C14057v.this.m98172b(new u(str, i3));
            }
        }

        /* JADX INFO: renamed from: a */
        private void m98201a(String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            C14057v.this.m98119i(C14057v.this.m98103e(str, str2));
        }

        /* JADX INFO: renamed from: a */
        private void m98202a(String str, boolean z2) {
            C13546ha c13546haM95352a = C14057v.this.f103323G.m95352a(C13947qf.e.Interstitial, str);
            if (c13546haM95352a != null) {
                c13546haM95352a.m95097a(z2);
            }
        }

        /* JADX INFO: renamed from: a */
        private void m98203a(JSONObject jSONObject) {
            try {
                jSONObject.put("controllerSourceData", C14057v.this.f103318B.m97910f());
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                Logger.m98222d(C14057v.this.f103345c, "Unable to add controller source data into controllerConfig");
            }
        }

        /* JADX INFO: renamed from: a */
        private void m98204a(JSONObject jSONObject, String str) {
            if (m98212a(str)) {
                try {
                    JSONObject jSONObject2 = new JSONObject(str);
                    jSONObject.putOpt("testerABGroup", jSONObject2.get("testerABGroup"));
                    jSONObject.putOpt("testFriendlyName", jSONObject2.get("testFriendlyName"));
                } catch (JSONException e3) {
                    C13582i9.m95343d().m95345a(e3);
                    Logger.m98222d(C14057v.this.f103345c, "getControllerConfig Error while parsing Tester AB Group parameters");
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m98205a(boolean z2, String str) {
            if (z2) {
                C14057v.this.f103367y.mo96152b(C13947qf.e.Interstitial, str);
                C14057v.this.f103367y.mo97207b(str);
            }
            m98202a(str, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m98206a(boolean z2, String str, String str2) {
            if (z2) {
                if (str == null) {
                    str = "We're sorry, some error occurred. we will investigate it";
                }
                C14057v.this.f103367y.mo97208b(str2, str);
            }
            m98202a(str2, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void m98208b(String str) {
            try {
                C13686l3.CallbackResult aVarM95815a = C14057v.this.f103330N.m95815a(C14057v.this.f103341Y.getContext(), AbstractC13533gy.m94955a(str));
                C14057v.this.m98119i(C14057v.this.m98103e(aVarM95815a.m95823f(), aVarM95815a.m95826i().toString()));
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                IronLog.INTERNAL.error(e3.toString());
            }
        }

        /* JADX INFO: renamed from: b */
        private void m98209b(JSONObject jSONObject) {
            try {
                FeaturesManager featuresManager = FeaturesManager.getInstance();
                if (featuresManager.m97865a().isEmpty()) {
                    return;
                }
                jSONObject.put(C14170v8.a.f103992g, new JSONArray((Collection) featuresManager.m97865a()));
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                C14251xf.m98941a(C14187vp.f104359p, new C14066sf().m98233a(C13832nb.f102259A, e3.getMessage()).m98234a());
                Logger.m98222d(C14057v.this.f103345c, "getControllerConfig Error while adding supported features data from FeaturesManager");
            }
        }

        /* JADX INFO: renamed from: c */
        private void m98211c(JSONObject jSONObject) {
            m98209b(jSONObject);
            m98204a(jSONObject, SDKUtils.getTesterParameters());
            if (C14057v.this.f103338V) {
                return;
            }
            m98203a(jSONObject);
        }

        /* JADX INFO: renamed from: a */
        boolean m98212a(String str) {
            if (TextUtils.isEmpty(str) || str.contains("-1")) {
                return false;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                return (jSONObject.getString("testerABGroup").isEmpty() || jSONObject.getString("testFriendlyName").isEmpty()) ? false : true;
            } catch (JSONException e3) {
                C13582i9.m95343d().m95345a(e3);
                IronLog.INTERNAL.error(e3.toString());
                return false;
            }
        }

        @JavascriptInterface
        public void adClicked(String str) {
            Logger.m98226i(C14057v.this.f103345c, "adClicked(" + str + ")");
            C14224wp c14224wp = new C14224wp(str);
            String strM98797d = c14224wp.m98797d(C14170v8.h.f104186m);
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(c14224wp);
            if (TextUtils.isEmpty(strFetchDemandSourceId)) {
                return;
            }
            C13947qf.e eVarM98113g = C14057v.this.m98113g(strM98797d);
            InterfaceC13736m9 interfaceC13736m9M98053a = C14057v.this.m98053a(eVarM98113g);
            if (eVarM98113g == null || interfaceC13736m9M98053a == null) {
                return;
            }
            C14057v.this.m98172b(new d(interfaceC13736m9M98053a, eVarM98113g, strFetchDemandSourceId));
        }

        @JavascriptInterface
        public void adCredited(String str) {
            Log.d(C14057v.this.f103346d, "adCredited(" + str + ")");
            C14224wp c14224wp = new C14224wp(str);
            String strM98797d = c14224wp.m98797d(C14170v8.h.f104182k);
            int i3 = strM98797d != null ? Integer.parseInt(strM98797d) : 0;
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(c14224wp);
            String strM98797d2 = c14224wp.m98797d(C14170v8.h.f104186m);
            if (TextUtils.isEmpty(strM98797d2)) {
                Log.d(C14057v.this.f103346d, "adCredited | product type is missing");
            }
            if (C13947qf.e.Interstitial.toString().equalsIgnoreCase(strM98797d2)) {
                m98200a(strFetchDemandSourceId, i3);
            } else if (C14057v.this.m98138q(strM98797d2)) {
                C14057v.this.m98172b(new t(strM98797d2, strFetchDemandSourceId, i3));
            }
        }

        @JavascriptInterface
        public void adUnitsReady(String str) {
            Logger.m98226i(C14057v.this.f103345c, "adUnitsReady(" + str + ")");
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(new C14224wp(str));
            C14008s2 c14008s2 = new C14008s2(str);
            if (!c14008s2.m97821g()) {
                C14057v.this.m98076a(str, false, C14170v8.c.f104034r, (String) null);
                return;
            }
            C14057v.this.m98076a(str, true, (String) null, (String) null);
            String strM97817d = c14008s2.m97817d();
            if (C13947qf.e.RewardedVideo.toString().equalsIgnoreCase(strM97817d) && C14057v.this.m98138q(strM97817d)) {
                C14057v.this.m98172b(new RunnableC28357r(Integer.parseInt(c14008s2.m97816c()), strFetchDemandSourceId, c14008s2));
            }
        }

        @JavascriptInterface
        public void adViewAPI(String str) {
            try {
                Logger.m98226i(C14057v.this.f103345c, "adViewAPI(" + str + ")");
                C14057v.this.f103328L.m97886a(new C14224wp(str).toString(), new w());
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                IronLog.INTERNAL.error(e3.toString());
                Logger.m98226i(C14057v.this.f103345c, "adViewAPI failed with exception " + e3.getMessage());
            }
        }

        @JavascriptInterface
        public void androidSandboxApi(final String str) {
            C14176ve.f104298a.m98655b(new Runnable() { // from class: com.ironsource.sdk.controller.e0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f103161b.m98208b(str);
                }
            });
        }

        @JavascriptInterface
        public void bannerViewAPI(String str) {
            Logger.m98226i(C14057v.this.f103345c, "bannerViewAPI is not supported in this native version, only adview API");
        }

        /* JADX INFO: renamed from: c */
        void m98213c(String str) {
            C14057v.this.m98119i(C14057v.this.m98063a(C14170v8.g.f104098d, str, (String) null, (String) null));
        }

        @JavascriptInterface
        public void cleanAdInstance(String str) {
            C13947qf.e eVarM98113g;
            try {
                Logger.m98226i(C14057v.this.f103345c, "cleanAdInstance(" + str + ")");
                C14224wp c14224wp = new C14224wp(str);
                String strM98797d = c14224wp.m98797d(C14170v8.h.f104186m);
                String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(c14224wp);
                if (TextUtils.isEmpty(strFetchDemandSourceId) || (eVarM98113g = C14057v.this.m98113g(strM98797d)) == null) {
                    return;
                }
                C14057v.this.f103323G.m95355b(eVarM98113g, strFetchDemandSourceId);
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                C14057v.this.m98076a(str, false, e3.getMessage(), (String) null);
                IronLog.INTERNAL.error(e3.toString());
            }
        }

        @JavascriptInterface
        public void clearLastUpdateTimeData(String str) {
            try {
                ArrayList<String> arrayListM94290a = C13400dj.m94288e().m94290a();
                C14224wp c14224wp = new C14224wp(str);
                if (!arrayListM94290a.isEmpty()) {
                    c14224wp.m98795b(C14170v8.h.f104209x0, arrayListM94290a.toString());
                }
                C14057v.this.m98076a(c14224wp.toString(), true, (String) null, (String) null);
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                C14057v.this.m98076a(str, false, e3.getMessage(), (String) null);
                IronLog.INTERNAL.error(e3.toString());
            }
        }

        @JavascriptInterface
        public void deleteFile(String str) {
            try {
                Logger.m98226i(C14057v.this.f103345c, "deleteFile(" + str + ")");
                C14224wp c14224wp = new C14224wp(str);
                String strM98797d = c14224wp.m98797d(C14170v8.h.f104164b);
                String strM98797d2 = c14224wp.m98797d("path");
                if (strM98797d2 != null && !TextUtils.isEmpty(strM98797d)) {
                    C14325zf c14325zf = new C14325zf(IronSourceStorageUtils.buildAbsolutePathToDirInCache(C14057v.this.f103317A, strM98797d2), strM98797d);
                    IronSourceStorageUtils.ensurePathSafety(c14325zf, C14057v.this.f103317A);
                    if (!c14325zf.exists()) {
                        C14057v.this.m98076a(str, false, C14170v8.c.f104022f, "1");
                        return;
                    } else {
                        C14057v.this.m98076a(str, IronSourceStorageUtils.deleteFile(c14325zf), (String) null, (String) null);
                        return;
                    }
                }
                C14057v.this.m98076a(str, false, C14170v8.c.f104023g, "1");
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                C14057v.this.m98076a(str, false, e3.getMessage(), (String) null);
                IronLog.INTERNAL.error(e3.toString());
            }
        }

        @JavascriptInterface
        public void deleteFolder(String str) {
            try {
                Logger.m98226i(C14057v.this.f103345c, "deleteFolder(" + str + ")");
                String strM98797d = new C14224wp(str).m98797d("path");
                if (strM98797d == null) {
                    C14057v.this.m98076a(str, false, C14170v8.c.f104023g, "1");
                    return;
                }
                C14325zf c14325zf = new C14325zf(IronSourceStorageUtils.buildAbsolutePathToDirInCache(C14057v.this.f103317A, strM98797d));
                IronSourceStorageUtils.ensurePathSafety(c14325zf, C14057v.this.f103317A);
                if (!c14325zf.exists()) {
                    C14057v.this.m98076a(str, false, C14170v8.c.f104021e, "1");
                } else {
                    C14057v.this.m98076a(str, IronSourceStorageUtils.deleteFolder(c14325zf.getPath()), (String) null, (String) null);
                }
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                C14057v.this.m98076a(str, false, e3.getMessage(), (String) null);
                IronLog.INTERNAL.error(e3.toString());
            }
        }

        @JavascriptInterface
        public void deviceDataAPI(String str) {
            try {
                Logger.m98226i(C14057v.this.f103345c, "deviceDataAPI(" + str + ")");
                C14057v.this.f103327K.m97997a(new C14224wp(str).toString(), new w());
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                IronLog.INTERNAL.error(e3.toString());
                Logger.m98226i(C14057v.this.f103345c, "deviceDataAPI failed with exception " + e3.getMessage());
            }
        }

        @JavascriptInterface
        public void displayWebView(String str) {
            Logger.m98226i(C14057v.this.f103345c, "displayWebView(" + str + ")");
            C14057v.this.m98076a(str, true, (String) null, (String) null);
            C14224wp c14224wp = new C14224wp(str);
            boolean zBooleanValue = ((Boolean) c14224wp.m98794b(C14170v8.h.f104168d)).booleanValue();
            String strM98797d = c14224wp.m98797d(C14170v8.h.f104186m);
            boolean zM98796c = c14224wp.m98796c(C14170v8.h.f104202u);
            String strM98797d2 = c14224wp.m98797d("adViewId");
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(c14224wp);
            boolean zM98796c2 = c14224wp.m98796c(C14170v8.h.f104213z0);
            if (!zBooleanValue) {
                C14057v.this.m98166a(u.Gone);
                C14057v.this.m98133o();
                return;
            }
            C14057v.this.f103322F = c14224wp.m98796c(C14170v8.h.f104204v);
            boolean zM98796c3 = c14224wp.m98796c(C14170v8.h.f104210y);
            u uVarM98190v = C14057v.this.m98190v();
            u uVar = u.Display;
            if (uVarM98190v == uVar) {
                Logger.m98226i(C14057v.this.f103345c, "State: " + C14057v.this.f103364v);
                return;
            }
            C14057v.this.m98166a(uVar);
            Logger.m98226i(C14057v.this.f103345c, "State: " + C14057v.this.f103364v);
            Context contextM98185q = C14057v.this.m98185q();
            String strM98188t = C14057v.this.m98188t();
            int iMo93911I = C14057v.this.f103339W.mo93911I(contextM98185q);
            if (zM98796c) {
                C14043h c14043h = new C14043h(contextM98185q);
                c14043h.addView(C14057v.this.f103363u);
                c14043h.m97994a(C14057v.this);
                return;
            }
            Intent intent = zM98796c3 ? new Intent(contextM98185q, (Class<?>) InterstitialActivity.class) : new Intent(contextM98185q, (Class<?>) ControllerActivity.class);
            C13947qf.e eVar = C13947qf.e.RewardedVideo;
            if (eVar.toString().equalsIgnoreCase(strM98797d)) {
                if ("application".equals(strM98188t)) {
                    strM98188t = SDKUtils.translateRequestedOrientation(C14057v.this.f103339W.mo93913K(contextM98185q));
                }
                intent.putExtra(C14170v8.h.f104186m, eVar.toString());
                C14057v.this.f103320D.m98326a(eVar.ordinal());
                C14057v.this.f103320D.m98342f(strFetchDemandSourceId);
                if (C14057v.this.m98138q(eVar.toString())) {
                    C14057v.this.f103366x.mo96152b(eVar, strFetchDemandSourceId);
                }
            } else {
                C13947qf.e eVar2 = C13947qf.e.Interstitial;
                if (eVar2.toString().equalsIgnoreCase(strM98797d)) {
                    if ("application".equals(strM98188t)) {
                        strM98188t = SDKUtils.translateRequestedOrientation(C14057v.this.f103339W.mo93913K(contextM98185q));
                    }
                    intent.putExtra(C14170v8.h.f104186m, eVar2.toString());
                }
            }
            if (strM98797d2 != null) {
                intent.putExtra("adViewId", strM98797d2);
            }
            intent.putExtra(C14170v8.h.f104213z0, zM98796c2);
            intent.setFlags(DriveFile.MODE_WRITE_ONLY);
            intent.putExtra(C14170v8.h.f104204v, C14057v.this.f103322F);
            intent.putExtra(C14170v8.h.f104125A, strM98188t);
            intent.putExtra(C14170v8.h.f104127B, iMo93911I);
            C14057v c14057v = C14057v.this;
            c14057v.f103352j = new p(c14057v.m98113g(strM98797d), strFetchDemandSourceId);
            contextM98185q.startActivity(intent);
        }

        @JavascriptInterface
        public void fileSystemAPI(String str) {
            Logger.m98226i(C14057v.this.f103345c, "fileSystemAPI(" + str + ")");
            C14057v.this.m98168a(new s(str));
        }

        /* JADX WARN: Code duplicated, block: B:10:0x005f  */
        @JavascriptInterface
        public void getApplicationInfo(String str) {
            Logger.m98226i(C14057v.this.f103345c, "getApplicationInfo(" + str + ")");
            String strM98102e = C14057v.this.m98102e(str);
            String strM98098d = C14057v.this.m98098d(str);
            C14224wp c14224wp = new C14224wp(str);
            Object[] objArrM98111f = C14057v.this.m98111f(c14224wp.m98797d(C14170v8.h.f104186m), SDKUtils.fetchDemandSourceId(c14224wp));
            String str2 = (String) objArrM98111f[0];
            if (((Boolean) objArrM98111f[1]).booleanValue()) {
                if (TextUtils.isEmpty(strM98098d)) {
                    strM98102e = null;
                } else {
                    strM98102e = strM98098d;
                }
            } else if (TextUtils.isEmpty(strM98102e)) {
                strM98102e = null;
            }
            if (TextUtils.isEmpty(strM98102e)) {
                return;
            }
            C14057v.this.m98119i(C14057v.this.m98063a(strM98102e, str2, C14170v8.g.f104108m, C14170v8.g.f104109n));
        }

        @JavascriptInterface
        public void getCachedFilesMap(String str) {
            C14057v c14057v;
            String str2;
            Logger.m98226i(C14057v.this.f103345c, "getCachedFilesMap(" + str + ")");
            String strM98102e = C14057v.this.m98102e(str);
            if (TextUtils.isEmpty(strM98102e)) {
                return;
            }
            C14224wp c14224wp = new C14224wp(str);
            if (c14224wp.m98793a("path")) {
                String str3 = (String) c14224wp.m98794b("path");
                if (IronSourceStorageUtils.isPathExist(C14057v.this.f103317A, str3)) {
                    C14057v.this.m98119i(C14057v.this.m98063a(strM98102e, IronSourceStorageUtils.getCachedFilesMap(C14057v.this.f103317A, str3), C14170v8.g.f104113r, C14170v8.g.f104112q));
                    return;
                }
                c14057v = C14057v.this;
                str2 = C14170v8.c.f104036t;
            } else {
                c14057v = C14057v.this;
                str2 = C14170v8.c.f104035s;
            }
            c14057v.m98076a(str, false, str2, (String) null);
        }

        @JavascriptInterface
        public void getConnectivityInfo(String str) {
            String strM98103e;
            Logger.m98226i(C14057v.this.f103345c, "getConnectivityInfo(" + str + ")");
            C14224wp c14224wp = new C14224wp(str);
            String strM98797d = c14224wp.m98797d(C14057v.f103315f0);
            String strM98797d2 = c14224wp.m98797d(C14057v.f103316g0);
            JSONObject jSONObject = new JSONObject();
            if (C14057v.this.f103333Q != null) {
                jSONObject = C14057v.this.f103333Q.m97383a(C14057v.this.f103341Y.getContext());
            }
            if (jSONObject.length() > 0) {
                strM98103e = C14057v.this.m98103e(strM98797d, jSONObject.toString());
            } else {
                strM98103e = C14057v.this.m98103e(strM98797d2, C14057v.this.m98064a("errMsg", C14170v8.c.f104011A, null, null, null, null, null, null, null, false));
            }
            C14057v.this.m98119i(strM98103e);
        }

        @JavascriptInterface
        public void getControllerConfig(String str) {
            Logger.m98226i(C14057v.this.f103345c, "getControllerConfig(" + str + ")");
            String strM98797d = new C14224wp(str).m98797d(C14057v.f103315f0);
            if (TextUtils.isEmpty(strM98797d)) {
                return;
            }
            JSONObject controllerConfigAsJSONObject = SDKUtils.getControllerConfigAsJSONObject();
            m98211c(controllerConfigAsJSONObject);
            C14057v.this.m98119i(C14057v.this.m98103e(strM98797d, controllerConfigAsJSONObject.toString()));
        }

        @JavascriptInterface
        public void getDemandSourceState(String str) {
            String strM98098d;
            Logger.m98226i(C14057v.this.f103345c, "getMediationState(" + str + ")");
            C14224wp c14224wp = new C14224wp(str);
            String strM98797d = c14224wp.m98797d("demandSourceName");
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(c14224wp);
            String strM98797d2 = c14224wp.m98797d(C14170v8.h.f104186m);
            if (strM98797d2 == null || strM98797d == null) {
                return;
            }
            try {
                C13947qf.e productType = SDKUtils.getProductType(strM98797d2);
                if (productType != null) {
                    C13546ha c13546haM95352a = C14057v.this.f103323G.m95352a(productType, strFetchDemandSourceId);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(C14170v8.h.f104186m, strM98797d2);
                    jSONObject.put("demandSourceName", strM98797d);
                    jSONObject.put("demandSourceId", strFetchDemandSourceId);
                    if (c13546haM95352a == null || c13546haM95352a.m95098a(-1)) {
                        strM98098d = C14057v.this.m98098d(str);
                    } else {
                        strM98098d = C14057v.this.m98102e(str);
                        jSONObject.put("state", c13546haM95352a.m95109j());
                    }
                    m98201a(strM98098d, jSONObject.toString());
                }
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                C14057v.this.m98076a(str, false, e3.getMessage(), (String) null);
                IronLog.INTERNAL.error(e3.toString());
            }
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0056  */
        @JavascriptInterface
        public void getDeviceStatus(String str) {
            Logger.m98226i(C14057v.this.f103345c, "getDeviceStatus(" + str + ")");
            String strM98102e = C14057v.this.m98102e(str);
            String strM98098d = C14057v.this.m98098d(str);
            C14057v c14057v = C14057v.this;
            Object[] objArrM98101d = c14057v.m98101d(c14057v.f103341Y.getContext());
            String str2 = (String) objArrM98101d[0];
            if (((Boolean) objArrM98101d[1]).booleanValue()) {
                if (TextUtils.isEmpty(strM98098d)) {
                    strM98102e = null;
                } else {
                    strM98102e = strM98098d;
                }
            } else if (TextUtils.isEmpty(strM98102e)) {
                strM98102e = null;
            }
            if (TextUtils.isEmpty(strM98102e)) {
                return;
            }
            C14057v.this.m98119i(C14057v.this.m98063a(strM98102e, str2, C14170v8.g.f104106k, C14170v8.g.f104107l));
        }

        @JavascriptInterface
        public void getDeviceVolume(String str) {
            Logger.m98226i(C14057v.this.f103345c, "getDeviceVolume(" + str + ")");
            try {
                Context context = C14057v.this.f103341Y.getContext();
                float fM95852a = C13693la.m95850b(context).m95852a(context);
                C14224wp c14224wp = new C14224wp(str);
                c14224wp.m98795b(C14170v8.i.f104230P, String.valueOf(fM95852a));
                C14057v.this.m98076a(c14224wp.toString(), true, (String) null, (String) null);
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                IronLog.INTERNAL.error(e3.toString());
            }
        }

        @JavascriptInterface
        public void getInitSummery(String str) {
            Logger.m98226i(C14057v.this.f103345c, "getInitSummery(" + str + ")");
            C14224wp c14224wp = new C14224wp(str);
            c14224wp.m98792a(C14170v8.i.f104275r0, C14057v.this.f103334R);
            C14057v.this.m98076a(c14224wp.toString(), true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void getOrientation(String str) {
            C14251xf.m98941a(C14187vp.f104369z, new C14066sf().m98233a(C13832nb.f102304y, str).m98234a());
            String strM98102e = C14057v.this.m98102e(str);
            String string = SDKUtils.getOrientation(C14057v.this.f103341Y.getContext()).toString();
            if (TextUtils.isEmpty(strM98102e)) {
                return;
            }
            C14057v.this.m98119i(C14057v.this.m98063a(strM98102e, string, C14170v8.g.f104091W, C14170v8.g.f104092X));
        }

        @JavascriptInterface
        public void getUserData(String str) {
            Logger.m98226i(C14057v.this.f103345c, "getUserData(" + str + ")");
            C14224wp c14224wp = new C14224wp(str);
            if (!c14224wp.m98793a(C14170v8.h.f104159W)) {
                C14057v.this.m98076a(str, false, C14170v8.c.f104016F, (String) null);
                return;
            }
            String strM98102e = C14057v.this.m98102e(str);
            String strM98797d = c14224wp.m98797d(C14170v8.h.f104159W);
            C14057v.this.m98119i(C14057v.this.m98103e(strM98102e, C14057v.this.m98064a(strM98797d, C13400dj.m94288e().m94289a(strM98797d), null, null, null, null, null, null, null, false)));
        }

        @JavascriptInterface
        public void iabTokenAPI(String str) {
            try {
                Logger.m98226i(C14057v.this.f103345c, "iabTokenAPI(" + str + ")");
                C14057v.this.f103326J.m98036a(new C14224wp(str).toString(), new w());
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                IronLog.INTERNAL.error(e3.toString());
                Logger.m98226i(C14057v.this.f103345c, "iabTokenAPI failed with exception " + e3.getMessage());
            }
        }

        @JavascriptInterface
        public void initController(String str) {
            Logger.m98226i(C14057v.this.f103345c, "initController(" + str + ")");
            C14224wp c14224wp = new C14224wp(str);
            CountDownTimer countDownTimer = C14057v.this.f103355m;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                C14057v.this.f103355m = null;
            }
            if (c14224wp.m98793a(C14170v8.h.f104194q)) {
                String strM98797d = c14224wp.m98797d(C14170v8.h.f104194q);
                if (C14170v8.h.f104198s.equalsIgnoreCase(strM98797d)) {
                    C14057v.this.f103351i = true;
                    C14057v.this.f103332P.mo97891c();
                    return;
                }
                if (C14170v8.h.f104196r.equalsIgnoreCase(strM98797d)) {
                    C14057v.this.f103332P.mo97889b();
                    return;
                }
                if (!C14170v8.h.f104200t.equalsIgnoreCase(strM98797d)) {
                    Logger.m98226i(C14057v.this.f103345c, "No STAGE mentioned! should not get here!");
                    return;
                }
                String strM98797d2 = c14224wp.m98797d("errMsg");
                C14057v.this.f103332P.mo97890b("controller js failed to initialize : " + strM98797d2);
            }
        }

        @JavascriptInterface
        public void omidAPI(String str) {
            C14057v.this.m98174c(new n(str));
        }

        @JavascriptInterface
        public void onAdWindowsClosed(String str) {
            Logger.m98226i(C14057v.this.f103345c, "onAdWindowsClosed(" + str + ")");
            C14057v.this.f103320D.m98325a();
            C14057v.this.f103320D.m98342f(null);
            C14057v.this.f103352j = null;
            C14224wp c14224wp = new C14224wp(str);
            String strM98797d = c14224wp.m98797d(C14170v8.h.f104186m);
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(c14224wp);
            C13947qf.e eVarM98113g = C14057v.this.m98113g(strM98797d);
            Log.d(C14057v.this.f103346d, "onAdClosed() with type " + eVarM98113g);
            if (C14057v.this.m98138q(strM98797d)) {
                C14057v.this.m98159a(eVarM98113g, strFetchDemandSourceId);
            }
        }

        @JavascriptInterface
        public void onCleanUpNonDisplayBannersSuccess(String str) {
            Logger.m98226i(C14057v.this.f103345c, "onCleanUpNonDisplayBannersSuccess() value=" + str);
        }

        @JavascriptInterface
        public void onGetApplicationInfoFail(String str) {
            Logger.m98226i(C14057v.this.f103345c, "onGetApplicationInfoFail(" + str + ")");
            C14057v.this.m98076a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onGetApplicationInfoSuccess(String str) {
            Logger.m98226i(C14057v.this.f103345c, "onGetApplicationInfoSuccess(" + str + ")");
            C14057v.this.m98076a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onGetCachedFilesMapFail(String str) {
            Logger.m98226i(C14057v.this.f103345c, "onGetCachedFilesMapFail(" + str + ")");
            C14057v.this.m98076a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onGetCachedFilesMapSuccess(String str) {
            Logger.m98226i(C14057v.this.f103345c, "onGetCachedFilesMapSuccess(" + str + ")");
            C14057v.this.m98076a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onGetDeviceStatusFail(String str) {
            Logger.m98226i(C14057v.this.f103345c, "onGetDeviceStatusFail(" + str + ")");
            C14057v.this.m98076a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onGetDeviceStatusSuccess(String str) {
            Logger.m98226i(C14057v.this.f103345c, "onGetDeviceStatusSuccess(" + str + ")");
            C14057v.this.m98076a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onInitBannerFail(String str) {
            Logger.m98226i(C14057v.this.f103345c, "onInitBannerFail(" + str + ")");
            C14224wp c14224wp = new C14224wp(str);
            String strM98797d = c14224wp.m98797d("errMsg");
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(c14224wp);
            if (TextUtils.isEmpty(strFetchDemandSourceId)) {
                Logger.m98226i(C14057v.this.f103345c, "onInitBannerFail failed with no demand source");
                return;
            }
            C13583ia c13583ia = C14057v.this.f103323G;
            C13947qf.e eVar = C13947qf.e.Banner;
            C13546ha c13546haM95352a = c13583ia.m95352a(eVar, strFetchDemandSourceId);
            if (c13546haM95352a != null) {
                c13546haM95352a.m95100b(3);
            }
            if (C14057v.this.m98138q(eVar.toString())) {
                C14057v.this.m98172b(new h(strM98797d, strFetchDemandSourceId));
            }
            C14057v.this.m98076a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onInitBannerSuccess(String str) {
            Logger.m98226i(C14057v.this.f103345c, "onInitBannerSuccess()");
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(new C14224wp(str));
            if (TextUtils.isEmpty(strFetchDemandSourceId)) {
                Logger.m98226i(C14057v.this.f103345c, "onInitBannerSuccess failed with no demand source");
            } else if (C14057v.this.m98138q(C13947qf.e.Banner.toString())) {
                C14057v.this.m98172b(new g(strFetchDemandSourceId));
            }
        }

        @JavascriptInterface
        public void onInitInterstitialFail(String str) {
            Logger.m98226i(C14057v.this.f103345c, "onInitInterstitialFail(" + str + ")");
            C14224wp c14224wp = new C14224wp(str);
            String strM98797d = c14224wp.m98797d("errMsg");
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(c14224wp);
            if (TextUtils.isEmpty(strFetchDemandSourceId)) {
                Logger.m98226i(C14057v.this.f103345c, "onInitInterstitialSuccess failed with no demand source");
                return;
            }
            C13583ia c13583ia = C14057v.this.f103323G;
            C13947qf.e eVar = C13947qf.e.Interstitial;
            C13546ha c13546haM95352a = c13583ia.m95352a(eVar, strFetchDemandSourceId);
            if (c13546haM95352a != null) {
                c13546haM95352a.m95100b(3);
            }
            if (C14057v.this.m98138q(eVar.toString())) {
                C14057v.this.m98172b(new c(strM98797d, strFetchDemandSourceId));
            }
            C14057v.this.m98076a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onInitInterstitialSuccess(String str) {
            Logger.m98226i(C14057v.this.f103345c, "onInitInterstitialSuccess()");
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(new C14224wp(str));
            if (TextUtils.isEmpty(strFetchDemandSourceId)) {
                Logger.m98226i(C14057v.this.f103345c, "onInitInterstitialSuccess failed with no demand source");
            } else if (C14057v.this.m98138q(C13947qf.e.Interstitial.toString())) {
                C14057v.this.m98172b(new b(strFetchDemandSourceId));
            }
        }

        @JavascriptInterface
        public void onInitRewardedVideoFail(String str) {
            Logger.m98226i(C14057v.this.f103345c, "onInitRewardedVideoFail(" + str + ")");
            C14224wp c14224wp = new C14224wp(str);
            String strM98797d = c14224wp.m98797d("errMsg");
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(c14224wp);
            C13583ia c13583ia = C14057v.this.f103323G;
            C13947qf.e eVar = C13947qf.e.RewardedVideo;
            C13546ha c13546haM95352a = c13583ia.m95352a(eVar, strFetchDemandSourceId);
            if (c13546haM95352a != null) {
                c13546haM95352a.m95100b(3);
            }
            if (C14057v.this.m98138q(eVar.toString())) {
                C14057v.this.m98172b(new v(strM98797d, strFetchDemandSourceId));
            }
            C14057v.this.m98076a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onLoadBannerFail(String str) {
        }

        @JavascriptInterface
        public void onLoadBannerSuccess(String str) {
        }

        @JavascriptInterface
        public void onLoadInterstitialFail(String str) {
            Logger.m98226i(C14057v.this.f103345c, "onLoadInterstitialFail(" + str + ")");
            C14224wp c14224wp = new C14224wp(str);
            String strM98797d = c14224wp.m98797d("errMsg");
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(c14224wp);
            C14057v.this.m98076a(str, true, (String) null, (String) null);
            if (TextUtils.isEmpty(strFetchDemandSourceId)) {
                return;
            }
            m98202a(strFetchDemandSourceId, false);
            if (C14057v.this.m98138q(C13947qf.e.Interstitial.toString())) {
                C14057v.this.m98172b(new f(strM98797d, strFetchDemandSourceId));
            }
        }

        @JavascriptInterface
        public void onLoadInterstitialSuccess(String str) {
            Logger.m98226i(C14057v.this.f103345c, "onLoadInterstitialSuccess(" + str + ")");
            C14224wp c14224wp = new C14224wp(str);
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(c14224wp);
            JSONObject jSONObjectM98791a = c14224wp.m98791a();
            m98202a(strFetchDemandSourceId, true);
            C14057v.this.m98076a(str, true, (String) null, (String) null);
            if (C14057v.this.m98138q(C13947qf.e.Interstitial.toString())) {
                C14057v.this.m98172b(new e(strFetchDemandSourceId, jSONObjectM98791a));
            }
        }

        @JavascriptInterface
        public void onReceivedMessage(String str) {
            Logger.m98226i(C14057v.this.f103345c, "onReceivedMessage(" + str + ")");
            C14176ve.f104298a.m98655b(new l(str));
        }

        @JavascriptInterface
        public void onShowInterstitialFail(String str) {
            Logger.m98226i(C14057v.this.f103345c, "onShowInterstitialFail(" + str + ")");
            C14224wp c14224wp = new C14224wp(str);
            final String strM98797d = c14224wp.m98797d("errMsg");
            final String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(c14224wp);
            C14057v.this.m98076a(str, true, (String) null, (String) null);
            if (TextUtils.isEmpty(strFetchDemandSourceId)) {
                return;
            }
            final boolean zM98138q = C14057v.this.m98138q(C13947qf.e.Interstitial.toString());
            C14057v.this.m98172b(new Runnable() { // from class: com.ironsource.sdk.controller.f0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f103177b.m98206a(zM98138q, strM98797d, strFetchDemandSourceId);
                }
            });
        }

        @JavascriptInterface
        public void onShowInterstitialSuccess(String str) {
            Logger.m98226i(C14057v.this.f103345c, "onShowInterstitialSuccess(" + str + ")");
            C14057v.this.m98076a(str, true, (String) null, (String) null);
            final String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(new C14224wp(str));
            if (TextUtils.isEmpty(strFetchDemandSourceId)) {
                Logger.m98226i(C14057v.this.f103345c, "onShowInterstitialSuccess called with no demand");
                return;
            }
            C14090t2 c14090t2 = C14057v.this.f103320D;
            C13947qf.e eVar = C13947qf.e.Interstitial;
            c14090t2.m98326a(eVar.ordinal());
            C14057v.this.f103320D.m98342f(strFetchDemandSourceId);
            final boolean zM98138q = C14057v.this.m98138q(eVar.toString());
            C14057v.this.m98172b(new Runnable() { // from class: com.ironsource.sdk.controller.d0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f103092b.m98205a(zM98138q, strFetchDemandSourceId);
                }
            });
        }

        @JavascriptInterface
        public void onShowRewardedVideoFail(String str) {
            Logger.m98226i(C14057v.this.f103345c, "onShowRewardedVideoFail(" + str + ")");
            C14224wp c14224wp = new C14224wp(str);
            String strM98797d = c14224wp.m98797d("errMsg");
            String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(c14224wp);
            if (C14057v.this.m98138q(C13947qf.e.RewardedVideo.toString())) {
                C14057v.this.m98172b(new a(strM98797d, strFetchDemandSourceId));
            }
            C14057v.this.m98076a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onShowRewardedVideoSuccess(String str) {
            Logger.m98226i(C14057v.this.f103345c, "onShowRewardedVideoSuccess(" + str + ")");
            C14057v.this.m98076a(str, true, (String) null, (String) null);
        }

        @JavascriptInterface
        public void onVideoStatusChanged(String str) {
            Log.d(C14057v.this.f103345c, "onVideoStatusChanged(" + str + ")");
            C14224wp c14224wp = new C14224wp(str);
            String strM98797d = c14224wp.m98797d(C14170v8.h.f104186m);
            if (C14057v.this.f103319C == null || TextUtils.isEmpty(strM98797d)) {
                return;
            }
            String strM98797d2 = c14224wp.m98797d("status");
            if (C14170v8.h.f104169d0.equalsIgnoreCase(strM98797d2)) {
                C14057v.this.f103319C.onVideoStarted();
                return;
            }
            if (C14170v8.h.f104171e0.equalsIgnoreCase(strM98797d2)) {
                C14057v.this.f103319C.onVideoPaused();
                return;
            }
            if (C14170v8.h.f104173f0.equalsIgnoreCase(strM98797d2)) {
                C14057v.this.f103319C.onVideoResumed();
                return;
            }
            if (C14170v8.h.f104175g0.equalsIgnoreCase(strM98797d2)) {
                C14057v.this.f103319C.onVideoEnded();
                return;
            }
            if (C14170v8.h.f104177h0.equalsIgnoreCase(strM98797d2)) {
                C14057v.this.f103319C.onVideoStopped();
                return;
            }
            Logger.m98226i(C14057v.this.f103345c, "onVideoStatusChanged: unknown status: " + strM98797d2);
        }

        @JavascriptInterface
        public void openUrl(String str) {
            Logger.m98226i(C14057v.this.f103345c, "openUrl(" + str + ")");
            C14224wp c14224wp = new C14224wp(str);
            InterfaceC14051p.c cVarMo98012a = new InterfaceC14051p.a(c14224wp.m98797d("method"), new OpenUrlConfigurations(C14057v.this.f103322F, DriveFile.MODE_READ_WRITE)).mo98012a(c14224wp.m98796c(C14170v8.h.f104148L0) ? C14057v.this.f103341Y.getContext() : C14057v.this.m98185q(), new OpenUrl(c14224wp.m98797d("url"), c14224wp.m98797d("package_name")));
            if (cVarMo98012a instanceof InterfaceC14051p.c.Error) {
                C14057v.this.m98076a(str, false, ((InterfaceC14051p.c.Error) cVarMo98012a).m98017b(), (String) null);
            } else {
                C14057v.this.m98076a(str, true, (String) null, (String) null);
            }
        }

        @JavascriptInterface
        public void pauseControllerWebview() {
            C14057v.this.m98174c(new o());
        }

        @JavascriptInterface
        public void permissionsAPI(String str) {
            try {
                Logger.m98226i(C14057v.this.f103345c, "permissionsAPI(" + str + ")");
                C14057v.this.f103325I.m98019a(new C14224wp(str).toString(), new w());
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                IronLog.INTERNAL.error(e3.toString());
                Logger.m98226i(C14057v.this.f103345c, "permissionsAPI failed with exception " + e3.getMessage());
            }
        }

        @JavascriptInterface
        public void postAdEventNotification(String str) {
            try {
                Logger.m98226i(C14057v.this.f103345c, "postAdEventNotification(" + str + ")");
                C14224wp c14224wp = new C14224wp(str);
                String strM98797d = c14224wp.m98797d(C14170v8.h.f104181j0);
                if (TextUtils.isEmpty(strM98797d)) {
                    C14057v.this.m98076a(str, false, C14170v8.c.f104039w, (String) null);
                    return;
                }
                String strM98797d2 = c14224wp.m98797d(C14170v8.h.f104183k0);
                String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(c14224wp);
                String str2 = !TextUtils.isEmpty(strFetchDemandSourceId) ? strFetchDemandSourceId : strM98797d2;
                JSONObject jSONObject = (JSONObject) c14224wp.m98794b(C14170v8.h.f104185l0);
                String strM98797d3 = c14224wp.m98797d(C14170v8.h.f104186m);
                C13947qf.e eVarM98113g = C14057v.this.m98113g(strM98797d3);
                if (!C14057v.this.m98138q(strM98797d3)) {
                    C14057v.this.m98076a(str, false, C14170v8.c.f104038v, (String) null);
                    return;
                }
                String strM98102e = C14057v.this.m98102e(str);
                if (!TextUtils.isEmpty(strM98102e)) {
                    C14057v.this.m98119i(C14057v.this.m98063a(strM98102e, C14057v.this.m98064a(C14170v8.h.f104186m, strM98797d3, C14170v8.h.f104181j0, strM98797d, "demandSourceName", strM98797d2, "demandSourceId", str2, null, false), C14170v8.g.f104096b0, C14170v8.g.f104097c0));
                }
                C14057v.this.m98172b(new m(eVarM98113g, str2, strM98797d, jSONObject));
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                IronLog.INTERNAL.error(e3.toString());
            }
        }

        @JavascriptInterface
        public void removeCloseEventHandler(String str) {
            Logger.m98226i(C14057v.this.f103345c, "removeCloseEventHandler(" + str + ")");
            if (C14057v.this.f103354l != null) {
                C14057v.this.f103354l.cancel();
            }
            C14057v.this.f103353k = true;
        }

        @JavascriptInterface
        public void removeMessagingInterface(String str) {
            C14057v.this.m98174c(new p());
        }

        @JavascriptInterface
        public void requestToDestroyBanner(String str) {
            Logger.m98226i(C14057v.this.f103345c, "onCleanUpNonDisplayBannersFail() value=" + str);
        }

        @JavascriptInterface
        public void resumeControllerWebview() {
            C14057v.this.m98174c(new k());
        }

        @JavascriptInterface
        public void saveFile(String str) {
            try {
                Logger.m98226i(C14057v.this.f103345c, "saveFile(" + str + ")");
                C14224wp c14224wp = new C14224wp(str);
                String strM98797d = c14224wp.m98797d("path");
                String strM98797d2 = c14224wp.m98797d(C14170v8.h.f104164b);
                if (TextUtils.isEmpty(strM98797d2)) {
                    C14057v.this.m98076a(str, false, C14170v8.c.f104023g, "1");
                    return;
                }
                C14325zf c14325zf = new C14325zf(IronSourceStorageUtils.buildAbsolutePathToDirInCache(C14057v.this.f103317A, strM98797d), SDKUtils.getFileName(strM98797d2));
                IronSourceStorageUtils.ensurePathSafety(c14325zf, C14057v.this.f103317A);
                if (C14057v.this.f103339W.mo93915a(C14057v.this.f103317A) <= 0) {
                    C14057v.this.m98076a(str, false, C14244x8.f104548A, (String) null);
                    return;
                }
                if (c14325zf.exists()) {
                    C14057v.this.m98076a(str, false, C14244x8.f104581z, (String) null);
                    return;
                }
                if (!C13977r8.m97698h(C14057v.this.f103341Y.getContext())) {
                    C14057v.this.m98076a(str, false, C14244x8.f104550C, (String) null);
                    return;
                }
                C14057v.this.m98076a(str, true, (String) null, (String) null);
                C14057v.this.f103350h.mo94221a(c14325zf, strM98797d2, c14224wp.m98788a("connectionTimeout", 0), c14224wp.m98788a("readTimeout", 0));
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                C14057v.this.m98076a(str, false, e3.getMessage(), (String) null);
                IronLog.INTERNAL.error(e3.toString());
            }
        }

        @JavascriptInterface
        public void setBackButtonState(String str) {
            Logger.m98226i(C14057v.this.f103345c, "setBackButtonState(" + str + ")");
            C13400dj.m94288e().m94295c(new C14224wp(str).m98797d("state"));
        }

        @JavascriptInterface
        public void setForceClose(String str) {
            Logger.m98226i(C14057v.this.f103345c, "setForceClose(" + str + ")");
            C14224wp c14224wp = new C14224wp(str);
            String strM98797d = c14224wp.m98797d("width");
            String strM98797d2 = c14224wp.m98797d("height");
            C14057v.this.f103356n = Integer.parseInt(strM98797d);
            C14057v.this.f103357o = Integer.parseInt(strM98797d2);
            C14057v.this.f103358p = c14224wp.m98797d(C14170v8.h.f104147L);
        }

        @JavascriptInterface
        public void setMixedContentAlwaysAllow(String str) {
            Logger.m98226i(C14057v.this.f103345c, "setMixedContentAlwaysAllow(" + str + ")");
            C14057v.this.m98174c(new q());
        }

        @JavascriptInterface
        public void setOrientation(String str) {
            try {
                Logger.m98226i(C14057v.this.f103345c, "setOrientation(" + str + ")");
                String strM98797d = new C14224wp(str).m98797d("orientation");
                C14057v.this.m98183n(strM98797d);
                if (C14057v.this.f103342Z != null) {
                    C14057v.this.f103342Z.onOrientationChanged(strM98797d, C14057v.this.f103339W.mo93911I(C14057v.this.f103341Y.getContext()));
                }
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                IronLog.INTERNAL.error(e3.toString());
            }
        }

        @JavascriptInterface
        public void setStoreSearchKeys(String str) {
            Logger.m98226i(C14057v.this.f103345c, "setStoreSearchKeys(" + str + ")");
            C13400dj.m94288e().m94298e(str);
        }

        @JavascriptInterface
        public void setUserData(String str) {
            Logger.m98226i(C14057v.this.f103345c, "setUserData(" + str + ")");
            C14224wp c14224wp = new C14224wp(str);
            if (!c14224wp.m98793a(C14170v8.h.f104159W)) {
                C14057v.this.m98076a(str, false, C14170v8.c.f104016F, (String) null);
                return;
            }
            if (!c14224wp.m98793a("value")) {
                C14057v.this.m98076a(str, false, C14170v8.c.f104017G, (String) null);
                return;
            }
            String strM98797d = c14224wp.m98797d(C14170v8.h.f104159W);
            String strM98797d2 = c14224wp.m98797d("value");
            C13400dj.m94288e().m94291a(strM98797d, strM98797d2);
            C14057v.this.m98119i(C14057v.this.m98103e(C14057v.this.m98102e(str), C14057v.this.m98064a(strM98797d, strM98797d2, null, null, null, null, null, null, null, false)));
        }

        @JavascriptInterface
        public void setWebviewBackgroundColor(String str) {
            Logger.m98226i(C14057v.this.f103345c, "setWebviewBackgroundColor(" + str + ")");
            C14057v.this.m98136p(str);
        }

        @JavascriptInterface
        public void stillAlive(String str) {
            Logger.m98226i(C14057v.this.f103345c, "stillAlive(" + str + ")");
            C14057v.this.f103344b.mo93655a();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$s */
    /* JADX INFO: loaded from: classes.dex */
    private interface s {
        /* JADX INFO: renamed from: a */
        void mo98196a(String str, C13947qf.e eVar, C13546ha c13546ha);
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$t */
    /* JADX INFO: loaded from: classes13.dex */
    static class t {

        /* JADX INFO: renamed from: a */
        String f103460a;

        /* JADX INFO: renamed from: b */
        String f103461b;

        t() {
        }
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$u */
    /* JADX INFO: loaded from: classes13.dex */
    public enum u {
        Display,
        Gone
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.v$v */
    /* JADX INFO: loaded from: classes8.dex */
    private class v extends WebViewClient {
        private v() {
        }

        /* synthetic */ v(C14057v c14057v, f fVar) {
            this();
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            Logger.m98226i("onPageFinished", str);
            if (str.contains("adUnit") || str.contains("index.html")) {
                C14057v.this.m98148A();
            }
            super.onPageFinished(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            Logger.m98226i("onPageStarted", str);
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i3, String str, String str2) {
            Logger.m98226i("onReceivedError", str2 + " " + str);
            if (str2.contains(C14170v8.f103967f) && C14057v.this.f103332P != null) {
                C14057v.this.f103332P.mo97890b("controller html - web-view receivedError on loading - " + str + " (errorCode: " + i3 + ")");
            }
            super.onReceivedError(webView, i3, str, str2);
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(26)
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            Log.e(C14057v.this.f103345c, "Chromium process crashed - detail.didCrash(): " + renderProcessGoneDetail.didCrash());
            String str = renderProcessGoneDetail.didCrash() ? "Render process was observed to crash" : "Render process was killed by the system";
            if (C14057v.this.f103332P != null) {
                C14057v.this.f103332P.mo97892c(str);
            }
            C14057v.this.m98191w();
            return true;
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            boolean zContains;
            Logger.m98226i("shouldInterceptRequest", str);
            try {
                zContains = new URL(str).getFile().contains("mraid.js");
            } catch (MalformedURLException e3) {
                C13582i9.m95343d().m95345a(e3);
                zContains = false;
            }
            if (zContains) {
                String str2 = "file://" + C14057v.this.f103317A + File.separator + "mraid.js";
                try {
                    new FileInputStream(new File(str2));
                    return new WebResourceResponse("text/javascript", C16907C.UTF8_NAME, getClass().getResourceAsStream(str2));
                } catch (FileNotFoundException e4) {
                    C13582i9.m95343d().m95345a(e4);
                }
            }
            return super.shouldInterceptRequest(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Logger.m98226i("shouldOverrideUrlLoading", str);
            try {
                if (C14057v.this.m98180h(str)) {
                    C14057v.this.m98194z();
                    return true;
                }
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                IronLog.INTERNAL.error(e3.toString());
            }
            return super.shouldOverrideUrlLoading(webView, str);
        }
    }

    public C14057v(Context context, C13583ia c13583ia, C14281y8 c14281y8, InterfaceC14034c interfaceC14034c, C14176ve c14176ve, int i3, C13979ra c13979ra, String str, InterfaceC14047l.a aVar, InterfaceC14047l.b bVar, String str2, String str3) throws Throwable {
        C13481fj c13481fj = new C13481fj(context, new InterfaceC13951qj.a());
        this.f103341Y = c13481fj;
        Logger.m98226i(this.f103345c, "C'tor");
        this.f103340X = c14281y8;
        this.f103332P = interfaceC14034c;
        this.f103343a = c14176ve;
        this.f103323G = c13583ia;
        m98065a(context, c13481fj);
        this.f103317A = str;
        this.f103320D = new C14090t2();
        this.f103334R = new JSONObject();
        this.f103350h = c13979ra;
        this.f103335S = aVar;
        this.f103336T = bVar;
        boolean zOptBoolean = SDKUtils.getNetworkConfiguration().optBoolean(C14170v8.a.f103993h, false);
        this.f103338V = zOptBoolean;
        if (zOptBoolean) {
            this.f103337U = new C13471f9(new C13353c9(SDKUtils.getControllerUrl(), this.f103317A, SDKUtils.getNetworkConfiguration().optBoolean("useWebViewUserAgent", false), new C14185vn(SDKUtils.getControllerUrl())), new Function1() { // from class: com.ironsource.sdk.controller.a0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return this.f103062b.m98091c((C14325zf) obj);
                }
            }, c13979ra, new InterfaceC13655k9.a());
        } else {
            c13979ra.mo94219a(this);
            this.f103318B = new C14036d(SDKUtils.getNetworkConfiguration(), this.f103317A, SDKUtils.getControllerUrl(), c13979ra);
        }
        f fVar = null;
        o oVar = new o(this, fVar);
        this.f103359q = oVar;
        c13481fj.setWebViewClient(new v(this, fVar));
        c13481fj.setWebChromeClient(oVar);
        C14303yu.m99093a(c13481fj);
        m98067a(c13481fj);
        c13481fj.setDownloadListener(this);
        this.f103333Q = m98089c(context);
        mo97958b(context);
        m98171b(i3);
        this.f103348f = str2;
        this.f103349g = str3;
        this.f103344b = AbstractC13339bv.m93772a(FeaturesManager.getInstance().getFeatureFlagHealthCheck());
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: G */
    private void m98045G() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public InterfaceC13736m9 m98053a(C13947qf.e eVar) {
        if (eVar == C13947qf.e.Interstitial) {
            return this.f103367y;
        }
        if (eVar == C13947qf.e.RewardedVideo) {
            return this.f103366x;
        }
        if (eVar == C13947qf.e.Banner) {
            return this.f103368z;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private t m98056a(C13947qf.e eVar, C13546ha c13546ha) {
        t tVar = new t();
        if (eVar == C13947qf.e.RewardedVideo || eVar == C13947qf.e.Interstitial || eVar == C13947qf.e.Banner) {
            HashMap map = new HashMap();
            map.put(C14170v8.i.f104252g, this.f103348f);
            if (!TextUtils.isEmpty(this.f103349g)) {
                map.put(C14170v8.i.f104250f, this.f103349g);
            }
            if (c13546ha != null) {
                if (c13546ha.m95106g() != null) {
                    map.putAll(c13546ha.m95106g());
                    map.put(C14170v8.h.f104211y0, String.valueOf(C13573i0.f100608a.m95277c(c13546ha.m95107h())));
                }
                map.put("demandSourceName", c13546ha.m95105f());
                map.put("demandSourceId", c13546ha.m95107h());
            }
            String strFlatMapToJsonAsString = SDKUtils.flatMapToJsonAsString(map);
            C14170v8.g gVarM98633a = C14170v8.g.m98633a(eVar);
            String strM98063a = m98063a(gVarM98633a.f104122a, strFlatMapToJsonAsString, gVarM98633a.f104123b, gVarM98633a.f104124c);
            tVar.f103460a = gVarM98633a.f104122a;
            tVar.f103461b = strM98063a;
        }
        return tVar;
    }

    /* JADX INFO: renamed from: a */
    private String m98057a(C13947qf.e eVar, JSONObject jSONObject) {
        HashMap map = new HashMap();
        map.put("sessionDepth", Integer.toString(jSONObject.optInt("sessionDepth")));
        String strOptString = jSONObject.optString("demandSourceName");
        String strFetchDemandSourceId = SDKUtils.fetchDemandSourceId(jSONObject);
        C13546ha c13546haM95352a = this.f103323G.m95352a(eVar, strFetchDemandSourceId);
        if (c13546haM95352a != null) {
            if (c13546haM95352a.m95106g() != null) {
                map.putAll(c13546haM95352a.m95106g());
            }
            if (!TextUtils.isEmpty(strOptString)) {
                map.put("demandSourceName", strOptString);
            }
            if (!TextUtils.isEmpty(strFetchDemandSourceId)) {
                map.put("demandSourceId", strFetchDemandSourceId);
            }
        }
        String strFlatMapToJsonAsString = SDKUtils.flatMapToJsonAsString(map);
        C14170v8.g gVarM98634b = C14170v8.g.m98634b(eVar);
        return m98063a(gVarM98634b.f104122a, strFlatMapToJsonAsString, gVarM98634b.f104123b, gVarM98634b.f104124c);
    }

    /* JADX INFO: renamed from: a */
    private String m98061a(String str, String str2) {
        return m98062a(str, str2, C14170v8.h.f104174g);
    }

    /* JADX INFO: renamed from: a */
    private String m98062a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        try {
            return new JSONObject(str).put(str3, str2).toString();
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public String m98063a(String str, String str2, String str3, String str4) {
        return new InterfaceC14048m.a(str, str2, str3, str4).mo98007a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public String m98064a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z2) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                jSONObject.put(str, SDKUtils.encodeString(str2));
            }
            if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                jSONObject.put(str3, SDKUtils.encodeString(str4));
            }
            if (!TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str6)) {
                jSONObject.put(str5, SDKUtils.encodeString(str6));
            }
            if (!TextUtils.isEmpty(str7) && !TextUtils.isEmpty(str8)) {
                jSONObject.put(str7, SDKUtils.encodeString(str8));
            }
            if (!TextUtils.isEmpty(str9)) {
                jSONObject.put(str9, z2);
            }
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: a */
    private void m98065a(Context context, WebView webView) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.f103363u = new FrameLayout(context);
        this.f103361s = new FrameLayout(context);
        this.f103361s.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f103361s.setVisibility(8);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(webView);
        this.f103363u.addView(this.f103361s, layoutParams);
        this.f103363u.addView(frameLayout);
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: a */
    private void m98066a(WebSettings webSettings) {
        webSettings.setMediaPlaybackRequiresUserGesture(false);
    }

    @SuppressLint({"AddJavascriptInterface"})
    /* JADX INFO: renamed from: a */
    private void m98067a(WebView webView) {
        C14054s c14054s = new C14054s(C14054s.m98022a());
        webView.addJavascriptInterface(m98154a(c14054s), C14170v8.f103965d);
        webView.addJavascriptInterface(m98170b(c14054s), C14170v8.f103966e);
    }

    /* JADX INFO: renamed from: a */
    private void m98068a(C13546ha c13546ha, Map<String, String> map) {
        Map<String, String> mapMergeHashMaps = SDKUtils.mergeHashMaps(new Map[]{map, c13546ha.m95099b()});
        if (map.containsKey("adm")) {
            this.f103344b.mo93656a(new InterfaceC13317b9.d() { // from class: com.ironsource.sdk.controller.b0
                @Override // com.json.InterfaceC13317b9.d
                /* JADX INFO: renamed from: a */
                public final void mo93662a(InterfaceC13740md interfaceC13740md) {
                    this.f103065a.m98070a(interfaceC13740md);
                }
            });
        }
        this.f103320D.m98337d(c13546ha.m95107h(), true);
        m98119i(m98063a(C14170v8.g.f104072D, SDKUtils.flatMapToJsonAsString(mapMergeHashMaps), C14170v8.g.f104073E, C14170v8.g.f104074F));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m98069a(InterfaceC13622jd interfaceC13622jd) {
        try {
            this.f103332P.mo97098a(interfaceC13622jd);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            Logger.m98224e(this.f103345c, "handleLoadAd: " + e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m98070a(InterfaceC13740md interfaceC13740md) {
        interfaceC13740md.mo96167a(new InterfaceC13834nd() { // from class: com.ironsource.sdk.controller.c0
            @Override // com.json.InterfaceC13834nd
            /* JADX INFO: renamed from: a */
            public final void mo97098a(InterfaceC13622jd interfaceC13622jd) {
                this.f103066b.m98069a(interfaceC13622jd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m98074a(String str, C13947qf.e eVar, C13546ha c13546ha) {
        if (m98138q(eVar.toString())) {
            m98172b(new m(eVar, c13546ha, str));
        }
    }

    /* JADX INFO: renamed from: a */
    private void m98075a(String str, C13947qf.e eVar, C13546ha c13546ha, s sVar) {
        if (TextUtils.isEmpty(str)) {
            sVar.mo98196a("Application key are missing", eVar, c13546ha);
        } else {
            m98119i(m98056a(eVar, c13546ha).f103461b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m98076a(String str, boolean z2, String str2, String str3) {
        String strM98797d = new C14224wp(str).m98797d(z2 ? f103315f0 : f103316g0);
        if (TextUtils.isEmpty(strM98797d)) {
            return;
        }
        m98119i(m98103e(strM98797d, m98061a(m98086b(str, str2), str3)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m98077a(JSONObject jSONObject, WebView webView) {
        boolean zOptBoolean = jSONObject.optBoolean("inspectWebview");
        if (zOptBoolean) {
            WebView.setWebContentsDebuggingEnabled(zOptBoolean);
        }
    }

    /* JADX INFO: renamed from: b */
    private String m98085b(String str) {
        String str2 = this.f103317A + File.separator;
        return str.contains(str2) ? str.substring(str2.length()) : str;
    }

    /* JADX INFO: renamed from: b */
    private String m98086b(String str, String str2) {
        return m98062a(str, str2, "errMsg");
    }

    /* JADX INFO: renamed from: c */
    private AbstractC13903p8 m98089c(Context context) {
        return new f(SDKUtils.getControllerConfigAsJSONObject(), context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public Object m98091c(C14325zf c14325zf) {
        this.f103350h.mo94219a(this);
        if (c14325zf == null || !c14325zf.exists()) {
            mo93776a(new C14325zf(C14170v8.f103967f), new C13984rf(1, "Unable to download Html file"));
            return null;
        }
        mo93775a(c14325zf);
        return null;
    }

    /* JADX INFO: renamed from: c */
    private String m98092c(String str, String str2, String str3) {
        return new InterfaceC14048m.a(str, null, str2, str3).mo98007a();
    }

    /* JADX INFO: renamed from: c */
    private void m98094c(JSONObject jSONObject) throws JSONException {
        jSONObject.put(SDKUtils.encodeString("gpi"), C14148un.m98542d(this.f103341Y.getContext()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public String m98098d(String str) {
        return new C14224wp(str).m98797d(f103316g0);
    }

    /* JADX INFO: renamed from: d */
    private String m98099d(JSONObject jSONObject) {
        C13693la c13693laM95850b = C13693la.m95850b(this.f103341Y.getContext());
        StringBuilder sb = new StringBuilder();
        String sDKVersion = SDKUtils.getSDKVersion();
        if (!TextUtils.isEmpty(sDKVersion)) {
            sb.append(C14170v8.i.f104272q);
            sb.append(C14170v8.i.f104242b);
            sb.append(sDKVersion);
            sb.append(C14170v8.i.f104244c);
        }
        String strM95857e = c13693laM95850b.m95857e();
        if (!TextUtils.isEmpty(strM95857e)) {
            sb.append(C14170v8.i.f104264m);
            sb.append(C14170v8.i.f104242b);
            sb.append(strM95857e);
        }
        Uri uri = Uri.parse(SDKUtils.getControllerUrl());
        if (uri != null) {
            String str = uri.getScheme() + StringUtils.PROCESS_POSTFIX_DELIMITER;
            String host = uri.getHost();
            int port = uri.getPort();
            if (port != -1) {
                host = host + StringUtils.PROCESS_POSTFIX_DELIMITER + port;
            }
            sb.append(C14170v8.i.f104244c);
            sb.append("protocol");
            sb.append(C14170v8.i.f104242b);
            sb.append(str);
            sb.append(C14170v8.i.f104244c);
            sb.append(C14170v8.i.f104218D);
            sb.append(C14170v8.i.f104242b);
            sb.append(host);
            if (jSONObject.keys().hasNext()) {
                try {
                    String string = new JSONObject(jSONObject, new String[]{C14170v8.i.f104240Z, C14170v8.i.f104252g}).toString();
                    if (!TextUtils.isEmpty(string)) {
                        sb.append(C14170v8.i.f104244c);
                        sb.append("controllerConfig");
                        sb.append(C14170v8.i.f104242b);
                        sb.append(string);
                    }
                } catch (JSONException e3) {
                    C13582i9.m95343d().m95345a(e3);
                    IronLog.INTERNAL.error(e3.toString());
                }
            }
            sb.append(C14170v8.i.f104244c);
            sb.append("debug");
            sb.append(C14170v8.i.f104242b);
            sb.append(m98186r());
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public Object[] m98101d(Context context) {
        boolean z2;
        C13693la c13693laM95850b = C13693la.m95850b(context);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(C14170v8.i.f104283z, "none");
            jSONObject.put(C14170v8.i.f104215A, SDKUtils.translateDeviceOrientation(this.f103339W.mo93907E(context)));
            String strM95856d = c13693laM95850b.m95856d();
            if (strM95856d != null) {
                jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104260k), SDKUtils.encodeString(strM95856d));
            }
            String strM95855c = c13693laM95850b.m95855c();
            if (strM95855c != null) {
                jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104262l), SDKUtils.encodeString(strM95855c));
                z2 = false;
            } else {
                z2 = true;
            }
            try {
                SDKUtils.loadGoogleAdvertiserInfo(context);
                String advertiserId = SDKUtils.getAdvertiserId();
                if (!TextUtils.isEmpty(advertiserId)) {
                    Logger.m98226i(this.f103345c, "add AID");
                    jSONObject.put("deviceIds" + C14170v8.i.f104246d + C14170v8.i.f104226L + C14170v8.i.f104248e, SDKUtils.encodeString(advertiserId));
                }
                String limitAdTracking = SDKUtils.getLimitAdTracking();
                if (!TextUtils.isEmpty(limitAdTracking)) {
                    Logger.m98226i(this.f103345c, "add LAT");
                    jSONObject.put(C14170v8.i.f104227M, Boolean.parseBoolean(limitAdTracking));
                }
                String strM95857e = c13693laM95850b.m95857e();
                if (strM95857e != null) {
                    jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104264m), SDKUtils.encodeString(strM95857e));
                } else {
                    z2 = true;
                }
                String strM95858f = c13693laM95850b.m95858f();
                if (strM95858f != null) {
                    jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104266n), strM95858f.replaceAll("[^0-9/.]", ""));
                } else {
                    z2 = true;
                }
                String strM95858f2 = c13693laM95850b.m95858f();
                if (strM95858f2 != null) {
                    jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104268o), SDKUtils.encodeString(strM95858f2));
                }
                String strValueOf = String.valueOf(c13693laM95850b.m95853a());
                if (strValueOf != null) {
                    jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104270p), strValueOf);
                } else {
                    z2 = true;
                }
                jSONObject.put(C12918ad.f95433Y, String.valueOf(C13500g1.m94767a()));
                String sDKVersion = SDKUtils.getSDKVersion();
                if (sDKVersion != null) {
                    jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104272q), SDKUtils.encodeString(sDKVersion));
                }
                if (c13693laM95850b.m95854b() != null && c13693laM95850b.m95854b().length() > 0) {
                    jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104274r), SDKUtils.encodeString(c13693laM95850b.m95854b()));
                }
                String strM97836b = C14014s8.m97836b(context);
                if (strM97836b.equals("none")) {
                    z2 = true;
                } else {
                    jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104277t), SDKUtils.encodeString(strM97836b));
                }
                String strM97839d = C14014s8.m97839d(context);
                if (strM97839d != null) {
                    jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104278u), SDKUtils.encodeString(strM97839d));
                } else {
                    z2 = true;
                }
                if (Build.VERSION.SDK_INT >= 23) {
                    jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104279v), C14014s8.m97840e(context));
                }
                jSONObject.put("uxt", IronSourceStorageUtils.isUxt());
                String language = context.getResources().getConfiguration().locale.getLanguage();
                if (!TextUtils.isEmpty(language)) {
                    jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104281x), SDKUtils.encodeString(language.toUpperCase(Locale.getDefault())));
                }
                jSONObject.put(C14170v8.i.f104282y, SDKUtils.encodeString(String.valueOf(this.f103339W.mo93915a(this.f103317A))));
                String strValueOf2 = String.valueOf(this.f103339W.mo93950r());
                if (TextUtils.isEmpty(strValueOf2)) {
                    z2 = true;
                } else {
                    jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104221G) + C14170v8.i.f104246d + SDKUtils.encodeString("width") + C14170v8.i.f104248e, SDKUtils.encodeString(strValueOf2));
                }
                jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104221G) + C14170v8.i.f104246d + SDKUtils.encodeString("height") + C14170v8.i.f104248e, SDKUtils.encodeString(String.valueOf(this.f103339W.mo93914a())));
                String strM98626g = C14165v3.m98626g(this.f103341Y.getContext());
                if (!TextUtils.isEmpty(strM98626g)) {
                    jSONObject.put(SDKUtils.encodeString("bundleId"), SDKUtils.encodeString(strM98626g));
                }
                String strValueOf3 = String.valueOf(this.f103339W.mo93930h());
                if (!TextUtils.isEmpty(strValueOf3)) {
                    jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104225K), SDKUtils.encodeString(strValueOf3));
                }
                String strValueOf4 = String.valueOf(this.f103339W.mo93927f());
                if (!TextUtils.isEmpty(strValueOf4)) {
                    jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104229O), SDKUtils.encodeString(strValueOf4));
                }
                jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104230P), C13693la.m95850b(context).m95852a(context));
                jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104239Y), this.f103339W.mo93957w(context));
                jSONObject.put(SDKUtils.encodeString("mcc"), C13977r8.m97692b(context));
                jSONObject.put(SDKUtils.encodeString("mnc"), C13977r8.m97693c(context));
                jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104233S), C13977r8.m97696f(context));
                jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104232R), SDKUtils.encodeString(C13977r8.m97697g(context)));
                jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104236V), C14165v3.m98625f(context));
                jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104238X), C14165v3.m98622d(context));
                jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104237W), SDKUtils.encodeString(C14165v3.m98618b(context)));
                String strM98624e = C14165v3.m98624e(context);
                if (!TextUtils.isEmpty(strM98624e)) {
                    jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104245c0), SDKUtils.encodeString(strM98624e));
                }
                m98094c(jSONObject);
                jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104271p0), this.f103339W.mo93960z(context));
            } catch (JSONException e3) {
                e = e3;
                C13582i9.m95343d().m95345a(e);
                IronLog.INTERNAL.error(e.toString());
            }
        } catch (JSONException e4) {
            e = e4;
            z2 = false;
        }
        return new Object[]{jSONObject.toString(), Boolean.valueOf(z2)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public String m98102e(String str) {
        return new C14224wp(str).m98797d(f103315f0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public String m98103e(String str, String str2) {
        return new InterfaceC14048m.a(str, str2).mo98007a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m98104e(Context context) {
        try {
            AbstractC13903p8 abstractC13903p8 = this.f103333Q;
            if (abstractC13903p8 == null) {
                return;
            }
            abstractC13903p8.m97387b(context);
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            IronLog.INTERNAL.error(th.toString());
        }
    }

    /* JADX INFO: renamed from: f */
    private String m98109f(String str) {
        return new InterfaceC14048m.a(str).mo98007a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m98110f(Context context) {
        try {
            AbstractC13903p8 abstractC13903p8 = this.f103333Q;
            if (abstractC13903p8 == null) {
                return;
            }
            abstractC13903p8.m97389c(context);
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            IronLog.INTERNAL.error(th.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public Object[] m98111f(String str, String str2) {
        boolean z2;
        JSONObject jSONObject = new JSONObject();
        Map<String, String> mapM95106g = null;
        if (TextUtils.isEmpty(str)) {
            z2 = true;
        } else {
            C13546ha c13546haM95352a = this.f103323G.m95352a(m98113g(str), str2);
            if (c13546haM95352a != null) {
                mapM95106g = c13546haM95352a.m95106g();
                mapM95106g.put("demandSourceName", c13546haM95352a.m95105f());
                mapM95106g.put("demandSourceId", c13546haM95352a.m95107h());
            }
            try {
                jSONObject.put(C14170v8.h.f104186m, str);
            } catch (JSONException e3) {
                C13582i9.m95343d().m95345a(e3);
                IronLog.INTERNAL.error(e3.toString());
            }
            try {
                Map<String, String> initSDKParams = SDKUtils.getInitSDKParams();
                if (initSDKParams != null) {
                    jSONObject = SDKUtils.mergeJSONObjects(jSONObject, new JSONObject(initSDKParams));
                }
            } catch (Exception e4) {
                C13582i9.m95343d().m95345a(e4);
                IronLog.INTERNAL.error(e4.toString());
            }
            z2 = false;
        }
        if (!TextUtils.isEmpty(this.f103349g)) {
            try {
                jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104250f), SDKUtils.encodeString(this.f103349g));
            } catch (JSONException e5) {
                C13582i9.m95343d().m95345a(e5);
                IronLog.INTERNAL.error(e5.toString());
            }
        }
        if (TextUtils.isEmpty(this.f103348f)) {
            z2 = true;
        } else {
            try {
                jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104252g), SDKUtils.encodeString(this.f103348f));
            } catch (JSONException e6) {
                C13582i9.m95343d().m95345a(e6);
                IronLog.INTERNAL.error(e6.toString());
            }
        }
        if (mapM95106g != null && !mapM95106g.isEmpty()) {
            for (Map.Entry<String, String> entry : mapM95106g.entrySet()) {
                if (entry.getKey().equalsIgnoreCase("sdkWebViewCache")) {
                    m98134o(entry.getValue());
                }
                try {
                    jSONObject.put(SDKUtils.encodeString(entry.getKey()), SDKUtils.encodeString(entry.getValue()));
                } catch (JSONException e7) {
                    C13582i9.m95343d().m95345a(e7);
                    IronLog.INTERNAL.error(e7.toString());
                }
            }
        }
        return new Object[]{jSONObject.toString(), Boolean.valueOf(z2)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public C13947qf.e m98113g(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C13947qf.e eVar = C13947qf.e.Interstitial;
        if (str.equalsIgnoreCase(eVar.toString())) {
            return eVar;
        }
        C13947qf.e eVar2 = C13947qf.e.RewardedVideo;
        if (str.equalsIgnoreCase(eVar2.toString())) {
            return eVar2;
        }
        C13947qf.e eVar3 = C13947qf.e.Banner;
        if (str.equalsIgnoreCase(eVar3.toString())) {
            return eVar3;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m98119i(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m98174c(new Runnable() { // from class: com.ironsource.sdk.controller.z
            @Override // java.lang.Runnable
            public final void run() {
                this.f103477b.m98122j(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public /* synthetic */ void m98122j(String str) {
        this.f103341Y.mo94688a(new InterfaceC14048m.b(str, m98186r()).mo98007a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public void m98126l(String str) {
        try {
            Logger.m98226i(this.f103345c, "load(): " + str);
            this.f103341Y.loadUrl(str);
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            Logger.m98224e(this.f103345c, "WebViewController::load: " + th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public void m98133o() {
        InterfaceC13669kn interfaceC13669kn = this.f103342Z;
        if (interfaceC13669kn != null) {
            interfaceC13669kn.onCloseRequested();
        }
    }

    /* JADX INFO: renamed from: o */
    private void m98134o(String str) {
        WebSettings settings;
        int i3;
        if (str.equalsIgnoreCase("0")) {
            settings = this.f103341Y.getSettings();
            i3 = 2;
        } else {
            settings = this.f103341Y.getSettings();
            i3 = -1;
        }
        settings.setCacheMode(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public void m98136p(String str) {
        WebView presentingView;
        C14224wp c14224wp = new C14224wp(str);
        String strM98797d = c14224wp.m98797d("color");
        String strM98797d2 = c14224wp.m98797d("adViewId");
        int color = !C14170v8.h.f104156T.equalsIgnoreCase(strM98797d) ? Color.parseColor(strM98797d) : 0;
        if (strM98797d2 != null) {
            presentingView = C13910pf.m97425a().mo97429a(strM98797d2).getPresentingView();
            if (presentingView == null) {
                return;
            }
        } else {
            presentingView = this.f103341Y;
        }
        presentingView.setBackgroundColor(color);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public boolean m98138q(String str) {
        boolean z2 = false;
        if (TextUtils.isEmpty(str)) {
            Logger.m98222d(this.f103345c, "Trying to trigger a listener - no product was found");
            return false;
        }
        if (!str.equalsIgnoreCase(C13947qf.e.Interstitial.toString()) ? !(!str.equalsIgnoreCase(C13947qf.e.RewardedVideo.toString()) ? !str.equalsIgnoreCase(C13947qf.e.Banner.toString()) || this.f103368z == null : this.f103366x == null) : this.f103367y != null) {
            z2 = true;
        }
        if (!z2) {
            Logger.m98222d(this.f103345c, "Trying to trigger a listener - no listener was found for product " + str);
        }
        return z2;
    }

    /* JADX INFO: renamed from: A */
    public void m98148A() {
        m98119i(m98109f(C14170v8.g.f104121z));
    }

    /* JADX INFO: renamed from: B */
    public void m98149B() {
        try {
            this.f103341Y.onPause();
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            Logger.m98226i(this.f103345c, "WebViewController: onPause() - " + th);
        }
    }

    /* JADX INFO: renamed from: C */
    public void m98150C() {
        this.f103319C = null;
    }

    /* JADX INFO: renamed from: D */
    public void m98151D() {
        this.f103342Z = null;
    }

    /* JADX INFO: renamed from: E */
    public void m98152E() {
        this.f103341Y.requestFocus();
    }

    /* JADX INFO: renamed from: F */
    public void m98153F() {
        try {
            this.f103341Y.onResume();
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            Logger.m98226i(this.f103345c, "WebViewController: onResume() - " + th);
        }
    }

    /* JADX INFO: renamed from: a */
    C14042g m98154a(C14054s c14054s) {
        return new C14042g(new C14032b(new r()), c14054s);
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97940a() {
        if (this.f103338V) {
            this.f103337U.mo93534a();
            return;
        }
        this.f103318B.m97907a(new C14066sf());
        if (this.f103318B.m97912k()) {
            m98155a(1);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m98155a(int i3) {
        if (!this.f103338V && !this.f103318B.m97913m()) {
            Logger.m98226i(this.f103345c, "load(): Mobile Controller HTML Does not exist");
            return;
        }
        JSONObject controllerConfigAsJSONObject = SDKUtils.getControllerConfigAsJSONObject();
        String strM98099d = m98099d(controllerConfigAsJSONObject);
        Map<String, String> initSDKParams = SDKUtils.getInitSDKParams();
        if (initSDKParams != null && initSDKParams.containsKey("sessionid")) {
            strM98099d = String.format("%s&sessionid=%s", strM98099d, initSDKParams.get("sessionid"));
        }
        this.f103343a.m98660d(new h(controllerConfigAsJSONObject, this.f103341Y, (this.f103338V ? this.f103337U.getHtmlFile() : this.f103318B.m97911g()).toURI().toString() + "?" + strM98099d));
        this.f103355m = new i(50000L, 1000L, i3).start();
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97941a(Activity activity) {
        this.f103340X.m99035a(activity);
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97942a(Context context) {
        m98168a(new d(context));
    }

    /* JADX INFO: renamed from: a */
    public void m98156a(InterfaceC13374cu interfaceC13374cu) {
        this.f103319C = interfaceC13374cu;
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97943a(C13546ha c13546ha) {
        Map<String, String> mapM95099b = c13546ha.m95099b();
        if (mapM95099b != null) {
            m98119i(m98063a(C14170v8.g.f104086R, SDKUtils.flatMapToJsonAsString(mapM95099b), C14170v8.g.f104083O, C14170v8.g.f104084P));
        }
        this.f103323G.m95355b(C13947qf.e.Banner, c13546ha.m95107h());
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97944a(C13546ha c13546ha, Map<String, String> map, InterfaceC13830n9 interfaceC13830n9) {
        Map<String, String> mapMergeHashMaps = SDKUtils.mergeHashMaps(new Map[]{map, c13546ha.m95099b()});
        if (map != null) {
            m98119i(m98063a(C14170v8.g.f104081M, SDKUtils.flatMapToJsonAsString(mapMergeHashMaps), C14170v8.g.f104082N, C14170v8.g.f104085Q));
        }
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97945a(C13546ha c13546ha, Map<String, String> map, InterfaceC13867o9 interfaceC13867o9) {
        m98119i(m98057a(C13947qf.e.Interstitial, new JSONObject(SDKUtils.mergeHashMaps(new Map[]{map, c13546ha.m95099b()}))));
    }

    /* JADX INFO: renamed from: a */
    public void m98157a(InterfaceC13669kn interfaceC13669kn) {
        this.f103342Z = interfaceC13669kn;
        this.f103341Y.m94687a(interfaceC13669kn);
    }

    /* JADX INFO: renamed from: a */
    public void m98158a(C13686l3 c13686l3) {
        this.f103330N = c13686l3;
    }

    /* JADX INFO: renamed from: a */
    void m98159a(C13947qf.e eVar, String str) {
        m98172b(new e(eVar, str));
    }

    /* JADX INFO: renamed from: a */
    public void m98160a(C14030a c14030a) {
        this.f103328L = c14030a;
        c14030a.m97885a(m98184p());
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97946a(InterfaceC14040f.MessageToController messageToController, InterfaceC14047l.a aVar) {
        m98119i(m98063a(messageToController.m97982e(), messageToController.m97985h(), C14170v8.g.f104088T, C14170v8.g.f104088T));
    }

    /* JADX INFO: renamed from: a */
    public void m98161a(C14044i c14044i) {
        this.f103327K = c14044i;
    }

    /* JADX INFO: renamed from: a */
    public void m98162a(C14045j c14045j) {
        this.f103329M = c14045j;
    }

    /* JADX INFO: renamed from: a */
    public void m98163a(C14050o c14050o) {
        this.f103324H = c14050o;
    }

    /* JADX INFO: renamed from: a */
    public void m98164a(C14052q c14052q) {
        this.f103325I = c14052q;
    }

    /* JADX INFO: renamed from: a */
    public void m98165a(C14056u c14056u) {
        this.f103326J = c14056u;
    }

    /* JADX INFO: renamed from: a */
    public void m98166a(u uVar) {
        this.f103364v = uVar;
    }

    /* JADX INFO: renamed from: a */
    public void m98167a(C14090t2 c14090t2) {
        String strM98330b;
        InterfaceC13736m9 interfaceC13736m9M98053a;
        synchronized (this.f103321E) {
            try {
                if (c14090t2.m98349j() && this.f103351i) {
                    Log.d(this.f103345c, "restoreState(state:" + c14090t2 + ")");
                    int iM98333c = c14090t2.m98333c();
                    if (iM98333c != -1) {
                        C13947qf.e eVar = C13947qf.e.RewardedVideo;
                        if (iM98333c == eVar.ordinal()) {
                            Log.d(this.f103345c, "onRVAdClosed()");
                            strM98330b = c14090t2.m98330b();
                            interfaceC13736m9M98053a = m98053a(eVar);
                            if (interfaceC13736m9M98053a != null && !TextUtils.isEmpty(strM98330b)) {
                                interfaceC13736m9M98053a.mo96148a(eVar, strM98330b);
                            }
                        } else {
                            eVar = C13947qf.e.Interstitial;
                            if (iM98333c == eVar.ordinal()) {
                                Log.d(this.f103345c, "onInterstitialAdClosed()");
                                strM98330b = c14090t2.m98330b();
                                interfaceC13736m9M98053a = m98053a(eVar);
                                if (interfaceC13736m9M98053a != null && !TextUtils.isEmpty(strM98330b)) {
                                    interfaceC13736m9M98053a.mo96148a(eVar, strM98330b);
                                }
                            }
                        }
                        c14090t2.m98326a(-1);
                        c14090t2.m98342f(null);
                    } else {
                        Log.d(this.f103345c, "No ad was opened");
                    }
                    String strM98336d = c14090t2.m98336d();
                    String strM98341f = c14090t2.m98341f();
                    for (C13546ha c13546ha : this.f103323G.m95354a(C13947qf.e.Interstitial)) {
                        if (c13546ha.m95104e() == 2) {
                            Log.d(this.f103345c, "initInterstitial(appKey:" + strM98336d + ", userId:" + strM98341f + ", demandSource:" + c13546ha.m95105f() + ")");
                            mo97951a(strM98336d, strM98341f, c13546ha, this.f103367y);
                        }
                    }
                    String strM98343g = c14090t2.m98343g();
                    String strM98345h = c14090t2.m98345h();
                    for (C13546ha c13546ha2 : this.f103323G.m95354a(C13947qf.e.RewardedVideo)) {
                        if (c13546ha2.m95104e() == 2) {
                            String strM95105f = c13546ha2.m95105f();
                            Log.d(this.f103345c, "onRVNoMoreOffers()");
                            this.f103366x.mo97391c(strM95105f);
                            Log.d(this.f103345c, "initRewardedVideo(appKey:" + strM98343g + ", userId:" + strM98345h + ", demandSource:" + strM95105f + ")");
                            mo97952a(strM98343g, strM98345h, c13546ha2, this.f103366x);
                        }
                    }
                    c14090t2.m98329a(false);
                }
                this.f103320D = c14090t2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.json.InterfaceC13559hn
    /* JADX INFO: renamed from: a */
    public void mo93775a(C14325zf c14325zf) {
        if (this.f103338V && this.f103337U.mo93535a(c14325zf)) {
            m98155a(1);
        } else if (c14325zf.getName().contains(C14170v8.f103967f)) {
            this.f103318B.m97908a(new n());
        } else {
            m98176c(c14325zf.getName(), c14325zf.getParent());
        }
    }

    @Override // com.json.InterfaceC13559hn
    /* JADX INFO: renamed from: a */
    public void mo93776a(C14325zf c14325zf, C13984rf c13984rf) {
        if (!this.f103338V || !this.f103337U.mo93535a(c14325zf)) {
            if (c14325zf.getName().contains(C14170v8.f103967f)) {
                this.f103318B.m97909a(new a(), new b(c13984rf));
                return;
            } else {
                m98173b(c14325zf.getName(), c14325zf.getParent(), c13984rf.m97735b());
                return;
            }
        }
        this.f103332P.mo97890b("controller html - failed to download - " + c13984rf.m97735b());
    }

    /* JADX INFO: renamed from: a */
    void m98168a(Runnable runnable) {
        C14176ve c14176ve = this.f103343a;
        if (c14176ve != null) {
            c14176ve.m98655b(runnable);
        }
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97948a(String str, InterfaceC13867o9 interfaceC13867o9) {
        HashMap map = new HashMap();
        map.put("demandSourceName", str);
        String strFlatMapToJsonAsString = SDKUtils.flatMapToJsonAsString(map);
        this.f103320D.m98337d(str, true);
        m98119i(m98063a(C14170v8.g.f104072D, strFlatMapToJsonAsString, C14170v8.g.f104073E, C14170v8.g.f104074F));
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97950a(String str, String str2, C13546ha c13546ha, InterfaceC13830n9 interfaceC13830n9) {
        this.f103348f = str;
        this.f103349g = str2;
        this.f103368z = interfaceC13830n9;
        m98075a(str, C13947qf.e.Banner, c13546ha, new l());
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97951a(String str, String str2, C13546ha c13546ha, InterfaceC13867o9 interfaceC13867o9) {
        this.f103348f = str;
        this.f103349g = str2;
        this.f103367y = interfaceC13867o9;
        this.f103320D.m98344g(str);
        this.f103320D.m98346h(this.f103349g);
        m98075a(this.f103348f, C13947qf.e.Interstitial, c13546ha, new k());
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97952a(String str, String str2, C13546ha c13546ha, InterfaceC13904p9 interfaceC13904p9) {
        this.f103348f = str;
        this.f103349g = str2;
        this.f103366x = interfaceC13904p9;
        this.f103320D.m98347i(str);
        this.f103320D.m98348j(str2);
        m98075a(str, C13947qf.e.RewardedVideo, c13546ha, new j());
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97953a(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f103334R = jSONObject;
        }
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97954a(JSONObject jSONObject, InterfaceC13830n9 interfaceC13830n9) {
        m98119i(m98063a(C14170v8.g.f104081M, jSONObject.toString(), C14170v8.g.f104082N, C14170v8.g.f104085Q));
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97955a(JSONObject jSONObject, InterfaceC13867o9 interfaceC13867o9) {
        m98119i(m98057a(C13947qf.e.Interstitial, jSONObject));
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public void mo97956a(JSONObject jSONObject, InterfaceC13904p9 interfaceC13904p9) {
        m98119i(m98057a(C13947qf.e.RewardedVideo, jSONObject));
    }

    /* JADX INFO: renamed from: a */
    public void m98169a(boolean z2, String str) {
        m98119i(m98103e(C14170v8.g.f104089U, m98064a(C14170v8.h.f104145K, str, null, null, null, null, null, null, C14170v8.h.f104190o, z2)));
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: a */
    public boolean mo97957a(String str) {
        C13546ha c13546haM95352a = this.f103323G.m95352a(C13947qf.e.Interstitial, str);
        return c13546haM95352a != null && c13546haM95352a.m95103d();
    }

    /* JADX INFO: renamed from: b */
    C14053r m98170b(C14054s c14054s) {
        return new C14053r(c14054s);
    }

    /* JADX INFO: renamed from: b */
    public void m98171b(int i3) {
        f103311b0 = i3;
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: b */
    public void mo97958b(Context context) {
        m98168a(new c(context));
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: b */
    public void mo97959b(C13546ha c13546ha) {
        Map<String, String> mapM95099b = c13546ha.m95099b();
        if (mapM95099b != null) {
            m98119i(m98103e(C14170v8.g.f104087S, SDKUtils.flatMapToJsonAsString(mapM95099b)));
        }
        this.f103323G.m95355b(C13947qf.e.Interstitial, c13546ha.m95107h());
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: b */
    public void mo97960b(C13546ha c13546ha, Map<String, String> map, InterfaceC13867o9 interfaceC13867o9) {
        m98068a(c13546ha, map);
    }

    /* JADX INFO: renamed from: b */
    void m98172b(Runnable runnable) {
        C14176ve c14176ve = this.f103343a;
        if (c14176ve != null) {
            c14176ve.m98658c(runnable);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m98173b(String str, String str2, String str3) {
        try {
            m98119i(m98103e(C14170v8.g.f104111p, m98064a(C14170v8.h.f104164b, str, "path", m98085b(str2), "errMsg", str3, null, null, null, false)));
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
        }
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: b */
    public void mo97961b(JSONObject jSONObject) {
        m98119i(m98103e(C14170v8.g.f104099d0, jSONObject != null ? jSONObject.toString() : null));
    }

    /* JADX INFO: renamed from: c */
    void m98174c(Runnable runnable) {
        C14176ve c14176ve = this.f103343a;
        if (c14176ve != null) {
            c14176ve.m98660d(runnable);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m98175c(String str) {
        if (str.equals(C14170v8.h.f104178i)) {
            m98133o();
        }
        m98119i(m98103e(C14170v8.g.f104120y, m98064a("action", str, null, null, null, null, null, null, null, false)));
    }

    /* JADX INFO: renamed from: c */
    public void m98176c(String str, String str2) {
        try {
            m98119i(m98103e(C14170v8.g.f104110o, m98064a(C14170v8.h.f104164b, str, "path", m98085b(str2), null, null, null, null, null, false)));
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            m98173b(str, str2, e3.getMessage());
        }
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: d */
    public void mo97962d() {
        m98119i(m98109f(C14170v8.g.f104114s));
    }

    /* JADX INFO: renamed from: d */
    public void m98177d(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            str2 = C14170v8.c.f104042z;
        }
        m98119i(m98103e(C14170v8.g.f104094Z, m98064a("errMsg", str, "url", str2, null, null, null, null, null, false)));
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    public void destroy() {
        this.f103341Y.destroy();
        C13979ra c13979ra = this.f103350h;
        if (c13979ra != null) {
            c13979ra.m97710d();
        }
        AbstractC13903p8 abstractC13903p8 = this.f103333Q;
        if (abstractC13903p8 != null) {
            abstractC13903p8.m97386b();
        }
        CountDownTimer countDownTimer = this.f103355m;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: e */
    public void mo97963e() {
        m98167a(this.f103320D);
    }

    /* JADX INFO: renamed from: e */
    public void m98178e(JSONObject jSONObject) {
        Logger.m98226i(this.f103345c, "device connection info changed: " + jSONObject.toString());
        m98119i(m98103e(C14170v8.g.f104119x, m98064a(C14170v8.i.f104255h0, jSONObject.toString(), null, null, null, null, null, null, null, false)));
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: f */
    public void mo97964f() {
        m98119i(m98109f(C14170v8.g.f104115t));
    }

    @Override // com.json.sdk.controller.InterfaceC14047l
    /* JADX INFO: renamed from: g */
    public C13947qf.c mo97965g() {
        return C13947qf.c.Web;
    }

    /* JADX INFO: renamed from: g */
    public void m98179g(String str, String str2) {
        m98119i(m98103e(C14170v8.g.f104090V, m98064a(C14170v8.h.f104192p, str2, C14170v8.h.f104186m, str, null, null, null, null, null, false)));
    }

    /* JADX INFO: renamed from: h */
    public boolean m98180h(String str) {
        try {
            if (!new C14299yq(str, C13400dj.m94288e().m94296d(), FeaturesManager.getInstance().getFeatureFlagClickCheck().mo94386c()).m99087a()) {
                return false;
            }
            C14191vt.m98733a(m98185q(), str);
            return true;
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            return false;
        }
    }

    /* JADX INFO: renamed from: k */
    public void m98181k(String str) {
        m98119i(m98103e(C14170v8.g.f104117v, m98064a("action", str, null, null, null, null, null, null, null, false)));
    }

    /* JADX INFO: renamed from: m */
    public void m98182m(String str) {
        try {
            String strM97839d = C14014s8.m97839d(this.f103340X.m99034a());
            Logger.m98226i(this.f103345c, "device status changed, connection type " + str);
            C14177vf.m98667a(str);
            C14177vf.m98668b(strM97839d);
            m98119i(m98103e(C14170v8.g.f104118w, m98064a(C14170v8.i.f104277t, str, C14170v8.i.f104278u, strM97839d, null, null, null, null, null, false)));
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error("Exception: " + Log.getStackTraceString(e3));
        }
    }

    /* JADX INFO: renamed from: n */
    public void m98183n(String str) {
        this.f103365w = str;
    }

    @Override // android.webkit.DownloadListener
    public void onDownloadStart(String str, String str2, String str3, String str4, long j3) {
        Logger.m98226i(this.f103345c, str + " " + str4);
    }

    /* JADX INFO: renamed from: p */
    public InterfaceC14266xu m98184p() {
        if (this.f103331O == null) {
            this.f103331O = new g();
        }
        return this.f103331O;
    }

    /* JADX INFO: renamed from: q */
    public Context m98185q() {
        return this.f103340X.m99034a();
    }

    /* JADX INFO: renamed from: r */
    public int m98186r() {
        return f103311b0;
    }

    /* JADX INFO: renamed from: s */
    public FrameLayout m98187s() {
        return this.f103363u;
    }

    /* JADX INFO: renamed from: t */
    public String m98188t() {
        return this.f103365w;
    }

    /* JADX INFO: renamed from: u */
    public C14090t2 m98189u() {
        return this.f103320D;
    }

    /* JADX INFO: renamed from: v */
    public u m98190v() {
        return this.f103364v;
    }

    /* JADX INFO: renamed from: w */
    public void m98191w() {
        if (this.f103352j == null) {
            return;
        }
        m98133o();
        C13947qf.e eVarM98198b = this.f103352j.m98198b();
        String strM98197a = this.f103352j.m98197a();
        if (m98138q(eVarM98198b.toString())) {
            m98159a(eVarM98198b, strM98197a);
        }
    }

    /* JADX INFO: renamed from: x */
    public void m98192x() {
        this.f103359q.onHideCustomView();
    }

    /* JADX INFO: renamed from: y */
    public boolean m98193y() {
        return this.f103360r != null;
    }

    /* JADX INFO: renamed from: z */
    public void m98194z() {
        m98119i(m98109f(C14170v8.g.f104093Y));
    }
}
