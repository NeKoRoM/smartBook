package org.apache.commons.lang3.math;

import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: loaded from: classes5.dex */
public final class Fraction extends Number implements Comparable<Fraction> {

    /* JADX INFO: renamed from: g */
    public static final Fraction f185649g = new Fraction(0, 1);

    /* JADX INFO: renamed from: h */
    public static final Fraction f185650h = new Fraction(1, 1);

    /* JADX INFO: renamed from: i */
    public static final Fraction f185651i = new Fraction(1, 2);

    /* JADX INFO: renamed from: j */
    public static final Fraction f185652j = new Fraction(1, 3);

    /* JADX INFO: renamed from: k */
    public static final Fraction f185653k = new Fraction(2, 3);

    /* JADX INFO: renamed from: l */
    public static final Fraction f185654l = new Fraction(1, 4);

    /* JADX INFO: renamed from: m */
    public static final Fraction f185655m = new Fraction(2, 4);

    /* JADX INFO: renamed from: n */
    public static final Fraction f185656n = new Fraction(3, 4);

    /* JADX INFO: renamed from: o */
    public static final Fraction f185657o = new Fraction(1, 5);

    /* JADX INFO: renamed from: p */
    public static final Fraction f185658p = new Fraction(2, 5);

    /* JADX INFO: renamed from: q */
    public static final Fraction f185659q = new Fraction(3, 5);

    /* JADX INFO: renamed from: r */
    public static final Fraction f185660r = new Fraction(4, 5);

    /* JADX INFO: renamed from: b */
    private final int f185661b;

    /* JADX INFO: renamed from: c */
    private final int f185662c;

    /* JADX INFO: renamed from: d */
    private transient int f185663d;

    /* JADX INFO: renamed from: f */
    private transient String f185664f;

    private Fraction(int i3, int i4) {
        this.f185661b = i3;
        this.f185662c = i4;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(Fraction fraction) {
        if (this == fraction) {
            return 0;
        }
        int i3 = this.f185661b;
        int i4 = fraction.f185661b;
        if (i3 == i4 && this.f185662c == fraction.f185662c) {
            return 0;
        }
        return Long.compare(((long) i3) * ((long) fraction.f185662c), ((long) i4) * ((long) this.f185662c));
    }

    /* JADX INFO: renamed from: b */
    public int m163323b() {
        return this.f185662c;
    }

    /* JADX INFO: renamed from: c */
    public int m163324c() {
        return this.f185661b;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return ((double) this.f185661b) / ((double) this.f185662c);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Fraction)) {
            return false;
        }
        Fraction fraction = (Fraction) obj;
        return m163324c() == fraction.m163324c() && m163323b() == fraction.m163323b();
    }

    @Override // java.lang.Number
    public float floatValue() {
        return this.f185661b / this.f185662c;
    }

    public int hashCode() {
        if (this.f185663d == 0) {
            this.f185663d = ((m163324c() + LevelPlayAdError.ERROR_CODE_LOAD_WHILE_SHOW) * 37) + m163323b();
        }
        return this.f185663d;
    }

    @Override // java.lang.Number
    public int intValue() {
        return this.f185661b / this.f185662c;
    }

    @Override // java.lang.Number
    public long longValue() {
        return ((long) this.f185661b) / ((long) this.f185662c);
    }

    public String toString() {
        if (this.f185664f == null) {
            this.f185664f = m163324c() + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + m163323b();
        }
        return this.f185664f;
    }
}
