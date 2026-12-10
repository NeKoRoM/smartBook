package org.apache.commons.lang3.mutable;

import org.apache.commons.lang3.math.NumberUtils;

/* JADX INFO: loaded from: classes11.dex */
public class MutableByte extends Number implements Comparable<MutableByte>, Mutable<Number> {

    /* JADX INFO: renamed from: b */
    private byte f185687b;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(MutableByte mutableByte) {
        return NumberUtils.m163325a(this.f185687b, mutableByte.f185687b);
    }

    @Override // java.lang.Number
    public byte byteValue() {
        return this.f185687b;
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return this.f185687b;
    }

    public boolean equals(Object obj) {
        return (obj instanceof MutableByte) && this.f185687b == ((MutableByte) obj).byteValue();
    }

    @Override // java.lang.Number
    public float floatValue() {
        return this.f185687b;
    }

    public int hashCode() {
        return this.f185687b;
    }

    @Override // java.lang.Number
    public int intValue() {
        return this.f185687b;
    }

    @Override // java.lang.Number
    public long longValue() {
        return this.f185687b;
    }

    public String toString() {
        return String.valueOf((int) this.f185687b);
    }
}
