package androidx.constraintlayout.core.motion;

import androidx.constraintlayout.core.motion.key.MotionKeyPosition;
import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.core.state.WidgetFrame;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import com.json.C14170v8;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class MotionPaths implements Comparable<MotionPaths> {

    /* JADX INFO: renamed from: v */
    static String[] f32262v = {C14170v8.h.f104147L, "x", "y", "width", "height", "pathRotate"};

    /* JADX INFO: renamed from: b */
    Easing f32263b;

    /* JADX INFO: renamed from: c */
    int f32264c;

    /* JADX INFO: renamed from: d */
    float f32265d;

    /* JADX INFO: renamed from: f */
    float f32266f;

    /* JADX INFO: renamed from: g */
    float f32267g;

    /* JADX INFO: renamed from: h */
    float f32268h;

    /* JADX INFO: renamed from: i */
    float f32269i;

    /* JADX INFO: renamed from: j */
    float f32270j;

    /* JADX INFO: renamed from: k */
    float f32271k;

    /* JADX INFO: renamed from: l */
    float f32272l;

    /* JADX INFO: renamed from: m */
    int f32273m;

    /* JADX INFO: renamed from: n */
    String f32274n;

    /* JADX INFO: renamed from: o */
    float f32275o;

    /* JADX INFO: renamed from: p */
    Motion f32276p;

    /* JADX INFO: renamed from: q */
    HashMap f32277q;

    /* JADX INFO: renamed from: r */
    int f32278r;

    /* JADX INFO: renamed from: s */
    int f32279s;

    /* JADX INFO: renamed from: t */
    double[] f32280t;

    /* JADX INFO: renamed from: u */
    double[] f32281u;

    public MotionPaths() {
        this.f32264c = 0;
        this.f32271k = Float.NaN;
        this.f32272l = Float.NaN;
        this.f32273m = -1;
        this.f32274n = null;
        this.f32275o = Float.NaN;
        this.f32276p = null;
        this.f32277q = new HashMap();
        this.f32278r = 0;
        this.f32280t = new double[18];
        this.f32281u = new double[18];
    }

    public MotionPaths(int i3, int i4, MotionKeyPosition motionKeyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        this.f32264c = 0;
        this.f32271k = Float.NaN;
        this.f32272l = Float.NaN;
        this.f32273m = -1;
        this.f32274n = null;
        this.f32275o = Float.NaN;
        this.f32276p = null;
        this.f32277q = new HashMap();
        this.f32278r = 0;
        this.f32280t = new double[18];
        this.f32281u = new double[18];
        if (motionPaths.f32274n != null) {
            m24570n(i3, i4, motionKeyPosition, motionPaths, motionPaths2);
            return;
        }
        int i5 = motionKeyPosition.f32356q;
        if (i5 == 1) {
            m24569m(motionKeyPosition, motionPaths, motionPaths2);
        } else if (i5 != 2) {
            m24568l(motionKeyPosition, motionPaths, motionPaths2);
        } else {
            m24571p(i3, i4, motionKeyPosition, motionPaths, motionPaths2);
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m24558c(float f3, float f4) {
        if (Float.isNaN(f3) || Float.isNaN(f4)) {
            return Float.isNaN(f3) != Float.isNaN(f4);
        }
        return Math.abs(f3 - f4) > 1.0E-6f;
    }

    /* JADX INFO: renamed from: a */
    public void m24559a(MotionWidget motionWidget) {
        ConstraintWidget constraintWidget;
        this.f32263b = Easing.m24647c(motionWidget.f32283b.f32289c);
        MotionWidget.Motion motion = motionWidget.f32283b;
        this.f32273m = motion.f32290d;
        this.f32274n = motion.f32287a;
        this.f32271k = motion.f32294h;
        this.f32264c = motion.f32291e;
        this.f32279s = motion.f32288b;
        this.f32272l = motionWidget.f32284c.f32303d;
        WidgetFrame widgetFrame = motionWidget.f32282a;
        if (widgetFrame != null && (constraintWidget = widgetFrame.f32854a) != null) {
            this.f32275o = constraintWidget.f33024K;
        }
        for (String str : motionWidget.m24598j()) {
            CustomVariable customVariableM24597i = motionWidget.m24597i(str);
            if (customVariableM24597i != null && customVariableM24597i.m24513l()) {
                this.f32277q.put(str, customVariableM24597i);
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(MotionPaths motionPaths) {
        return Float.compare(this.f32266f, motionPaths.f32266f);
    }

    /* JADX INFO: renamed from: d */
    void m24561d(MotionPaths motionPaths, boolean[] zArr, String[] strArr, boolean z2) {
        boolean zM24558c = m24558c(this.f32267g, motionPaths.f32267g);
        boolean zM24558c2 = m24558c(this.f32268h, motionPaths.f32268h);
        zArr[0] = zArr[0] | m24558c(this.f32266f, motionPaths.f32266f);
        zArr[1] = zArr[1] | (zM24558c || zM24558c2 || z2);
        zArr[2] = zArr[2] | (zM24558c || zM24558c2 || z2);
        zArr[3] = zArr[3] | m24558c(this.f32269i, motionPaths.f32269i);
        zArr[4] = m24558c(this.f32270j, motionPaths.f32270j) | zArr[4];
    }

    /* JADX INFO: renamed from: e */
    void m24562e(double[] dArr, int[] iArr) {
        float[] fArr = {this.f32266f, this.f32267g, this.f32268h, this.f32269i, this.f32270j, this.f32271k};
        int i3 = 0;
        for (int i4 : iArr) {
            if (i4 < 6) {
                dArr[i3] = fArr[i4];
                i3++;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    void m24563g(double d3, int[] iArr, double[] dArr, float[] fArr, int i3) {
        float fSin = this.f32267g;
        float fCos = this.f32268h;
        float f3 = this.f32269i;
        float f4 = this.f32270j;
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
        Motion motion = this.f32276p;
        if (motion != null) {
            float[] fArr2 = new float[2];
            motion.m24539k(d3, fArr2, new float[2]);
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
    void m24564h(double d3, int[] iArr, double[] dArr, float[] fArr, double[] dArr2, float[] fArr2) {
        float f3 = this.f32267g;
        float f4 = this.f32268h;
        float f5 = this.f32269i;
        float f6 = this.f32270j;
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
        Motion motion = this.f32276p;
        if (motion != null) {
            float[] fArr3 = new float[2];
            float[] fArr4 = new float[2];
            motion.m24539k(d3, fArr3, fArr4);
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
    int m24565i(String str, double[] dArr, int i3) {
        CustomVariable customVariable = (CustomVariable) this.f32277q.get(str);
        int i4 = 0;
        if (customVariable == null) {
            return 0;
        }
        if (customVariable.m24514m() == 1) {
            dArr[i3] = customVariable.m24511j();
            return 1;
        }
        int iM24514m = customVariable.m24514m();
        float[] fArr = new float[iM24514m];
        customVariable.m24512k(fArr);
        while (i4 < iM24514m) {
            dArr[i3] = fArr[i4];
            i4++;
            i3++;
        }
        return iM24514m;
    }

    /* JADX INFO: renamed from: j */
    int m24566j(String str) {
        CustomVariable customVariable = (CustomVariable) this.f32277q.get(str);
        if (customVariable == null) {
            return 0;
        }
        return customVariable.m24514m();
    }

    /* JADX INFO: renamed from: k */
    boolean m24567k(String str) {
        return this.f32277q.containsKey(str);
    }

    /* JADX INFO: renamed from: l */
    void m24568l(MotionKeyPosition motionKeyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        float f3 = motionKeyPosition.f32305a / 100.0f;
        this.f32265d = f3;
        this.f32264c = motionKeyPosition.f32349j;
        float f4 = Float.isNaN(motionKeyPosition.f32350k) ? f3 : motionKeyPosition.f32350k;
        float f5 = Float.isNaN(motionKeyPosition.f32351l) ? f3 : motionKeyPosition.f32351l;
        float f6 = motionPaths2.f32269i;
        float f7 = motionPaths.f32269i;
        float f8 = motionPaths2.f32270j;
        float f9 = motionPaths.f32270j;
        this.f32266f = this.f32265d;
        float f10 = motionPaths.f32267g;
        float f11 = motionPaths.f32268h;
        float f12 = (motionPaths2.f32267g + (f6 / 2.0f)) - ((f7 / 2.0f) + f10);
        float f13 = (motionPaths2.f32268h + (f8 / 2.0f)) - (f11 + (f9 / 2.0f));
        float f14 = (f6 - f7) * f4;
        float f15 = f14 / 2.0f;
        this.f32267g = (int) ((f10 + (f12 * f3)) - f15);
        float f16 = (f8 - f9) * f5;
        float f17 = f16 / 2.0f;
        this.f32268h = (int) ((f11 + (f13 * f3)) - f17);
        this.f32269i = (int) (f7 + f14);
        this.f32270j = (int) (f9 + f16);
        float f18 = Float.isNaN(motionKeyPosition.f32352m) ? f3 : motionKeyPosition.f32352m;
        float f19 = Float.isNaN(motionKeyPosition.f32355p) ? 0.0f : motionKeyPosition.f32355p;
        if (!Float.isNaN(motionKeyPosition.f32353n)) {
            f3 = motionKeyPosition.f32353n;
        }
        float f20 = Float.isNaN(motionKeyPosition.f32354o) ? 0.0f : motionKeyPosition.f32354o;
        this.f32278r = 0;
        this.f32267g = (int) (((motionPaths.f32267g + (f18 * f12)) + (f20 * f13)) - f15);
        this.f32268h = (int) (((motionPaths.f32268h + (f12 * f19)) + (f13 * f3)) - f17);
        this.f32263b = Easing.m24647c(motionKeyPosition.f32347h);
        this.f32273m = motionKeyPosition.f32348i;
    }

    /* JADX INFO: renamed from: m */
    void m24569m(MotionKeyPosition motionKeyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        float f3 = motionKeyPosition.f32305a / 100.0f;
        this.f32265d = f3;
        this.f32264c = motionKeyPosition.f32349j;
        float f4 = Float.isNaN(motionKeyPosition.f32350k) ? f3 : motionKeyPosition.f32350k;
        float f5 = Float.isNaN(motionKeyPosition.f32351l) ? f3 : motionKeyPosition.f32351l;
        float f6 = motionPaths2.f32269i - motionPaths.f32269i;
        float f7 = motionPaths2.f32270j - motionPaths.f32270j;
        this.f32266f = this.f32265d;
        if (!Float.isNaN(motionKeyPosition.f32352m)) {
            f3 = motionKeyPosition.f32352m;
        }
        float f8 = motionPaths.f32267g;
        float f9 = motionPaths.f32269i;
        float f10 = motionPaths.f32268h;
        float f11 = motionPaths.f32270j;
        float f12 = (motionPaths2.f32267g + (motionPaths2.f32269i / 2.0f)) - ((f9 / 2.0f) + f8);
        float f13 = (motionPaths2.f32268h + (motionPaths2.f32270j / 2.0f)) - ((f11 / 2.0f) + f10);
        float f14 = f12 * f3;
        float f15 = f6 * f4;
        float f16 = f15 / 2.0f;
        this.f32267g = (int) ((f8 + f14) - f16);
        float f17 = f3 * f13;
        float f18 = f7 * f5;
        float f19 = f18 / 2.0f;
        this.f32268h = (int) ((f10 + f17) - f19);
        this.f32269i = (int) (f9 + f15);
        this.f32270j = (int) (f11 + f18);
        float f20 = Float.isNaN(motionKeyPosition.f32353n) ? 0.0f : motionKeyPosition.f32353n;
        this.f32278r = 1;
        float f21 = (int) ((motionPaths.f32267g + f14) - f16);
        float f22 = (int) ((motionPaths.f32268h + f17) - f19);
        this.f32267g = f21 + ((-f13) * f20);
        this.f32268h = f22 + (f12 * f20);
        this.f32274n = this.f32274n;
        this.f32263b = Easing.m24647c(motionKeyPosition.f32347h);
        this.f32273m = motionKeyPosition.f32348i;
    }

    /* JADX INFO: renamed from: n */
    void m24570n(int i3, int i4, MotionKeyPosition motionKeyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        float fMin;
        float f3;
        float f4 = motionKeyPosition.f32305a / 100.0f;
        this.f32265d = f4;
        this.f32264c = motionKeyPosition.f32349j;
        this.f32278r = motionKeyPosition.f32356q;
        float f5 = Float.isNaN(motionKeyPosition.f32350k) ? f4 : motionKeyPosition.f32350k;
        float f6 = Float.isNaN(motionKeyPosition.f32351l) ? f4 : motionKeyPosition.f32351l;
        float f7 = motionPaths2.f32269i;
        float f8 = motionPaths.f32269i;
        float f9 = motionPaths2.f32270j;
        float f10 = motionPaths.f32270j;
        this.f32266f = this.f32265d;
        this.f32269i = (int) (f8 + ((f7 - f8) * f5));
        this.f32270j = (int) (f10 + ((f9 - f10) * f6));
        int i5 = motionKeyPosition.f32356q;
        if (i5 == 1) {
            float f11 = Float.isNaN(motionKeyPosition.f32352m) ? f4 : motionKeyPosition.f32352m;
            float f12 = motionPaths2.f32267g;
            float f13 = motionPaths.f32267g;
            this.f32267g = (f11 * (f12 - f13)) + f13;
            if (!Float.isNaN(motionKeyPosition.f32353n)) {
                f4 = motionKeyPosition.f32353n;
            }
            float f14 = motionPaths2.f32268h;
            float f15 = motionPaths.f32268h;
            this.f32268h = (f4 * (f14 - f15)) + f15;
        } else if (i5 != 2) {
            float f16 = Float.isNaN(motionKeyPosition.f32352m) ? f4 : motionKeyPosition.f32352m;
            float f17 = motionPaths2.f32267g;
            float f18 = motionPaths.f32267g;
            this.f32267g = (f16 * (f17 - f18)) + f18;
            if (!Float.isNaN(motionKeyPosition.f32353n)) {
                f4 = motionKeyPosition.f32353n;
            }
            float f19 = motionPaths2.f32268h;
            float f20 = motionPaths.f32268h;
            this.f32268h = (f4 * (f19 - f20)) + f20;
        } else {
            if (Float.isNaN(motionKeyPosition.f32352m)) {
                float f21 = motionPaths2.f32267g;
                float f22 = motionPaths.f32267g;
                fMin = ((f21 - f22) * f4) + f22;
            } else {
                fMin = Math.min(f6, f5) * motionKeyPosition.f32352m;
            }
            this.f32267g = fMin;
            if (Float.isNaN(motionKeyPosition.f32353n)) {
                float f23 = motionPaths2.f32268h;
                float f24 = motionPaths.f32268h;
                f3 = (f4 * (f23 - f24)) + f24;
            } else {
                f3 = motionKeyPosition.f32353n;
            }
            this.f32268h = f3;
        }
        this.f32274n = motionPaths.f32274n;
        this.f32263b = Easing.m24647c(motionKeyPosition.f32347h);
        this.f32273m = motionKeyPosition.f32348i;
    }

    /* JADX INFO: renamed from: p */
    void m24571p(int i3, int i4, MotionKeyPosition motionKeyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        float f3 = motionKeyPosition.f32305a / 100.0f;
        this.f32265d = f3;
        this.f32264c = motionKeyPosition.f32349j;
        float f4 = Float.isNaN(motionKeyPosition.f32350k) ? f3 : motionKeyPosition.f32350k;
        float f5 = Float.isNaN(motionKeyPosition.f32351l) ? f3 : motionKeyPosition.f32351l;
        float f6 = motionPaths2.f32269i;
        float f7 = motionPaths.f32269i;
        float f8 = motionPaths2.f32270j;
        float f9 = motionPaths.f32270j;
        this.f32266f = this.f32265d;
        float f10 = motionPaths.f32267g;
        float f11 = motionPaths.f32268h;
        float f12 = motionPaths2.f32267g + (f6 / 2.0f);
        float f13 = motionPaths2.f32268h + (f8 / 2.0f);
        float f14 = (f6 - f7) * f4;
        this.f32267g = (int) ((f10 + ((f12 - ((f7 / 2.0f) + f10)) * f3)) - (f14 / 2.0f));
        float f15 = (f8 - f9) * f5;
        this.f32268h = (int) ((f11 + ((f13 - (f11 + (f9 / 2.0f))) * f3)) - (f15 / 2.0f));
        this.f32269i = (int) (f7 + f14);
        this.f32270j = (int) (f9 + f15);
        this.f32278r = 2;
        if (!Float.isNaN(motionKeyPosition.f32352m)) {
            this.f32267g = (int) (motionKeyPosition.f32352m * (i3 - ((int) this.f32269i)));
        }
        if (!Float.isNaN(motionKeyPosition.f32353n)) {
            this.f32268h = (int) (motionKeyPosition.f32353n * (i4 - ((int) this.f32270j)));
        }
        this.f32274n = this.f32274n;
        this.f32263b = Easing.m24647c(motionKeyPosition.f32347h);
        this.f32273m = motionKeyPosition.f32348i;
    }

    /* JADX INFO: renamed from: q */
    void m24572q(float f3, float f4, float f5, float f6) {
        this.f32267g = f3;
        this.f32268h = f4;
        this.f32269i = f5;
        this.f32270j = f6;
    }

    /* JADX INFO: renamed from: r */
    void m24573r(float f3, float f4, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f5 = 0.0f;
        float f6 = 0.0f;
        float f7 = 0.0f;
        float f8 = 0.0f;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            float f9 = (float) dArr[i3];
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

    /* JADX INFO: renamed from: s */
    void m24574s(float f3, MotionWidget motionWidget, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3) {
        float f4;
        float f5;
        float f6 = this.f32267g;
        float f7 = this.f32268h;
        float f8 = this.f32269i;
        float f9 = this.f32270j;
        if (iArr.length != 0 && this.f32280t.length <= iArr[iArr.length - 1]) {
            int i3 = iArr[iArr.length - 1] + 1;
            this.f32280t = new double[i3];
            this.f32281u = new double[i3];
        }
        Arrays.fill(this.f32280t, Double.NaN);
        for (int i4 = 0; i4 < iArr.length; i4++) {
            double[] dArr4 = this.f32280t;
            int i5 = iArr[i4];
            dArr4[i5] = dArr[i4];
            this.f32281u[i5] = dArr2[i4];
        }
        float f10 = Float.NaN;
        int i6 = 0;
        float f11 = 0.0f;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        while (true) {
            double[] dArr5 = this.f32280t;
            if (i6 >= dArr5.length) {
                break;
            }
            if (Double.isNaN(dArr5[i6]) && (dArr3 == null || dArr3[i6] == 0.0d)) {
                f5 = f10;
            } else {
                double d3 = dArr3 != null ? dArr3[i6] : 0.0d;
                if (!Double.isNaN(this.f32280t[i6])) {
                    d3 = this.f32280t[i6] + d3;
                }
                f5 = f10;
                float f15 = (float) d3;
                float f16 = (float) this.f32281u[i6];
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
        Motion motion = this.f32276p;
        if (motion != null) {
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            motion.m24539k(f3, fArr, fArr2);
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
                motionWidget.m24587L((float) (((double) f17) + Math.toDegrees(Math.atan2(fCos2, fSin2))));
            }
            f6 = fSin;
            f7 = fCos;
        } else {
            f4 = f9;
            if (!Float.isNaN(f17)) {
                motionWidget.m24587L(((float) (((double) f17) + Math.toDegrees(Math.atan2(f12 + (f14 / 2.0f), f11 + (f13 / 2.0f))))) + 0.0f);
            }
        }
        float f22 = f6 + 0.5f;
        float f23 = f7 + 0.5f;
        motionWidget.m24580E((int) f22, (int) f23, (int) (f22 + f8), (int) (f23 + f4));
    }

    /* JADX INFO: renamed from: t */
    public void m24575t(Motion motion, MotionPaths motionPaths) {
        double d3 = ((this.f32267g + (this.f32269i / 2.0f)) - motionPaths.f32267g) - (motionPaths.f32269i / 2.0f);
        double d4 = ((this.f32268h + (this.f32270j / 2.0f)) - motionPaths.f32268h) - (motionPaths.f32270j / 2.0f);
        this.f32276p = motion;
        this.f32267g = (float) Math.hypot(d4, d3);
        if (Float.isNaN(this.f32275o)) {
            this.f32268h = (float) (Math.atan2(d4, d3) + 1.5707963267948966d);
        } else {
            this.f32268h = (float) Math.toRadians(this.f32275o);
        }
    }
}
