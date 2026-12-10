package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes8.dex */
public final class kr1 {

    /* JADX INFO: renamed from: a */
    private final long f154765a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final String f154766b;

    /* JADX INFO: renamed from: c */
    private final int f154767c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final lr1 f154768d;

    public kr1() {
        this(0);
    }

    public /* synthetic */ kr1(int i3) {
        this(0, 0L, lr1.f155223d, null);
    }

    public kr1(int i3, long j3, @NotNull lr1 type, @Nullable String str) {
        Intrinsics.m151744j(type, "type");
        this.f154765a = j3;
        this.f154766b = str;
        this.f154767c = i3;
        this.f154768d = type;
    }

    /* JADX INFO: renamed from: a */
    public final long m138306a() {
        return this.f154765a;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final lr1 m138307b() {
        return this.f154768d;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final String m138308c() {
        return this.f154766b;
    }

    /* JADX INFO: renamed from: d */
    public final int m138309d() {
        return this.f154767c;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kr1)) {
            return false;
        }
        kr1 kr1Var = (kr1) obj;
        return this.f154765a == kr1Var.f154765a && Intrinsics.m151739e(this.f154766b, kr1Var.f154766b) && this.f154767c == kr1Var.f154767c && this.f154768d == kr1Var.f154768d;
    }

    public final int hashCode() {
        int iM42684a = AbstractC3742q.m42684a(this.f154765a) * 31;
        String str = this.f154766b;
        return this.f154768d.hashCode() + jr1.m137827a(this.f154767c, (iM42684a + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    @NotNull
    public final String toString() {
        return "ShowNotice(delay=" + this.f154765a + ", url=" + this.f154766b + ", visibilityPercent=" + this.f154767c + ", type=" + this.f154768d + ")";
    }
}
