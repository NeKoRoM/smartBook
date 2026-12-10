package org.apache.commons.lang3.mutable;

/* JADX INFO: loaded from: classes4.dex */
public class MutableFloat extends Number implements Comparable<MutableFloat>, Mutable<Number> {

    /* JADX INFO: renamed from: b */
    private float f185689b;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(MutableFloat mutableFloat) {
        return Float.compare(this.f185689b, mutableFloat.f185689b);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return this.f185689b;
    }

    public boolean equals(Object obj) {
        return (obj instanceof MutableFloat) && Float.floatToIntBits(((MutableFloat) obj).f185689b) == Float.floatToIntBits(this.f185689b);
    }

    @Override // java.lang.Number
    public float floatValue() {
        return this.f185689b;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f185689b);
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) this.f185689b;
    }

    @Override // java.lang.Number
    public long longValue() {
        return (long) this.f185689b;
    }

    public String toString() {
        return String.valueOf(this.f185689b);
    }
}
