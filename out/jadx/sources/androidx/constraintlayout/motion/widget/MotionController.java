package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.core.motion.utils.CurveFit;
import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.core.motion.utils.KeyCache;
import androidx.constraintlayout.core.motion.utils.SplineSet;
import androidx.constraintlayout.core.motion.utils.VelocityMatrix;
import androidx.constraintlayout.motion.utils.CustomSupport;
import androidx.constraintlayout.motion.utils.ViewOscillator;
import androidx.constraintlayout.motion.utils.ViewSpline;
import androidx.constraintlayout.motion.utils.ViewState;
import androidx.constraintlayout.motion.utils.ViewTimeCycle;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class MotionController {

    /* JADX INFO: renamed from: B */
    private HashMap f33529B;

    /* JADX INFO: renamed from: C */
    private HashMap f33530C;

    /* JADX INFO: renamed from: D */
    private HashMap f33531D;

    /* JADX INFO: renamed from: E */
    private KeyTrigger[] f33532E;

    /* JADX INFO: renamed from: F */
    private int f33533F;

    /* JADX INFO: renamed from: G */
    private int f33534G;

    /* JADX INFO: renamed from: H */
    private View f33535H;

    /* JADX INFO: renamed from: I */
    private int f33536I;

    /* JADX INFO: renamed from: J */
    private float f33537J;

    /* JADX INFO: renamed from: K */
    private Interpolator f33538K;

    /* JADX INFO: renamed from: L */
    private boolean f33539L;

    /* JADX INFO: renamed from: b */
    View f33541b;

    /* JADX INFO: renamed from: c */
    int f33542c;

    /* JADX INFO: renamed from: e */
    String f33544e;

    /* JADX INFO: renamed from: k */
    private CurveFit[] f33550k;

    /* JADX INFO: renamed from: l */
    private CurveFit f33551l;

    /* JADX INFO: renamed from: p */
    float f33555p;

    /* JADX INFO: renamed from: q */
    float f33556q;

    /* JADX INFO: renamed from: r */
    private int[] f33557r;

    /* JADX INFO: renamed from: s */
    private double[] f33558s;

    /* JADX INFO: renamed from: t */
    private double[] f33559t;

    /* JADX INFO: renamed from: u */
    private String[] f33560u;

    /* JADX INFO: renamed from: v */
    private int[] f33561v;

    /* JADX INFO: renamed from: a */
    Rect f33540a = new Rect();

    /* JADX INFO: renamed from: d */
    boolean f33543d = false;

    /* JADX INFO: renamed from: f */
    private int f33545f = -1;

    /* JADX INFO: renamed from: g */
    private MotionPaths f33546g = new MotionPaths();

    /* JADX INFO: renamed from: h */
    private MotionPaths f33547h = new MotionPaths();

    /* JADX INFO: renamed from: i */
    private MotionConstrainedPoint f33548i = new MotionConstrainedPoint();

    /* JADX INFO: renamed from: j */
    private MotionConstrainedPoint f33549j = new MotionConstrainedPoint();

    /* JADX INFO: renamed from: m */
    float f33552m = Float.NaN;

    /* JADX INFO: renamed from: n */
    float f33553n = 0.0f;

    /* JADX INFO: renamed from: o */
    float f33554o = 1.0f;

    /* JADX INFO: renamed from: w */
    private int f33562w = 4;

    /* JADX INFO: renamed from: x */
    private float[] f33563x = new float[4];

    /* JADX INFO: renamed from: y */
    private ArrayList f33564y = new ArrayList();

    /* JADX INFO: renamed from: z */
    private float[] f33565z = new float[1];

    /* JADX INFO: renamed from: A */
    private ArrayList f33528A = new ArrayList();

    MotionController(View view) {
        int i3 = Key.f33396f;
        this.f33533F = i3;
        this.f33534G = i3;
        this.f33535H = null;
        this.f33536I = i3;
        this.f33537J = Float.NaN;
        this.f33538K = null;
        this.f33539L = false;
        m25776H(view);
    }

    /* JADX INFO: renamed from: g */
    private float m25764g(float f3, float[] fArr) {
        float f4 = 0.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f5 = this.f33554o;
            if (f5 != 1.0d) {
                float f6 = this.f33553n;
                if (f3 < f6) {
                    f3 = 0.0f;
                }
                if (f3 > f6 && f3 < 1.0d) {
                    f3 = Math.min((f3 - f6) * f5, 1.0f);
                }
            }
        }
        Easing easing = this.f33546g.f33703b;
        float f7 = Float.NaN;
        for (MotionPaths motionPaths : this.f33564y) {
            Easing easing2 = motionPaths.f33703b;
            if (easing2 != null) {
                float f8 = motionPaths.f33705d;
                if (f8 < f3) {
                    easing = easing2;
                    f4 = f8;
                } else if (Float.isNaN(f7)) {
                    f7 = motionPaths.f33705d;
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

    /* JADX INFO: renamed from: p */
    private static Interpolator m25765p(Context context, int i3, String str, int i4) {
        if (i3 == -2) {
            return AnimationUtils.loadInterpolator(context, i4);
        }
        if (i3 == -1) {
            final Easing easingM24647c = Easing.m24647c(str);
            return new Interpolator() { // from class: androidx.constraintlayout.motion.widget.MotionController.1
                @Override // android.animation.TimeInterpolator
                public float getInterpolation(float f3) {
                    return (float) easingM24647c.mo24648a(f3);
                }
            };
        }
        if (i3 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i3 == 1) {
            return new AccelerateInterpolator();
        }
        if (i3 == 2) {
            return new DecelerateInterpolator();
        }
        if (i3 == 4) {
            return new BounceInterpolator();
        }
        if (i3 != 5) {
            return null;
        }
        return new OvershootInterpolator();
    }

    /* JADX INFO: renamed from: s */
    private float m25766s() {
        char c3;
        float fHypot;
        float[] fArr = new float[2];
        float f3 = 1.0f / 99;
        double d3 = 0.0d;
        double d4 = 0.0d;
        float f4 = 0.0f;
        int i3 = 0;
        while (i3 < 100) {
            float f5 = i3 * f3;
            double dMo24648a = f5;
            Easing easing = this.f33546g.f33703b;
            float f6 = Float.NaN;
            float f7 = 0.0f;
            for (MotionPaths motionPaths : this.f33564y) {
                Easing easing2 = motionPaths.f33703b;
                if (easing2 != null) {
                    float f8 = motionPaths.f33705d;
                    if (f8 < f5) {
                        easing = easing2;
                        f7 = f8;
                    } else if (Float.isNaN(f6)) {
                        f6 = motionPaths.f33705d;
                    }
                }
            }
            if (easing != null) {
                if (Float.isNaN(f6)) {
                    f6 = 1.0f;
                }
                float f9 = f6 - f7;
                dMo24648a = (((float) easing.mo24648a((f5 - f7) / f9)) * f9) + f7;
            }
            this.f33550k[0].mo24629d(dMo24648a, this.f33558s);
            float f10 = f4;
            int i4 = i3;
            this.f33546g.m25912g(dMo24648a, this.f33557r, this.f33558s, fArr, 0);
            if (i4 > 0) {
                c3 = 0;
                fHypot = (float) (((double) f10) + Math.hypot(d4 - ((double) fArr[1]), d3 - ((double) fArr[0])));
            } else {
                c3 = 0;
                fHypot = f10;
            }
            d3 = fArr[c3];
            i3 = i4 + 1;
            f4 = fHypot;
            d4 = fArr[1];
        }
        return f4;
    }

    /* JADX INFO: renamed from: w */
    private void m25767w(MotionPaths motionPaths) {
        int iBinarySearch = Collections.binarySearch(this.f33564y, motionPaths);
        if (iBinarySearch == 0) {
            Log.e("MotionController", " KeyPath position \"" + motionPaths.f33706f + "\" outside of range");
        }
        this.f33564y.add((-iBinarySearch) - 1, motionPaths);
    }

    /* JADX INFO: renamed from: y */
    private void m25768y(MotionPaths motionPaths) {
        motionPaths.m25922r((int) this.f33541b.getX(), (int) this.f33541b.getY(), this.f33541b.getWidth(), this.f33541b.getHeight());
    }

    /* JADX INFO: renamed from: A */
    void m25769A(Rect rect, Rect rect2, int i3, int i4, int i5) {
        if (i3 == 1) {
            int i6 = rect.left + rect.right;
            rect2.left = ((rect.top + rect.bottom) - rect.width()) / 2;
            rect2.top = i5 - ((i6 + rect.height()) / 2);
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
            return;
        }
        if (i3 == 2) {
            int i7 = rect.left + rect.right;
            rect2.left = i4 - (((rect.top + rect.bottom) + rect.width()) / 2);
            rect2.top = (i7 - rect.height()) / 2;
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
            return;
        }
        if (i3 == 3) {
            int i8 = rect.left + rect.right;
            rect2.left = ((rect.height() / 2) + rect.top) - (i8 / 2);
            rect2.top = i5 - ((i8 + rect.height()) / 2);
            rect2.right = rect2.left + rect.width();
            rect2.bottom = rect2.top + rect.height();
            return;
        }
        if (i3 != 4) {
            return;
        }
        int i9 = rect.left + rect.right;
        rect2.left = i4 - (((rect.bottom + rect.top) + rect.width()) / 2);
        rect2.top = (i9 - rect.height()) / 2;
        rect2.right = rect2.left + rect.width();
        rect2.bottom = rect2.top + rect.height();
    }

    /* JADX INFO: renamed from: B */
    void m25770B(View view) {
        MotionPaths motionPaths = this.f33546g;
        motionPaths.f33705d = 0.0f;
        motionPaths.f33706f = 0.0f;
        this.f33539L = true;
        motionPaths.m25922r(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.f33547h.m25922r(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.f33548i.m25763k(view);
        this.f33549j.m25763k(view);
    }

    /* JADX INFO: renamed from: C */
    void m25771C(Rect rect, ConstraintSet constraintSet, int i3, int i4) {
        int i5 = constraintSet.f34098d;
        if (i5 != 0) {
            m25769A(rect, this.f33540a, i5, i3, i4);
            rect = this.f33540a;
        }
        MotionPaths motionPaths = this.f33547h;
        motionPaths.f33705d = 1.0f;
        motionPaths.f33706f = 1.0f;
        m25768y(motionPaths);
        this.f33547h.m25922r(rect.left, rect.top, rect.width(), rect.height());
        this.f33547h.m25908a(constraintSet.m26159B(this.f33542c));
        this.f33549j.m25762j(rect, constraintSet, i5, this.f33542c);
    }

    /* JADX INFO: renamed from: D */
    public void m25772D(int i3) {
        this.f33533F = i3;
    }

    /* JADX INFO: renamed from: E */
    void m25773E(View view) {
        MotionPaths motionPaths = this.f33546g;
        motionPaths.f33705d = 0.0f;
        motionPaths.f33706f = 0.0f;
        motionPaths.m25922r(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.f33548i.m25763k(view);
    }

    /* JADX INFO: renamed from: F */
    void m25774F(Rect rect, ConstraintSet constraintSet, int i3, int i4) {
        int i5 = constraintSet.f34098d;
        if (i5 != 0) {
            m25769A(rect, this.f33540a, i5, i3, i4);
        }
        MotionPaths motionPaths = this.f33546g;
        motionPaths.f33705d = 0.0f;
        motionPaths.f33706f = 0.0f;
        m25768y(motionPaths);
        this.f33546g.m25922r(rect.left, rect.top, rect.width(), rect.height());
        ConstraintSet.Constraint constraintM26159B = constraintSet.m26159B(this.f33542c);
        this.f33546g.m25908a(constraintM26159B);
        this.f33552m = constraintM26159B.f34105d.f34199g;
        this.f33548i.m25762j(rect, constraintSet, i5, this.f33542c);
        this.f33534G = constraintM26159B.f34107f.f34221i;
        ConstraintSet.Motion motion = constraintM26159B.f34105d;
        this.f33536I = motion.f34203k;
        this.f33537J = motion.f34202j;
        Context context = this.f33541b.getContext();
        ConstraintSet.Motion motion2 = constraintM26159B.f34105d;
        this.f33538K = m25765p(context, motion2.f34205m, motion2.f34204l, motion2.f34206n);
    }

    /* JADX INFO: renamed from: G */
    public void m25775G(ViewState viewState, View view, int i3, int i4, int i5) {
        MotionPaths motionPaths = this.f33546g;
        motionPaths.f33705d = 0.0f;
        motionPaths.f33706f = 0.0f;
        Rect rect = new Rect();
        if (i3 == 1) {
            int i6 = viewState.f33379b + viewState.f33381d;
            rect.left = ((viewState.f33380c + viewState.f33382e) - viewState.m25591b()) / 2;
            rect.top = i4 - ((i6 + viewState.m25590a()) / 2);
            rect.right = rect.left + viewState.m25591b();
            rect.bottom = rect.top + viewState.m25590a();
        } else if (i3 == 2) {
            int i7 = viewState.f33379b + viewState.f33381d;
            rect.left = i5 - (((viewState.f33380c + viewState.f33382e) + viewState.m25591b()) / 2);
            rect.top = (i7 - viewState.m25590a()) / 2;
            rect.right = rect.left + viewState.m25591b();
            rect.bottom = rect.top + viewState.m25590a();
        }
        this.f33546g.m25922r(rect.left, rect.top, rect.width(), rect.height());
        this.f33548i.m25761i(rect, view, i3, viewState.f33378a);
    }

    /* JADX INFO: renamed from: H */
    public void m25776H(View view) {
        this.f33541b = view;
        this.f33542c = view.getId();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            this.f33544e = ((ConstraintLayout.LayoutParams) layoutParams).m26125a();
        }
    }

    /* JADX INFO: renamed from: I */
    public void m25777I(int i3, int i4, float f3, long j3) {
        ArrayList arrayList;
        String[] strArr;
        ConstraintAttribute constraintAttribute;
        ViewTimeCycle viewTimeCycleM25593h;
        ConstraintAttribute constraintAttribute2;
        Integer num;
        ViewSpline viewSplineM25586j;
        ConstraintAttribute constraintAttribute3;
        new HashSet();
        HashSet<String> hashSet = new HashSet();
        HashSet<String> hashSet2 = new HashSet();
        HashSet<String> hashSet3 = new HashSet();
        HashMap map = new HashMap();
        int i5 = this.f33533F;
        if (i5 != Key.f33396f) {
            this.f33546g.f33713m = i5;
        }
        this.f33548i.m25759g(this.f33549j, hashSet2);
        ArrayList<Key> arrayList2 = this.f33528A;
        if (arrayList2 != null) {
            arrayList = null;
            for (Key key : arrayList2) {
                if (key instanceof KeyPosition) {
                    KeyPosition keyPosition = (KeyPosition) key;
                    m25767w(new MotionPaths(i3, i4, keyPosition, this.f33546g, this.f33547h));
                    int i6 = keyPosition.f33456g;
                    if (i6 != Key.f33396f) {
                        this.f33545f = i6;
                    }
                } else if (key instanceof KeyCycle) {
                    key.mo25609d(hashSet3);
                } else if (key instanceof KeyTimeCycle) {
                    key.mo25609d(hashSet);
                } else if (key instanceof KeyTrigger) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((KeyTrigger) key);
                } else {
                    key.mo25613h(map);
                    key.mo25609d(hashSet2);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            this.f33532E = (KeyTrigger[]) arrayList.toArray(new KeyTrigger[0]);
        }
        char c3 = 1;
        if (!hashSet2.isEmpty()) {
            this.f33530C = new HashMap();
            for (String str : hashSet2) {
                if (str.startsWith("CUSTOM,")) {
                    SparseArray sparseArray = new SparseArray();
                    String str2 = str.split(StringUtils.COMMA)[1];
                    for (Key key2 : this.f33528A) {
                        HashMap map2 = key2.f33401e;
                        if (map2 != null && (constraintAttribute3 = (ConstraintAttribute) map2.get(str2)) != null) {
                            sparseArray.append(key2.f33397a, constraintAttribute3);
                        }
                    }
                    viewSplineM25586j = ViewSpline.m25585i(str, sparseArray);
                } else {
                    viewSplineM25586j = ViewSpline.m25586j(str);
                }
                if (viewSplineM25586j != null) {
                    viewSplineM25586j.m24701g(str);
                    this.f33530C.put(str, viewSplineM25586j);
                }
            }
            ArrayList<Key> arrayList3 = this.f33528A;
            if (arrayList3 != null) {
                for (Key key3 : arrayList3) {
                    if (key3 instanceof KeyAttributes) {
                        key3.mo25606a(this.f33530C);
                    }
                }
            }
            this.f33548i.m25755a(this.f33530C, 0);
            this.f33549j.m25755a(this.f33530C, 100);
            for (String str3 : this.f33530C.keySet()) {
                int iIntValue = (!map.containsKey(str3) || (num = (Integer) map.get(str3)) == null) ? 0 : num.intValue();
                SplineSet splineSet = (SplineSet) this.f33530C.get(str3);
                if (splineSet != null) {
                    splineSet.mo24702h(iIntValue);
                }
            }
        }
        if (!hashSet.isEmpty()) {
            if (this.f33529B == null) {
                this.f33529B = new HashMap();
            }
            for (String str4 : hashSet) {
                if (!this.f33529B.containsKey(str4)) {
                    if (str4.startsWith("CUSTOM,")) {
                        SparseArray sparseArray2 = new SparseArray();
                        String str5 = str4.split(StringUtils.COMMA)[1];
                        for (Key key4 : this.f33528A) {
                            HashMap map3 = key4.f33401e;
                            if (map3 != null && (constraintAttribute2 = (ConstraintAttribute) map3.get(str5)) != null) {
                                sparseArray2.append(key4.f33397a, constraintAttribute2);
                            }
                        }
                        viewTimeCycleM25593h = ViewTimeCycle.m25592g(str4, sparseArray2);
                    } else {
                        viewTimeCycleM25593h = ViewTimeCycle.m25593h(str4, j3);
                    }
                    if (viewTimeCycleM25593h != null) {
                        viewTimeCycleM25593h.m24722d(str4);
                        this.f33529B.put(str4, viewTimeCycleM25593h);
                    }
                }
            }
            ArrayList<Key> arrayList4 = this.f33528A;
            if (arrayList4 != null) {
                for (Key key5 : arrayList4) {
                    if (key5 instanceof KeyTimeCycle) {
                        ((KeyTimeCycle) key5).m25735U(this.f33529B);
                    }
                }
            }
            for (String str6 : this.f33529B.keySet()) {
                ((ViewTimeCycle) this.f33529B.get(str6)).mo24723e(map.containsKey(str6) ? ((Integer) map.get(str6)).intValue() : 0);
            }
        }
        int size = this.f33564y.size();
        int i7 = size + 2;
        MotionPaths[] motionPathsArr = new MotionPaths[i7];
        motionPathsArr[0] = this.f33546g;
        motionPathsArr[size + 1] = this.f33547h;
        if (this.f33564y.size() > 0 && this.f33545f == -1) {
            this.f33545f = 0;
        }
        Iterator it = this.f33564y.iterator();
        int i8 = 1;
        while (it.hasNext()) {
            motionPathsArr[i8] = (MotionPaths) it.next();
            i8++;
        }
        HashSet hashSet4 = new HashSet();
        for (String str7 : this.f33547h.f33717q.keySet()) {
            if (this.f33546g.f33717q.containsKey(str7)) {
                if (!hashSet2.contains("CUSTOM," + str7)) {
                    hashSet4.add(str7);
                }
            }
        }
        String[] strArr2 = (String[]) hashSet4.toArray(new String[0]);
        this.f33560u = strArr2;
        this.f33561v = new int[strArr2.length];
        int i9 = 0;
        while (true) {
            strArr = this.f33560u;
            if (i9 >= strArr.length) {
                break;
            }
            String str8 = strArr[i9];
            this.f33561v[i9] = 0;
            for (int i10 = 0; i10 < i7; i10++) {
                if (motionPathsArr[i10].f33717q.containsKey(str8) && (constraintAttribute = (ConstraintAttribute) motionPathsArr[i10].f33717q.get(str8)) != null) {
                    int[] iArr = this.f33561v;
                    iArr[i9] = iArr[i9] + constraintAttribute.m26104h();
                    break;
                }
            }
            i9++;
        }
        boolean z2 = motionPathsArr[0].f33713m != Key.f33396f;
        int length = 18 + strArr.length;
        boolean[] zArr = new boolean[length];
        for (int i11 = 1; i11 < i7; i11++) {
            motionPathsArr[i11].m25910d(motionPathsArr[i11 - 1], zArr, this.f33560u, z2);
        }
        int i12 = 0;
        for (int i13 = 1; i13 < length; i13++) {
            if (zArr[i13]) {
                i12++;
            }
        }
        this.f33557r = new int[i12];
        int i14 = 2;
        int iMax = Math.max(2, i12);
        this.f33558s = new double[iMax];
        this.f33559t = new double[iMax];
        int i15 = 0;
        for (int i16 = 1; i16 < length; i16++) {
            if (zArr[i16]) {
                this.f33557r[i15] = i16;
                i15++;
            }
        }
        double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i7, this.f33557r.length);
        double[] dArr2 = new double[i7];
        for (int i17 = 0; i17 < i7; i17++) {
            motionPathsArr[i17].m25911e(dArr[i17], this.f33557r);
            dArr2[i17] = motionPathsArr[i17].f33705d;
        }
        int i18 = 0;
        while (true) {
            int[] iArr2 = this.f33557r;
            if (i18 >= iArr2.length) {
                break;
            }
            if (iArr2[i18] < MotionPaths.f33702v.length) {
                String str9 = MotionPaths.f33702v[this.f33557r[i18]] + " [";
                for (int i19 = 0; i19 < i7; i19++) {
                    str9 = str9 + dArr[i19][i18];
                }
            }
            i18++;
        }
        this.f33550k = new CurveFit[this.f33560u.length + 1];
        int i20 = 0;
        while (true) {
            String[] strArr3 = this.f33560u;
            if (i20 >= strArr3.length) {
                break;
            }
            String str10 = strArr3[i20];
            int i21 = 0;
            double[] dArr3 = null;
            int i22 = 0;
            double[][] dArr4 = null;
            while (i21 < i7) {
                if (motionPathsArr[i21].m25917l(str10)) {
                    if (dArr4 == null) {
                        dArr3 = new double[i7];
                        int[] iArr3 = new int[i14];
                        iArr3[c3] = motionPathsArr[i21].m25915j(str10);
                        iArr3[0] = i7;
                        dArr4 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, iArr3);
                    }
                    MotionPaths motionPaths = motionPathsArr[i21];
                    dArr3[i22] = motionPaths.f33705d;
                    motionPaths.m25914i(str10, dArr4[i22], 0);
                    i22++;
                }
                i21++;
                dArr = dArr;
                i14 = 2;
                c3 = 1;
            }
            i20++;
            this.f33550k[i20] = CurveFit.m24645a(this.f33545f, Arrays.copyOf(dArr3, i22), (double[][]) Arrays.copyOf(dArr4, i22));
            dArr = dArr;
            i14 = 2;
            c3 = 1;
        }
        this.f33550k[0] = CurveFit.m24645a(this.f33545f, dArr2, dArr);
        if (motionPathsArr[0].f33713m != Key.f33396f) {
            int[] iArr4 = new int[i7];
            double[] dArr5 = new double[i7];
            double[][] dArr6 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i7, 2);
            for (int i23 = 0; i23 < i7; i23++) {
                MotionPaths motionPaths2 = motionPathsArr[i23];
                iArr4[i23] = motionPaths2.f33713m;
                dArr5[i23] = motionPaths2.f33705d;
                double[] dArr7 = dArr6[i23];
                dArr7[0] = motionPaths2.f33707g;
                dArr7[1] = motionPaths2.f33708h;
            }
            this.f33551l = CurveFit.m24646b(iArr4, dArr5, dArr6);
        }
        this.f33531D = new HashMap();
        if (this.f33528A != null) {
            float fM25766s = Float.NaN;
            for (String str11 : hashSet3) {
                ViewOscillator viewOscillatorM25582k = ViewOscillator.m25582k(str11);
                if (viewOscillatorM25582k != null) {
                    if (viewOscillatorM25582k.m24663j() && Float.isNaN(fM25766s)) {
                        fM25766s = m25766s();
                    }
                    viewOscillatorM25582k.m24661h(str11);
                    this.f33531D.put(str11, viewOscillatorM25582k);
                }
            }
            for (Key key6 : this.f33528A) {
                if (key6 instanceof KeyCycle) {
                    ((KeyCycle) key6).m25689Y(this.f33531D);
                }
            }
            Iterator it2 = this.f33531D.values().iterator();
            while (it2.hasNext()) {
                ((ViewOscillator) it2.next()).m24662i(fM25766s);
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public void m25778J(MotionController motionController) {
        this.f33546g.m25925u(motionController, motionController.f33546g);
        this.f33547h.m25925u(motionController, motionController.f33547h);
    }

    /* JADX INFO: renamed from: a */
    public void m25779a(Key key) {
        this.f33528A.add(key);
    }

    /* JADX INFO: renamed from: b */
    void m25780b(ArrayList arrayList) {
        this.f33528A.addAll(arrayList);
    }

    /* JADX INFO: renamed from: c */
    int m25781c(float[] fArr, int[] iArr) {
        if (fArr == null) {
            return 0;
        }
        double[] dArrMo24633h = this.f33550k[0].mo24633h();
        if (iArr != null) {
            Iterator it = this.f33564y.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                iArr[i3] = ((MotionPaths) it.next()).f33718r;
                i3++;
            }
        }
        int i4 = 0;
        for (int i5 = 0; i5 < dArrMo24633h.length; i5++) {
            this.f33550k[0].mo24629d(dArrMo24633h[i5], this.f33558s);
            this.f33546g.m25912g(dArrMo24633h[i5], this.f33557r, this.f33558s, fArr, i4);
            i4 += 2;
        }
        return i4 / 2;
    }

    /* JADX INFO: renamed from: d */
    void m25782d(float[] fArr, int i3) {
        double dMo24648a;
        float f3 = 1.0f;
        float f4 = 1.0f / (i3 - 1);
        HashMap map = this.f33530C;
        SplineSet splineSet = map == null ? null : (SplineSet) map.get("translationX");
        HashMap map2 = this.f33530C;
        SplineSet splineSet2 = map2 == null ? null : (SplineSet) map2.get("translationY");
        HashMap map3 = this.f33531D;
        ViewOscillator viewOscillator = map3 == null ? null : (ViewOscillator) map3.get("translationX");
        HashMap map4 = this.f33531D;
        ViewOscillator viewOscillator2 = map4 != null ? (ViewOscillator) map4.get("translationY") : null;
        int i4 = 0;
        while (i4 < i3) {
            float fMin = i4 * f4;
            float f5 = this.f33554o;
            float f6 = 0.0f;
            if (f5 != f3) {
                float f7 = this.f33553n;
                if (fMin < f7) {
                    fMin = 0.0f;
                }
                if (fMin > f7 && fMin < 1.0d) {
                    fMin = Math.min((fMin - f7) * f5, f3);
                }
            }
            float f8 = fMin;
            double d3 = f8;
            Easing easing = this.f33546g.f33703b;
            float f9 = Float.NaN;
            for (MotionPaths motionPaths : this.f33564y) {
                Easing easing2 = motionPaths.f33703b;
                double d4 = d3;
                if (easing2 != null) {
                    float f10 = motionPaths.f33705d;
                    if (f10 < f8) {
                        f6 = f10;
                        easing = easing2;
                    } else if (Float.isNaN(f9)) {
                        f9 = motionPaths.f33705d;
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
            this.f33550k[0].mo24629d(dMo24648a, this.f33558s);
            CurveFit curveFit = this.f33551l;
            if (curveFit != null) {
                double[] dArr = this.f33558s;
                if (dArr.length > 0) {
                    curveFit.mo24629d(dMo24648a, dArr);
                }
            }
            int i5 = i4 * 2;
            int i6 = i4;
            this.f33546g.m25912g(dMo24648a, this.f33557r, this.f33558s, fArr, i5);
            if (viewOscillator != null) {
                fArr[i5] = fArr[i5] + viewOscillator.m24655a(f8);
            } else if (splineSet != null) {
                fArr[i5] = fArr[i5] + splineSet.m24697a(f8);
            }
            if (viewOscillator2 != null) {
                int i7 = i5 + 1;
                fArr[i7] = fArr[i7] + viewOscillator2.m24655a(f8);
            } else if (splineSet2 != null) {
                int i8 = i5 + 1;
                fArr[i8] = fArr[i8] + splineSet2.m24697a(f8);
            }
            i4 = i6 + 1;
            f3 = 1.0f;
        }
    }

    /* JADX INFO: renamed from: e */
    void m25783e(float f3, float[] fArr, int i3) {
        this.f33550k[0].mo24629d(m25764g(f3, null), this.f33558s);
        this.f33546g.m25916k(this.f33557r, this.f33558s, fArr, i3);
    }

    /* JADX INFO: renamed from: f */
    void m25784f(boolean z2) {
        if (!"button".equals(Debug.m25601d(this.f33541b)) || this.f33532E == null) {
            return;
        }
        int i3 = 0;
        while (true) {
            KeyTrigger[] keyTriggerArr = this.f33532E;
            if (i3 >= keyTriggerArr.length) {
                return;
            }
            keyTriggerArr[i3].m25752y(z2 ? -100.0f : 100.0f, this.f33541b);
            i3++;
        }
    }

    /* JADX INFO: renamed from: h */
    public int m25785h() {
        return this.f33546g.f33714n;
    }

    /* JADX INFO: renamed from: i */
    public void m25786i(double d3, float[] fArr, float[] fArr2) {
        double[] dArr = new double[4];
        double[] dArr2 = new double[4];
        this.f33550k[0].mo24629d(d3, dArr);
        this.f33550k[0].mo24632g(d3, dArr2);
        Arrays.fill(fArr2, 0.0f);
        this.f33546g.m25913h(d3, this.f33557r, dArr, fArr, dArr2, fArr2);
    }

    /* JADX INFO: renamed from: j */
    public float m25787j() {
        return this.f33555p;
    }

    /* JADX INFO: renamed from: k */
    public float m25788k() {
        return this.f33556q;
    }

    /* JADX INFO: renamed from: l */
    void m25789l(float f3, float f4, float f5, float[] fArr) {
        double[] dArr;
        float fM25764g = m25764g(f3, this.f33565z);
        CurveFit[] curveFitArr = this.f33550k;
        int i3 = 0;
        if (curveFitArr == null) {
            MotionPaths motionPaths = this.f33547h;
            float f6 = motionPaths.f33707g;
            MotionPaths motionPaths2 = this.f33546g;
            float f7 = f6 - motionPaths2.f33707g;
            float f8 = motionPaths.f33708h - motionPaths2.f33708h;
            float f9 = (motionPaths.f33709i - motionPaths2.f33709i) + f7;
            float f10 = (motionPaths.f33710j - motionPaths2.f33710j) + f8;
            fArr[0] = (f7 * (1.0f - f4)) + (f9 * f4);
            fArr[1] = (f8 * (1.0f - f5)) + (f10 * f5);
            return;
        }
        double d3 = fM25764g;
        curveFitArr[0].mo24632g(d3, this.f33559t);
        this.f33550k[0].mo24629d(d3, this.f33558s);
        float f11 = this.f33565z[0];
        while (true) {
            dArr = this.f33559t;
            if (i3 >= dArr.length) {
                break;
            }
            dArr[i3] = dArr[i3] * ((double) f11);
            i3++;
        }
        CurveFit curveFit = this.f33551l;
        if (curveFit == null) {
            this.f33546g.m25923s(f4, f5, fArr, this.f33557r, dArr, this.f33558s);
            return;
        }
        double[] dArr2 = this.f33558s;
        if (dArr2.length > 0) {
            curveFit.mo24629d(d3, dArr2);
            this.f33551l.mo24632g(d3, this.f33559t);
            this.f33546g.m25923s(f4, f5, fArr, this.f33557r, this.f33559t, this.f33558s);
        }
    }

    /* JADX INFO: renamed from: m */
    public int m25790m() {
        int iMax = this.f33546g.f33704c;
        Iterator it = this.f33564y.iterator();
        while (it.hasNext()) {
            iMax = Math.max(iMax, ((MotionPaths) it.next()).f33704c);
        }
        return Math.max(iMax, this.f33547h.f33704c);
    }

    /* JADX INFO: renamed from: n */
    public float m25791n() {
        return this.f33547h.f33707g;
    }

    /* JADX INFO: renamed from: o */
    public float m25792o() {
        return this.f33547h.f33708h;
    }

    /* JADX INFO: renamed from: q */
    MotionPaths m25793q(int i3) {
        return (MotionPaths) this.f33564y.get(i3);
    }

    /* JADX INFO: renamed from: r */
    void m25794r(float f3, int i3, int i4, float f4, float f5, float[] fArr) {
        float fM25764g = m25764g(f3, this.f33565z);
        HashMap map = this.f33530C;
        SplineSet splineSet = map == null ? null : (SplineSet) map.get("translationX");
        HashMap map2 = this.f33530C;
        SplineSet splineSet2 = map2 == null ? null : (SplineSet) map2.get("translationY");
        HashMap map3 = this.f33530C;
        SplineSet splineSet3 = map3 == null ? null : (SplineSet) map3.get("rotation");
        HashMap map4 = this.f33530C;
        SplineSet splineSet4 = map4 == null ? null : (SplineSet) map4.get("scaleX");
        HashMap map5 = this.f33530C;
        SplineSet splineSet5 = map5 == null ? null : (SplineSet) map5.get("scaleY");
        HashMap map6 = this.f33531D;
        ViewOscillator viewOscillator = map6 == null ? null : (ViewOscillator) map6.get("translationX");
        HashMap map7 = this.f33531D;
        ViewOscillator viewOscillator2 = map7 == null ? null : (ViewOscillator) map7.get("translationY");
        HashMap map8 = this.f33531D;
        ViewOscillator viewOscillator3 = map8 == null ? null : (ViewOscillator) map8.get("rotation");
        HashMap map9 = this.f33531D;
        ViewOscillator viewOscillator4 = map9 == null ? null : (ViewOscillator) map9.get("scaleX");
        HashMap map10 = this.f33531D;
        ViewOscillator viewOscillator5 = map10 != null ? (ViewOscillator) map10.get("scaleY") : null;
        VelocityMatrix velocityMatrix = new VelocityMatrix();
        velocityMatrix.m24738b();
        velocityMatrix.m24740d(splineSet3, fM25764g);
        velocityMatrix.m24744h(splineSet, splineSet2, fM25764g);
        velocityMatrix.m24742f(splineSet4, splineSet5, fM25764g);
        velocityMatrix.m24739c(viewOscillator3, fM25764g);
        velocityMatrix.m24743g(viewOscillator, viewOscillator2, fM25764g);
        velocityMatrix.m24741e(viewOscillator4, viewOscillator5, fM25764g);
        CurveFit curveFit = this.f33551l;
        if (curveFit != null) {
            double[] dArr = this.f33558s;
            if (dArr.length > 0) {
                double d3 = fM25764g;
                curveFit.mo24629d(d3, dArr);
                this.f33551l.mo24632g(d3, this.f33559t);
                this.f33546g.m25923s(f4, f5, fArr, this.f33557r, this.f33559t, this.f33558s);
            }
            velocityMatrix.m24737a(f4, f5, i3, i4, fArr);
            return;
        }
        int i5 = 0;
        if (this.f33550k == null) {
            MotionPaths motionPaths = this.f33547h;
            float f6 = motionPaths.f33707g;
            MotionPaths motionPaths2 = this.f33546g;
            float f7 = f6 - motionPaths2.f33707g;
            ViewOscillator viewOscillator6 = viewOscillator5;
            float f8 = motionPaths.f33708h - motionPaths2.f33708h;
            ViewOscillator viewOscillator7 = viewOscillator4;
            float f9 = (motionPaths.f33709i - motionPaths2.f33709i) + f7;
            float f10 = (motionPaths.f33710j - motionPaths2.f33710j) + f8;
            fArr[0] = (f7 * (1.0f - f4)) + (f9 * f4);
            fArr[1] = (f8 * (1.0f - f5)) + (f10 * f5);
            velocityMatrix.m24738b();
            velocityMatrix.m24740d(splineSet3, fM25764g);
            velocityMatrix.m24744h(splineSet, splineSet2, fM25764g);
            velocityMatrix.m24742f(splineSet4, splineSet5, fM25764g);
            velocityMatrix.m24739c(viewOscillator3, fM25764g);
            velocityMatrix.m24743g(viewOscillator, viewOscillator2, fM25764g);
            velocityMatrix.m24741e(viewOscillator7, viewOscillator6, fM25764g);
            velocityMatrix.m24737a(f4, f5, i3, i4, fArr);
            return;
        }
        double dM25764g = m25764g(fM25764g, this.f33565z);
        this.f33550k[0].mo24632g(dM25764g, this.f33559t);
        this.f33550k[0].mo24629d(dM25764g, this.f33558s);
        float f11 = this.f33565z[0];
        while (true) {
            double[] dArr2 = this.f33559t;
            if (i5 >= dArr2.length) {
                this.f33546g.m25923s(f4, f5, fArr, this.f33557r, dArr2, this.f33558s);
                velocityMatrix.m24737a(f4, f5, i3, i4, fArr);
                return;
            } else {
                dArr2[i5] = dArr2[i5] * ((double) f11);
                i5++;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public float m25795t() {
        return this.f33546g.f33707g;
    }

    public String toString() {
        return " start: x: " + this.f33546g.f33707g + " y: " + this.f33546g.f33708h + " end: x: " + this.f33547h.f33707g + " y: " + this.f33547h.f33708h;
    }

    /* JADX INFO: renamed from: u */
    public float m25796u() {
        return this.f33546g.f33708h;
    }

    /* JADX INFO: renamed from: v */
    public View m25797v() {
        return this.f33541b;
    }

    /* JADX INFO: renamed from: x */
    boolean m25798x(View view, float f3, long j3, KeyCache keyCache) {
        ViewTimeCycle.PathRotate pathRotate;
        boolean zM25597j;
        char c3;
        float fM25764g = m25764g(f3, null);
        int i3 = this.f33536I;
        if (i3 != Key.f33396f) {
            float f4 = 1.0f / i3;
            float fFloor = ((float) Math.floor(fM25764g / f4)) * f4;
            float f5 = (fM25764g % f4) / f4;
            if (!Float.isNaN(this.f33537J)) {
                f5 = (f5 + this.f33537J) % 1.0f;
            }
            Interpolator interpolator = this.f33538K;
            fM25764g = ((interpolator != null ? interpolator.getInterpolation(f5) : ((double) f5) > 0.5d ? 1.0f : 0.0f) * f4) + fFloor;
        }
        float f6 = fM25764g;
        HashMap map = this.f33530C;
        if (map != null) {
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                ((ViewSpline) it.next()).mo25587k(view, f6);
            }
        }
        HashMap map2 = this.f33529B;
        if (map2 != null) {
            ViewTimeCycle.PathRotate pathRotate2 = null;
            boolean zMo25595i = false;
            for (ViewTimeCycle viewTimeCycle : map2.values()) {
                if (viewTimeCycle instanceof ViewTimeCycle.PathRotate) {
                    pathRotate2 = (ViewTimeCycle.PathRotate) viewTimeCycle;
                } else {
                    zMo25595i |= viewTimeCycle.mo25595i(view, f6, j3, keyCache);
                }
            }
            zM25597j = zMo25595i;
            pathRotate = pathRotate2;
        } else {
            pathRotate = null;
            zM25597j = false;
        }
        CurveFit[] curveFitArr = this.f33550k;
        if (curveFitArr != null) {
            double d3 = f6;
            curveFitArr[0].mo24629d(d3, this.f33558s);
            this.f33550k[0].mo24632g(d3, this.f33559t);
            CurveFit curveFit = this.f33551l;
            if (curveFit != null) {
                double[] dArr = this.f33558s;
                if (dArr.length > 0) {
                    curveFit.mo24629d(d3, dArr);
                    this.f33551l.mo24632g(d3, this.f33559t);
                }
            }
            if (!this.f33539L) {
                this.f33546g.m25924t(f6, view, this.f33557r, this.f33558s, this.f33559t, null, this.f33543d);
                this.f33543d = false;
            }
            if (this.f33534G != Key.f33396f) {
                if (this.f33535H == null) {
                    this.f33535H = ((View) view.getParent()).findViewById(this.f33534G);
                }
                View view2 = this.f33535H;
                if (view2 != null) {
                    float top = (view2.getTop() + this.f33535H.getBottom()) / 2.0f;
                    float left = (this.f33535H.getLeft() + this.f33535H.getRight()) / 2.0f;
                    if (view.getRight() - view.getLeft() > 0 && view.getBottom() - view.getTop() > 0) {
                        float left2 = left - view.getLeft();
                        float top2 = top - view.getTop();
                        view.setPivotX(left2);
                        view.setPivotY(top2);
                    }
                }
            }
            HashMap map3 = this.f33530C;
            if (map3 != null) {
                for (SplineSet splineSet : map3.values()) {
                    if (splineSet instanceof ViewSpline.PathRotate) {
                        double[] dArr2 = this.f33559t;
                        if (dArr2.length > 1) {
                            ((ViewSpline.PathRotate) splineSet).m25589l(view, f6, dArr2[0], dArr2[1]);
                        }
                    }
                }
            }
            if (pathRotate != null) {
                double[] dArr3 = this.f33559t;
                c3 = 1;
                zM25597j |= pathRotate.m25597j(view, keyCache, f6, j3, dArr3[0], dArr3[1]);
            } else {
                c3 = 1;
            }
            int i4 = 1;
            while (true) {
                CurveFit[] curveFitArr2 = this.f33550k;
                if (i4 >= curveFitArr2.length) {
                    break;
                }
                curveFitArr2[i4].mo24630e(d3, this.f33563x);
                CustomSupport.m25577b((ConstraintAttribute) this.f33546g.f33717q.get(this.f33560u[i4 - 1]), view, this.f33563x);
                i4++;
            }
            MotionConstrainedPoint motionConstrainedPoint = this.f33548i;
            if (motionConstrainedPoint.f33505c == 0) {
                if (f6 <= 0.0f) {
                    view.setVisibility(motionConstrainedPoint.f33506d);
                } else if (f6 >= 1.0f) {
                    view.setVisibility(this.f33549j.f33506d);
                } else if (this.f33549j.f33506d != motionConstrainedPoint.f33506d) {
                    view.setVisibility(0);
                }
            }
            if (this.f33532E != null) {
                int i5 = 0;
                while (true) {
                    KeyTrigger[] keyTriggerArr = this.f33532E;
                    if (i5 >= keyTriggerArr.length) {
                        break;
                    }
                    keyTriggerArr[i5].m25752y(f6, view);
                    i5++;
                }
            }
        } else {
            c3 = 1;
            MotionPaths motionPaths = this.f33546g;
            float f7 = motionPaths.f33707g;
            MotionPaths motionPaths2 = this.f33547h;
            float f8 = f7 + ((motionPaths2.f33707g - f7) * f6);
            float f9 = motionPaths.f33708h;
            float f10 = f9 + ((motionPaths2.f33708h - f9) * f6);
            float f11 = motionPaths.f33709i;
            float f12 = motionPaths2.f33709i;
            float f13 = motionPaths.f33710j;
            float f14 = motionPaths2.f33710j;
            float f15 = f8 + 0.5f;
            int i6 = (int) f15;
            float f16 = f10 + 0.5f;
            int i7 = (int) f16;
            int i8 = (int) (f15 + ((f12 - f11) * f6) + f11);
            int i9 = (int) (f16 + ((f14 - f13) * f6) + f13);
            int i10 = i8 - i6;
            int i11 = i9 - i7;
            if (f12 != f11 || f14 != f13 || this.f33543d) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i10, 1073741824), View.MeasureSpec.makeMeasureSpec(i11, 1073741824));
                this.f33543d = false;
            }
            view.layout(i6, i7, i8, i9);
        }
        HashMap map4 = this.f33531D;
        if (map4 != null) {
            for (ViewOscillator viewOscillator : map4.values()) {
                if (viewOscillator instanceof ViewOscillator.PathRotateSet) {
                    double[] dArr4 = this.f33559t;
                    ((ViewOscillator.PathRotateSet) viewOscillator).m25584m(view, f6, dArr4[0], dArr4[c3]);
                } else {
                    viewOscillator.mo25583l(view, f6);
                }
            }
        }
        return zM25597j;
    }

    /* JADX INFO: renamed from: z */
    public void m25799z() {
        this.f33543d = true;
    }
}
