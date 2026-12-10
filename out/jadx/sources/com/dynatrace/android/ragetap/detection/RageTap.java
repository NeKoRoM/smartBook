package com.dynatrace.android.ragetap.detection;

/* JADX INFO: loaded from: classes12.dex */
public class RageTap {

    /* JADX INFO: renamed from: a */
    private final TapData f69092a;

    /* JADX INFO: renamed from: b */
    private final TapData f69093b;

    /* JADX INFO: renamed from: c */
    private final int f69094c;

    public RageTap(TapData tapData, TapData tapData2, int i3) {
        this.f69092a = tapData;
        this.f69093b = tapData2;
        this.f69094c = i3;
    }

    /* JADX INFO: renamed from: a */
    public TapData m61621a() {
        return this.f69092a;
    }

    /* JADX INFO: renamed from: b */
    public TapData m61622b() {
        return this.f69093b;
    }

    /* JADX INFO: renamed from: c */
    public int m61623c() {
        return this.f69094c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RageTap rageTap = (RageTap) obj;
        return this.f69094c == rageTap.f69094c && this.f69092a.equals(rageTap.f69092a) && this.f69093b.equals(rageTap.f69093b);
    }

    public int hashCode() {
        return (((this.f69092a.hashCode() * 31) + this.f69093b.hashCode()) * 31) + this.f69094c;
    }

    public String toString() {
        return "RageTap{firstTap=" + this.f69092a + ", lastTap=" + this.f69093b + ", numOfTaps=" + this.f69094c + '}';
    }
}
