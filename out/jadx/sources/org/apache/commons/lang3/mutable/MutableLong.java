package org.apache.commons.lang3.mutable;

import org.apache.commons.lang3.math.NumberUtils;

/* JADX INFO: loaded from: classes6.dex */
public class MutableLong extends Number implements Comparable<MutableLong>, Mutable<Number> {

    /* JADX INFO: renamed from: b */
    private long f185691b;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(MutableLong mutableLong) {
        return NumberUtils.m163327c(this.f185691b, mutableLong.f185691b);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return this.f185691b;
    }

    public boolean equals(Object obj) {
        return (obj instanceof MutableLong) && this.f185691b == ((MutableLong) obj).longValue();
    }

    @Override // java.lang.Number
    public float floatValue() {
        return this.f185691b;
    }

    public int hashCode() {
        long j3 = this.f185691b;
        return (int) (j3 ^ (j3 >>> 32));
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) this.f185691b;
    }

    @Override // java.lang.Number
    public long longValue() {
        return this.f185691b;
    }

    public String toString() {
        return String.valueOf(this.f185691b);
    }
}
