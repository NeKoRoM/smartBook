package com.dynatrace.android.ragetap.detection;

/* JADX INFO: loaded from: classes7.dex */
public class TapData {

    /* JADX INFO: renamed from: a */
    private final TapEventData f69110a;

    /* JADX INFO: renamed from: b */
    private final TapEventData f69111b;

    public TapData(TapEventData tapEventData, TapEventData tapEventData2) {
        this.f69110a = tapEventData;
        this.f69111b = tapEventData2;
    }

    /* JADX INFO: renamed from: a */
    public TapEventData m61637a() {
        return this.f69110a;
    }

    /* JADX INFO: renamed from: b */
    public TapEventData m61638b() {
        return this.f69111b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TapData tapData = (TapData) obj;
        return this.f69110a.equals(tapData.f69110a) && this.f69111b.equals(tapData.f69111b);
    }

    public int hashCode() {
        return (this.f69110a.hashCode() * 31) + this.f69111b.hashCode();
    }

    public String toString() {
        return "TapData{tapDown=" + this.f69110a + ", tapUp=" + this.f69111b + '}';
    }
}
