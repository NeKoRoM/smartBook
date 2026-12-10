package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class xm0 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final Integer f160999a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final Integer f161000b;

    public xm0(@Nullable Integer num, @Nullable Integer num2) {
        this.f160999a = num;
        this.f161000b = num2;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Integer m142797a() {
        return this.f161000b;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final Integer m142798b() {
        return this.f160999a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xm0)) {
            return false;
        }
        xm0 xm0Var = (xm0) obj;
        return Intrinsics.m151739e(this.f160999a, xm0Var.f160999a) && Intrinsics.m151739e(this.f161000b, xm0Var.f161000b);
    }

    public final int hashCode() {
        Integer num = this.f160999a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.f161000b;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "LayoutParamsSize(width=" + this.f160999a + ", height=" + this.f161000b + ")";
    }
}
