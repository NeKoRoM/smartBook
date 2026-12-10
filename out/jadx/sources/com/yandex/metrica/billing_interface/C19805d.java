package com.yandex.metrica.billing_interface;

/* JADX INFO: renamed from: com.yandex.metrica.billing_interface.d */
/* JADX INFO: loaded from: classes10.dex */
public class C19805d {

    /* JADX INFO: renamed from: a */
    public final EnumC19806e f144675a;

    /* JADX INFO: renamed from: b */
    public final String f144676b;

    /* JADX INFO: renamed from: c */
    public final int f144677c;

    /* JADX INFO: renamed from: d */
    public final long f144678d;

    /* JADX INFO: renamed from: e */
    public final String f144679e;

    /* JADX INFO: renamed from: f */
    public final long f144680f;

    /* JADX INFO: renamed from: g */
    public final C19804c f144681g;

    /* JADX INFO: renamed from: h */
    public final int f144682h;

    /* JADX INFO: renamed from: i */
    public final C19804c f144683i;

    /* JADX INFO: renamed from: j */
    public final String f144684j;

    /* JADX INFO: renamed from: k */
    public final String f144685k;

    /* JADX INFO: renamed from: l */
    public final long f144686l;

    /* JADX INFO: renamed from: m */
    public final boolean f144687m;

    /* JADX INFO: renamed from: n */
    public final String f144688n;

    public C19805d(EnumC19806e enumC19806e, String str, int i3, long j3, String str2, long j4, C19804c c19804c, int i4, C19804c c19804c2, String str3, String str4, long j5, boolean z2, String str5) {
        this.f144675a = enumC19806e;
        this.f144676b = str;
        this.f144677c = i3;
        this.f144678d = j3;
        this.f144679e = str2;
        this.f144680f = j4;
        this.f144681g = c19804c;
        this.f144682h = i4;
        this.f144683i = c19804c2;
        this.f144684j = str3;
        this.f144685k = str4;
        this.f144686l = j5;
        this.f144687m = z2;
        this.f144688n = str5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C19805d.class != obj.getClass()) {
            return false;
        }
        C19805d c19805d = (C19805d) obj;
        if (this.f144677c != c19805d.f144677c || this.f144678d != c19805d.f144678d || this.f144680f != c19805d.f144680f || this.f144682h != c19805d.f144682h || this.f144686l != c19805d.f144686l || this.f144687m != c19805d.f144687m || this.f144675a != c19805d.f144675a || !this.f144676b.equals(c19805d.f144676b) || !this.f144679e.equals(c19805d.f144679e)) {
            return false;
        }
        C19804c c19804c = this.f144681g;
        if (c19804c == null ? c19805d.f144681g != null : !c19804c.equals(c19805d.f144681g)) {
            return false;
        }
        C19804c c19804c2 = this.f144683i;
        if (c19804c2 == null ? c19805d.f144683i != null : !c19804c2.equals(c19805d.f144683i)) {
            return false;
        }
        if (this.f144684j.equals(c19805d.f144684j) && this.f144685k.equals(c19805d.f144685k)) {
            return this.f144688n.equals(c19805d.f144688n);
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = ((((this.f144675a.hashCode() * 31) + this.f144676b.hashCode()) * 31) + this.f144677c) * 31;
        long j3 = this.f144678d;
        int iHashCode2 = (((iHashCode + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.f144679e.hashCode()) * 31;
        long j4 = this.f144680f;
        int i3 = (iHashCode2 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        C19804c c19804c = this.f144681g;
        int iHashCode3 = (((i3 + (c19804c != null ? c19804c.hashCode() : 0)) * 31) + this.f144682h) * 31;
        C19804c c19804c2 = this.f144683i;
        int iHashCode4 = (((((iHashCode3 + (c19804c2 != null ? c19804c2.hashCode() : 0)) * 31) + this.f144684j.hashCode()) * 31) + this.f144685k.hashCode()) * 31;
        long j5 = this.f144686l;
        return ((((iHashCode4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + (this.f144687m ? 1 : 0)) * 31) + this.f144688n.hashCode();
    }

    public String toString() {
        return "ProductInfo{type=" + this.f144675a + ", sku='" + this.f144676b + "', quantity=" + this.f144677c + ", priceMicros=" + this.f144678d + ", priceCurrency='" + this.f144679e + "', introductoryPriceMicros=" + this.f144680f + ", introductoryPricePeriod=" + this.f144681g + ", introductoryPriceCycles=" + this.f144682h + ", subscriptionPeriod=" + this.f144683i + ", signature='" + this.f144684j + "', purchaseToken='" + this.f144685k + "', purchaseTime=" + this.f144686l + ", autoRenewing=" + this.f144687m + ", purchaseOriginalJson='" + this.f144688n + "'}";
    }
}
