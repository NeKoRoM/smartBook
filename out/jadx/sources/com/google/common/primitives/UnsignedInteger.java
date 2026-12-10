package com.google.common.primitives;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes8.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class UnsignedInteger extends Number implements Comparable<UnsignedInteger> {

    /* JADX INFO: renamed from: c */
    public static final UnsignedInteger f88137c = m81771b(0);

    /* JADX INFO: renamed from: d */
    public static final UnsignedInteger f88138d = m81771b(1);

    /* JADX INFO: renamed from: f */
    public static final UnsignedInteger f88139f = m81771b(-1);

    /* JADX INFO: renamed from: b */
    private final int f88140b;

    private UnsignedInteger(int i3) {
        this.f88140b = i3;
    }

    /* JADX INFO: renamed from: b */
    public static UnsignedInteger m81771b(int i3) {
        return new UnsignedInteger(i3);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(UnsignedInteger unsignedInteger) {
        Preconditions.m79303q(unsignedInteger);
        return UnsignedInts.m81774a(this.f88140b, unsignedInteger.f88140b);
    }

    /* JADX INFO: renamed from: c */
    public String m81773c(int i3) {
        return UnsignedInts.m81777d(this.f88140b, i3);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return longValue();
    }

    public boolean equals(Object obj) {
        return (obj instanceof UnsignedInteger) && this.f88140b == ((UnsignedInteger) obj).f88140b;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return longValue();
    }

    public int hashCode() {
        return this.f88140b;
    }

    @Override // java.lang.Number
    public int intValue() {
        return this.f88140b;
    }

    @Override // java.lang.Number
    public long longValue() {
        return UnsignedInts.m81776c(this.f88140b);
    }

    public String toString() {
        return m81773c(10);
    }
}
