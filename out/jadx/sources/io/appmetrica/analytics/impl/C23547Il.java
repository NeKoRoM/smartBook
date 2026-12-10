package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Il */
/* JADX INFO: loaded from: classes12.dex */
public final class C23547Il {

    /* JADX INFO: renamed from: a */
    public final long f163419a;

    public C23547Il(long j3) {
        this.f163419a = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C23547Il.class == obj.getClass() && this.f163419a == ((C23547Il) obj).f163419a;
    }

    public final int hashCode() {
        long j3 = this.f163419a;
        return (int) (j3 ^ (j3 >>> 32));
    }

    public final String toString() {
        return "StatSending{disabledReportingInterval=" + this.f163419a + '}';
    }
}
