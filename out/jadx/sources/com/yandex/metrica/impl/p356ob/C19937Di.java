package com.yandex.metrica.impl.p356ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Di */
/* JADX INFO: loaded from: classes8.dex */
public class C19937Di {

    /* JADX INFO: renamed from: a */
    public final long f145007a;

    /* JADX INFO: renamed from: b */
    public final long f145008b;

    /* JADX INFO: renamed from: c */
    public final long f145009c;

    /* JADX INFO: renamed from: d */
    public final long f145010d;

    public C19937Di(long j3, long j4, long j5, long j6) {
        this.f145007a = j3;
        this.f145008b = j4;
        this.f145009c = j5;
        this.f145010d = j6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C19937Di.class != obj.getClass()) {
            return false;
        }
        C19937Di c19937Di = (C19937Di) obj;
        return this.f145007a == c19937Di.f145007a && this.f145008b == c19937Di.f145008b && this.f145009c == c19937Di.f145009c && this.f145010d == c19937Di.f145010d;
    }

    public int hashCode() {
        long j3 = this.f145007a;
        long j4 = this.f145008b;
        int i3 = ((((int) (j3 ^ (j3 >>> 32))) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.f145009c;
        int i4 = (i3 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.f145010d;
        return i4 + ((int) (j6 ^ (j6 >>> 32)));
    }

    public String toString() {
        return "SdkFingerprintingConfig{minCollectingInterval=" + this.f145007a + ", minFirstCollectingDelay=" + this.f145008b + ", minCollectingDelayAfterLaunch=" + this.f145009c + ", minRequestRetryInterval=" + this.f145010d + '}';
    }
}
