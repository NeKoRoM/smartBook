package org.apache.commons.lang3.mutable;

import org.apache.commons.lang3.math.NumberUtils;

/* JADX INFO: loaded from: classes10.dex */
public class MutableInt extends Number implements Comparable<MutableInt>, Mutable<Number> {

    /* JADX INFO: renamed from: b */
    private int f185690b;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(MutableInt mutableInt) {
        return NumberUtils.m163326b(this.f185690b, mutableInt.f185690b);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return this.f185690b;
    }

    public boolean equals(Object obj) {
        return (obj instanceof MutableInt) && this.f185690b == ((MutableInt) obj).intValue();
    }

    @Override // java.lang.Number
    public float floatValue() {
        return this.f185690b;
    }

    public int hashCode() {
        return this.f185690b;
    }

    @Override // java.lang.Number
    public int intValue() {
        return this.f185690b;
    }

    @Override // java.lang.Number
    public long longValue() {
        return this.f185690b;
    }

    public String toString() {
        return String.valueOf(this.f185690b);
    }
}
