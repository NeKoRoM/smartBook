package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.fj */
/* JADX INFO: loaded from: classes3.dex */
public final class C21612fj {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final rz0 f152417a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final a51 f152418b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final q61 f152419c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final o61 f152420d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final n01 f152421e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final l31 f152422f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final InterfaceC22115n9 f152423g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final lo1 f152424h;

    /* JADX INFO: renamed from: i */
    @Nullable
    private final fz0 f152425i;

    /* JADX INFO: renamed from: j */
    @NotNull
    private final EnumC22231p8 f152426j;

    public C21612fj(@NotNull rz0 nativeAdBlock, @NotNull z11 nativeValidator, @NotNull q61 nativeVisualBlock, @NotNull o61 nativeViewRenderer, @NotNull n01 nativeAdFactoriesProvider, @NotNull l31 forceImpressionConfigurator, @NotNull g21 adViewRenderingValidator, @NotNull lo1 sdkEnvironmentModule, @Nullable fz0 fz0Var, @NotNull EnumC22231p8 adStructureType) {
        Intrinsics.m151744j(nativeAdBlock, "nativeAdBlock");
        Intrinsics.m151744j(nativeValidator, "nativeValidator");
        Intrinsics.m151744j(nativeVisualBlock, "nativeVisualBlock");
        Intrinsics.m151744j(nativeViewRenderer, "nativeViewRenderer");
        Intrinsics.m151744j(nativeAdFactoriesProvider, "nativeAdFactoriesProvider");
        Intrinsics.m151744j(forceImpressionConfigurator, "forceImpressionConfigurator");
        Intrinsics.m151744j(adViewRenderingValidator, "adViewRenderingValidator");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(adStructureType, "adStructureType");
        this.f152417a = nativeAdBlock;
        this.f152418b = nativeValidator;
        this.f152419c = nativeVisualBlock;
        this.f152420d = nativeViewRenderer;
        this.f152421e = nativeAdFactoriesProvider;
        this.f152422f = forceImpressionConfigurator;
        this.f152423g = adViewRenderingValidator;
        this.f152424h = sdkEnvironmentModule;
        this.f152425i = fz0Var;
        this.f152426j = adStructureType;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final EnumC22231p8 m136192a() {
        return this.f152426j;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final InterfaceC22115n9 m136193b() {
        return this.f152423g;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final l31 m136194c() {
        return this.f152422f;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final rz0 m136195d() {
        return this.f152417a;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final n01 m136196e() {
        return this.f152421e;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21612fj)) {
            return false;
        }
        C21612fj c21612fj = (C21612fj) obj;
        return Intrinsics.m151739e(this.f152417a, c21612fj.f152417a) && Intrinsics.m151739e(this.f152418b, c21612fj.f152418b) && Intrinsics.m151739e(this.f152419c, c21612fj.f152419c) && Intrinsics.m151739e(this.f152420d, c21612fj.f152420d) && Intrinsics.m151739e(this.f152421e, c21612fj.f152421e) && Intrinsics.m151739e(this.f152422f, c21612fj.f152422f) && Intrinsics.m151739e(this.f152423g, c21612fj.f152423g) && Intrinsics.m151739e(this.f152424h, c21612fj.f152424h) && Intrinsics.m151739e(this.f152425i, c21612fj.f152425i) && this.f152426j == c21612fj.f152426j;
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public final fz0 m136197f() {
        return this.f152425i;
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final a51 m136198g() {
        return this.f152418b;
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public final o61 m136199h() {
        return this.f152420d;
    }

    public final int hashCode() {
        int iHashCode = (this.f152424h.hashCode() + ((this.f152423g.hashCode() + ((this.f152422f.hashCode() + ((this.f152421e.hashCode() + ((this.f152420d.hashCode() + ((this.f152419c.hashCode() + ((this.f152418b.hashCode() + (this.f152417a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        fz0 fz0Var = this.f152425i;
        return this.f152426j.hashCode() + ((iHashCode + (fz0Var == null ? 0 : fz0Var.hashCode())) * 31);
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public final q61 m136200i() {
        return this.f152419c;
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public final lo1 m136201j() {
        return this.f152424h;
    }

    @NotNull
    public final String toString() {
        return "BinderConfiguration(nativeAdBlock=" + this.f152417a + ", nativeValidator=" + this.f152418b + ", nativeVisualBlock=" + this.f152419c + ", nativeViewRenderer=" + this.f152420d + ", nativeAdFactoriesProvider=" + this.f152421e + ", forceImpressionConfigurator=" + this.f152422f + ", adViewRenderingValidator=" + this.f152423g + ", sdkEnvironmentModule=" + this.f152424h + ", nativeData=" + this.f152425i + ", adStructureType=" + this.f152426j + ")";
    }
}
