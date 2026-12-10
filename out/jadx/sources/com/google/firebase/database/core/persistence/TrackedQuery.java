package com.google.firebase.database.core.persistence;

import com.google.firebase.database.core.view.QuerySpec;

/* JADX INFO: loaded from: classes10.dex */
public final class TrackedQuery {

    /* JADX INFO: renamed from: a */
    public final long f90613a;

    /* JADX INFO: renamed from: b */
    public final QuerySpec f90614b;

    /* JADX INFO: renamed from: c */
    public final long f90615c;

    /* JADX INFO: renamed from: d */
    public final boolean f90616d;

    /* JADX INFO: renamed from: e */
    public final boolean f90617e;

    public TrackedQuery(long j3, QuerySpec querySpec, long j4, boolean z2, boolean z3) {
        this.f90613a = j3;
        if (querySpec.m84695g() && !querySpec.m84694f()) {
            throw new IllegalArgumentException("Can't create TrackedQuery for a non-default query that loads all data");
        }
        this.f90614b = querySpec;
        this.f90615c = j4;
        this.f90616d = z2;
        this.f90617e = z3;
    }

    /* JADX INFO: renamed from: a */
    public TrackedQuery m84501a(boolean z2) {
        return new TrackedQuery(this.f90613a, this.f90614b, this.f90615c, this.f90616d, z2);
    }

    /* JADX INFO: renamed from: b */
    public TrackedQuery m84502b() {
        return new TrackedQuery(this.f90613a, this.f90614b, this.f90615c, true, this.f90617e);
    }

    /* JADX INFO: renamed from: c */
    public TrackedQuery m84503c(long j3) {
        return new TrackedQuery(this.f90613a, this.f90614b, j3, this.f90616d, this.f90617e);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != TrackedQuery.class) {
            return false;
        }
        TrackedQuery trackedQuery = (TrackedQuery) obj;
        return this.f90613a == trackedQuery.f90613a && this.f90614b.equals(trackedQuery.f90614b) && this.f90615c == trackedQuery.f90615c && this.f90616d == trackedQuery.f90616d && this.f90617e == trackedQuery.f90617e;
    }

    public int hashCode() {
        return (((((((Long.valueOf(this.f90613a).hashCode() * 31) + this.f90614b.hashCode()) * 31) + Long.valueOf(this.f90615c).hashCode()) * 31) + Boolean.valueOf(this.f90616d).hashCode()) * 31) + Boolean.valueOf(this.f90617e).hashCode();
    }

    public String toString() {
        return "TrackedQuery{id=" + this.f90613a + ", querySpec=" + this.f90614b + ", lastUse=" + this.f90615c + ", complete=" + this.f90616d + ", active=" + this.f90617e + "}";
    }
}
