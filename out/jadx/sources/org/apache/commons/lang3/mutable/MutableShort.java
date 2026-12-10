package org.apache.commons.lang3.mutable;

import org.apache.commons.lang3.math.NumberUtils;

/* JADX INFO: loaded from: classes8.dex */
public class MutableShort extends Number implements Comparable<MutableShort>, Mutable<Number> {

    /* JADX INFO: renamed from: b */
    private short f185693b;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(MutableShort mutableShort) {
        return NumberUtils.m163328d(this.f185693b, mutableShort.f185693b);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return this.f185693b;
    }

    public boolean equals(Object obj) {
        return (obj instanceof MutableShort) && this.f185693b == ((MutableShort) obj).shortValue();
    }

    @Override // java.lang.Number
    public float floatValue() {
        return this.f185693b;
    }

    public int hashCode() {
        return this.f185693b;
    }

    @Override // java.lang.Number
    public int intValue() {
        return this.f185693b;
    }

    @Override // java.lang.Number
    public long longValue() {
        return this.f185693b;
    }

    @Override // java.lang.Number
    public short shortValue() {
        return this.f185693b;
    }

    public String toString() {
        return String.valueOf((int) this.f185693b);
    }
}
