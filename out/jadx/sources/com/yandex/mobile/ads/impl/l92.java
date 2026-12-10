package com.yandex.mobile.ads.impl;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class l92 {

    /* JADX INFO: renamed from: a */
    private final int f155022a;

    /* JADX INFO: renamed from: b */
    private final int f155023b;

    public l92(int i3, int i4) {
        this.f155022a = i3;
        this.f155023b = i4;
    }

    /* JADX INFO: renamed from: a */
    public final int m138503a() {
        return this.f155023b;
    }

    /* JADX INFO: renamed from: b */
    public final int m138504b() {
        return this.f155022a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l92)) {
            return false;
        }
        l92 l92Var = (l92) obj;
        return this.f155022a == l92Var.f155022a && this.f155023b == l92Var.f155023b;
    }

    public final int hashCode() {
        return this.f155023b + (this.f155022a * 31);
    }

    @NotNull
    public final String toString() {
        return "ViewSize(width=" + this.f155022a + ", height=" + this.f155023b + ")";
    }
}
