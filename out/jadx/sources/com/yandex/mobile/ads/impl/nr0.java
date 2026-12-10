package com.yandex.mobile.ads.impl;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class nr0 {

    /* JADX INFO: renamed from: a */
    private final int f155990a;

    /* JADX INFO: renamed from: b */
    private final int f155991b;

    /* JADX INFO: renamed from: c */
    private final int f155992c;

    public nr0(int i3, int i4, int i5) {
        this.f155990a = i3;
        this.f155991b = i4;
        this.f155992c = i5;
    }

    /* JADX INFO: renamed from: a */
    public final int m139216a() {
        return this.f155992c;
    }

    /* JADX INFO: renamed from: b */
    public final int m139217b() {
        return this.f155991b;
    }

    /* JADX INFO: renamed from: c */
    public final int m139218c() {
        return this.f155990a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nr0)) {
            return false;
        }
        nr0 nr0Var = (nr0) obj;
        return this.f155990a == nr0Var.f155990a && this.f155991b == nr0Var.f155991b && this.f155992c == nr0Var.f155992c;
    }

    public final int hashCode() {
        return this.f155992c + jr1.m137827a(this.f155991b, this.f155990a * 31, 31);
    }

    @NotNull
    public final String toString() {
        return "MediaFileInfo(width=" + this.f155990a + ", height=" + this.f155991b + ", bitrate=" + this.f155992c + ")";
    }
}
