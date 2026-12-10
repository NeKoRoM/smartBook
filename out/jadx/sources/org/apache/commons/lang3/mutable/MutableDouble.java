package org.apache.commons.lang3.mutable;

/* JADX INFO: loaded from: classes13.dex */
public class MutableDouble extends Number implements Comparable<MutableDouble>, Mutable<Number> {

    /* JADX INFO: renamed from: b */
    private double f185688b;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(MutableDouble mutableDouble) {
        return Double.compare(this.f185688b, mutableDouble.f185688b);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return this.f185688b;
    }

    public boolean equals(Object obj) {
        return (obj instanceof MutableDouble) && Double.doubleToLongBits(((MutableDouble) obj).f185688b) == Double.doubleToLongBits(this.f185688b);
    }

    @Override // java.lang.Number
    public float floatValue() {
        return (float) this.f185688b;
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.f185688b);
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) this.f185688b;
    }

    @Override // java.lang.Number
    public long longValue() {
        return (long) this.f185688b;
    }

    public String toString() {
        return String.valueOf(this.f185688b);
    }
}
