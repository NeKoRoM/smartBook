package com.yandex.mobile.ads.impl;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class p32 {

    /* JADX INFO: renamed from: a */
    private final int f156583a;

    /* JADX INFO: renamed from: b */
    private final int f156584b;

    /* JADX INFO: renamed from: c */
    private final int f156585c;

    public p32(int i3, int i4, int i5) {
        this.f156583a = i3;
        this.f156584b = i4;
        this.f156585c = i5;
    }

    /* JADX INFO: renamed from: a */
    public final int m139739a() {
        return this.f156583a;
    }

    /* JADX INFO: renamed from: b */
    public final int m139740b() {
        return this.f156584b;
    }

    /* JADX INFO: renamed from: c */
    public final int m139741c() {
        return this.f156585c;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p32)) {
            return false;
        }
        p32 p32Var = (p32) obj;
        return this.f156583a == p32Var.f156583a && this.f156584b == p32Var.f156584b && this.f156585c == p32Var.f156585c;
    }

    public final int hashCode() {
        return this.f156585c + jr1.m137827a(this.f156584b, this.f156583a * 31, 31);
    }

    @NotNull
    public final String toString() {
        return "VersionInfo(majorVersion=" + this.f156583a + ", minorVersion=" + this.f156584b + ", patchVersion=" + this.f156585c + ")";
    }
}
