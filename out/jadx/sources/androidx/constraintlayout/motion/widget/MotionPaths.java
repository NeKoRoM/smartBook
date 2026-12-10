package androidx.constraintlayout.motion.widget;

import android.view.View;
import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintSet;
import com.json.C14170v8;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes5.dex */
class MotionPaths implements Comparable<MotionPaths> {

    /* JADX INFO: renamed from: v */
    static String[] f33702v = {C14170v8.h.f104147L, "x", "y", "width", "height", "pathRotate"};

    /* JADX INFO: renamed from: b */
    Easing f33703b;

    /* JADX INFO: renamed from: d */
    float f33705d;

    /* JADX INFO: renamed from: f */
    float f33706f;

    /* JADX INFO: renamed from: g */
    float f33707g;

    /* JADX INFO: renamed from: h */
    float f33708h;

    /* JADX INFO: renamed from: i */
    float f33709i;

    /* JADX INFO: renamed from: j */
    float f33710j;

    /* JADX INFO: renamed from: m */
    int f33713m;

    /* JADX INFO: renamed from: n */
    int f33714n;

    /* JADX INFO: renamed from: o */
    float f33715o;

    /* JADX INFO: renamed from: p */
    MotionController f33716p;

    /* JADX INFO: renamed from: q */
    LinkedHashMap f33717q;

    /* JADX INFO: renamed from: r */
    int f33718r;

    /* JADX INFO: renamed from: s */
    int f33719s;

    /* JADX INFO: renamed from: t */
    double[] f33720t;

    /* JADX INFO: renamed from: u */
    double[] f33721u;

    /* JADX INFO: renamed from: c */
    int f33704c = 0;

    /* JADX INFO: renamed from: k */
    float f33711k = Float.NaN;

    /* JADX INFO: renamed from: l */
    float f33712l = Float.NaN;

    public MotionPaths() {
        int i3 = Key.f33396f;
        this.f33713m = i3;
        this.f33714n = i3;
        this.f33715o = Float.NaN;
        this.f33716p = null;
        this.f33717q = new LinkedHashMap();
        this.f33718r = 0;
        this.f33720t = new double[18];
        this.f33721u = new double[18];
    }

