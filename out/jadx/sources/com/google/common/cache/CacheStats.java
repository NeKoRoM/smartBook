package com.google.common.cache;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class CacheStats {

    /* JADX INFO: renamed from: a */
    private final long f86197a;

    /* JADX INFO: renamed from: b */
    private final long f86198b;

    /* JADX INFO: renamed from: c */
    private final long f86199c;

    /* JADX INFO: renamed from: d */
    private final long f86200d;

    /* JADX INFO: renamed from: e */
    private final long f86201e;

    /* JADX INFO: renamed from: f */
    private final long f86202f;

    public CacheStats(long j3, long j4, long j5, long j6, long j7, long j8) {
        Preconditions.m79290d(j3 >= 0);
        Preconditions.m79290d(j4 >= 0);
        Preconditions.m79290d(j5 >= 0);
        Preconditions.m79290d(j6 >= 0);
        Preconditions.m79290d(j7 >= 0);
        Preconditions.m79290d(j8 >= 0);
        this.f86197a = j3;
        this.f86198b = j4;
        this.f86199c = j5;
        this.f86200d = j6;
        this.f86201e = j7;
        this.f86202f = j8;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CacheStats)) {
            return false;
        }
        CacheStats cacheStats = (CacheStats) obj;
        return this.f86197a == cacheStats.f86197a && this.f86198b == cacheStats.f86198b && this.f86199c == cacheStats.f86199c && this.f86200d == cacheStats.f86200d && this.f86201e == cacheStats.f86201e && this.f86202f == cacheStats.f86202f;
    }

    public int hashCode() {
        return Objects.m79273b(Long.valueOf(this.f86197a), Long.valueOf(this.f86198b), Long.valueOf(this.f86199c), Long.valueOf(this.f86200d), Long.valueOf(this.f86201e), Long.valueOf(this.f86202f));
    }

    public String toString() {
        return MoreObjects.m79259c(this).m79268c("hitCount", this.f86197a).m79268c("missCount", this.f86198b).m79268c("loadSuccessCount", this.f86199c).m79268c("loadExceptionCount", this.f86200d).m79268c("totalLoadTime", this.f86201e).m79268c("evictionCount", this.f86202f).toString();
    }
}
