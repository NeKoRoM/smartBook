package com.yandex.mobile.ads.impl;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class ls1 {

    /* JADX INFO: renamed from: a */
    private final int f155226a;

    /* JADX INFO: renamed from: b */
    private final int f155227b;

    public ls1(int i3, int i4) {
        this.f155226a = i3;
        this.f155227b = i4;
    }

    /* JADX INFO: renamed from: a */
    public final int m138649a() {
        return this.f155227b;
    }

    /* JADX INFO: renamed from: b */
    public final int m138650b() {
        return this.f155226a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ls1)) {
            return false;
        }
        ls1 ls1Var = (ls1) obj;
        return this.f155226a == ls1Var.f155226a && this.f155227b == ls1Var.f155227b;
    }

    public final int hashCode() {
        return this.f155227b + (this.f155226a * 31);
    }

    @NotNull
    public final String toString() {
        return "Size(width=" + this.f155226a + ", height=" + this.f155227b + ")";
    }
}
