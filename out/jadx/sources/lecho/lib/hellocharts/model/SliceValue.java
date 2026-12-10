package lecho.lib.hellocharts.model;

import com.json.C14170v8;
import java.util.Arrays;
import lecho.lib.hellocharts.util.ChartUtils;

/* JADX INFO: loaded from: classes10.dex */
public class SliceValue {

    /* JADX INFO: renamed from: b */
    private float f183287b;

    /* JADX INFO: renamed from: c */
    private float f183288c;

    /* JADX INFO: renamed from: d */
    private float f183289d;

    /* JADX INFO: renamed from: g */
    private char[] f183292g;

    /* JADX INFO: renamed from: a */
    private int f183286a = 2;

    /* JADX INFO: renamed from: e */
    private int f183290e = ChartUtils.f183414a;

    /* JADX INFO: renamed from: f */
    private int f183291f = ChartUtils.f183415b;

    public SliceValue(float f3) {
        m161023f(f3);
    }

    /* JADX INFO: renamed from: a */
    public void m161018a() {
        m161023f(this.f183288c + this.f183289d);
    }

    /* JADX INFO: renamed from: b */
    public int m161019b() {
        return this.f183290e;
    }

    /* JADX INFO: renamed from: c */
    public int m161020c() {
        return this.f183291f;
    }

    /* JADX INFO: renamed from: d */
    public char[] m161021d() {
        return this.f183292g;
    }

    /* JADX INFO: renamed from: e */
    public float m161022e() {
        return this.f183287b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SliceValue sliceValue = (SliceValue) obj;
        return this.f183290e == sliceValue.f183290e && this.f183291f == sliceValue.f183291f && Float.compare(sliceValue.f183289d, this.f183289d) == 0 && Float.compare(sliceValue.f183288c, this.f183288c) == 0 && this.f183286a == sliceValue.f183286a && Float.compare(sliceValue.f183287b, this.f183287b) == 0 && Arrays.equals(this.f183292g, sliceValue.f183292g);
    }

    /* JADX INFO: renamed from: f */
    public SliceValue m161023f(float f3) {
        this.f183287b = f3;
        this.f183288c = f3;
        this.f183289d = 0.0f;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public void m161024g(float f3) {
        this.f183287b = this.f183288c + (this.f183289d * f3);
    }

    public int hashCode() {
        float f3 = this.f183287b;
        int iFloatToIntBits = (f3 != 0.0f ? Float.floatToIntBits(f3) : 0) * 31;
        float f4 = this.f183288c;
        int iFloatToIntBits2 = (iFloatToIntBits + (f4 != 0.0f ? Float.floatToIntBits(f4) : 0)) * 31;
        float f5 = this.f183289d;
        int iFloatToIntBits3 = (((((((iFloatToIntBits2 + (f5 != 0.0f ? Float.floatToIntBits(f5) : 0)) * 31) + this.f183290e) * 31) + this.f183291f) * 31) + this.f183286a) * 31;
        char[] cArr = this.f183292g;
        return iFloatToIntBits3 + (cArr != null ? Arrays.hashCode(cArr) : 0);
    }

    public String toString() {
        return "SliceValue [value=" + this.f183287b + C14170v8.i.f104248e;
    }
}
