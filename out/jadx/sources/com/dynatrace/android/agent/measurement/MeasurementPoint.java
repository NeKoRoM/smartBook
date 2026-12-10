package com.dynatrace.android.agent.measurement;

/* JADX INFO: loaded from: classes.dex */
public class MeasurementPoint {

    /* JADX INFO: renamed from: a */
    private final long f68880a;

    /* JADX INFO: renamed from: b */
    private final int f68881b;

    public MeasurementPoint(long j3, int i3) {
        this.f68880a = j3;
        this.f68881b = i3;
    }

    /* JADX INFO: renamed from: a */
    public int m61456a() {
        return this.f68881b;
    }

    /* JADX INFO: renamed from: b */
    public long m61457b() {
        return this.f68880a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MeasurementPoint measurementPoint = (MeasurementPoint) obj;
        return this.f68881b == measurementPoint.f68881b && this.f68880a == measurementPoint.f68880a;
    }

    public int hashCode() {
        int i3 = this.f68881b * 31;
        long j3 = this.f68880a;
        return i3 + ((int) (j3 ^ (j3 >>> 32)));
    }

    public String toString() {
        return "MeasurementPoint{sequenceNumber=" + this.f68881b + ", timestamp=" + this.f68880a + '}';
    }
}
