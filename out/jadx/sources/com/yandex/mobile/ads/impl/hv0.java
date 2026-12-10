package com.yandex.mobile.ads.impl;

import com.monetization.ads.base.model.mediation.prefetch.config.MediationPrefetchNetwork;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes11.dex */
public final class hv0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f153328a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final List<MediationPrefetchNetwork> f153329b;

    /* JADX INFO: renamed from: c */
    private final long f153330c;

    public hv0(long j3, @NotNull String adUnitId, @NotNull List networks) {
        Intrinsics.m151744j(adUnitId, "adUnitId");
        Intrinsics.m151744j(networks, "networks");
        this.f153328a = adUnitId;
        this.f153329b = networks;
        this.f153330c = j3;
    }

    /* JADX INFO: renamed from: a */
    public final long m137096a() {
        return this.f153330c;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final List<MediationPrefetchNetwork> m137097b() {
        return this.f153329b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hv0)) {
            return false;
        }
        hv0 hv0Var = (hv0) obj;
        return Intrinsics.m151739e(this.f153328a, hv0Var.f153328a) && Intrinsics.m151739e(this.f153329b, hv0Var.f153329b) && this.f153330c == hv0Var.f153330c;
    }

    public final int hashCode() {
        return AbstractC3742q.m42684a(this.f153330c) + C22677w8.m142350a(this.f153329b, this.f153328a.hashCode() * 31, 31);
    }

    @NotNull
    public final String toString() {
        return "MediationPrefetchAdUnitSettings(adUnitId=" + this.f153328a + ", networks=" + this.f153329b + ", loadTimeoutMillis=" + this.f153330c + ")";
    }
}
