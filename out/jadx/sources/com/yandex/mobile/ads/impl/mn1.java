package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class mn1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f155576a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final lo1 f155577b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21645g3 f155578c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C21976l7<String> f155579d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final zk0 f155580e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final InterfaceC22318qh f155581f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final C21546eh f155582g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final kx0 f155583h;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final vc0 f155584i;

    /* JADX INFO: renamed from: j */
    @NotNull
    private final C22500th f155585j;

    /* JADX INFO: renamed from: k */
    @NotNull
    private final C21277ah f155586k;

    /* JADX INFO: renamed from: l */
    @Nullable
    private C22079a f155587l;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.mn1$a */
    public static final class C22079a {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final C22892zg f155588a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final tc0 f155589b;

        /* JADX INFO: renamed from: c */
        @NotNull
        private final C22080b f155590c;

        public C22079a(@NotNull C22892zg contentController, @NotNull tc0 htmlWebViewAdapter, @NotNull C22080b webViewListener) {
            Intrinsics.m151744j(contentController, "contentController");
            Intrinsics.m151744j(htmlWebViewAdapter, "htmlWebViewAdapter");
            Intrinsics.m151744j(webViewListener, "webViewListener");
            this.f155588a = contentController;
            this.f155589b = htmlWebViewAdapter;
            this.f155590c = webViewListener;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C22892zg m138915a() {
            return this.f155588a;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final tc0 m138916b() {
            return this.f155589b;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final C22080b m138917c() {
            return this.f155590c;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.mn1$b */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class C22080b implements zc0 {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final Context f155591a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final lo1 f155592b;

        /* JADX INFO: renamed from: c */
        @NotNull
        private final C21645g3 f155593c;

        /* JADX INFO: renamed from: d */
        @NotNull
        private final C21976l7<String> f155594d;

        /* JADX INFO: renamed from: e */
        @NotNull
        private final mn1 f155595e;

        /* JADX INFO: renamed from: f */
        @NotNull
        private final C22892zg f155596f;

        /* JADX INFO: renamed from: g */
        @NotNull
        private uo1<mn1> f155597g;

        /* JADX INFO: renamed from: h */
        @NotNull
        private final qc0 f155598h;

        /* JADX INFO: renamed from: i */
        @Nullable
        private WebView f155599i;

        /* JADX INFO: renamed from: j */
        @Nullable
        private Map<String, String> f155600j;

        public C22080b(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull C21645g3 adConfiguration, @NotNull C21976l7<String> adResponse, @NotNull mn1 bannerHtmlAd, @NotNull C22892zg contentController, @NotNull uo1<mn1> creationListener, @NotNull qc0 htmlClickHandler) {
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
            Intrinsics.m151744j(adConfiguration, "adConfiguration");
            Intrinsics.m151744j(adResponse, "adResponse");
            Intrinsics.m151744j(bannerHtmlAd, "bannerHtmlAd");
            Intrinsics.m151744j(contentController, "contentController");
            Intrinsics.m151744j(creationListener, "creationListener");
            Intrinsics.m151744j(htmlClickHandler, "htmlClickHandler");
            this.f155591a = context;
            this.f155592b = sdkEnvironmentModule;
            this.f155593c = adConfiguration;
            this.f155594d = adResponse;
            this.f155595e = bannerHtmlAd;
            this.f155596f = contentController;
            this.f155597g = creationListener;
            this.f155598h = htmlClickHandler;
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public final Map<String, String> m138918a() {
            return this.f155600j;
        }

        @Override // com.yandex.mobile.ads.impl.zc0
        /* JADX INFO: renamed from: a */
        public final void mo136923a(@NotNull aa1 webView, @NotNull Map trackingParameters) {
            Intrinsics.m151744j(webView, "webView");
            Intrinsics.m151744j(trackingParameters, "trackingParameters");
            this.f155599i = webView;
            this.f155600j = trackingParameters;
            this.f155597g.mo138293a(this.f155595e);
        }

        @Override // com.yandex.mobile.ads.impl.zc0
        /* JADX INFO: renamed from: a */
        public final void mo136924a(@NotNull C22224p3 adFetchRequestError) {
            Intrinsics.m151744j(adFetchRequestError, "adFetchRequestError");
            this.f155597g.mo138292a(adFetchRequestError);
        }

        @Override // com.yandex.mobile.ads.impl.zc0
        /* JADX INFO: renamed from: a */
        public final void mo136926a(@NotNull String clickUrl) {
            Intrinsics.m151744j(clickUrl, "clickUrl");
            Context context = this.f155591a;
            lo1 lo1Var = this.f155592b;
            this.f155598h.m140030a(clickUrl, this.f155594d, new C22103n1(context, this.f155594d, this.f155596f.m137422i(), lo1Var, this.f155593c));
        }

        @Override // com.yandex.mobile.ads.impl.zc0
        /* JADX INFO: renamed from: a */
        public final void mo136927a(boolean z2) {
        }

        @Nullable
        /* JADX INFO: renamed from: b */
        public final WebView m138919b() {
            return this.f155599i;
        }
    }

    public mn1(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull C21645g3 adConfiguration, @NotNull C21976l7 adResponse, @NotNull zk0 adView, @NotNull C21409ch bannerShowEventListener, @NotNull C21546eh sizeValidator, @NotNull kx0 mraidCompatibilityDetector, @NotNull vc0 htmlWebViewAdapterFactoryProvider, @NotNull C22500th bannerWebViewFactory, @NotNull C21277ah bannerAdContentControllerFactory) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adView, "adView");
        Intrinsics.m151744j(bannerShowEventListener, "bannerShowEventListener");
        Intrinsics.m151744j(sizeValidator, "sizeValidator");
        Intrinsics.m151744j(mraidCompatibilityDetector, "mraidCompatibilityDetector");
        Intrinsics.m151744j(htmlWebViewAdapterFactoryProvider, "htmlWebViewAdapterFactoryProvider");
        Intrinsics.m151744j(bannerWebViewFactory, "bannerWebViewFactory");
        Intrinsics.m151744j(bannerAdContentControllerFactory, "bannerAdContentControllerFactory");
        this.f155576a = context;
        this.f155577b = sdkEnvironmentModule;
        this.f155578c = adConfiguration;
        this.f155579d = adResponse;
        this.f155580e = adView;
        this.f155581f = bannerShowEventListener;
        this.f155582g = sizeValidator;
        this.f155583h = mraidCompatibilityDetector;
        this.f155584i = htmlWebViewAdapterFactoryProvider;
        this.f155585j = bannerWebViewFactory;
        this.f155586k = bannerAdContentControllerFactory;
    }

    /* JADX INFO: renamed from: a */
    public final void m138912a() {
        C22079a c22079a = this.f155587l;
        if (c22079a != null) {
            c22079a.m138916b().invalidate();
            c22079a.m138915a().mo142777c();
        }
        this.f155587l = null;
    }

    /* JADX INFO: renamed from: a */
    public final void m138913a(@NotNull jn1 showEventListener) {
        Intrinsics.m151744j(showEventListener, "showEventListener");
        C22079a c22079a = this.f155587l;
        if (c22079a == null) {
            showEventListener.mo136181a(C22485t6.m140999g());
            return;
        }
        C22892zg c22892zgM138915a = c22079a.m138915a();
        WebView contentView = c22079a.m138917c().m138919b();
        Map<String, String> mapM138918a = c22079a.m138917c().m138918a();
        if (contentView instanceof C22447sh) {
            C22447sh c22447sh = (C22447sh) contentView;
            ms1 ms1VarM140726n = c22447sh.m140726n();
            ms1 ms1VarM136574r = this.f155578c.m136574r();
            if (ms1VarM140726n != null && ms1VarM136574r != null && os1.m139534a(this.f155576a, this.f155579d, ms1VarM140726n, this.f155582g, ms1VarM136574r)) {
                this.f155580e.setVisibility(0);
                zk0 zk0Var = this.f155580e;
                on1 on1Var = new on1(zk0Var, c22892zgM138915a, new so0(), new on1.RunnableC22198a(zk0Var));
                Context context = this.f155576a;
                zk0 zk0Var2 = this.f155580e;
                ms1 ms1VarM140726n2 = c22447sh.m140726n();
                int i3 = a92.f149838b;
                Intrinsics.m151744j(context, "context");
                Intrinsics.m151744j(contentView, "contentView");
                if (zk0Var2 != null && zk0Var2.indexOfChild(contentView) == -1) {
                    RelativeLayout.LayoutParams layoutParamsM137692a = C21845j7.m137692a(context, ms1VarM140726n2);
                    zk0Var2.setVisibility(0);
                    contentView.setVisibility(0);
                    zk0Var2.addView(contentView, layoutParamsM137692a);
                    w92.m142368a(contentView, on1Var);
                }
                c22892zgM138915a.m134131a(mapM138918a);
                showEventListener.mo136180a();
                return;
            }
        }
        showEventListener.mo136181a(C22485t6.m140994b());
    }

    /* JADX INFO: renamed from: a */
    public final void m138914a(@NotNull ms1 configurationSizeInfo, @NotNull String htmlResponse, @NotNull s62 videoEventController, @NotNull uo1<mn1> creationListener) throws rb2 {
        Intrinsics.m151744j(configurationSizeInfo, "configurationSizeInfo");
        Intrinsics.m151744j(htmlResponse, "htmlResponse");
        Intrinsics.m151744j(videoEventController, "videoEventController");
        Intrinsics.m151744j(creationListener, "creationListener");
        C22447sh c22447shM141080a = this.f155585j.m141080a(this.f155579d, configurationSizeInfo);
        this.f155583h.getClass();
        boolean zM138334a = kx0.m138334a(htmlResponse);
        C21277ah c21277ah = this.f155586k;
        Context context = this.f155576a;
        C21976l7<String> adResponse = this.f155579d;
        C21645g3 adConfiguration = this.f155578c;
        zk0 adView = this.f155580e;
        InterfaceC22318qh bannerShowEventListener = this.f155581f;
        c21277ah.getClass();
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adView, "adView");
        Intrinsics.m151744j(bannerShowEventListener, "bannerShowEventListener");
        C22892zg c22892zg = new C22892zg(context, adResponse, adConfiguration, adView, bannerShowEventListener, new so0());
        dg0 dg0VarM134135j = c22892zg.m134135j();
        Context context2 = this.f155576a;
        lo1 lo1Var = this.f155577b;
        C21645g3 c21645g3 = this.f155578c;
        C22080b c22080b = new C22080b(context2, lo1Var, c21645g3, this.f155579d, this, c22892zg, creationListener, new qc0(context2, c21645g3));
        this.f155584i.getClass();
        tc0 tc0VarMo138221a = (zM138334a ? new px0() : new C21933ki()).mo138221a(c22447shM141080a, c22080b, videoEventController, dg0VarM134135j);
        this.f155587l = new C22079a(c22892zg, tc0VarMo138221a, c22080b);
        tc0VarMo138221a.mo137785a(htmlResponse);
    }
}
