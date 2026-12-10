package com.yandex.metrica.impl.p356ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.pi */
/* JADX INFO: loaded from: classes10.dex */
public class C20919pi {

    /* JADX INFO: renamed from: a */
    public final long f148468a;

    /* JADX INFO: renamed from: b */
    public final long f148469b;

    /* JADX INFO: renamed from: c */
    public final long f148470c;

    /* JADX INFO: renamed from: d */
    public final long f148471d;

    public C20919pi(long j3, long j4, long j5, long j6) {
        this.f148468a = j3;
        this.f148469b = j4;
        this.f148470c = j5;
        this.f148471d = j6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C20919pi.class != obj.getClass()) {
            return false;
        }
        C20919pi c20919pi = (C20919pi) obj;
        return this.f148468a == c20919pi.f148468a && this.f148469b == c20919pi.f148469b && this.f148470c == c20919pi.f148470c && this.f148471d == c20919pi.f148471d;
    }

    public int hashCode() {
        long j3 = this.f148468a;
        long j4 = this.f148469b;
        int i3 = ((((int) (j3 ^ (j3 >>> 32))) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.f148470c;
        int i4 = (i3 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.f148471d;
        return i4 + ((int) (j6 ^ (j6 >>> 32)));
    }

    public String toString() {
        return "CacheControl{cellsAroundTtl=" + this.f148468a + ", wifiNetworksTtl=" + this.f148469b + ", lastKnownLocationTtl=" + this.f148470c + ", netInterfacesTtl=" + this.f148471d + '}';
    }
}
