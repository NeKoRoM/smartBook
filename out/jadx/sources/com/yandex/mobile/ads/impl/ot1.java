package com.yandex.mobile.ads.impl;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class ot1 {

    /* JADX INFO: renamed from: a */
    private final int f156464a;

    /* JADX INFO: renamed from: b */
    private final int f156465b;

    /* JADX INFO: renamed from: c */
    private final int f156466c;

    /* JADX INFO: renamed from: d */
    private final int f156467d;

    /* JADX INFO: renamed from: e */
    private final int f156468e;

    public ot1(int i3, int i4, int i5, int i6) {
        this.f156464a = i3;
        this.f156465b = i4;
        this.f156466c = i5;
        this.f156467d = i6;
        this.f156468e = i5 * i6;
    }

    /* JADX INFO: renamed from: a */
    public final int m139536a() {
        return this.f156468e;
    }

    /* JADX INFO: renamed from: b */
    public final int m139537b() {
        return this.f156467d;
    }

    /* JADX INFO: renamed from: c */
    public final int m139538c() {
        return this.f156466c;
    }

    /* JADX INFO: renamed from: d */
    public final int m139539d() {
        return this.f156464a;
    }

    /* JADX INFO: renamed from: e */
    public final int m139540e() {
        return this.f156465b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ot1)) {
            return false;
        }
        ot1 ot1Var = (ot1) obj;
        return this.f156464a == ot1Var.f156464a && this.f156465b == ot1Var.f156465b && this.f156466c == ot1Var.f156466c && this.f156467d == ot1Var.f156467d;
    }

    public final int hashCode() {
        return this.f156467d + jr1.m137827a(this.f156466c, jr1.m137827a(this.f156465b, this.f156464a * 31, 31), 31);
    }

    @NotNull
    public final String toString() {
        return "SmartCenter(x=" + this.f156464a + ", y=" + this.f156465b + ", width=" + this.f156466c + ", height=" + this.f156467d + ")";
    }
}
