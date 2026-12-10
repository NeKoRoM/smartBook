package lecho.lib.hellocharts.model;

import com.json.C14170v8;
import java.util.Arrays;

/* JADX INFO: loaded from: classes12.dex */
public class PointValue {

    /* JADX INFO: renamed from: a */
    private float f183272a;

    /* JADX INFO: renamed from: b */
    private float f183273b;

    /* JADX INFO: renamed from: c */
    private float f183274c;

    /* JADX INFO: renamed from: d */
    private float f183275d;

    /* JADX INFO: renamed from: e */
    private float f183276e;

    /* JADX INFO: renamed from: f */
    private float f183277f;

    /* JADX INFO: renamed from: g */
    private char[] f183278g;

    public PointValue(float f3, float f4) {
        m161007e(f3, f4);
    }

    /* JADX INFO: renamed from: a */
    public void m161003a() {
        m161007e(this.f183274c + this.f183276e, this.f183275d + this.f183277f);
    }

    /* JADX INFO: renamed from: b */
    public char[] m161004b() {
        return this.f183278g;
    }

    /* JADX INFO: renamed from: c */
    public float m161005c() {
        return this.f183272a;
    }

    /* JADX INFO: renamed from: d */
    public float m161006d() {
        return this.f183273b;
    }

    /* JADX INFO: renamed from: e */
    public PointValue m161007e(float f3, float f4) {
        this.f183272a = f3;
        this.f183273b = f4;
        this.f183274c = f3;
        this.f183275d = f4;
        this.f183276e = 0.0f;
        this.f183277f = 0.0f;
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PointValue pointValue = (PointValue) obj;
        return Float.compare(pointValue.f183276e, this.f183276e) == 0 && Float.compare(pointValue.f183277f, this.f183277f) == 0 && Float.compare(pointValue.f183274c, this.f183274c) == 0 && Float.compare(pointValue.f183275d, this.f183275d) == 0 && Float.compare(pointValue.f183272a, this.f183272a) == 0 && Float.compare(pointValue.f183273b, this.f183273b) == 0 && Arrays.equals(this.f183278g, pointValue.f183278g);
    }

    /* JADX INFO: renamed from: f */
    public PointValue m161008f(String str) {
        this.f183278g = str.toCharArray();
        return this;
    }

    /* JADX INFO: renamed from: g */
    public void m161009g(float f3) {
        this.f183272a = this.f183274c + (this.f183276e * f3);
        this.f183273b = this.f183275d + (this.f183277f * f3);
    }

    public int hashCode() {
        float f3 = this.f183272a;
        int iFloatToIntBits = (f3 != 0.0f ? Float.floatToIntBits(f3) : 0) * 31;
        float f4 = this.f183273b;
        int iFloatToIntBits2 = (iFloatToIntBits + (f4 != 0.0f ? Float.floatToIntBits(f4) : 0)) * 31;
        float f5 = this.f183274c;
        int iFloatToIntBits3 = (iFloatToIntBits2 + (f5 != 0.0f ? Float.floatToIntBits(f5) : 0)) * 31;
        float f6 = this.f183275d;
        int iFloatToIntBits4 = (iFloatToIntBits3 + (f6 != 0.0f ? Float.floatToIntBits(f6) : 0)) * 31;
        float f7 = this.f183276e;
        int iFloatToIntBits5 = (iFloatToIntBits4 + (f7 != 0.0f ? Float.floatToIntBits(f7) : 0)) * 31;
        float f8 = this.f183277f;
        int iFloatToIntBits6 = (iFloatToIntBits5 + (f8 != 0.0f ? Float.floatToIntBits(f8) : 0)) * 31;
        char[] cArr = this.f183278g;
        return iFloatToIntBits6 + (cArr != null ? Arrays.hashCode(cArr) : 0);
    }

    public String toString() {
        return "PointValue [x=" + this.f183272a + ", y=" + this.f183273b + C14170v8.i.f104248e;
    }
}
