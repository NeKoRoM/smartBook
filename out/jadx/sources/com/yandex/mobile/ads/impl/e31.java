package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class e31 extends t31 implements ht1 {

    /* JADX INFO: renamed from: N */
    @NotNull
    private final d31 f151811N;

    /* JADX INFO: renamed from: O */
    @NotNull
    private final hf0 f151812O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e31(@NotNull Context context, @NotNull d31 nativeCompositeAd, @NotNull hf0 imageProvider, @NotNull C21612fj binderConfiguration, @NotNull a01 nativeAdControllers) {
        super(context, binderConfiguration, nativeAdControllers);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(nativeCompositeAd, "nativeCompositeAd");
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(binderConfiguration, "binderConfiguration");
        Intrinsics.m151744j(nativeAdControllers, "nativeAdControllers");
        this.f151811N = nativeCompositeAd;
        this.f151812O = imageProvider;
        m140955a(m135676a(binderConfiguration.m136195d().m140586a()));
    }

    /* JADX INFO: renamed from: a */
    private final r21 m135676a(C21645g3 c21645g3) {
        r21 r21Var = new r21(c21645g3, p41.f156589e.m139742a(), m140959e(), m140952a(), new p21(), null);
        r21Var.m140224a(z21.f161762c);
        return r21Var;
    }

    @Override // com.yandex.mobile.ads.impl.ht1
    /* JADX INFO: renamed from: a */
    public final void mo135677a(@NotNull e21 viewProvider) throws y01 {
        Intrinsics.m151744j(viewProvider, "viewProvider");
        View viewM135648d = viewProvider.m135648d();
        l21 l21Var = new l21(viewProvider);
        hf0 hf0Var = this.f151812O;
        InterfaceC22567um.f159292a.getClass();
        m140953a(viewM135648d, hf0Var, l21Var, InterfaceC22567um.a.m141478a());
    }

    @Override // com.yandex.mobile.ads.impl.ht1
    /* JADX INFO: renamed from: a */
    public final void mo135678a(@NotNull e21 viewBinder, @NotNull C22077mm clickConnector) throws y01 {
        Intrinsics.m151744j(viewBinder, "viewBinder");
        Intrinsics.m151744j(clickConnector, "clickConnector");
        View viewM135648d = viewBinder.m135648d();
        l21 l21Var = new l21(viewBinder);
        hf0 hf0Var = this.f151812O;
        InterfaceC22567um.f159292a.getClass();
        m140954a(viewM135648d, hf0Var, l21Var, InterfaceC22567um.a.m141478a(), clickConnector);
    }

    @Override // com.yandex.mobile.ads.impl.t31, com.yandex.mobile.ads.impl.k11
    /* JADX INFO: renamed from: a */
    public final void mo135211a(@Nullable InterfaceC21624fr interfaceC21624fr) {
        this.f151811N.mo135211a(interfaceC21624fr);
    }

    @Override // com.yandex.mobile.ads.impl.k11
    /* JADX INFO: renamed from: a */
    public final void mo135212a(@NotNull InterfaceC21748hr listener) {
        Intrinsics.m151744j(listener, "listener");
        this.f151811N.mo135212a(listener);
    }

    @Override // com.yandex.mobile.ads.impl.k11
    /* JADX INFO: renamed from: b */
    public final void mo135215b(@NotNull e21 viewProvider) throws y01 {
        Intrinsics.m151744j(viewProvider, "viewProvider");
        this.f151811N.mo135215b(viewProvider);
    }

    @Override // com.yandex.mobile.ads.impl.k11
    /* JADX INFO: renamed from: b */
    public final void mo135216b(@NotNull e21 viewProvider, @NotNull C22077mm clickConnector) throws y01 {
        Intrinsics.m151744j(viewProvider, "viewProvider");
        Intrinsics.m151744j(clickConnector, "clickConnector");
        this.f151811N.mo135216b(viewProvider, clickConnector);
    }

    @Override // com.yandex.mobile.ads.impl.ht1
    /* JADX INFO: renamed from: b */
    public final void mo135679b(@Nullable InterfaceC21624fr interfaceC21624fr) {
        super.mo135211a(interfaceC21624fr);
    }

    @Override // com.yandex.mobile.ads.impl.k11
    /* JADX INFO: renamed from: b */
    public final void mo135217b(@NotNull InterfaceC21748hr listener) {
        Intrinsics.m151744j(listener, "listener");
        this.f151811N.mo135217b(listener);
    }

    @Override // com.yandex.mobile.ads.impl.ht1
    @NotNull
    /* JADX INFO: renamed from: d */
    public final ArrayList mo135680d() {
        return new ArrayList(this.f151811N.m135219e());
    }

    @Override // com.yandex.mobile.ads.impl.k11
    @NotNull
    public final C21563er getAdAssets() {
        return this.f151811N.getAdAssets();
    }

    @Override // com.yandex.mobile.ads.impl.k11
    @NotNull
    public final tk1 getAdType() {
        return this.f151811N.getAdType();
    }

    @Override // com.yandex.mobile.ads.impl.k11
    @Nullable
    public final String getInfo() {
        return this.f151811N.getInfo();
    }

    @Override // com.yandex.mobile.ads.impl.t31, com.yandex.mobile.ads.impl.k11
    @NotNull
    public final C22018lr getNativeAdVideoController() {
        return super.getNativeAdVideoController();
    }

    @Override // com.yandex.mobile.ads.impl.t31, com.yandex.mobile.ads.impl.k11
    public final void loadImages() {
        this.f151811N.loadImages();
    }
}
