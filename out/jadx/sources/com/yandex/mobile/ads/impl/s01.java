package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public abstract class s01 extends t31 implements k11 {

    /* JADX INFO: renamed from: N */
    @NotNull
    private final g11 f158161N;

    /* JADX INFO: renamed from: O */
    @NotNull
    private hf0 f158162O;

    /* JADX INFO: renamed from: P */
    @NotNull
    private final r21 f158163P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s01(@NotNull Context context, @NotNull fz0 nativeAd, @NotNull g11 nativeAdManager, @NotNull hf0 imageProvider, @NotNull C21612fj binderConfiguration, @NotNull a01 nativeAdControllers) {
        super(context, binderConfiguration, nativeAdControllers);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(nativeAd, "nativeAd");
        Intrinsics.m151744j(nativeAdManager, "nativeAdManager");
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(binderConfiguration, "binderConfiguration");
        Intrinsics.m151744j(nativeAdControllers, "nativeAdControllers");
        this.f158161N = nativeAdManager;
        this.f158162O = imageProvider;
        r21 r21VarM140593a = m140593a(nativeAd, binderConfiguration.m136195d().m140586a());
        this.f158163P = r21VarM140593a;
        m140955a(r21VarM140593a);
    }

    /* JADX INFO: renamed from: a */
    private final r21 m140593a(fz0 fz0Var, C21645g3 c21645g3) {
        tk1 tk1VarM136496g = fz0Var.m136496g();
        return new r21(c21645g3, tk1VarM136496g.m141125a(), m140959e(), m140952a(), new hs1(fz0Var, new rk1(), new C22876z6(), new C22902zo()), null);
    }

    @Override // com.yandex.mobile.ads.impl.k11
    /* JADX INFO: renamed from: a */
    public final void mo135212a(@NotNull InterfaceC21748hr listener) {
        Intrinsics.m151744j(listener, "listener");
        this.f158161N.m136525b(listener);
    }

    @Override // com.yandex.mobile.ads.impl.k11
    /* JADX INFO: renamed from: b */
    public final void mo135215b(@NotNull e21 viewProvider) throws y01 {
        Intrinsics.m151744j(viewProvider, "viewProvider");
        this.f158163P.m140224a(viewProvider.m135649e());
        View viewM135648d = viewProvider.m135648d();
        l21 l21Var = new l21(viewProvider);
        hf0 hf0Var = this.f158162O;
        InterfaceC22567um.f159292a.getClass();
        m140953a(viewM135648d, hf0Var, l21Var, InterfaceC22567um.a.m141478a());
    }

    @Override // com.yandex.mobile.ads.impl.k11
    /* JADX INFO: renamed from: b */
    public final void mo135216b(@NotNull e21 viewProvider, @NotNull C22077mm clickConnector) throws y01 {
        Intrinsics.m151744j(viewProvider, "viewProvider");
        Intrinsics.m151744j(clickConnector, "clickConnector");
        View viewM135648d = viewProvider.m135648d();
        l21 l21Var = new l21(viewProvider);
        hf0 hf0Var = this.f158162O;
        InterfaceC22567um.f159292a.getClass();
        m140954a(viewM135648d, hf0Var, l21Var, InterfaceC22567um.a.m141478a(), clickConnector);
    }

    @Override // com.yandex.mobile.ads.impl.k11
    /* JADX INFO: renamed from: b */
    public final void mo135217b(@NotNull InterfaceC21748hr listener) {
        Intrinsics.m151744j(listener, "listener");
        this.f158161N.m136523a(listener);
    }

    @Override // com.yandex.mobile.ads.impl.k11
    @NotNull
    public final C21563er getAdAssets() {
        return this.f158161N.m136522a();
    }

    @Override // com.yandex.mobile.ads.impl.k11
    @NotNull
    public final tk1 getAdType() {
        return this.f158161N.m136524b();
    }

    @Override // com.yandex.mobile.ads.impl.k11
    @Nullable
    public final String getInfo() {
        return this.f158161N.m136526c();
    }

    @Override // com.yandex.mobile.ads.impl.t31, com.yandex.mobile.ads.impl.k11
    @NotNull
    public final C22018lr getNativeAdVideoController() {
        return super.getNativeAdVideoController();
    }

    @Override // com.yandex.mobile.ads.impl.t31, com.yandex.mobile.ads.impl.k11
    public final void loadImages() {
        this.f158161N.m136527d();
    }
}
