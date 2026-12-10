package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class dq0 {

    /* JADX INFO: renamed from: a */
    private final int f151641a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final eq0 f151642b;

    public dq0(int i3, @NotNull eq0 mode) {
        Intrinsics.m151744j(mode, "mode");
        this.f151641a = i3;
        this.f151642b = mode;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final eq0 m135533a() {
        return this.f151642b;
    }

    /* JADX INFO: renamed from: b */
    public final int m135534b() {
        return this.f151641a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dq0)) {
            return false;
        }
        dq0 dq0Var = (dq0) obj;
        return this.f151641a == dq0Var.f151641a && this.f151642b == dq0Var.f151642b;
    }

    public final int hashCode() {
        return this.f151642b.hashCode() + (this.f151641a * 31);
    }

    @NotNull
    public final String toString() {
        return "MeasuredSizeSpec(value=" + this.f151641a + ", mode=" + this.f151642b + ")";
    }
}
