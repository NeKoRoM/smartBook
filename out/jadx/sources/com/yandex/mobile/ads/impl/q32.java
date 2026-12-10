package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class q32 implements Comparable<q32> {

    /* JADX INFO: renamed from: b */
    private final int f157098b;

    /* JADX INFO: renamed from: c */
    private final int f157099c;

    /* JADX INFO: renamed from: d */
    private final int f157100d;

    public q32(int i3, int i4, int i5) {
        this.f157098b = i3;
        this.f157099c = i4;
        this.f157100d = i5;
    }

    /* JADX INFO: renamed from: a */
    public final int m139947a() {
        return this.f157098b;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(@NotNull q32 other) {
        Intrinsics.m151744j(other, "other");
        int i3 = this.f157098b;
        int i4 = other.f157098b;
        if (i3 != i4) {
            return Intrinsics.m151746l(i3, i4);
        }
        int i5 = this.f157099c;
        int i6 = other.f157099c;
        return i5 != i6 ? Intrinsics.m151746l(i5, i6) : Intrinsics.m151746l(this.f157100d, other.f157100d);
    }
}
