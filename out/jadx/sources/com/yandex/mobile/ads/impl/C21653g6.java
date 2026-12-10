package com.yandex.mobile.ads.impl;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p012b.AbstractC3742q;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.g6 */
/* JADX INFO: loaded from: classes13.dex */
public final class C21653g6 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final at1 f152695a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final ct1 f152696b;

    /* JADX INFO: renamed from: c */
    private final long f152697c;

    public C21653g6(@Nullable at1 at1Var, @Nullable ct1 ct1Var, long j3) {
        this.f152695a = at1Var;
        this.f152696b = ct1Var;
        this.f152697c = j3;
    }

    /* JADX INFO: renamed from: a */
    public final long m136607a() {
        return this.f152697c;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final at1 m136608b() {
        return this.f152695a;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final ct1 m136609c() {
        return this.f152696b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21653g6)) {
            return false;
        }
        C21653g6 c21653g6 = (C21653g6) obj;
        return this.f152695a == c21653g6.f152695a && this.f152696b == c21653g6.f152696b && this.f152697c == c21653g6.f152697c;
    }

    public final int hashCode() {
        at1 at1Var = this.f152695a;
        int iHashCode = (at1Var == null ? 0 : at1Var.hashCode()) * 31;
        ct1 ct1Var = this.f152696b;
        return AbstractC3742q.m42684a(this.f152697c) + ((iHashCode + (ct1Var != null ? ct1Var.hashCode() : 0)) * 31);
    }

    @NotNull
    public final String toString() {
        return "AdPodSkip(transitionStrategy=" + this.f152695a + ", visibility=" + this.f152696b + ", delay=" + this.f152697c + ")";
    }
}
