package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;
import com.yandex.mobile.ads.nativeads.C22918c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class t31 {

    /* JADX INFO: renamed from: A */
    @NotNull
    private final nz1 f158577A;

    /* JADX INFO: renamed from: B */
    @NotNull
    private final x61 f158578B;

    /* JADX INFO: renamed from: C */
    @NotNull
    private final k01 f158579C;

    /* JADX INFO: renamed from: D */
    @NotNull
    private final String f158580D;

    /* JADX INFO: renamed from: E */
    @NotNull
    private final dy0 f158581E;

    /* JADX INFO: renamed from: F */
    @NotNull
    private final hz1 f158582F;

    /* JADX INFO: renamed from: G */
    @NotNull
    private final C21238a3 f158583G;

    /* JADX INFO: renamed from: H */
    @NotNull
    private final C22453sm f158584H;

    /* JADX INFO: renamed from: I */
    @NotNull
    private final C22440se f158585I;

    /* JADX INFO: renamed from: J */
    @Nullable
    private a21 f158586J;

    /* JADX INFO: renamed from: K */
    @NotNull
    private final ib1.InterfaceC21783b f158587K;

    /* JADX INFO: renamed from: L */
    @NotNull
    private final List<d00> f158588L;

    /* JADX INFO: renamed from: M */
    @NotNull
    private final c41 f158589M;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f158590a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final a01 f158591b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final o61 f158592c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final a51 f158593d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final q61 f158594e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final n01 f158595f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final C21645g3 f158596g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final C21976l7<?> f158597h;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final s11 f158598i;

    /* JADX INFO: renamed from: j */
    @Nullable
    private final er1 f158599j;

    /* JADX INFO: renamed from: k */
    @NotNull
    private final n31 f158600k;

    /* JADX INFO: renamed from: l */
    @NotNull
    private final C22018lr f158601l;

    /* JADX INFO: renamed from: m */
    @NotNull
    private final dx1 f158602m;

    /* JADX INFO: renamed from: n */
    @NotNull
    private final dg0 f158603n;

    /* JADX INFO: renamed from: o */
    @NotNull
    private final C22697wj f158604o;

    /* JADX INFO: renamed from: p */
    @NotNull
    private final b21 f158605p;

    /* JADX INFO: renamed from: q */
    @NotNull
    private final ws0 f158606q;

    /* JADX INFO: renamed from: r */
    @NotNull
    private final C22827ye f158607r;

    /* JADX INFO: renamed from: s */
    @NotNull
    private final hg0 f158608s;

    /* JADX INFO: renamed from: t */
    @NotNull
    private final ki1 f158609t;

    /* JADX INFO: renamed from: u */
    @NotNull
    private final C22073mj f158610u;

    /* JADX INFO: renamed from: v */
    @NotNull
    private final r30 f158611v;

    /* JADX INFO: renamed from: w */
    @NotNull
    private final hz0 f158612w;

    /* JADX INFO: renamed from: x */
    @NotNull
    private final uh1 f158613x;

    /* JADX INFO: renamed from: y */
    @NotNull
    private final s30 f158614y;

    /* JADX INFO: renamed from: z */
    @NotNull
    private final C21794if f158615z;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.t31$a */
    private final class C22479a implements ib1.InterfaceC21783b {
        public C22479a() {
        }

        @Override // com.yandex.mobile.ads.impl.ib1.InterfaceC21783b
        /* JADX INFO: renamed from: a */
        public final void mo133884a(@NotNull fb1 phoneState) {
            Intrinsics.m151744j(phoneState, "phoneState");
            boolean z2 = !t31.this.m140960f().mo133838b();
            Objects.toString(phoneState);
            C22479a.class.toString();
            dl0.m135499d(new Object[0]);
            t31.this.f158581E.m135605a(phoneState, z2);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.t31$b */
    /* JADX INFO: loaded from: classes5.dex */
    private final class C22480b implements cz1 {
        public C22480b() {
        }

        @Override // com.yandex.mobile.ads.impl.cz1
        @NotNull
        /* JADX INFO: renamed from: a */
        public final c22 mo134139a(int i3) {
            return t31.this.m140960f().mo133837b(t31.this.f158590a, i3);
        }

        @Override // com.yandex.mobile.ads.impl.cz1
        @NotNull
        /* JADX INFO: renamed from: b */
        public final c22 mo134140b(int i3) {
            return t31.this.m140960f().mo133834a(t31.this.f158590a, i3);
        }
    }

    public /* synthetic */ t31(Context context, C21612fj c21612fj, a01 a01Var) {
        o61 o61VarM136199h = c21612fj.m136199h();
        a51 a51VarM136198g = c21612fj.m136198g();
        q61 q61VarM136200i = c21612fj.m136200i();
        rz0 rz0VarM136195d = c21612fj.m136195d();
        lo1 lo1VarM136201j = c21612fj.m136201j();
        n01 n01VarM136196e = c21612fj.m136196e();
        l31 l31VarM136194c = c21612fj.m136194c();
        InterfaceC22115n9 interfaceC22115n9M136193b = c21612fj.m136193b();
        fz0 fz0VarM136197f = c21612fj.m136197f();
        EnumC22231p8 enumC22231p8M136192a = c21612fj.m136192a();
        C21645g3 c21645g3M140586a = rz0VarM136195d.m140586a();
        EnumC21747hq enumC21747hqM136554b = c21645g3M140586a.m136554b();
        C21976l7<?> c21976l7M140587b = rz0VarM136195d.m140587b();
        s11 s11VarM140588c = rz0VarM136195d.m140588c();
        List<C22061me<?>> listM139975b = q61VarM136200i.m139975b();
        String strM139974a = q61VarM136200i.m139974a();
        er1 er1VarM140602h = s11VarM140588c.m140602h();
        n31 n31Var = new n31();
        C22018lr c22018lr = new C22018lr(n31Var);
        dx1 dx1Var = new dx1();
        dg0 dg0Var = new dg0();
        y71 y71Var = new y71();
        ib1 ib1VarM137412a = ib1.f153703g.m137412a(context);
        mi1 mi1Var = new mi1();
        C22697wj c22697wj = new C22697wj();
        fg0 fg0Var = new fg0();
        InterfaceC22351r4 interfaceC22351r4M139006a = n01VarM136196e.m139006a();
        int i3 = b21.f150184d;
        b21 b21VarM134173a = b21.C21307a.m134173a();
        ws0 ws0Var = new ws0(context, c21645g3M140586a);
        j21 j21Var = new j21(a51VarM136198g);
        C22295q6 c22295q6 = new C22295q6(context, j21Var, interfaceC22115n9M136193b);
        C22827ye c22827ye = new C22827ye(listM139975b);
        d41 d41Var = new d41(c22827ye);
        hg0 hg0Var = new hg0(context, c21976l7M140587b, c21645g3M140586a, q61VarM136200i.m139976c());
        ki1 ki1Var = new ki1(listM139975b);
        C22073mj c22073mj = new C22073mj(interfaceC22351r4M139006a, enumC21747hqM136554b, c21976l7M140587b, strM139974a, c21645g3M140586a.m136573q().mo138625b());
        r30 r30Var = new r30(context, c21645g3M140586a, interfaceC22351r4M139006a, enumC21747hqM136554b, c21976l7M140587b, strM139974a);
        hz0 hz0Var = new hz0(context, c21645g3M140586a, interfaceC22351r4M139006a, enumC21747hqM136554b, strM139974a);
        uh1 uh1Var = new uh1(context, c21645g3M140586a, interfaceC22351r4M139006a, enumC21747hqM136554b, c21976l7M140587b, strM139974a);
        s30 s30Var = new s30(listM139975b);
        C21794if c21794if = new C21794if(listM139975b);
        u01 u01Var = new u01(strM139974a);
        this(context, c21612fj, a01Var, o61VarM136199h, a51VarM136198g, q61VarM136200i, rz0VarM136195d, lo1VarM136201j, n01VarM136196e, l31VarM136194c, interfaceC22115n9M136193b, fz0VarM136197f, enumC22231p8M136192a, c21645g3M140586a, enumC21747hqM136554b, c21976l7M140587b, s11VarM140588c, listM139975b, er1VarM140602h, n31Var, c22018lr, dx1Var, dg0Var, y71Var, ib1VarM137412a, mi1Var, c22697wj, fg0Var, interfaceC22351r4M139006a, b21VarM134173a, ws0Var, j21Var, c22295q6, c22827ye, d41Var, hg0Var, ki1Var, c22073mj, r30Var, hz0Var, uh1Var, s30Var, c21794if, u01Var, new C22040m4(u01Var), new nz1(), new x61(c21645g3M140586a, c21976l7M140587b, listM139975b, fz0VarM136197f != null ? fz0VarM136197f.m136494e() : null));
    }

    @JvmOverloads
    public t31(@NotNull Context context, @NotNull C21612fj binderConfiguration, @NotNull a01 nativeAdControllers, @NotNull o61 renderer, @NotNull a51 nativeAdValidator, @NotNull q61 nativeVisualBlock, @NotNull rz0 nativeAdBlock, @NotNull lo1 sdkEnvironmentModule, @NotNull n01 nativeAdFactoriesProvider, @NotNull l31 forceImpressionConfigurator, @NotNull InterfaceC22115n9 adViewRenderingValidator, @Nullable fz0 fz0Var, @NotNull EnumC22231p8 adStructureType, @NotNull C21645g3 adConfiguration, @NotNull EnumC21747hq adType, @NotNull C21976l7 adResponse, @NotNull s11 nativeAdResponse, @NotNull List assets, @Nullable er1 er1Var, @NotNull n31 nativeForcePauseObserver, @NotNull C22018lr nativeAdVideoController, @NotNull dx1 targetUrlHandlerProvider, @NotNull dg0 impressionEventsObservable, @NotNull y71 noticeTrackingManagerProvider, @NotNull ib1 phoneStateTracker, @NotNull li1 renderedTimer, @NotNull C22697wj boundAssetsProvider, @NotNull fg0 impressionManagerCreator, @NotNull InterfaceC22351r4 infoReportDataProviderFactory, @NotNull b21 bindingManager, @NotNull ws0 mediaViewRenderController, @NotNull j21 nativeAdVisibilityValidator, @NotNull C22295q6 adRenderingValidator, @NotNull C22827ye assetValueProvider, @NotNull d41 nativeMediaContentFactory, @NotNull hg0 impressionReporter, @NotNull ki1 renderedAssetsProvider, @NotNull C22073mj bindingFailureReporter, @NotNull r30 expectedViewMissingReporter, @NotNull hz0 nativeAdAssetNamesReporter, @NotNull uh1 rebindAdReporter, @NotNull s30 expectedViewsAssetProvider, @NotNull C21794if assetsRenderedReportParameterProvider, @NotNull u01 adIdProvider, @NotNull C22040m4 adIdStorageManager, @NotNull nz1 trackingTrigger, @NotNull x61 needLoadChecker) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(binderConfiguration, "binderConfiguration");
        Intrinsics.m151744j(nativeAdControllers, "nativeAdControllers");
        Intrinsics.m151744j(renderer, "renderer");
        Intrinsics.m151744j(nativeAdValidator, "nativeAdValidator");
        Intrinsics.m151744j(nativeVisualBlock, "nativeVisualBlock");
        Intrinsics.m151744j(nativeAdBlock, "nativeAdBlock");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(nativeAdFactoriesProvider, "nativeAdFactoriesProvider");
        Intrinsics.m151744j(forceImpressionConfigurator, "forceImpressionConfigurator");
        Intrinsics.m151744j(adViewRenderingValidator, "adViewRenderingValidator");
        Intrinsics.m151744j(adStructureType, "adStructureType");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adType, "adType");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(nativeAdResponse, "nativeAdResponse");
        Intrinsics.m151744j(assets, "assets");
        Intrinsics.m151744j(nativeForcePauseObserver, "nativeForcePauseObserver");
        Intrinsics.m151744j(nativeAdVideoController, "nativeAdVideoController");
        Intrinsics.m151744j(targetUrlHandlerProvider, "targetUrlHandlerProvider");
        Intrinsics.m151744j(impressionEventsObservable, "impressionEventsObservable");
        Intrinsics.m151744j(noticeTrackingManagerProvider, "noticeTrackingManagerProvider");
        Intrinsics.m151744j(phoneStateTracker, "phoneStateTracker");
        Intrinsics.m151744j(renderedTimer, "renderedTimer");
        Intrinsics.m151744j(boundAssetsProvider, "boundAssetsProvider");
        Intrinsics.m151744j(impressionManagerCreator, "impressionManagerCreator");
        Intrinsics.m151744j(infoReportDataProviderFactory, "infoReportDataProviderFactory");
        Intrinsics.m151744j(bindingManager, "bindingManager");
        Intrinsics.m151744j(mediaViewRenderController, "mediaViewRenderController");
        Intrinsics.m151744j(nativeAdVisibilityValidator, "nativeAdVisibilityValidator");
        Intrinsics.m151744j(adRenderingValidator, "adRenderingValidator");
        Intrinsics.m151744j(assetValueProvider, "assetValueProvider");
        Intrinsics.m151744j(nativeMediaContentFactory, "nativeMediaContentFactory");
        Intrinsics.m151744j(impressionReporter, "impressionReporter");
        Intrinsics.m151744j(renderedAssetsProvider, "renderedAssetsProvider");
        Intrinsics.m151744j(bindingFailureReporter, "bindingFailureReporter");
        Intrinsics.m151744j(expectedViewMissingReporter, "expectedViewMissingReporter");
        Intrinsics.m151744j(nativeAdAssetNamesReporter, "nativeAdAssetNamesReporter");
        Intrinsics.m151744j(rebindAdReporter, "rebindAdReporter");
        Intrinsics.m151744j(expectedViewsAssetProvider, "expectedViewsAssetProvider");
        Intrinsics.m151744j(assetsRenderedReportParameterProvider, "assetsRenderedReportParameterProvider");
        Intrinsics.m151744j(adIdProvider, "adIdProvider");
        Intrinsics.m151744j(adIdStorageManager, "adIdStorageManager");
        Intrinsics.m151744j(trackingTrigger, "trackingTrigger");
        Intrinsics.m151744j(needLoadChecker, "needLoadChecker");
        this.f158590a = context;
        this.f158591b = nativeAdControllers;
        this.f158592c = renderer;
        this.f158593d = nativeAdValidator;
        this.f158594e = nativeVisualBlock;
        this.f158595f = nativeAdFactoriesProvider;
        this.f158596g = adConfiguration;
        this.f158597h = adResponse;
        this.f158598i = nativeAdResponse;
        this.f158599j = er1Var;
        this.f158600k = nativeForcePauseObserver;
        this.f158601l = nativeAdVideoController;
        this.f158602m = targetUrlHandlerProvider;
        this.f158603n = impressionEventsObservable;
        this.f158604o = boundAssetsProvider;
        this.f158605p = bindingManager;
        this.f158606q = mediaViewRenderController;
        this.f158607r = assetValueProvider;
        this.f158608s = impressionReporter;
        this.f158609t = renderedAssetsProvider;
        this.f158610u = bindingFailureReporter;
        this.f158611v = expectedViewMissingReporter;
        this.f158612w = nativeAdAssetNamesReporter;
        this.f158613x = rebindAdReporter;
        this.f158614y = expectedViewsAssetProvider;
        this.f158615z = assetsRenderedReportParameterProvider;
        this.f158577A = trackingTrigger;
        this.f158578B = needLoadChecker;
        k01 k01VarMo134618a = nativeAdFactoriesProvider.m139007b().mo134618a(context, adResponse, adConfiguration);
        this.f158579C = k01VarMo134618a;
        String strM137711a = C21850j9.m137711a(this);
        this.f158580D = strM137711a;
        this.f158587K = new C22479a();
        C22480b c22480b = new C22480b();
        this.f158588L = nativeAdResponse.m140597c();
        this.f158589M = nativeMediaContentFactory.m135225a();
        impressionManagerCreator.getClass();
        eg0 eg0VarM136172a = fg0.m136172a(context, k01VarMo134618a, impressionReporter, adIdStorageManager, impressionEventsObservable);
        List<kr1> listM139978e = nativeVisualBlock.m139978e();
        eg0VarM136172a.m135789a(listM139978e, nativeVisualBlock.m139976c());
        C21238a3 c21238a3 = new C21238a3(context, sdkEnvironmentModule, adResponse, adConfiguration, k01VarMo134618a, targetUrlHandlerProvider);
        this.f158583G = c21238a3;
        this.f158584H = new C22453sm(c21238a3, renderedTimer, impressionEventsObservable);
        dy0 dy0VarM143101a = noticeTrackingManagerProvider.m143101a(context, adConfiguration, impressionReporter, c22480b, strM137711a, adStructureType);
        this.f158581E = dy0VarM143101a;
        forceImpressionConfigurator.mo134251a(impressionEventsObservable);
        impressionEventsObservable.m135448a(new v71(dy0VarM143101a));
        hz1 hz1VarMo137631a = nativeAdFactoriesProvider.m139010e().mo137631a(dy0VarM143101a, new ii1(context, adRenderingValidator, adResponse, adConfiguration, adStructureType, adIdStorageManager, impressionEventsObservable, renderedTimer, nativeVisualBlock.m139977d()), new pg0(nativeAdValidator, listM139978e), phoneStateTracker);
        this.f158582F = hz1VarMo137631a;
        hz1VarMo137631a.mo137135a(impressionEventsObservable);
        hz1VarMo137631a.mo137136a((C21976l7<?>) adResponse, listM139978e);
        this.f158585I = new C22440se(assets, c21238a3, renderedTimer, impressionEventsObservable, fz0Var != null ? fz0Var.m136494e() : null);
    }

    /* JADX INFO: renamed from: a */
    private final void m140949a(a21 viewAdapter) throws y01 {
        viewAdapter.m133693a();
        this.f158613x.m141417a();
        this.f158604o.getClass();
        Intrinsics.m151744j(viewAdapter, "viewAdapter");
        Map<String, InterfaceC22126ne<?>> mapM133695c = viewAdapter.m133695c();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, InterfaceC22126ne<?>> entry : mapM133695c.entrySet()) {
            InterfaceC22126ne<?> value = entry.getValue();
            if (value != null && value.mo137573b()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((Map.Entry) it.next()).getKey());
        }
        this.f158612w.m137130a(arrayList, dj1.EnumC21483b.f151534H);
        ArrayList arrayListM140607a = this.f158614y.m140607a(viewAdapter);
        if (!arrayListM140607a.isEmpty()) {
            this.f158611v.m140230a(arrayListM140607a);
        }
        this.f158586J = viewAdapter;
        this.f158615z.m137436a(viewAdapter);
        this.f158593d.mo133836a(viewAdapter);
        ek1 ek1VarMo133835a = this.f158593d.mo133835a();
        if (ek1VarMo133835a.m135857a()) {
            this.f158592c.mo135988a(viewAdapter);
            m140951b(viewAdapter);
            return;
        }
        String strM135858b = ek1VarMo133835a.m135858b();
        this.f158610u.m138898a(strM135858b);
        StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
        throw new y01(C22666w0.m142272a(new Object[0], 0, "Resource for required view " + strM135858b + " is not present", "format(...)"));
    }

    /* JADX INFO: renamed from: b */
    private final void m140951b(a21 a21Var) throws y01 {
        this.f158592c.mo135989a(a21Var, this.f158584H);
        if (this.f158578B.m142670a()) {
            loadImages();
        }
        this.f158612w.m137130a(this.f158609t.m138229a(a21Var), dj1.EnumC21483b.f151535I);
        dl0.m135499d(new Object[0]);
        m140963i();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final s11 m140952a() {
        return this.f158598i;
    }

    /* JADX INFO: renamed from: a */
    public final void m140953a(@NotNull View nativeAdView, @NotNull hf0 imageProvider, @NotNull l21 nativeAdWeakViewHolder, @NotNull InterfaceC22567um clickListenerFactory) throws y01 {
        Intrinsics.m151744j(nativeAdView, "nativeAdView");
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(nativeAdWeakViewHolder, "nativeAdWeakViewHolder");
        Intrinsics.m151744j(clickListenerFactory, "clickListenerFactory");
        t31 t31VarM134170a = this.f158605p.m134170a(nativeAdView);
        if (Intrinsics.m151739e(this, t31VarM134170a)) {
            return;
        }
        if (t31VarM134170a != null) {
            t31VarM134170a.m140962h();
        }
        if (this.f158605p.m134172a(this)) {
            m140962h();
        }
        this.f158605p.m134171a(nativeAdView, this);
        m140949a(new a21(nativeAdWeakViewHolder, this.f158596g, imageProvider, this.f158603n, clickListenerFactory, this.f158595f, this.f158607r, this.f158589M, this.f158600k, this.f158594e, this.f158591b, this.f158606q, this.f158599j));
        this.f158577A.m139295a(nativeAdView, new u31(this));
    }

    /* JADX INFO: renamed from: a */
    public final void m140954a(@NotNull View nativeAdView, @NotNull hf0 imageProvider, @NotNull l21 nativeAdWeakViewHolder, @NotNull InterfaceC22567um clickListenerFactory, @NotNull C22077mm clickConnector) throws y01 {
        Intrinsics.m151744j(nativeAdView, "nativeAdView");
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(nativeAdWeakViewHolder, "nativeAdWeakViewHolder");
        Intrinsics.m151744j(clickListenerFactory, "clickListenerFactory");
        Intrinsics.m151744j(clickConnector, "clickConnector");
        int i3 = b21.f150184d;
        b21 b21VarM134173a = b21.C21307a.m134173a();
        t31 t31VarM134170a = b21VarM134173a.m134170a(nativeAdView);
        if (Intrinsics.m151739e(this, t31VarM134170a)) {
            return;
        }
        if (t31VarM134170a != null) {
            t31VarM134170a.m140962h();
        }
        if (b21VarM134173a.m134172a(this)) {
            m140962h();
        }
        b21VarM134173a.m134171a(nativeAdView, this);
        a21 a21Var = new a21(nativeAdWeakViewHolder, this.f158596g, imageProvider, this.f158603n, clickListenerFactory, this.f158595f, this.f158607r, this.f158589M, this.f158600k, this.f158594e, this.f158591b, this.f158606q, this.f158599j);
        a21Var.m133693a();
        this.f158586J = a21Var;
        this.f158615z.m137436a(a21Var);
        this.f158593d.mo133836a(a21Var);
        this.f158592c.mo135988a(a21Var);
        clickConnector.m138910a(this.f158585I.m140701a(clickListenerFactory, a21Var));
        m140951b(a21Var);
        this.f158577A.m139295a(nativeAdView, new u31(this));
    }

    /* JADX INFO: renamed from: a */
    public void mo135211a(@Nullable InterfaceC21624fr interfaceC21624fr) {
        this.f158579C.m137890a(interfaceC21624fr);
    }

    /* JADX INFO: renamed from: a */
    public final void m140955a(@NotNull r21 reportParameterManager) {
        Intrinsics.m151744j(reportParameterManager, "reportParameterManager");
        this.f158583G.m133704a(reportParameterManager);
        this.f158608s.m136996a(reportParameterManager);
        this.f158579C.m137891a(reportParameterManager);
        this.f158582F.mo137134a(new i41(reportParameterManager, this.f158615z));
        this.f158610u.m138897a(reportParameterManager);
        this.f158611v.m140229a(reportParameterManager);
        this.f158612w.m137129a(reportParameterManager);
        this.f158613x.m141418a(reportParameterManager);
    }

    /* JADX INFO: renamed from: a */
    public final void m140956a(@Nullable C22918c c22918c) {
        this.f158602m.m135594a(c22918c);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final c41 m140957b() {
        return this.f158589M;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final List<d00> m140958c() {
        return this.f158588L;
    }

    public final void destroy() {
        a21 a21Var = this.f158586J;
        if (a21Var != null) {
            a21Var.m133694b();
        }
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    protected final C21976l7<?> m140959e() {
        return this.f158597h;
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final a51 m140960f() {
        return this.f158593d;
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final q61 m140961g() {
        return this.f158594e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NotNull
    public C22018lr getNativeAdVideoController() {
        return this.f158601l;
    }

    /* JADX INFO: renamed from: h */
    public final void m140962h() {
        m140964j();
        this.f158577A.m139294a(this.f158590a);
        a21 a21Var = this.f158586J;
        if (a21Var != null) {
            this.f158592c.mo135988a(a21Var);
            this.f158582F.mo137133a(a21Var);
            this.f158615z.m137436a(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    /* JADX INFO: renamed from: i */
    public final void m140963i() {
        boolean z2;
        View viewM133697e;
        a21 a21Var = this.f158586J;
        if (a21Var != null && (viewM133697e = a21Var.m133697e()) != null) {
            z2 = viewM133697e.isAttachedToWindow();
        }
        dl0.m135499d(new Object[0]);
        if (z2) {
            this.f158582F.mo137132a(this.f158590a, this.f158587K, this.f158586J);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m140964j() {
        dl0.m135499d(new Object[0]);
        this.f158582F.mo137131a(this.f158590a, this.f158587K);
    }

    public abstract void loadImages();
}