    public MotionPaths(int i3, int i4, KeyPosition keyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        int i5 = Key.f33396f;
        this.f33713m = i5;
        this.f33714n = i5;
        this.f33715o = Float.NaN;
        this.f33716p = null;
        this.f33717q = new LinkedHashMap();
        this.f33718r = 0;
        this.f33720t = new double[18];
        this.f33721u = new double[18];
        if (motionPaths.f33714n != Key.f33396f) {
            m25920p(i3, i4, keyPosition, motionPaths, motionPaths2);
            return;
        }
        int i6 = keyPosition.f33452q;
        if (i6 == 1) {
            m25919n(keyPosition, motionPaths, motionPaths2);
        } else if (i6 != 2) {
            m25918m(keyPosition, motionPaths, motionPaths2);
        } else {
            m25921q(i3, i4, keyPosition, motionPaths, motionPaths2);
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m25907c(float f3, float f4) {
        if (Float.isNaN(f3) || Float.isNaN(f4)) {
            return Float.isNaN(f3) != Float.isNaN(f4);
        }
        return Math.abs(f3 - f4) > 1.0E-6f;
    }

    /* JADX INFO: renamed from: a */
    public void m25908a(ConstraintSet.Constraint constraint) {
        this.f33703b = Easing.m24647c(constraint.f34105d.f34196d);
        ConstraintSet.Motion motion = constraint.f34105d;
        this.f33713m = motion.f34197e;
        this.f33714n = motion.f34194b;
        this.f33711k = motion.f34201i;
        this.f33704c = motion.f34198f;
        this.f33719s = motion.f34195c;
        this.f33712l = constraint.f34104c.f34211e;
        this.f33715o = constraint.f34106e.f34126D;
        for (String str : constraint.f34108g.keySet()) {
            ConstraintAttribute constraintAttribute = (ConstraintAttribute) constraint.f34108g.get(str);
            if (constraintAttribute != null && constraintAttribute.m26103g()) {
                this.f33717q.put(str, constraintAttribute);
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(MotionPaths motionPaths) {
        return Float.compare(this.f33706f, motionPaths.f33706f);
    }

    /* JADX INFO: renamed from: d */
    void m25910d(MotionPaths motionPaths, boolean[] zArr, String[] strArr, boolean z2) {
        boolean zM25907c = m25907c(this.f33707g, motionPaths.f33707g);
        boolean zM25907c2 = m25907c(this.f33708h, motionPaths.f33708h);
        zArr[0] = zArr[0] | m25907c(this.f33706f, motionPaths.f33706f);
        boolean z3 = zM25907c | zM25907c2 | z2;
        zArr[1] = zArr[1] | z3;
        zArr[2] = z3 | zArr[2];
        zArr[3] = zArr[3] | m25907c(this.f33709i, motionPaths.f33709i);
        zArr[4] = m25907c(this.f33710j, motionPaths.f33710j) | zArr[4];
    }

    /* JADX INFO: renamed from: e */
    void m25911e(double[] dArr, int[] iArr) {
        float[] fArr = {this.f33706f, this.f33707g, this.f33708h, this.f33709i, this.f33710j, this.f33711k};
        int i3 = 0;
        for (int i4 : iArr) {
            if (i4 < 6) {
                dArr[i3] = fArr[i4];
                i3++;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    void m25912g(double d3, int[] iArr, double[] dArr, float[] fArr, int i3) {
        float fSin = this.f33707g;
        float fCos = this.f33708h;
        float f3 = this.f33709i;
        float f4 = this.f33710j;
        for (int i4 = 0; i4 < iArr.length; i4++) {
            float f5 = (float) dArr[i4];
            int i5 = iArr[i4];
            if (i5 == 1) {
                fSin = f5;
            } else if (i5 == 2) {
                fCos = f5;
            } else if (i5 == 3) {
                f3 = f5;
            } else if (i5 == 4) {
                f4 = f5;
            }
        }
        MotionController motionController = this.f33716p;
        if (motionController != null) {
            float[] fArr2 = new float[2];
            motionController.m25786i(d3, fArr2, new float[2]);
            float f6 = fArr2[0];
            float f7 = fArr2[1];
            double d4 = f6;
            double d5 = fSin;
            double d6 = fCos;
            fSin = (float) ((d4 + (Math.sin(d6) * d5)) - ((double) (f3 / 2.0f)));
            fCos = (float) ((((double) f7) - (d5 * Math.cos(d6))) - ((double) (f4 / 2.0f)));
        }
        fArr[i3] = fSin + (f3 / 2.0f) + 0.0f;
        fArr[i3 + 1] = fCos + (f4 / 2.0f) + 0.0f;
    }

    /* JADX INFO: renamed from: h */
    void m25913h(double d3, int[] iArr, double[] dArr, float[] fArr, double[] dArr2, float[] fArr2) {
        float f3 = this.f33707g;
        float f4 = this.f33708h;
        float f5 = this.f33709i;
        float f6 = this.f33710j;
        float f7 = 0.0f;
        float f8 = 0.0f;
        float f9 = 0.0f;
        float f10 = 0.0f;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            float f11 = (float) dArr[i3];
            float f12 = (float) dArr2[i3];
            int i4 = iArr[i3];
            if (i4 == 1) {
                f3 = f11;
                f7 = f12;
            } else if (i4 == 2) {
                f4 = f11;
                f9 = f12;
            } else if (i4 == 3) {
                f5 = f11;
                f8 = f12;
            } else if (i4 == 4) {
                f6 = f11;
                f10 = f12;
            }
        }
        float f13 = 2.0f;
        float f14 = (f8 / 2.0f) + f7;
        float fCos = (f10 / 2.0f) + f9;
        MotionController motionController = this.f33716p;
        if (motionController != null) {
            float[] fArr3 = new float[2];
            float[] fArr4 = new float[2];
            motionController.m25786i(d3, fArr3, fArr4);
            float f15 = fArr3[0];
            float f16 = fArr3[1];
            float f17 = fArr4[0];
            float f18 = fArr4[1];
            double d4 = f3;
            double d5 = f4;
            float fSin = (float) ((((double) f15) + (Math.sin(d5) * d4)) - ((double) (f5 / 2.0f)));
            float fCos2 = (float) ((((double) f16) - (d4 * Math.cos(d5))) - ((double) (f6 / 2.0f)));
            double d6 = f7;
            double d7 = f9;
            float fSin2 = (float) (((double) f17) + (Math.sin(d5) * d6) + (Math.cos(d5) * d7));
            fCos = (float) ((((double) f18) - (d6 * Math.cos(d5))) + (Math.sin(d5) * d7));
            f14 = fSin2;
            f3 = fSin;
            f4 = fCos2;
            f13 = 2.0f;
        }
        fArr[0] = f3 + (f5 / f13) + 0.0f;
        fArr[1] = f4 + (f6 / f13) + 0.0f;
        fArr2[0] = f14;
        fArr2[1] = fCos;
    }

    /* JADX INFO: renamed from: i */
    int m25914i(String str, double[] dArr, int i3) {
        ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f33717q.get(str);
        int i4 = 0;
        if (constraintAttribute == null) {
            return 0;
        }
        if (constraintAttribute.m26104h() == 1) {
            dArr[i3] = constraintAttribute.m26101e();
            return 1;
        }
        int iM26104h = constraintAttribute.m26104h();
        float[] fArr = new float[iM26104h];
        constraintAttribute.m26102f(fArr);
        while (i4 < iM26104h) {
            dArr[i3] = fArr[i4];
            i4++;
            i3++;
        }
        return iM26104h;
    }

    /* JADX INFO: renamed from: j */
    int m25915j(String str) {
        ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f33717q.get(str);
        if (constraintAttribute == null) {
            return 0;
        }
        return constraintAttribute.m26104h();
    }

    /* JADX INFO: renamed from: k */
    void m25916k(int[] iArr, double[] dArr, float[] fArr, int i3) {
        float f3 = this.f33707g;
        float fCos = this.f33708h;
        float f4 = this.f33709i;
        float f5 = this.f33710j;
        for (int i4 = 0; i4 < iArr.length; i4++) {
            float f6 = (float) dArr[i4];
            int i5 = iArr[i4];
            if (i5 == 1) {
                f3 = f6;
            } else if (i5 == 2) {
                fCos = f6;
            } else if (i5 == 3) {
                f4 = f6;
            } else if (i5 == 4) {
                f5 = f6;
            }
        }
        MotionController motionController = this.f33716p;
        if (motionController != null) {
            float fM25787j = motionController.m25787j();
            float fM25788k = this.f33716p.m25788k();
            double d3 = f3;
            double d4 = fCos;
            float fSin = (float) ((((double) fM25787j) + (Math.sin(d4) * d3)) - ((double) (f4 / 2.0f)));
            fCos = (float) ((((double) fM25788k) - (d3 * Math.cos(d4))) - ((double) (f5 / 2.0f)));
            f3 = fSin;
        }
        float f7 = f4 + f3;
        float f8 = f5 + fCos;
        Float.isNaN(Float.NaN);
        Float.isNaN(Float.NaN);
        fArr[i3] = f3 + 0.0f;
        fArr[i3 + 1] = fCos + 0.0f;
        fArr[i3 + 2] = f7 + 0.0f;
        fArr[i3 + 3] = fCos + 0.0f;
        fArr[i3 + 4] = f7 + 0.0f;
        fArr[i3 + 5] = f8 + 0.0f;
        fArr[i3 + 6] = f3 + 0.0f;
        fArr[i3 + 7] = f8 + 0.0f;
    }

    /* JADX INFO: renamed from: l */
    boolean m25917l(String str) {
        return this.f33717q.containsKey(str);
    }

    /* JADX INFO: renamed from: m */
    void m25918m(KeyPosition keyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        float f3 = keyPosition.f33397a / 100.0f;
        this.f33705d = f3;
        this.f33704c = keyPosition.f33445j;
        float f4 = Float.isNaN(keyPosition.f33446k) ? f3 : keyPosition.f33446k;
        float f5 = Float.isNaN(keyPosition.f33447l) ? f3 : keyPosition.f33447l;
        float f6 = motionPaths2.f33709i;
        float f7 = motionPaths.f33709i;
        float f8 = motionPaths2.f33710j;
        float f9 = motionPaths.f33710j;
        this.f33706f = this.f33705d;
        float f10 = motionPaths.f33707g;
        float f11 = motionPaths.f33708h;
        float f12 = (motionPaths2.f33707g + (f6 / 2.0f)) - ((f7 / 2.0f) + f10);
        float f13 = (motionPaths2.f33708h + (f8 / 2.0f)) - (f11 + (f9 / 2.0f));
        float f14 = (f6 - f7) * f4;
        float f15 = f14 / 2.0f;
        this.f33707g = (int) ((f10 + (f12 * f3)) - f15);
        float f16 = (f8 - f9) * f5;
        float f17 = f16 / 2.0f;
        this.f33708h = (int) ((f11 + (f13 * f3)) - f17);
        this.f33709i = (int) (f7 + f14);
        this.f33710j = (int) (f9 + f16);
        float f18 = Float.isNaN(keyPosition.f33448m) ? f3 : keyPosition.f33448m;
        float f19 = Float.isNaN(keyPosition.f33451p) ? 0.0f : keyPosition.f33451p;
        if (!Float.isNaN(keyPosition.f33449n)) {
            f3 = keyPosition.f33449n;
        }
        float f20 = Float.isNaN(keyPosition.f33450o) ? 0.0f : keyPosition.f33450o;
        this.f33718r = 0;
        this.f33707g = (int) (((motionPaths.f33707g + (f18 * f12)) + (f20 * f13)) - f15);
        this.f33708h = (int) (((motionPaths.f33708h + (f12 * f19)) + (f13 * f3)) - f17);
        this.f33703b = Easing.m24647c(keyPosition.f33443h);
        this.f33713m = keyPosition.f33444i;
    }

    /* JADX INFO: renamed from: n */
    void m25919n(KeyPosition keyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        float f3 = keyPosition.f33397a / 100.0f;
        this.f33705d = f3;
        this.f33704c = keyPosition.f33445j;
        float f4 = Float.isNaN(keyPosition.f33446k) ? f3 : keyPosition.f33446k;
        float f5 = Float.isNaN(keyPosition.f33447l) ? f3 : keyPosition.f33447l;
        float f6 = motionPaths2.f33709i - motionPaths.f33709i;
        float f7 = motionPaths2.f33710j - motionPaths.f33710j;
        this.f33706f = this.f33705d;
        if (!Float.isNaN(keyPosition.f33448m)) {
            f3 = keyPosition.f33448m;
        }
        float f8 = motionPaths.f33707g;
        float f9 = motionPaths.f33709i;
        float f10 = motionPaths.f33708h;
        float f11 = motionPaths.f33710j;
        float f12 = (motionPaths2.f33707g + (motionPaths2.f33709i / 2.0f)) - ((f9 / 2.0f) + f8);
        float f13 = (motionPaths2.f33708h + (motionPaths2.f33710j / 2.0f)) - ((f11 / 2.0f) + f10);
        float f14 = f12 * f3;
        float f15 = f6 * f4;
        float f16 = f15 / 2.0f;
        this.f33707g = (int) ((f8 + f14) - f16);
        float f17 = f3 * f13;
        float f18 = f7 * f5;
        float f19 = f18 / 2.0f;
        this.f33708h = (int) ((f10 + f17) - f19);
        this.f33709i = (int) (f9 + f15);
        this.f33710j = (int) (f11 + f18);
        float f20 = Float.isNaN(keyPosition.f33449n) ? 0.0f : keyPosition.f33449n;
        this.f33718r = 1;
        float f21 = (int) ((motionPaths.f33707g + f14) - f16);
        float f22 = (int) ((motionPaths.f33708h + f17) - f19);
        this.f33707g = f21 + ((-f13) * f20);
        this.f33708h = f22 + (f12 * f20);
        this.f33714n = this.f33714n;
        this.f33703b = Easing.m24647c(keyPosition.f33443h);
        this.f33713m = keyPosition.f33444i;
    }

    /* JADX INFO: renamed from: p */
    void m25920p(int i3, int i4, KeyPosition keyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        float fMin;
        float f3;
        float f4 = keyPosition.f33397a / 100.0f;
        this.f33705d = f4;
        this.f33704c = keyPosition.f33445j;
        this.f33718r = keyPosition.f33452q;
        float f5 = Float.isNaN(keyPosition.f33446k) ? f4 : keyPosition.f33446k;
        float f6 = Float.isNaN(keyPosition.f33447l) ? f4 : keyPosition.f33447l;
        float f7 = motionPaths2.f33709i;
        float f8 = motionPaths.f33709i;
        float f9 = motionPaths2.f33710j;
        float f10 = motionPaths.f33710j;
        this.f33706f = this.f33705d;
        this.f33709i = (int) (f8 + ((f7 - f8) * f5));
        this.f33710j = (int) (f10 + ((f9 - f10) * f6));
        int i5 = keyPosition.f33452q;
        if (i5 == 1) {
            float f11 = Float.isNaN(keyPosition.f33448m) ? f4 : keyPosition.f33448m;
            float f12 = motionPaths2.f33707g;
            float f13 = motionPaths.f33707g;
            this.f33707g = (f11 * (f12 - f13)) + f13;
            if (!Float.isNaN(keyPosition.f33449n)) {
                f4 = keyPosition.f33449n;
            }
            float f14 = motionPaths2.f33708h;
            float f15 = motionPaths.f33708h;
            this.f33708h = (f4 * (f14 - f15)) + f15;
        } else if (i5 != 2) {
            float f16 = Float.isNaN(keyPosition.f33448m) ? f4 : keyPosition.f33448m;
            float f17 = motionPaths2.f33707g;
            float f18 = motionPaths.f33707g;
            this.f33707g = (f16 * (f17 - f18)) + f18;
            if (!Float.isNaN(keyPosition.f33449n)) {
                f4 = keyPosition.f33449n;
            }
            float f19 = motionPaths2.f33708h;
            float f20 = motionPaths.f33708h;
            this.f33708h = (f4 * (f19 - f20)) + f20;
        } else {
            if (Float.isNaN(keyPosition.f33448m)) {
                float f21 = motionPaths2.f33707g;
                float f22 = motionPaths.f33707g;
                fMin = ((f21 - f22) * f4) + f22;
            } else {
                fMin = Math.min(f6, f5) * keyPosition.f33448m;
            }
            this.f33707g = fMin;
            if (Float.isNaN(keyPosition.f33449n)) {
                float f23 = motionPaths2.f33708h;
                float f24 = motionPaths.f33708h;
                f3 = (f4 * (f23 - f24)) + f24;
            } else {
                f3 = keyPosition.f33449n;
            }
            this.f33708h = f3;
        }
        this.f33714n = motionPaths.f33714n;
        this.f33703b = Easing.m24647c(keyPosition.f33443h);
        this.f33713m = keyPosition.f33444i;
    }

    /* JADX INFO: renamed from: q */
    void m25921q(int i3, int i4, KeyPosition keyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        float f3 = keyPosition.f33397a / 100.0f;
        this.f33705d = f3;
        this.f33704c = keyPosition.f33445j;
        float f4 = Float.isNaN(keyPosition.f33446k) ? f3 : keyPosition.f33446k;
        float f5 = Float.isNaN(keyPosition.f33447l) ? f3 : keyPosition.f33447l;
        float f6 = motionPaths2.f33709i;
        float f7 = motionPaths.f33709i;
        float f8 = motionPaths2.f33710j;
        float f9 = motionPaths.f33710j;
        this.f33706f = this.f33705d;
        float f10 = motionPaths.f33707g;
        float f11 = motionPaths.f33708h;
        float f12 = motionPaths2.f33707g + (f6 / 2.0f);
        float f13 = motionPaths2.f33708h + (f8 / 2.0f);
        float f14 = (f6 - f7) * f4;
        this.f33707g = (int) ((f10 + ((f12 - ((f7 / 2.0f) + f10)) * f3)) - (f14 / 2.0f));
        float f15 = (f8 - f9) * f5;
        this.f33708h = (int) ((f11 + ((f13 - (f11 + (f9 / 2.0f))) * f3)) - (f15 / 2.0f));
        this.f33709i = (int) (f7 + f14);
        this.f33710j = (int) (f9 + f15);
        this.f33718r = 2;
        if (!Float.isNaN(keyPosition.f33448m)) {
            this.f33707g = (int) (keyPosition.f33448m * ((int) (i3 - this.f33709i)));
        }
        if (!Float.isNaN(keyPosition.f33449n)) {
            this.f33708h = (int) (keyPosition.f33449n * ((int) (i4 - this.f33710j)));
        }
        this.f33714n = this.f33714n;
        this.f33703b = Easing.m24647c(keyPosition.f33443h);
        this.f33713m = keyPosition.f33444i;
    }

    /* JADX INFO: renamed from: r */
    void m25922r(float f3, float f4, float f5, float f6) {
        this.f33707g = f3;
        this.f33708h = f4;
        this.f33709i = f5;
        this.f33710j = f6;
    }

    /* JADX INFO: renamed from: s */
    void m25923s(float f3, float f4, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f5 = 0.0f;
        float f6 = 0.0f;
        float f7 = 0.0f;
        float f8 = 0.0f;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            float f9 = (float) dArr[i3];
            double d3 = dArr2[i3];
            int i4 = iArr[i3];
            if (i4 == 1) {
                f5 = f9;
            } else if (i4 == 2) {
                f7 = f9;
            } else if (i4 == 3) {
                f6 = f9;
            } else if (i4 == 4) {
                f8 = f9;
            }
        }
        float f10 = f5 - ((0.0f * f6) / 2.0f);
        float f11 = f7 - ((0.0f * f8) / 2.0f);
        fArr[0] = (f10 * (1.0f - f3)) + (((f6 * 1.0f) + f10) * f3) + 0.0f;
        fArr[1] = (f11 * (1.0f - f4)) + (((f8 * 1.0f) + f11) * f4) + 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: t */
    void m25924t(float f3, View view, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3, boolean z2) {
        float f4;
        float f5;
        float f6 = this.f33707g;
        float f7 = this.f33708h;
        float f8 = this.f33709i;
        float f9 = this.f33710j;
        if (iArr.length != 0 && this.f33720t.length <= iArr[iArr.length - 1]) {
            int i3 = iArr[iArr.length - 1] + 1;
            this.f33720t = new double[i3];
            this.f33721u = new double[i3];
        }
        Arrays.fill(this.f33720t, Double.NaN);
        for (int i4 = 0; i4 < iArr.length; i4++) {
            double[] dArr4 = this.f33720t;
            int i5 = iArr[i4];
            dArr4[i5] = dArr[i4];
            this.f33721u[i5] = dArr2[i4];
        }
        float f10 = Float.NaN;
        int i6 = 0;
        float f11 = 0.0f;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        while (true) {
            double[] dArr5 = this.f33720t;
            if (i6 >= dArr5.length) {
                break;
            }
            if (Double.isNaN(dArr5[i6]) && (dArr3 == null || dArr3[i6] == 0.0d)) {
                f5 = f10;
            } else {
                double d3 = dArr3 != null ? dArr3[i6] : 0.0d;
                if (!Double.isNaN(this.f33720t[i6])) {
                    d3 = this.f33720t[i6] + d3;
                }
                f5 = f10;
                float f15 = (float) d3;
                float f16 = (float) this.f33721u[i6];
                if (i6 == 1) {
                    f10 = f5;
                    f11 = f16;
                    f6 = f15;
                } else if (i6 == 2) {
                    f10 = f5;
                    f12 = f16;
                    f7 = f15;
                } else if (i6 == 3) {
                    f10 = f5;
                    f13 = f16;
                    f8 = f15;
                } else if (i6 == 4) {
                    f10 = f5;
                    f14 = f16;
                    f9 = f15;
                } else if (i6 == 5) {
                    f10 = f15;
                }
                i6++;
            }
            f10 = f5;
            i6++;
        }
        float f17 = f10;
        MotionController motionController = this.f33716p;
        if (motionController != null) {
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            motionController.m25786i(f3, fArr, fArr2);
            float f18 = fArr[0];
            float f19 = fArr[1];
            float f20 = fArr2[0];
            float f21 = fArr2[1];
            double d4 = f6;
            double d5 = f7;
            float fSin = (float) ((((double) f18) + (Math.sin(d5) * d4)) - ((double) (f8 / 2.0f)));
            f4 = f9;
            float fCos = (float) ((((double) f19) - (Math.cos(d5) * d4)) - ((double) (f9 / 2.0f)));
            double d6 = f11;
            double d7 = f12;
            float fSin2 = (float) (((double) f20) + (Math.sin(d5) * d6) + (Math.cos(d5) * d4 * d7));
            float fCos2 = (float) ((((double) f21) - (d6 * Math.cos(d5))) + (d4 * Math.sin(d5) * d7));
            if (dArr2.length >= 2) {
                dArr2[0] = fSin2;
                dArr2[1] = fCos2;
            }
            if (!Float.isNaN(f17)) {
                view.setRotation((float) (((double) f17) + Math.toDegrees(Math.atan2(fCos2, fSin2))));
            }
            f6 = fSin;
            f7 = fCos;
        } else {
            f4 = f9;
            if (!Float.isNaN(f17)) {
                view.setRotation((float) (((double) 0.0f) + ((double) f17) + Math.toDegrees(Math.atan2(f12 + (f14 / 2.0f), f11 + (f13 / 2.0f)))));
            }
        }
        if (view instanceof FloatLayout) {
            ((FloatLayout) view).mo25605a(f6, f7, f8 + f6, f7 + f4);
            return;
        }
        float f22 = f6 + 0.5f;
        int i7 = (int) f22;
        float f23 = f7 + 0.5f;
        int i8 = (int) f23;
        int i9 = (int) (f22 + f8);
        int i10 = (int) (f23 + f4);
        int i11 = i9 - i7;
        int i12 = i10 - i8;
        if (i11 != view.getMeasuredWidth() || i12 != view.getMeasuredHeight() || z2) {
            view.measure(View.MeasureSpec.makeMeasureSpec(i11, 1073741824), View.MeasureSpec.makeMeasureSpec(i12, 1073741824));
        }
        view.layout(i7, i8, i9, i10);
    }

    /* JADX INFO: renamed from: u */
    public void m25925u(MotionController motionController, MotionPaths motionPaths) {
        double d3 = ((this.f33707g + (this.f33709i / 2.0f)) - motionPaths.f33707g) - (motionPaths.f33709i / 2.0f);
        double d4 = ((this.f33708h + (this.f33710j / 2.0f)) - motionPaths.f33708h) - (motionPaths.f33710j / 2.0f);
        this.f33716p = motionController;
        this.f33707g = (float) Math.hypot(d4, d3);
        if (Float.isNaN(this.f33715o)) {
            this.f33708h = (float) (Math.atan2(d4, d3) + 1.5707963267948966d);
        } else {
            this.f33708h = (float) Math.toRadians(this.f33715o);
        }
    }
}
