package lecho.lib.hellocharts.model;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class AxisValue {

    /* JADX INFO: renamed from: a */
    private float f183204a;

    /* JADX INFO: renamed from: b */
    private char[] f183205b;

    public AxisValue(float f3) {
        m160918d(f3);
    }

    /* JADX INFO: renamed from: a */
    public char[] m160915a() {
        return this.f183205b;
    }

    /* JADX INFO: renamed from: b */
    public float m160916b() {
        return this.f183204a;
    }

    /* JADX INFO: renamed from: c */
    public AxisValue m160917c(String str) {
        this.f183205b = str.toCharArray();
        return this;
    }

    /* JADX INFO: renamed from: d */
    public AxisValue m160918d(float f3) {
        this.f183204a = f3;
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AxisValue axisValue = (AxisValue) obj;
        return Float.compare(axisValue.f183204a, this.f183204a) == 0 && Arrays.equals(this.f183205b, axisValue.f183205b);
    }

    public int hashCode() {
        float f3 = this.f183204a;
        int iFloatToIntBits = (f3 != 0.0f ? Float.floatToIntBits(f3) : 0) * 31;
        char[] cArr = this.f183205b;
        return iFloatToIntBits + (cArr != null ? Arrays.hashCode(cArr) : 0);
    }
}
