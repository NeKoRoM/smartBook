package com.google.common.math;

import com.applovin.sdk.AppLovinMediationProvider;
import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@ElementTypesAreNonnullByDefault
@Beta
@GwtIncompatible
public final class Stats implements Serializable {

    /* JADX INFO: renamed from: b */
    private final long f87905b;

    /* JADX INFO: renamed from: c */
    private final double f87906c;

    /* JADX INFO: renamed from: d */
    private final double f87907d;

    /* JADX INFO: renamed from: f */
    private final double f87908f;

    /* JADX INFO: renamed from: g */
    private final double f87909g;

    /* JADX INFO: renamed from: a */
    public long m81596a() {
        return this.f87905b;
    }

    /* JADX INFO: renamed from: b */
    public double m81597b() {
        return Math.sqrt(m81598c());
    }

    /* JADX INFO: renamed from: c */
    public double m81598c() {
        Preconditions.m79309w(this.f87905b > 0);
        if (Double.isNaN(this.f87907d)) {
            return Double.NaN;
        }
        if (this.f87905b == 1) {
            return 0.0d;
        }
        return DoubleUtils.m81571a(this.f87907d) / m81596a();
    }

    public boolean equals(Object obj) {
        if (obj == null || Stats.class != obj.getClass()) {
            return false;
        }
        Stats stats = (Stats) obj;
        return this.f87905b == stats.f87905b && Double.doubleToLongBits(this.f87906c) == Double.doubleToLongBits(stats.f87906c) && Double.doubleToLongBits(this.f87907d) == Double.doubleToLongBits(stats.f87907d) && Double.doubleToLongBits(this.f87908f) == Double.doubleToLongBits(stats.f87908f) && Double.doubleToLongBits(this.f87909g) == Double.doubleToLongBits(stats.f87909g);
    }

    public int hashCode() {
        return Objects.m79273b(Long.valueOf(this.f87905b), Double.valueOf(this.f87906c), Double.valueOf(this.f87907d), Double.valueOf(this.f87908f), Double.valueOf(this.f87909g));
    }

    public String toString() {
        return m81596a() > 0 ? MoreObjects.m79259c(this).m79268c("count", this.f87905b).m79266a("mean", this.f87906c).m79266a("populationStandardDeviation", m81597b()).m79266a("min", this.f87908f).m79266a(AppLovinMediationProvider.MAX, this.f87909g).toString() : MoreObjects.m79259c(this).m79268c("count", this.f87905b).toString();
    }
}
