package lecho.lib.hellocharts.model;

import com.json.C14170v8;
import java.util.Arrays;
import lecho.lib.hellocharts.util.ChartUtils;

/* JADX INFO: loaded from: classes14.dex */
public class SubcolumnValue {

    /* JADX INFO: renamed from: a */
    private float f183293a;

    /* JADX INFO: renamed from: b */
    private float f183294b;

    /* JADX INFO: renamed from: c */
    private float f183295c;

    /* JADX INFO: renamed from: d */
    private int f183296d = ChartUtils.f183414a;

    /* JADX INFO: renamed from: e */
    private int f183297e = ChartUtils.f183415b;

    /* JADX INFO: renamed from: f */
    private char[] f183298f;

    public SubcolumnValue(float f3) {
        m161030f(f3);
    }

    /* JADX INFO: renamed from: a */
    public void m161025a() {
        m161030f(this.f183294b + this.f183295c);
    }

    /* JADX INFO: renamed from: b */
    public int m161026b() {
        return this.f183296d;
    }

    /* JADX INFO: renamed from: c */
    public int m161027c() {
        return this.f183297e;
    }

    /* JADX INFO: renamed from: d */
    public char[] m161028d() {
        return this.f183298f;
    }

    /* JADX INFO: renamed from: e */
    public float m161029e() {
        return this.f183293a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SubcolumnValue subcolumnValue = (SubcolumnValue) obj;
        return this.f183296d == subcolumnValue.f183296d && this.f183297e == subcolumnValue.f183297e && Float.compare(subcolumnValue.f183295c, this.f183295c) == 0 && Float.compare(subcolumnValue.f183294b, this.f183294b) == 0 && Float.compare(subcolumnValue.f183293a, this.f183293a) == 0 && Arrays.equals(this.f183298f, subcolumnValue.f183298f);
    }

    /* JADX INFO: renamed from: f */
    public SubcolumnValue m161030f(float f3) {
        this.f183293a = f3;
        this.f183294b = f3;
        this.f183295c = 0.0f;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public void m161031g(float f3) {
        this.f183293a = this.f183294b + (this.f183295c * f3);
    }

    public int hashCode() {
        float f3 = this.f183293a;
        int iFloatToIntBits = (f3 != 0.0f ? Float.floatToIntBits(f3) : 0) * 31;
        float f4 = this.f183294b;
        int iFloatToIntBits2 = (iFloatToIntBits + (f4 != 0.0f ? Float.floatToIntBits(f4) : 0)) * 31;
        float f5 = this.f183295c;
        int iFloatToIntBits3 = (((((iFloatToIntBits2 + (f5 != 0.0f ? Float.floatToIntBits(f5) : 0)) * 31) + this.f183296d) * 31) + this.f183297e) * 31;
        char[] cArr = this.f183298f;
        return iFloatToIntBits3 + (cArr != null ? Arrays.hashCode(cArr) : 0);
    }

    public String toString() {
        return "ColumnValue [value=" + this.f183293a + C14170v8.i.f104248e;
    }
}
