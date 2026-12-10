package com.yandex.mobile.ads.impl;

import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class w30 {

    /* JADX INFO: renamed from: a */
    private final int f160404a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final RectF f160405b;

    public w30(int i3, @Nullable RectF rectF) {
        this.f160404a = i3;
        this.f160405b = rectF;
    }

    /* JADX INFO: renamed from: a */
    public final int m142288a() {
        return this.f160404a;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final RectF m142289b() {
        return this.f160405b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w30)) {
            return false;
        }
        w30 w30Var = (w30) obj;
        return this.f160404a == w30Var.f160404a && Intrinsics.m151739e(this.f160405b, w30Var.f160405b);
    }

    public final int hashCode() {
        int i3 = this.f160404a * 31;
        RectF rectF = this.f160405b;
        return i3 + (rectF == null ? 0 : rectF.hashCode());
    }

    @NotNull
    public final String toString() {
        return "Exposure(exposedPercentage=" + this.f160404a + ", visibleRectangle=" + this.f160405b + ")";
    }
}
