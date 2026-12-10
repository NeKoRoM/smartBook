package lecho.lib.hellocharts.model;

import com.json.C14170v8;
import java.util.Arrays;
import lecho.lib.hellocharts.util.ChartUtils;

/* JADX INFO: loaded from: classes8.dex */
public class BubbleValue {

    /* JADX INFO: renamed from: a */
    private float f183212a;

    /* JADX INFO: renamed from: b */
    private float f183213b;

    /* JADX INFO: renamed from: c */
    private float f183214c;

    /* JADX INFO: renamed from: d */
    private float f183215d;

    /* JADX INFO: renamed from: e */
    private float f183216e;

    /* JADX INFO: renamed from: f */
    private float f183217f;

    /* JADX INFO: renamed from: g */
    private float f183218g;

    /* JADX INFO: renamed from: h */
    private float f183219h;

    /* JADX INFO: renamed from: i */
    private float f183220i;

    /* JADX INFO: renamed from: j */
    private int f183221j = ChartUtils.f183414a;

    /* JADX INFO: renamed from: k */
    private int f183222k = ChartUtils.f183415b;

    /* JADX INFO: renamed from: l */
    private ValueShape f183223l = ValueShape.CIRCLE;

    /* JADX INFO: renamed from: m */
    private char[] f183224m;

    public BubbleValue(float f3, float f4, float f5) {
        m160936i(f3, f4, f5);
    }

    /* JADX INFO: renamed from: a */
    public void m160928a() {
        m160936i(this.f183215d + this.f183218g, this.f183216e + this.f183219h, this.f183217f + this.f183220i);
    }

    /* JADX INFO: renamed from: b */
    public int m160929b() {
        return this.f183221j;
    }

    /* JADX INFO: renamed from: c */
    public int m160930c() {
        return this.f183222k;
    }

    /* JADX INFO: renamed from: d */
    public char[] m160931d() {
        return this.f183224m;
    }

    /* JADX INFO: renamed from: e */
    public ValueShape m160932e() {
        return this.f183223l;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        BubbleValue bubbleValue = (BubbleValue) obj;
        return this.f183221j == bubbleValue.f183221j && this.f183222k == bubbleValue.f183222k && Float.compare(bubbleValue.f183218g, this.f183218g) == 0 && Float.compare(bubbleValue.f183219h, this.f183219h) == 0 && Float.compare(bubbleValue.f183220i, this.f183220i) == 0 && Float.compare(bubbleValue.f183215d, this.f183215d) == 0 && Float.compare(bubbleValue.f183216e, this.f183216e) == 0 && Float.compare(bubbleValue.f183217f, this.f183217f) == 0 && Float.compare(bubbleValue.f183212a, this.f183212a) == 0 && Float.compare(bubbleValue.f183213b, this.f183213b) == 0 && Float.compare(bubbleValue.f183214c, this.f183214c) == 0 && Arrays.equals(this.f183224m, bubbleValue.f183224m) && this.f183223l == bubbleValue.f183223l;
    }

    /* JADX INFO: renamed from: f */
    public float m160933f() {
        return this.f183212a;
    }

    /* JADX INFO: renamed from: g */
    public float m160934g() {
        return this.f183213b;
    }

    /* JADX INFO: renamed from: h */
    public float m160935h() {
        return this.f183214c;
    }

    public int hashCode() {
        float f3 = this.f183212a;
        int iFloatToIntBits = (f3 != 0.0f ? Float.floatToIntBits(f3) : 0) * 31;
        float f4 = this.f183213b;
        int iFloatToIntBits2 = (iFloatToIntBits + (f4 != 0.0f ? Float.floatToIntBits(f4) : 0)) * 31;
        float f5 = this.f183214c;
        int iFloatToIntBits3 = (iFloatToIntBits2 + (f5 != 0.0f ? Float.floatToIntBits(f5) : 0)) * 31;
        float f6 = this.f183215d;
        int iFloatToIntBits4 = (iFloatToIntBits3 + (f6 != 0.0f ? Float.floatToIntBits(f6) : 0)) * 31;
        float f7 = this.f183216e;
        int iFloatToIntBits5 = (iFloatToIntBits4 + (f7 != 0.0f ? Float.floatToIntBits(f7) : 0)) * 31;
        float f8 = this.f183217f;
        int iFloatToIntBits6 = (iFloatToIntBits5 + (f8 != 0.0f ? Float.floatToIntBits(f8) : 0)) * 31;
        float f9 = this.f183218g;
        int iFloatToIntBits7 = (iFloatToIntBits6 + (f9 != 0.0f ? Float.floatToIntBits(f9) : 0)) * 31;
        float f10 = this.f183219h;
        int iFloatToIntBits8 = (iFloatToIntBits7 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
        float f11 = this.f183220i;
        int iFloatToIntBits9 = (((((iFloatToIntBits8 + (f11 != 0.0f ? Float.floatToIntBits(f11) : 0)) * 31) + this.f183221j) * 31) + this.f183222k) * 31;
        ValueShape valueShape = this.f183223l;
        int iHashCode = (iFloatToIntBits9 + (valueShape != null ? valueShape.hashCode() : 0)) * 31;
        char[] cArr = this.f183224m;
        return iHashCode + (cArr != null ? Arrays.hashCode(cArr) : 0);
    }

    /* JADX INFO: renamed from: i */
    public BubbleValue m160936i(float f3, float f4, float f5) {
        this.f183212a = f3;
        this.f183213b = f4;
        this.f183214c = f5;
        this.f183215d = f3;
        this.f183216e = f4;
        this.f183217f = f5;
        this.f183218g = 0.0f;
        this.f183219h = 0.0f;
        this.f183220i = 0.0f;
        return this;
    }

    /* JADX INFO: renamed from: j */
    public void m160937j(float f3) {
        this.f183212a = this.f183215d + (this.f183218g * f3);
        this.f183213b = this.f183216e + (this.f183219h * f3);
        this.f183214c = this.f183217f + (this.f183220i * f3);
    }

    public String toString() {
        return "BubbleValue [x=" + this.f183212a + ", y=" + this.f183213b + ", z=" + this.f183214c + C14170v8.i.f104248e;
    }
}
