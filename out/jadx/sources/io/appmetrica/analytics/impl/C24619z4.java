package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.z4 */
/* JADX INFO: loaded from: classes11.dex */
public final class C24619z4 {

    /* JADX INFO: renamed from: a */
    public final boolean f166050a;

    /* JADX INFO: renamed from: b */
    public final boolean f166051b;

    /* JADX INFO: renamed from: c */
    public final boolean f166052c;

    /* JADX INFO: renamed from: d */
    public final boolean f166053d;

    /* JADX INFO: renamed from: e */
    public final boolean f166054e;

    /* JADX INFO: renamed from: f */
    public final Boolean f166055f;

    public C24619z4(C24567x4 c24567x4) {
        this.f166050a = c24567x4.f165935a;
        this.f166051b = c24567x4.f165936b;
        this.f166052c = c24567x4.f165937c;
        this.f166053d = c24567x4.f165938d;
        this.f166054e = c24567x4.f165939e;
        this.f166055f = c24567x4.f165940f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C24619z4.class != obj.getClass()) {
            return false;
        }
        C24619z4 c24619z4 = (C24619z4) obj;
        if (this.f166050a != c24619z4.f166050a || this.f166051b != c24619z4.f166051b || this.f166052c != c24619z4.f166052c || this.f166053d != c24619z4.f166053d || this.f166054e != c24619z4.f166054e) {
            return false;
        }
        Boolean bool = this.f166055f;
        Boolean bool2 = c24619z4.f166055f;
        if (bool != null) {
            return bool.equals(bool2);
        }
        return bool2 == null;
    }

    public final int hashCode() {
        int i3 = (((((((((this.f166050a ? 1 : 0) * 31) + (this.f166051b ? 1 : 0)) * 31) + (this.f166052c ? 1 : 0)) * 31) + (this.f166053d ? 1 : 0)) * 31) + (this.f166054e ? 1 : 0)) * 31;
        Boolean bool = this.f166055f;
        return i3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "CollectingFlags{permissionsCollectingEnabled=" + this.f166050a + ", featuresCollectingEnabled=" + this.f166051b + ", googleAid=" + this.f166052c + ", simInfo=" + this.f166053d + ", huaweiOaid=" + this.f166054e + ", sslPinning=" + this.f166055f + '}';
    }
}
