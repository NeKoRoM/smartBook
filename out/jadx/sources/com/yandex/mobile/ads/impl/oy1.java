package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class oy1 {

    /* JADX INFO: renamed from: a */
    public final int f156531a;

    /* JADX INFO: renamed from: b */
    public final int f156532b;

    /* JADX INFO: renamed from: c */
    public final long f156533c;

    /* JADX INFO: renamed from: d */
    public final long f156534d;

    /* JADX INFO: renamed from: e */
    public final long f156535e;

    /* JADX INFO: renamed from: f */
    public final k80 f156536f;

    /* JADX INFO: renamed from: g */
    public final int f156537g;

    /* JADX INFO: renamed from: h */
    @Nullable
    public final long[] f156538h;

    /* JADX INFO: renamed from: i */
    @Nullable
    public final long[] f156539i;

    /* JADX INFO: renamed from: j */
    public final int f156540j;

    /* JADX INFO: renamed from: k */
    @Nullable
    private final py1[] f156541k;

    public oy1(int i3, int i4, long j3, long j4, long j5, k80 k80Var, int i5, @Nullable py1[] py1VarArr, int i6, @Nullable long[] jArr, @Nullable long[] jArr2) {
        this.f156531a = i3;
        this.f156532b = i4;
        this.f156533c = j3;
        this.f156534d = j4;
        this.f156535e = j5;
        this.f156536f = k80Var;
        this.f156537g = i5;
        this.f156541k = py1VarArr;
        this.f156540j = i6;
        this.f156538h = jArr;
        this.f156539i = jArr2;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final py1 m139719a(int i3) {
        py1[] py1VarArr = this.f156541k;
        if (py1VarArr == null) {
            return null;
        }
        return py1VarArr[i3];
    }
}
