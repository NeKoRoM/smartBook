package com.yandex.metrica.impl.p356ob;

import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Uc */
/* JADX INFO: loaded from: classes2.dex */
public class C20355Uc {

    /* JADX INFO: renamed from: a */
    public final long f146397a;

    /* JADX INFO: renamed from: b */
    public final float f146398b;

    /* JADX INFO: renamed from: c */
    public final int f146399c;

    /* JADX INFO: renamed from: d */
    public final int f146400d;

    /* JADX INFO: renamed from: e */
    public final long f146401e;

    /* JADX INFO: renamed from: f */
    public final int f146402f;

    /* JADX INFO: renamed from: g */
    public final boolean f146403g;

    /* JADX INFO: renamed from: h */
    public final long f146404h;

    /* JADX INFO: renamed from: i */
    public final boolean f146405i;

    /* JADX INFO: renamed from: j */
    public final boolean f146406j;

    /* JADX INFO: renamed from: k */
    public final boolean f146407k;

    /* JADX INFO: renamed from: l */
    public final boolean f146408l;

    /* JADX INFO: renamed from: m */
    @Nullable
    public final C19956Ec f146409m;

    /* JADX INFO: renamed from: n */
    @Nullable
    public final C19956Ec f146410n;

    /* JADX INFO: renamed from: o */
    @Nullable
    public final C19956Ec f146411o;

    /* JADX INFO: renamed from: p */
    @Nullable
    public final C19956Ec f146412p;

    /* JADX INFO: renamed from: q */
    @Nullable
    public final C20081Jc f146413q;

    public C20355Uc(long j3, float f3, int i3, int i4, long j4, int i5, boolean z2, long j5, boolean z3, boolean z4, boolean z5, boolean z6, @Nullable C19956Ec c19956Ec, @Nullable C19956Ec c19956Ec2, @Nullable C19956Ec c19956Ec3, @Nullable C19956Ec c19956Ec4, @Nullable C20081Jc c20081Jc) {
        this.f146397a = j3;
        this.f146398b = f3;
        this.f146399c = i3;
        this.f146400d = i4;
        this.f146401e = j4;
        this.f146402f = i5;
        this.f146403g = z2;
        this.f146404h = j5;
        this.f146405i = z3;
        this.f146406j = z4;
        this.f146407k = z5;
        this.f146408l = z6;
        this.f146409m = c19956Ec;
        this.f146410n = c19956Ec2;
        this.f146411o = c19956Ec3;
        this.f146412p = c19956Ec4;
        this.f146413q = c20081Jc;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C20355Uc.class != obj.getClass()) {
            return false;
        }
        C20355Uc c20355Uc = (C20355Uc) obj;
        if (this.f146397a != c20355Uc.f146397a || Float.compare(c20355Uc.f146398b, this.f146398b) != 0 || this.f146399c != c20355Uc.f146399c || this.f146400d != c20355Uc.f146400d || this.f146401e != c20355Uc.f146401e || this.f146402f != c20355Uc.f146402f || this.f146403g != c20355Uc.f146403g || this.f146404h != c20355Uc.f146404h || this.f146405i != c20355Uc.f146405i || this.f146406j != c20355Uc.f146406j || this.f146407k != c20355Uc.f146407k || this.f146408l != c20355Uc.f146408l) {
            return false;
        }
        C19956Ec c19956Ec = this.f146409m;
        if (c19956Ec == null ? c20355Uc.f146409m != null : !c19956Ec.equals(c20355Uc.f146409m)) {
            return false;
        }
        C19956Ec c19956Ec2 = this.f146410n;
        if (c19956Ec2 == null ? c20355Uc.f146410n != null : !c19956Ec2.equals(c20355Uc.f146410n)) {
            return false;
        }
        C19956Ec c19956Ec3 = this.f146411o;
        if (c19956Ec3 == null ? c20355Uc.f146411o != null : !c19956Ec3.equals(c20355Uc.f146411o)) {
            return false;
        }
        C19956Ec c19956Ec4 = this.f146412p;
        if (c19956Ec4 == null ? c20355Uc.f146412p != null : !c19956Ec4.equals(c20355Uc.f146412p)) {
            return false;
        }
        C20081Jc c20081Jc = this.f146413q;
        C20081Jc c20081Jc2 = c20355Uc.f146413q;
        if (c20081Jc != null) {
            return c20081Jc.equals(c20081Jc2);
        }
        return c20081Jc2 == null;
    }

    public int hashCode() {
        long j3 = this.f146397a;
        int i3 = ((int) (j3 ^ (j3 >>> 32))) * 31;
        float f3 = this.f146398b;
        int iFloatToIntBits = (((((i3 + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0)) * 31) + this.f146399c) * 31) + this.f146400d) * 31;
        long j4 = this.f146401e;
        int i4 = (((((iFloatToIntBits + ((int) (j4 ^ (j4 >>> 32)))) * 31) + this.f146402f) * 31) + (this.f146403g ? 1 : 0)) * 31;
        long j5 = this.f146404h;
        int i5 = (((((((((i4 + ((int) ((j5 >>> 32) ^ j5))) * 31) + (this.f146405i ? 1 : 0)) * 31) + (this.f146406j ? 1 : 0)) * 31) + (this.f146407k ? 1 : 0)) * 31) + (this.f146408l ? 1 : 0)) * 31;
        C19956Ec c19956Ec = this.f146409m;
        int iHashCode = (i5 + (c19956Ec != null ? c19956Ec.hashCode() : 0)) * 31;
        C19956Ec c19956Ec2 = this.f146410n;
        int iHashCode2 = (iHashCode + (c19956Ec2 != null ? c19956Ec2.hashCode() : 0)) * 31;
        C19956Ec c19956Ec3 = this.f146411o;
        int iHashCode3 = (iHashCode2 + (c19956Ec3 != null ? c19956Ec3.hashCode() : 0)) * 31;
        C19956Ec c19956Ec4 = this.f146412p;
        int iHashCode4 = (iHashCode3 + (c19956Ec4 != null ? c19956Ec4.hashCode() : 0)) * 31;
        C20081Jc c20081Jc = this.f146413q;
        return iHashCode4 + (c20081Jc != null ? c20081Jc.hashCode() : 0);
    }

    public String toString() {
        return "LocationArguments{updateTimeInterval=" + this.f146397a + ", updateDistanceInterval=" + this.f146398b + ", recordsCountToForceFlush=" + this.f146399c + ", maxBatchSize=" + this.f146400d + ", maxAgeToForceFlush=" + this.f146401e + ", maxRecordsToStoreLocally=" + this.f146402f + ", collectionEnabled=" + this.f146403g + ", lbsUpdateTimeInterval=" + this.f146404h + ", lbsCollectionEnabled=" + this.f146405i + ", passiveCollectionEnabled=" + this.f146406j + ", allCellsCollectingEnabled=" + this.f146407k + ", connectedCellCollectingEnabled=" + this.f146408l + ", wifiAccessConfig=" + this.f146409m + ", lbsAccessConfig=" + this.f146410n + ", gpsAccessConfig=" + this.f146411o + ", passiveAccessConfig=" + this.f146412p + ", gplConfig=" + this.f146413q + '}';
    }
}
