package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class s92 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f158273a;

    /* JADX INFO: renamed from: b */
    private final int f158274b;

    public s92(int i3, @NotNull String adUnitId) {
        Intrinsics.m151744j(adUnitId, "adUnitId");
        this.f158273a = adUnitId;
        this.f158274b = i3;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m140672a() {
        return this.f158273a;
    }

    /* JADX INFO: renamed from: b */
    public final int m140673b() {
        return this.f158274b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s92)) {
            return false;
        }
        s92 s92Var = (s92) obj;
        return Intrinsics.m151739e(this.f158273a, s92Var.f158273a) && this.f158274b == s92Var.f158274b;
    }

    public final int hashCode() {
        return this.f158274b + (this.f158273a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "ViewSizeKey(adUnitId=" + this.f158273a + ", screenOrientation=" + this.f158274b + ")";
    }
}
