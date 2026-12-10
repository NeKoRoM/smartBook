package org.jose4j.jwt;

import java.util.Date;

/* JADX INFO: loaded from: classes11.dex */
public class IntDate {

    /* JADX INFO: renamed from: a */
    private long f186440a;

    /* JADX INFO: renamed from: a */
    public long m164004a() {
        return this.f186440a;
    }

    /* JADX INFO: renamed from: b */
    public long m164005b() {
        return m164004a() * 1000;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof IntDate) && this.f186440a == ((IntDate) obj).f186440a);
    }

    public int hashCode() {
        long j3 = this.f186440a;
        return (int) (j3 ^ (j3 >>> 32));
    }

    public String toString() {
        return "IntDate{" + m164004a() + " --> " + new Date(m164005b()) + '}';
    }
}
