package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.u3 */
/* JADX INFO: loaded from: classes11.dex */
public final class C24488u3 {

    /* JADX INFO: renamed from: a */
    public final long f165810a;

    public C24488u3(long j3) {
        this.f165810a = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C24488u3.class == obj.getClass() && this.f165810a == ((C24488u3) obj).f165810a;
    }

    public final int hashCode() {
        long j3 = this.f165810a;
        return (int) (j3 ^ (j3 >>> 32));
    }

    public final String toString() {
        return "CacheControl{lastKnownLocationTtl=" + this.f165810a + '}';
    }
}
