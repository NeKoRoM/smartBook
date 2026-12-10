package com.google.common.math;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
@ElementTypesAreNonnullByDefault
@Beta
@GwtIncompatible
public final class PairedStats implements Serializable {

    /* JADX INFO: renamed from: b */
    private final Stats f87902b;

    /* JADX INFO: renamed from: c */
    private final Stats f87903c;

    /* JADX INFO: renamed from: d */
    private final double f87904d;

    /* JADX INFO: renamed from: a */
    public long m81594a() {
        return this.f87902b.m81596a();
    }

    /* JADX INFO: renamed from: b */
    public double m81595b() {
        Preconditions.m79309w(m81594a() != 0);
        return this.f87904d / m81594a();
    }

    public boolean equals(Object obj) {
        if (obj == null || PairedStats.class != obj.getClass()) {
            return false;
        }
        PairedStats pairedStats = (PairedStats) obj;
        return this.f87902b.equals(pairedStats.f87902b) && this.f87903c.equals(pairedStats.f87903c) && Double.doubleToLongBits(this.f87904d) == Double.doubleToLongBits(pairedStats.f87904d);
    }

    public int hashCode() {
        return Objects.m79273b(this.f87902b, this.f87903c, Double.valueOf(this.f87904d));
    }

    public String toString() {
        return m81594a() > 0 ? MoreObjects.m79259c(this).m79269d("xStats", this.f87902b).m79269d("yStats", this.f87903c).m79266a("populationCovariance", m81595b()).toString() : MoreObjects.m79259c(this).m79269d("xStats", this.f87902b).m79269d("yStats", this.f87903c).toString();
    }
}
