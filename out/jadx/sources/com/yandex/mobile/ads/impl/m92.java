package com.yandex.mobile.ads.impl;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class m92 {

    /* JADX INFO: renamed from: a */
    private final int f155412a;

    /* JADX INFO: renamed from: b */
    private final int f155413b;

    public m92(int i3, int i4) {
        this.f155412a = i3;
        this.f155413b = i4;
    }

    /* JADX INFO: renamed from: a */
    public final int m138819a() {
        return this.f155413b;
    }

    /* JADX INFO: renamed from: b */
    public final int m138820b() {
        return this.f155412a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m92)) {
            return false;
        }
        m92 m92Var = (m92) obj;
        return this.f155412a == m92Var.f155412a && this.f155413b == m92Var.f155413b;
    }

    public final int hashCode() {
        return this.f155413b + (this.f155412a * 31);
    }

    @NotNull
    public final String toString() {
        return "ViewSize(width=" + this.f155412a + ", height=" + this.f155413b + ")";
    }
}
