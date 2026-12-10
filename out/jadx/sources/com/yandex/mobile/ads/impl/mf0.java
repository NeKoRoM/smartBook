package com.yandex.mobile.ads.impl;

import androidx.compose.animation.AbstractC0536a;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class mf0 {

    /* JADX INFO: renamed from: a */
    private final int f155502a;

    /* JADX INFO: renamed from: b */
    private final int f155503b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final String f155504c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final String f155505d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private final wt1 f155506e;

    /* JADX INFO: renamed from: f */
    private final boolean f155507f;

    public /* synthetic */ mf0(int i3, int i4, String str, String str2, int i5) {
        this(i3, i4, str, (i5 & 8) != 0 ? null : str2, null, true);
    }

    public mf0(int i3, int i4, @NotNull String url, @Nullable String str, @Nullable wt1 wt1Var, boolean z2) {
        Intrinsics.m151744j(url, "url");
        this.f155502a = i3;
        this.f155503b = i4;
        this.f155504c = url;
        this.f155505d = str;
        this.f155506e = wt1Var;
        this.f155507f = z2;
    }

    /* JADX INFO: renamed from: a */
    public final int m138866a() {
        return this.f155503b;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m138867b() {
        return this.f155507f;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final String m138868c() {
        return this.f155505d;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final wt1 m138869d() {
        return this.f155506e;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final String m138870e() {
        return this.f155504c;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mf0)) {
            return false;
        }
        mf0 mf0Var = (mf0) obj;
        return this.f155502a == mf0Var.f155502a && this.f155503b == mf0Var.f155503b && Intrinsics.m151739e(this.f155504c, mf0Var.f155504c) && Intrinsics.m151739e(this.f155505d, mf0Var.f155505d) && Intrinsics.m151739e(this.f155506e, mf0Var.f155506e) && this.f155507f == mf0Var.f155507f;
    }

    /* JADX INFO: renamed from: f */
    public final int m138871f() {
        return this.f155502a;
    }

    public final int hashCode() {
        int iM139341a = C22159o3.m139341a(this.f155504c, jr1.m137827a(this.f155503b, this.f155502a * 31, 31), 31);
        String str = this.f155505d;
        int iHashCode = (iM139341a + (str == null ? 0 : str.hashCode())) * 31;
        wt1 wt1Var = this.f155506e;
        return AbstractC0536a.m3176a(this.f155507f) + ((iHashCode + (wt1Var != null ? wt1Var.hashCode() : 0)) * 31);
    }

    @NotNull
    public final String toString() {
        return "ImageValue(width=" + this.f155502a + ", height=" + this.f155503b + ", url=" + this.f155504c + ", sizeType=" + this.f155505d + ", smartCenterSettings=" + this.f155506e + ", preload=" + this.f155507f + ")";
    }
}
