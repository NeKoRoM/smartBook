package androidx.constraintlayout.core.motion;

import androidx.constraintlayout.core.motion.key.MotionKey;
import androidx.constraintlayout.core.motion.key.MotionKeyAttributes;
import androidx.constraintlayout.core.motion.key.MotionKeyCycle;
import androidx.constraintlayout.core.motion.key.MotionKeyPosition;
import androidx.constraintlayout.core.motion.key.MotionKeyTimeCycle;
import androidx.constraintlayout.core.motion.key.MotionKeyTrigger;
import androidx.constraintlayout.core.motion.utils.CurveFit;
import androidx.constraintlayout.core.motion.utils.DifferentialInterpolator;
import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.core.motion.utils.KeyCache;
import androidx.constraintlayout.core.motion.utils.KeyCycleOscillator;
import androidx.constraintlayout.core.motion.utils.KeyFrameArray;
import androidx.constraintlayout.core.motion.utils.Rect;
import androidx.constraintlayout.core.motion.utils.SplineSet;
import androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet;
import androidx.constraintlayout.core.motion.utils.TypedBundle;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.core.motion.utils.Utils;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class Motion implements TypedValues {

    /* JADX INFO: renamed from: H */
    Motion f32204H;

    /* JADX INFO: renamed from: b */
    MotionWidget f32206b;

    /* JADX INFO: renamed from: h */
    private CurveFit[] f32212h;

    /* JADX INFO: renamed from: i */
    private CurveFit f32213i;

    /* JADX INFO: renamed from: m */
    private int[] f32217m;

    /* JADX INFO: renamed from: n */
    private double[] f32218n;

    /* JADX INFO: renamed from: o */
    private double[] f32219o;

    /* JADX INFO: renamed from: p */
    private String[] f32220p;

    /* JADX INFO: renamed from: q */
    private int[] f32221q;

    /* JADX INFO: renamed from: w */
    private HashMap f32227w;

    /* JADX INFO: renamed from: x */
    private HashMap f32228x;

    /* JADX INFO: renamed from: y */
    private HashMap f32229y;

    /* JADX INFO: renamed from: z */
    private MotionKeyTrigger[] f32230z;

    /* JADX INFO: renamed from: a */
    Rect f32205a = new Rect();

    /* JADX INFO: renamed from: c */
    private int f32207c = 0;

    /* JADX INFO: renamed from: d */
    private MotionPaths f32208d = new MotionPaths();

    /* JADX INFO: renamed from: e */
    private MotionPaths f32209e = new MotionPaths();

    /* JADX INFO: renamed from: f */
    private MotionConstrainedPoint f32210f = new MotionConstrainedPoint();

    /* JADX INFO: renamed from: g */
    private MotionConstrainedPoint f32211g = new MotionConstrainedPoint();

    /* JADX INFO: renamed from: j */
    float f32214j = Float.NaN;

    /* JADX INFO: renamed from: k */
    float f32215k = 0.0f;

    /* JADX INFO: renamed from: l */
    float f32216l = 1.0f;

    /* JADX INFO: renamed from: r */
    private int f32222r = 4;

    /* JADX INFO: renamed from: s */
    private float[] f32223s = new float[4];

    /* JADX INFO: renamed from: t */
    private ArrayList f32224t = new ArrayList();

    /* JADX INFO: renamed from: u */
    private float[] f32225u = new float[1];

    /* JADX INFO: renamed from: v */
    private ArrayList f32226v = new ArrayList();

    /* JADX INFO: renamed from: A */
    private int f32197A = -1;

    /* JADX INFO: renamed from: B */
    private int f32198B = -1;

    /* JADX INFO: renamed from: C */
    private MotionWidget f32199C = null;

    /* JADX INFO: renamed from: D */
    private int f32200D = -1;

    /* JADX INFO: renamed from: E */
    private float f32201E = Float.NaN;

    /* JADX INFO: renamed from: F */
    private DifferentialInterpolator f32202F = null;

    /* JADX INFO: renamed from: G */
    private boolean f32203G = false;

    public Motion(MotionWidget motionWidget) {
        m24527A(motionWidget);
    }

    /* JADX INFO: renamed from: C */
    private void m24521C() {
        Motion motion = this.f32204H;
        if (motion == null) {
            return;
        }
        this.f32208d.m24575t(motion, motion.f32208d);
        MotionPaths motionPaths = this.f32209e;
        Motion motion2 = this.f32204H;
        motionPaths.m24575t(motion2, motion2.f32209e);
    }

    /* JADX INFO: renamed from: i */
    private float m24522i(float f3, float[] fArr) {
        float f4 = 0.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f5 = this.f32216l;
            if (f5 != 1.0d) {
                float f6 = this.f32215k;
                if (f3 < f6) {
                    f3 = 0.0f;
                }
                if (f3 > f6 && f3 < 1.0d) {
                    f3 = Math.min((f3 - f6) * f5, 1.0f);
                }
            }
        }
        Easing easing = this.f32208d.f32263b;
        float f7 = Float.NaN;
        for (MotionPaths motionPaths : this.f32224t) {
            Easing easing2 = motionPaths.f32263b;
            if (easing2 != null) {
                float f8 = motionPaths.f32265d;
                if (f8 < f3) {
                    easing = easing2;
                    f4 = f8;
                } else if (Float.isNaN(f7)) {
                    f7 = motionPaths.f32265d;
                }
            }
        }
        if (easing != null) {
            float f9 = (Float.isNaN(f7) ? 1.0f : f7) - f4;
            double d3 = (f3 - f4) / f9;
            f3 = (((float) easing.mo24648a(d3)) * f9) + f4;
            if (fArr != null) {
                fArr[0] = (float) easing.mo24649b(d3);
            }
        }
        return f3;
    }

    /* JADX INFO: renamed from: o */
    private static DifferentialInterpolator m24523o(int i3, String str, int i4) {
        if (i3 != -1) {
            return null;
        }
        final Easing easingM24647c = Easing.m24647c(str);
        return new DifferentialInterpolator() { // from class: androidx.constraintlayout.core.motion.Motion.1

            /* JADX INFO: renamed from: a */
            float f32231a;

            @Override // androidx.constraintlayout.core.motion.utils.DifferentialInterpolator
            public float getInterpolation(float f3) {
                this.f32231a = f3;
                return (float) easingM24647c.mo24648a(f3);
            }
        };
    }

    /* JADX INFO: renamed from: q */
    private float m24524q() {
        char c3;
        float[] fArr = new float[2];
        float f3 = 1.0f / 99;
        double d3 = 0.0d;
        double d4 = 0.0d;
        int i3 = 0;
        float fHypot = 0.0f;
        while (i3 < 100) {
            float f4 = i3 * f3;
            double dMo24648a = f4;
            Easing easing = this.f32208d.f32263b;
            float f5 = Float.NaN;
            float f6 = 0.0f;
            for (MotionPaths motionPaths : this.f32224t) {
                Easing easing2 = motionPaths.f32263b;
                if (easing2 != null) {
                    float f7 = motionPaths.f32265d;
                    if (f7 < f4) {
                        easing = easing2;
                        f6 = f7;
                    } else if (Float.isNaN(f5)) {
                        f5 = motionPaths.f32265d;
                    }
                }
            }
            if (easing != null) {
                if (Float.isNaN(f5)) {
                    f5 = 1.0f;
                }
                float f8 = f5 - f6;
                dMo24648a = (((float) easing.mo24648a((f4 - f6) / f8)) * f8) + f6;
            }
            this.f32212h[0].mo24629d(dMo24648a, this.f32218n);
            int i4 = i3;
            this.f32208d.m24563g(dMo24648a, this.f32217m, this.f32218n, fArr, 0);
            if (i4 > 0) {
                c3 = 0;
                fHypot += (float) Math.hypot(d4 - ((double) fArr[1]), d3 - ((double) fArr[0]));
            } else {
                c3 = 0;
            }
            d3 = fArr[c3];
            i3 = i4 + 1;
            d4 = fArr[1];
        }
        return fHypot;
    }

    /* JADX INFO: renamed from: s */
    private void m24525s(MotionPaths motionPaths) {
        MotionPaths motionPaths2 = null;
        for (MotionPaths motionPaths3 : this.f32224t) {
            if (motionPaths.f32266f == motionPaths3.f32266f) {
                motionPaths2 = motionPaths3;
            }
        }
        if (motionPaths2 != null) {
            this.f32224t.remove(motionPaths2);
        }
        int iBinarySearch = Collections.binarySearch(this.f32224t, motionPaths);
        if (iBinarySearch == 0) {
            Utils.m24736a("MotionController", " KeyPath position \"" + motionPaths.f32266f + "\" outside of range");
        }
        this.f32224t.add((-iBinarySearch) - 1, motionPaths);
    }

    /* JADX INFO: renamed from: u */
    private void m24526u(MotionPaths motionPaths) {
        motionPaths.m24572q(this.f32206b.m24578C(), this.f32206b.m24579D(), this.f32206b.m24577B(), this.f32206b.m24599k());
    }

    /* JADX INFO: renamed from: A */
    public void m24527A(MotionWidget motionWidget) {
        this.f32206b = motionWidget;
    }

    /* JADX INFO: renamed from: B */
    public void m24528B(int i3, int i4, float f3, long j3) {
        ArrayList arrayList;
        String[] strArr;
        int i5;
        CustomVariable customVariable;
        SplineSet splineSetM24696d;
        CustomVariable customVariable2;
        Integer num;
        SplineSet splineSetM24696d2;
        CustomVariable customVariable3;
        new HashSet();
        HashSet<String> hashSet = new HashSet();
        HashSet<String> hashSet2 = new HashSet();
        HashSet<String> hashSet3 = new HashSet();
        HashMap map = new HashMap();
        m24521C();
        int i6 = this.f32197A;
        if (i6 != -1) {
            MotionPaths motionPaths = this.f32208d;
            if (motionPaths.f32273m == -1) {
                motionPaths.f32273m = i6;
            }
        }
        this.f32210f.m24555e(this.f32211g, hashSet2);
        ArrayList<MotionKey> arrayList2 = this.f32226v;
        if (arrayList2 != null) {
            arrayList = null;
            for (MotionKey motionKey : arrayList2) {
                if (motionKey instanceof MotionKeyPosition) {
                    MotionKeyPosition motionKeyPosition = (MotionKeyPosition) motionKey;
                    m24525s(new MotionPaths(i3, i4, motionKeyPosition, this.f32208d, this.f32209e));
                    int i7 = motionKeyPosition.f32346g;
                    if (i7 != -1) {
                        this.f32207c = i7;
                    }
                } else if (motionKey instanceof MotionKeyCycle) {
                    motionKey.mo24618i(hashSet3);
                } else if (motionKey instanceof MotionKeyTimeCycle) {
                    motionKey.mo24618i(hashSet);
                } else if (motionKey instanceof MotionKeyTrigger) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((MotionKeyTrigger) motionKey);
                } else {
                    motionKey.mo24619j(map);
                    motionKey.mo24618i(hashSet2);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            this.f32230z = (MotionKeyTrigger[]) arrayList.toArray(new MotionKeyTrigger[0]);
        }
        char c3 = 1;
        if (!hashSet2.isEmpty()) {
            this.f32228x = new HashMap();
            for (String str : hashSet2) {
                if (str.startsWith("CUSTOM,")) {
                    KeyFrameArray.CustomVar customVar = new KeyFrameArray.CustomVar();
                    String str2 = str.split(StringUtils.COMMA)[c3];
                    for (MotionKey motionKey2 : this.f32226v) {
                        HashMap map2 = motionKey2.f32309e;
                        if (map2 != null && (customVariable3 = (CustomVariable) map2.get(str2)) != null) {
                            customVar.m24673a(motionKey2.f32305a, customVariable3);
                        }
                    }
                    splineSetM24696d2 = SplineSet.m24695c(str, customVar);
                } else {
                    splineSetM24696d2 = SplineSet.m24696d(str, j3);
                }
                if (splineSetM24696d2 != null) {
                    splineSetM24696d2.m24701g(str);
                    this.f32228x.put(str, splineSetM24696d2);
                }
                c3 = 1;
            }
            ArrayList<MotionKey> arrayList3 = this.f32226v;
            if (arrayList3 != null) {
                for (MotionKey motionKey3 : arrayList3) {
                    if (motionKey3 instanceof MotionKeyAttributes) {
                        motionKey3.mo24615f(this.f32228x);
                    }
                }
            }
            this.f32210f.m24552a(this.f32228x, 0);
            this.f32211g.m24552a(this.f32228x, 100);
            for (String str3 : this.f32228x.keySet()) {
                int iIntValue = (!map.containsKey(str3) || (num = (Integer) map.get(str3)) == null) ? 0 : num.intValue();
                SplineSet splineSet = (SplineSet) this.f32228x.get(str3);
                if (splineSet != null) {
                    splineSet.mo24702h(iIntValue);
                }
            }
        }
        if (!hashSet.isEmpty()) {
            if (this.f32227w == null) {
                this.f32227w = new HashMap();
            }
            for (String str4 : hashSet) {
                if (!this.f32227w.containsKey(str4)) {
                    if (str4.startsWith("CUSTOM,")) {
                        KeyFrameArray.CustomVar customVar2 = new KeyFrameArray.CustomVar();
                        String str5 = str4.split(StringUtils.COMMA)[1];
                        for (MotionKey motionKey4 : this.f32226v) {
                            HashMap map3 = motionKey4.f32309e;
                            if (map3 != null && (customVariable2 = (CustomVariable) map3.get(str5)) != null) {
                                customVar2.m24673a(motionKey4.f32305a, customVariable2);
                            }
                        }
                        splineSetM24696d = SplineSet.m24695c(str4, customVar2);
                    } else {
                        splineSetM24696d = SplineSet.m24696d(str4, j3);
                    }
                    if (splineSetM24696d != null) {
                        splineSetM24696d.m24701g(str4);
                    }
                }
            }
            ArrayList<MotionKey> arrayList4 = this.f32226v;
            if (arrayList4 != null) {
                for (MotionKey motionKey5 : arrayList4) {
                    if (motionKey5 instanceof MotionKeyTimeCycle) {
                        ((MotionKeyTimeCycle) motionKey5).m24624m(this.f32227w);
                    }
                }
            }
            for (String str6 : this.f32227w.keySet()) {
                ((TimeCycleSplineSet) this.f32227w.get(str6)).mo24723e(map.containsKey(str6) ? ((Integer) map.get(str6)).intValue() : 0);
            }
        }
        int size = this.f32224t.size();
        int i8 = size + 2;
        MotionPaths[] motionPathsArr = new MotionPaths[i8];
        motionPathsArr[0] = this.f32208d;
        motionPathsArr[size + 1] = this.f32209e;
        if (this.f32224t.size() > 0 && this.f32207c == MotionKey.f32304f) {
            this.f32207c = 0;
        }
        Iterator it = this.f32224t.iterator();
        int i9 = 1;
        while (it.hasNext()) {
            motionPathsArr[i9] = (MotionPaths) it.next();
            i9++;
        }
        HashSet hashSet4 = new HashSet();
        for (String str7 : this.f32209e.f32277q.keySet()) {
            if (this.f32208d.f32277q.containsKey(str7)) {
                if (!hashSet2.contains("CUSTOM," + str7)) {
                    hashSet4.add(str7);
                }
            }
        }
        String[] strArr2 = (String[]) hashSet4.toArray(new String[0]);
        this.f32220p = strArr2;
        this.f32221q = new int[strArr2.length];
        int i10 = 0;
        while (true) {
            strArr = this.f32220p;
            if (i10 >= strArr.length) {
                break;
            }
            String str8 = strArr[i10];
            this.f32221q[i10] = 0;
            for (int i11 = 0; i11 < i8; i11++) {
                if (motionPathsArr[i11].f32277q.containsKey(str8) && (customVariable = (CustomVariable) motionPathsArr[i11].f32277q.get(str8)) != null) {
                    int[] iArr = this.f32221q;
                    iArr[i10] = iArr[i10] + customVariable.m24514m();
                    break;
                }
            }
            i10++;
        }
        boolean z2 = motionPathsArr[0].f32273m != -1;
        int length = 18 + strArr.length;
        boolean[] zArr = new boolean[length];
        for (int i12 = 1; i12 < i8; i12++) {
            motionPathsArr[i12].m24561d(motionPathsArr[i12 - 1], zArr, this.f32220p, z2);
        }
        int i13 = 0;
        for (int i14 = 1; i14 < length; i14++) {
            if (zArr[i14]) {
                i13++;
            }
        }
        this.f32217m = new int[i13];
        int i15 = 2;
        int iMax = Math.max(2, i13);
        this.f32218n = new double[iMax];
        this.f32219o = new double[iMax];
        int i16 = 0;
        for (int i17 = 1; i17 < length; i17++) {
            if (zArr[i17]) {
                this.f32217m[i16] = i17;
                i16++;
            }
        }
        double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i8, this.f32217m.length);
        double[] dArr2 = new double[i8];
        for (int i18 = 0; i18 < i8; i18++) {
            motionPathsArr[i18].m24562e(dArr[i18], this.f32217m);
            dArr2[i18] = motionPathsArr[i18].f32265d;
        }
        int i19 = 0;
        while (true) {
            int[] iArr2 = this.f32217m;
            if (i19 >= iArr2.length) {
                break;
            }
            if (iArr2[i19] < MotionPaths.f32262v.length) {
                String str9 = MotionPaths.f32262v[this.f32217m[i19]] + " [";
                for (int i20 = 0; i20 < i8; i20++) {
                    str9 = str9 + dArr[i20][i19];
                }
            }
            i19++;
        }
        this.f32212h = new CurveFit[this.f32220p.length + 1];
        int i21 = 0;
        while (true) {
            String[] strArr3 = this.f32220p;
            if (i21 >= strArr3.length) {
                break;
            }
            String str10 = strArr3[i21];
            int i22 = 0;
            int i23 = 0;
            double[] dArr3 = null;
            double[][] dArr4 = null;
            while (i22 < i8) {
                if (motionPathsArr[i22].m24567k(str10)) {
                    if (dArr4 == null) {
                        dArr3 = new double[i8];
                        int[] iArr3 = new int[i15];
                        iArr3[1] = motionPathsArr[i22].m24566j(str10);
                        i5 = 0;
                        iArr3[0] = i8;
                        dArr4 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, iArr3);
                    } else {
                        i5 = 0;
                    }
                    MotionPaths motionPaths2 = motionPathsArr[i22];
                    dArr3[i23] = motionPaths2.f32265d;
                    motionPaths2.m24565i(str10, dArr4[i23], i5);
                    i23++;
                }
                i22++;
                i8 = i8;
                i15 = 2;
            }
            i21++;
            this.f32212h[i21] = CurveFit.m24645a(this.f32207c, Arrays.copyOf(dArr3, i23), (double[][]) Arrays.copyOf(dArr4, i23));
            i8 = i8;
            i15 = 2;
        }
        int i24 = i8;
        this.f32212h[0] = CurveFit.m24645a(this.f32207c, dArr2, dArr);
        if (motionPathsArr[0].f32273m != -1) {
            int[] iArr4 = new int[i24];
            double[] dArr5 = new double[i24];
            double[][] dArr6 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i24, 2);
            for (int i25 = 0; i25 < i24; i25++) {
                MotionPaths motionPaths3 = motionPathsArr[i25];
                iArr4[i25] = motionPaths3.f32273m;
                dArr5[i25] = motionPaths3.f32265d;
                double[] dArr7 = dArr6[i25];
                dArr7[0] = motionPaths3.f32267g;
                dArr7[1] = motionPaths3.f32268h;
            }
            this.f32213i = CurveFit.m24646b(iArr4, dArr5, dArr6);
        }
        this.f32229y = new HashMap();
        if (this.f32226v != null) {
            float fM24524q = Float.NaN;
            for (String str11 : hashSet3) {
                KeyCycleOscillator keyCycleOscillatorM24654c = KeyCycleOscillator.m24654c(str11);
                if (keyCycleOscillatorM24654c != null) {
                    if (keyCycleOscillatorM24654c.m24663j() && Float.isNaN(fM24524q)) {
                        fM24524q = m24524q();
                    }
                    keyCycleOscillatorM24654c.m24661h(str11);
                    this.f32229y.put(str11, keyCycleOscillatorM24654c);
                }
            }
            for (MotionKey motionKey6 : this.f32226v) {
                if (motionKey6 instanceof MotionKeyCycle) {
                    ((MotionKeyCycle) motionKey6).m24622m(this.f32229y);
                }
            }
            Iterator it2 = this.f32229y.values().iterator();
            while (it2.hasNext()) {
                ((KeyCycleOscillator) it2.next()).m24662i(fM24524q);
            }
        }
    }

    /* JADX INFO: renamed from: D */
    public void m24529D(Motion motion) {
        this.f32204H = motion;
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: a */
    public boolean mo24530a(int i3, int i4) {
        if (i3 == 509) {
            m24547w(i4);
            return true;
        }
        if (i3 != 610) {
            return i3 == 704;
        }
        this.f32200D = i4;
        return true;
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: b */
    public boolean mo24531b(int i3, float f3) {
        if (602 == i3) {
            this.f32201E = f3;
            return true;
        }
        if (600 != i3) {
            return false;
        }
        this.f32214j = f3;
        return true;
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: c */
    public boolean mo24532c(int i3, boolean z2) {
        return false;
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: d */
    public boolean mo24533d(int i3, String str) {
        if (705 == i3 || 611 == i3) {
            this.f32202F = m24523o(-1, str, 0);
            return true;
        }
        if (605 != i3) {
            return false;
        }
        this.f32208d.f32274n = str;
        return true;
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: e */
    public int mo24534e(String str) {
        return 0;
    }

    /* JADX INFO: renamed from: f */
    public void m24535f(MotionKey motionKey) {
        this.f32226v.add(motionKey);
    }

    /* JADX INFO: renamed from: g */
    public int m24536g(float[] fArr, int[] iArr, int[] iArr2) {
        if (fArr == null) {
            return 0;
        }
        double[] dArrMo24633h = this.f32212h[0].mo24633h();
        if (iArr != null) {
            Iterator it = this.f32224t.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                iArr[i3] = ((MotionPaths) it.next()).f32278r;
                i3++;
            }
        }
        if (iArr2 != null) {
            Iterator it2 = this.f32224t.iterator();
            int i4 = 0;
            while (it2.hasNext()) {
                iArr2[i4] = (int) (((MotionPaths) it2.next()).f32266f * 100.0f);
                i4++;
            }
        }
        int i5 = 0;
        for (int i6 = 0; i6 < dArrMo24633h.length; i6++) {
            this.f32212h[0].mo24629d(dArrMo24633h[i6], this.f32218n);
            this.f32208d.m24563g(dArrMo24633h[i6], this.f32217m, this.f32218n, fArr, i5);
            i5 += 2;
        }
        return i5 / 2;
    }

    /* JADX INFO: renamed from: h */
    public void m24537h(float[] fArr, int i3) {
        double dMo24648a;
        float f3 = 1.0f;
        float f4 = 1.0f / (i3 - 1);
        HashMap map = this.f32228x;
        SplineSet splineSet = map == null ? null : (SplineSet) map.get("translationX");
        HashMap map2 = this.f32228x;
        SplineSet splineSet2 = map2 == null ? null : (SplineSet) map2.get("translationY");
        HashMap map3 = this.f32229y;
        KeyCycleOscillator keyCycleOscillator = map3 == null ? null : (KeyCycleOscillator) map3.get("translationX");
        HashMap map4 = this.f32229y;
        KeyCycleOscillator keyCycleOscillator2 = map4 != null ? (KeyCycleOscillator) map4.get("translationY") : null;
        int i4 = 0;
        while (i4 < i3) {
            float fMin = i4 * f4;
            float f5 = this.f32216l;
            float f6 = 0.0f;
            if (f5 != f3) {
                float f7 = this.f32215k;
                if (fMin < f7) {
                    fMin = 0.0f;
                }
                if (fMin > f7 && fMin < 1.0d) {
                    fMin = Math.min((fMin - f7) * f5, f3);
                }
            }
            float f8 = fMin;
            double d3 = f8;
            Easing easing = this.f32208d.f32263b;
            float f9 = Float.NaN;
            for (MotionPaths motionPaths : this.f32224t) {
                Easing easing2 = motionPaths.f32263b;
                double d4 = d3;
                if (easing2 != null) {
                    float f10 = motionPaths.f32265d;
                    if (f10 < f8) {
                        f6 = f10;
                        easing = easing2;
                    } else if (Float.isNaN(f9)) {
                        f9 = motionPaths.f32265d;
                    }
                }
                d3 = d4;
            }
            double d5 = d3;
            if (easing != null) {
                if (Float.isNaN(f9)) {
                    f9 = 1.0f;
                }
                float f11 = f9 - f6;
                dMo24648a = (((float) easing.mo24648a((f8 - f6) / f11)) * f11) + f6;
            } else {
                dMo24648a = d5;
            }
            this.f32212h[0].mo24629d(dMo24648a, this.f32218n);
            CurveFit curveFit = this.f32213i;
            if (curveFit != null) {
                double[] dArr = this.f32218n;
                if (dArr.length > 0) {
                    curveFit.mo24629d(dMo24648a, dArr);
                }
            }
            int i5 = i4 * 2;
            int i6 = i4;
            this.f32208d.m24563g(dMo24648a, this.f32217m, this.f32218n, fArr, i5);
            if (keyCycleOscillator != null) {
                fArr[i5] = fArr[i5] + keyCycleOscillator.m24655a(f8);
            } else if (splineSet != null) {
                fArr[i5] = fArr[i5] + splineSet.m24697a(f8);
            }
            if (keyCycleOscillator2 != null) {
                int i7 = i5 + 1;
                fArr[i7] = fArr[i7] + keyCycleOscillator2.m24655a(f8);
            } else if (splineSet2 != null) {
                int i8 = i5 + 1;
                fArr[i8] = fArr[i8] + splineSet2.m24697a(f8);
            }
            i4 = i6 + 1;
            f3 = 1.0f;
        }
    }

    /* JADX INFO: renamed from: j */
    public String m24538j() {
        return this.f32208d.f32274n;
    }

    /* JADX INFO: renamed from: k */
    public void m24539k(double d3, float[] fArr, float[] fArr2) {
        double[] dArr = new double[4];
        double[] dArr2 = new double[4];
        this.f32212h[0].mo24629d(d3, dArr);
        this.f32212h[0].mo24632g(d3, dArr2);
        Arrays.fill(fArr2, 0.0f);
        this.f32208d.m24564h(d3, this.f32217m, dArr, fArr, dArr2, fArr2);
    }

    /* JADX INFO: renamed from: l */
    public void m24540l(float f3, float f4, float f5, float[] fArr) {
        double[] dArr;
        float fM24522i = m24522i(f3, this.f32225u);
        CurveFit[] curveFitArr = this.f32212h;
        int i3 = 0;
        if (curveFitArr == null) {
            MotionPaths motionPaths = this.f32209e;
            float f6 = motionPaths.f32267g;
            MotionPaths motionPaths2 = this.f32208d;
            float f7 = f6 - motionPaths2.f32267g;
            float f8 = motionPaths.f32268h - motionPaths2.f32268h;
            float f9 = (motionPaths.f32269i - motionPaths2.f32269i) + f7;
            float f10 = (motionPaths.f32270j - motionPaths2.f32270j) + f8;
            fArr[0] = (f7 * (1.0f - f4)) + (f9 * f4);
            fArr[1] = (f8 * (1.0f - f5)) + (f10 * f5);
            return;
        }
        double d3 = fM24522i;
        curveFitArr[0].mo24632g(d3, this.f32219o);
        this.f32212h[0].mo24629d(d3, this.f32218n);
        float f11 = this.f32225u[0];
        while (true) {
            dArr = this.f32219o;
            if (i3 >= dArr.length) {
                break;
            }
            dArr[i3] = dArr[i3] * ((double) f11);
            i3++;
        }
        CurveFit curveFit = this.f32213i;
        if (curveFit == null) {
            this.f32208d.m24573r(f4, f5, fArr, this.f32217m, dArr, this.f32218n);
            return;
        }
        double[] dArr2 = this.f32218n;
        if (dArr2.length > 0) {
            curveFit.mo24629d(d3, dArr2);
            this.f32213i.mo24632g(d3, this.f32219o);
            this.f32208d.m24573r(f4, f5, fArr, this.f32217m, this.f32219o, this.f32218n);
        }
    }

    /* JADX INFO: renamed from: m */
    public float m24541m() {
        return this.f32209e.f32267g;
    }

    /* JADX INFO: renamed from: n */
    public float m24542n() {
        return this.f32209e.f32268h;
    }

    /* JADX INFO: renamed from: p */
    public float m24543p() {
        return this.f32214j;
    }

    /* JADX INFO: renamed from: r */
    public MotionWidget m24544r() {
        return this.f32206b;
    }

    /* JADX INFO: renamed from: t */
    public boolean m24545t(MotionWidget motionWidget, float f3, long j3, KeyCache keyCache) {
        float fM24522i = m24522i(f3, null);
        int i3 = this.f32200D;
        if (i3 != -1) {
            float f4 = 1.0f / i3;
            float fFloor = ((float) Math.floor(fM24522i / f4)) * f4;
            float f5 = (fM24522i % f4) / f4;
            if (!Float.isNaN(this.f32201E)) {
                f5 = (f5 + this.f32201E) % 1.0f;
            }
            DifferentialInterpolator differentialInterpolator = this.f32202F;
            fM24522i = ((differentialInterpolator != null ? differentialInterpolator.getInterpolation(f5) : ((double) f5) > 0.5d ? 1.0f : 0.0f) * f4) + fFloor;
        }
        float f6 = fM24522i;
        HashMap map = this.f32228x;
        if (map != null) {
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                ((SplineSet) it.next()).mo24700f(motionWidget, f6);
            }
        }
        CurveFit[] curveFitArr = this.f32212h;
        if (curveFitArr != null) {
            double d3 = f6;
            curveFitArr[0].mo24629d(d3, this.f32218n);
            this.f32212h[0].mo24632g(d3, this.f32219o);
            CurveFit curveFit = this.f32213i;
            if (curveFit != null) {
                double[] dArr = this.f32218n;
                if (dArr.length > 0) {
                    curveFit.mo24629d(d3, dArr);
                    this.f32213i.mo24632g(d3, this.f32219o);
                }
            }
            if (!this.f32203G) {
                this.f32208d.m24574s(f6, motionWidget, this.f32217m, this.f32218n, this.f32219o, null);
            }
            if (this.f32198B != -1) {
                if (this.f32199C == null) {
                    this.f32199C = motionWidget.m24601m().m24594f(this.f32198B);
                }
                MotionWidget motionWidget2 = this.f32199C;
                if (motionWidget2 != null) {
                    float fM24610v = (motionWidget2.m24610v() + this.f32199C.m24596h()) / 2.0f;
                    float fM24600l = (this.f32199C.m24600l() + this.f32199C.m24604p()) / 2.0f;
                    if (motionWidget.m24604p() - motionWidget.m24600l() > 0 && motionWidget.m24596h() - motionWidget.m24610v() > 0) {
                        float fM24600l2 = fM24600l - motionWidget.m24600l();
                        float fM24610v2 = fM24610v - motionWidget.m24610v();
                        motionWidget.m24585J(fM24600l2);
                        motionWidget.m24586K(fM24610v2);
                    }
                }
            }
            int i4 = 1;
            while (true) {
                CurveFit[] curveFitArr2 = this.f32212h;
                if (i4 >= curveFitArr2.length) {
                    break;
                }
                curveFitArr2[i4].mo24630e(d3, this.f32223s);
                ((CustomVariable) this.f32208d.f32277q.get(this.f32220p[i4 - 1])).m24518q(motionWidget, this.f32223s);
                i4++;
            }
            MotionConstrainedPoint motionConstrainedPoint = this.f32210f;
            if (motionConstrainedPoint.f32239c == 0) {
                if (f6 <= 0.0f) {
                    motionWidget.m24592Q(motionConstrainedPoint.f32240d);
                } else if (f6 >= 1.0f) {
                    motionWidget.m24592Q(this.f32211g.f32240d);
                } else if (this.f32211g.f32240d != motionConstrainedPoint.f32240d) {
                    motionWidget.m24592Q(4);
                }
            }
            if (this.f32230z != null) {
                int i5 = 0;
                while (true) {
                    MotionKeyTrigger[] motionKeyTriggerArr = this.f32230z;
                    if (i5 >= motionKeyTriggerArr.length) {
                        break;
                    }
                    motionKeyTriggerArr[i5].m24626m(f6, motionWidget);
                    i5++;
                }
            }
        } else {
            MotionPaths motionPaths = this.f32208d;
            float f7 = motionPaths.f32267g;
            MotionPaths motionPaths2 = this.f32209e;
            float f8 = f7 + ((motionPaths2.f32267g - f7) * f6);
            float f9 = motionPaths.f32268h;
            float f10 = f9 + ((motionPaths2.f32268h - f9) * f6);
            float f11 = motionPaths.f32269i;
            float f12 = f11 + ((motionPaths2.f32269i - f11) * f6);
            float f13 = motionPaths.f32270j;
            float f14 = f8 + 0.5f;
            float f15 = f10 + 0.5f;
            motionWidget.m24580E((int) f14, (int) f15, (int) (f14 + f12), (int) (f15 + f13 + ((motionPaths2.f32270j - f13) * f6)));
        }
        HashMap map2 = this.f32229y;
        if (map2 == null) {
            return false;
        }
        for (KeyCycleOscillator keyCycleOscillator : map2.values()) {
            if (keyCycleOscillator instanceof KeyCycleOscillator.PathRotateSet) {
                double[] dArr2 = this.f32219o;
                ((KeyCycleOscillator.PathRotateSet) keyCycleOscillator).m24669k(motionWidget, f6, dArr2[0], dArr2[1]);
            } else {
                keyCycleOscillator.mo24660g(motionWidget, f6);
            }
        }
        return false;
    }

    public String toString() {
        return " start: x: " + this.f32208d.f32267g + " y: " + this.f32208d.f32268h + " end: x: " + this.f32209e.f32267g + " y: " + this.f32209e.f32268h;
    }

    /* JADX INFO: renamed from: v */
    public void m24546v(MotionWidget motionWidget) {
        MotionPaths motionPaths = this.f32209e;
        motionPaths.f32265d = 1.0f;
        motionPaths.f32266f = 1.0f;
        m24526u(motionPaths);
        this.f32209e.m24572q(motionWidget.m24600l(), motionWidget.m24610v(), motionWidget.m24577B(), motionWidget.m24599k());
        this.f32209e.m24559a(motionWidget);
        this.f32211g.m24557h(motionWidget);
    }

    /* JADX INFO: renamed from: w */
    public void m24547w(int i3) {
        this.f32197A = i3;
    }

    /* JADX INFO: renamed from: x */
    public void m24548x(float f3) {
        this.f32215k = f3;
    }

    /* JADX INFO: renamed from: y */
    public void m24549y(float f3) {
        this.f32216l = f3;
    }

    /* JADX INFO: renamed from: z */
    public void m24550z(MotionWidget motionWidget) {
        MotionPaths motionPaths = this.f32208d;
        motionPaths.f32265d = 0.0f;
        motionPaths.f32266f = 0.0f;
        motionPaths.m24572q(motionWidget.m24578C(), motionWidget.m24579D(), motionWidget.m24577B(), motionWidget.m24599k());
        this.f32208d.m24559a(motionWidget);
        this.f32210f.m24557h(motionWidget);
        TypedBundle typedBundleM25071j = motionWidget.m24576A().m25071j();
        if (typedBundleM25071j != null) {
            typedBundleM25071j.m24734g(this);
        }
    }
}
