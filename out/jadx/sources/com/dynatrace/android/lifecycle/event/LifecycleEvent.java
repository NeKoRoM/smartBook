package com.dynatrace.android.lifecycle.event;

import com.dynatrace.android.agent.measurement.MeasurementPoint;
import java.lang.Enum;

/* JADX INFO: loaded from: classes14.dex */
public class LifecycleEvent<T extends Enum<T>> {

    /* JADX INFO: renamed from: a */
    private final Enum f69089a;

    /* JADX INFO: renamed from: b */
    private final long f69090b;

    /* JADX INFO: renamed from: c */
    private final int f69091c;

    public LifecycleEvent(Enum r3, MeasurementPoint measurementPoint) {
        this.f69089a = r3;
        this.f69090b = measurementPoint.m61457b();
        this.f69091c = measurementPoint.m61456a();
    }

    /* JADX INFO: renamed from: a */
    public Enum m61618a() {
        return this.f69089a;
    }

    /* JADX INFO: renamed from: b */
    public int m61619b() {
        return this.f69091c;
    }

    /* JADX INFO: renamed from: c */
    public long m61620c() {
        return this.f69090b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        LifecycleEvent lifecycleEvent = (LifecycleEvent) obj;
        return this.f69090b == lifecycleEvent.f69090b && this.f69091c == lifecycleEvent.f69091c && this.f69089a == lifecycleEvent.f69089a;
    }

    public int hashCode() {
        int iHashCode = this.f69089a.hashCode() * 31;
        long j3 = this.f69090b;
        return ((iHashCode + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.f69091c;
    }

    public String toString() {
        return "LifecycleEvent{eventType=" + this.f69089a + ", timestamp=" + this.f69090b + ", sequenceNumber=" + this.f69091c + '}';
    }
}
