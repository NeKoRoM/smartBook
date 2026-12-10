package com.dynatrace.android.ragetap.detection;

/* JADX INFO: loaded from: classes4.dex */
public class TapEventData {

    /* JADX INFO: renamed from: a */
    private final float f69112a;

    /* JADX INFO: renamed from: b */
    private final float f69113b;

    /* JADX INFO: renamed from: c */
    private final long f69114c;

    /* JADX INFO: renamed from: d */
    private final long f69115d;

    public TapEventData(float f3, float f4, long j3, long j4) {
        this.f69112a = f3;
        this.f69113b = f4;
        this.f69114c = j3;
        this.f69115d = j4;
    }

    /* JADX INFO: renamed from: a */
    public long m61639a() {
        return this.f69114c;
    }

    /* JADX INFO: renamed from: b */
    public float m61640b() {
        return this.f69112a;
    }

    /* JADX INFO: renamed from: c */
    public float m61641c() {
        return this.f69113b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TapEventData tapEventData = (TapEventData) obj;
        return Float.compare(tapEventData.f69112a, this.f69112a) == 0 && Float.compare(tapEventData.f69113b, this.f69113b) == 0 && this.f69114c == tapEventData.f69114c && this.f69115d == tapEventData.f69115d;
    }

    public int hashCode() {
        float f3 = this.f69112a;
        int iFloatToIntBits = (f3 != 0.0f ? Float.floatToIntBits(f3) : 0) * 31;
        float f4 = this.f69113b;
        int iFloatToIntBits2 = (iFloatToIntBits + (f4 != 0.0f ? Float.floatToIntBits(f4) : 0)) * 31;
        long j3 = this.f69114c;
        int i3 = (iFloatToIntBits2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.f69115d;
        return i3 + ((int) (j4 ^ (j4 >>> 32)));
    }

    public String toString() {
        return "TapEventData{x=" + this.f69112a + ", y=" + this.f69113b + ", timestamp=" + this.f69114c + ", eventTime=" + this.f69115d + '}';
    }
}
