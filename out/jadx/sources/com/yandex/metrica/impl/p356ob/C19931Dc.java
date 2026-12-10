package com.yandex.metrica.impl.p356ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Dc */
/* JADX INFO: loaded from: classes9.dex */
public class C19931Dc {

    /* JADX INFO: renamed from: a */
    public final long f144975a;

    /* JADX INFO: renamed from: b */
    public final long f144976b;

    public C19931Dc(long j3, long j4) {
        this.f144975a = j3;
        this.f144976b = j4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C19931Dc.class != obj.getClass()) {
            return false;
        }
        C19931Dc c19931Dc = (C19931Dc) obj;
        return this.f144975a == c19931Dc.f144975a && this.f144976b == c19931Dc.f144976b;
    }

    public int hashCode() {
        long j3 = this.f144975a;
        int i3 = ((int) (j3 ^ (j3 >>> 32))) * 31;
        long j4 = this.f144976b;
        return i3 + ((int) (j4 ^ (j4 >>> 32)));
    }

    public String toString() {
        return "ForcedCollectingArguments{durationSeconds=" + this.f144975a + ", intervalSeconds=" + this.f144976b + '}';
    }
}
