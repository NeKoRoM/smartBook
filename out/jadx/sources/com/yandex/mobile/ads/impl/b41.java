package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class b41 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21563er f150200a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final tk1 f150201b;

    public b41(@NotNull C21563er adAssets, @NotNull tk1 responseNativeType) {
        Intrinsics.m151744j(adAssets, "adAssets");
        Intrinsics.m151744j(responseNativeType, "responseNativeType");
        this.f150200a = adAssets;
        this.f150201b = responseNativeType;
    }

    /* JADX INFO: renamed from: b */
    private final boolean m134197b() {
        return this.f150200a.m135890c() != null && (tk1.f158826c == this.f150201b || !m134198d());
    }

    /* JADX INFO: renamed from: d */
    private final boolean m134198d() {
        return (this.f150200a.m135898k() == null && this.f150200a.m135899l() == null) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m134199a() {
        return (this.f150200a.m135901n() == null && this.f150200a.m135889b() == null && this.f150200a.m135891d() == null && this.f150200a.m135894g() == null && this.f150200a.m135892e() == null) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m134200c() {
        return this.f150200a.m135895h() != null && (Intrinsics.m151739e("large", this.f150200a.m135895h().m136791c()) || Intrinsics.m151739e("wide", this.f150200a.m135895h().m136791c()));
    }

    /* JADX INFO: renamed from: e */
    public final boolean m134201e() {
        return (this.f150200a.m135888a() == null && this.f150200a.m135900m() == null && !m134199a()) ? false : true;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m134202f() {
        return this.f150200a.m135890c() != null || m134198d();
    }

    /* JADX INFO: renamed from: g */
    public final boolean m134203g() {
        return m134197b();
    }

    /* JADX INFO: renamed from: h */
    public final boolean m134204h() {
        return this.f150200a.m135890c() != null && (m134197b() || m134200c());
    }

    /* JADX INFO: renamed from: i */
    public final boolean m134205i() {
        return this.f150200a.m135902o() != null;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m134206j() {
        return m134197b() || (m134200c() && !m134198d());
    }
}
