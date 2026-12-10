package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.nativeads.C22918c;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class d31 implements k11 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final List<k11> f151283a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final k11 f151284b;

    public d31(@NotNull ArrayList nativePrivates) {
        Intrinsics.m151744j(nativePrivates, "nativePrivates");
        this.f151283a = nativePrivates;
        this.f151284b = nativePrivates.isEmpty() ? null : (k11) nativePrivates.get(0);
    }

    @Override // com.yandex.mobile.ads.impl.k11
    @Nullable
    /* JADX INFO: renamed from: a */
    public final s11 mo135210a() {
        k11 k11Var = this.f151284b;
        if (k11Var != null) {
            return k11Var.mo135210a();
        }
        return null;
    }

    @Override // com.yandex.mobile.ads.impl.k11
    /* JADX INFO: renamed from: a */
    public final void mo135211a(@Nullable InterfaceC21624fr interfaceC21624fr) {
        k11 k11Var = this.f151284b;
        if (k11Var != null) {
            k11Var.mo135211a(interfaceC21624fr);
        }
    }

    @Override // com.yandex.mobile.ads.impl.k11
    /* JADX INFO: renamed from: a */
    public final void mo135212a(@NotNull InterfaceC21748hr listener) {
        Intrinsics.m151744j(listener, "listener");
        k11 k11Var = this.f151284b;
        if (k11Var != null) {
            k11Var.mo135212a(listener);
        }
    }

    @Override // com.yandex.mobile.ads.impl.k11
    /* JADX INFO: renamed from: a */
    public final void mo135213a(@Nullable C22918c c22918c) {
        k11 k11Var = this.f151284b;
        if (k11Var != null) {
            k11Var.mo135213a(c22918c);
        }
    }

    @Override // com.yandex.mobile.ads.impl.k11
    @NotNull
    /* JADX INFO: renamed from: b */
    public final c41 mo135214b() {
        c41 c41VarMo135214b;
        k11 k11Var = this.f151284b;
        return (k11Var == null || (c41VarMo135214b = k11Var.mo135214b()) == null) ? new c41(null, null) : c41VarMo135214b;
    }

    @Override // com.yandex.mobile.ads.impl.k11
    /* JADX INFO: renamed from: b */
    public final void mo135215b(@NotNull e21 viewProvider) throws y01 {
        Intrinsics.m151744j(viewProvider, "viewProvider");
        k11 k11Var = this.f151284b;
        if (k11Var != null) {
            k11Var.mo135215b(viewProvider);
        }
    }

    @Override // com.yandex.mobile.ads.impl.k11
    /* JADX INFO: renamed from: b */
    public final void mo135216b(@NotNull e21 viewProvider, @NotNull C22077mm clickConnector) throws y01 {
        Intrinsics.m151744j(viewProvider, "viewProvider");
        Intrinsics.m151744j(clickConnector, "clickConnector");
        k11 k11Var = this.f151284b;
        if (k11Var != null) {
            k11Var.mo135216b(viewProvider, clickConnector);
        }
    }

    @Override // com.yandex.mobile.ads.impl.k11
    /* JADX INFO: renamed from: b */
    public final void mo135217b(@NotNull InterfaceC21748hr listener) {
        Intrinsics.m151744j(listener, "listener");
        k11 k11Var = this.f151284b;
        if (k11Var != null) {
            k11Var.mo135217b(listener);
        }
    }

    @Override // com.yandex.mobile.ads.impl.k11
    @Nullable
    /* JADX INFO: renamed from: c */
    public final List<d00> mo135218c() {
        k11 k11Var = this.f151284b;
        if (k11Var != null) {
            return k11Var.mo135218c();
        }
        return null;
    }

    @Override // com.yandex.mobile.ads.impl.k11
    public final void destroy() {
        k11 k11Var = this.f151284b;
        if (k11Var != null) {
            k11Var.destroy();
        }
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final List<k11> m135219e() {
        return this.f151283a;
    }

    @Override // com.yandex.mobile.ads.impl.k11
    @NotNull
    public final C21563er getAdAssets() {
        C21563er adAssets;
        k11 k11Var = this.f151284b;
        return (k11Var == null || (adAssets = k11Var.getAdAssets()) == null) ? new C21563er(0) : adAssets;
    }

    @Override // com.yandex.mobile.ads.impl.k11
    @NotNull
    public final tk1 getAdType() {
        tk1 adType;
        k11 k11Var = this.f151284b;
        return (k11Var == null || (adType = k11Var.getAdType()) == null) ? tk1.f158826c : adType;
    }

    @Override // com.yandex.mobile.ads.impl.k11
    @Nullable
    public final String getInfo() {
        k11 k11Var = this.f151284b;
        if (k11Var != null) {
            return k11Var.getInfo();
        }
        return null;
    }

    @Override // com.yandex.mobile.ads.impl.k11
    @Nullable
    public final C22018lr getNativeAdVideoController() {
        k11 k11Var = this.f151284b;
        if (k11Var != null) {
            return k11Var.getNativeAdVideoController();
        }
        return null;
    }

    @Override // com.yandex.mobile.ads.impl.k11
    public final void loadImages() {
        k11 k11Var = this.f151284b;
        if (k11Var != null) {
            k11Var.loadImages();
        }
    }
}
