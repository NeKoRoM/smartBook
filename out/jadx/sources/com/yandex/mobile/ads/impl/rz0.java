package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class rz0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final s11 f158142a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21976l7<?> f158143b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21645g3 f158144c;

    public rz0(@NotNull C21976l7 adResponse, @NotNull C21645g3 adConfiguration, @NotNull s11 nativeAdResponse) {
        Intrinsics.m151744j(nativeAdResponse, "nativeAdResponse");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        this.f158142a = nativeAdResponse;
        this.f158143b = adResponse;
        this.f158144c = adConfiguration;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C21645g3 m140586a() {
        return this.f158144c;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final C21976l7<?> m140587b() {
        return this.f158143b;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final s11 m140588c() {
        return this.f158142a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rz0)) {
            return false;
        }
        rz0 rz0Var = (rz0) obj;
        return Intrinsics.m151739e(this.f158142a, rz0Var.f158142a) && Intrinsics.m151739e(this.f158143b, rz0Var.f158143b) && Intrinsics.m151739e(this.f158144c, rz0Var.f158144c);
    }

    public final int hashCode() {
        return this.f158144c.hashCode() + ((this.f158143b.hashCode() + (this.f158142a.hashCode() * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "NativeAdBlock(nativeAdResponse=" + this.f158142a + ", adResponse=" + this.f158143b + ", adConfiguration=" + this.f158144c + ")";
    }
}
