package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class cq0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final dq0 f151120a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final dq0 f151121b;

    public cq0(@NotNull dq0 width, @NotNull dq0 height) {
        Intrinsics.m151744j(width, "width");
        Intrinsics.m151744j(height, "height");
        this.f151120a = width;
        this.f151121b = height;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final dq0 m135007a() {
        return this.f151121b;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final dq0 m135008b() {
        return this.f151120a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cq0)) {
            return false;
        }
        cq0 cq0Var = (cq0) obj;
        return Intrinsics.m151739e(this.f151120a, cq0Var.f151120a) && Intrinsics.m151739e(this.f151121b, cq0Var.f151121b);
    }

    public final int hashCode() {
        return this.f151121b.hashCode() + (this.f151120a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "MeasuredSize(width=" + this.f151120a + ", height=" + this.f151121b + ")";
    }
}
