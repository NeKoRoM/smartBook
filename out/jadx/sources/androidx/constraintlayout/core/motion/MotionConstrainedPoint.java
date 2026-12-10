package androidx.constraintlayout.core.motion;

import androidx.constraintlayout.core.motion.utils.SplineSet;
import androidx.constraintlayout.core.motion.utils.Utils;
import androidx.core.app.NotificationCompat;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.C14170v8;
import com.json.mediationsdk.C13775l;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes8.dex */
class MotionConstrainedPoint implements Comparable<MotionConstrainedPoint> {

    /* JADX INFO: renamed from: E */
    static String[] f32233E = {C14170v8.h.f104147L, "x", "y", "width", "height", "pathRotate"};

    /* JADX INFO: renamed from: d */
    int f32240d;

    /* JADX INFO: renamed from: s */
    private float f32254s;

    /* JADX INFO: renamed from: t */
    private float f32255t;

    /* JADX INFO: renamed from: u */
    private float f32256u;

    /* JADX INFO: renamed from: v */
    private float f32257v;

    /* JADX INFO: renamed from: w */
    private float f32258w;

    /* JADX INFO: renamed from: b */
    private float f32238b = 1.0f;

    /* JADX INFO: renamed from: c */
    int f32239c = 0;

    /* JADX INFO: renamed from: f */
    private boolean f32241f = false;

    /* JADX INFO: renamed from: g */
    private float f32242g = 0.0f;

    /* JADX INFO: renamed from: h */
    private float f32243h = 0.0f;

    /* JADX INFO: renamed from: i */
    private float f32244i = 0.0f;

    /* JADX INFO: renamed from: j */
    public float f32245j = 0.0f;

    /* JADX INFO: renamed from: k */
    private float f32246k = 1.0f;

    /* JADX INFO: renamed from: l */
    private float f32247l = 1.0f;

    /* JADX INFO: renamed from: m */
    private float f32248m = Float.NaN;

    /* JADX INFO: renamed from: n */
    private float f32249n = Float.NaN;

    /* JADX INFO: renamed from: o */
    private float f32250o = 0.0f;

    /* JADX INFO: renamed from: p */
    private float f32251p = 0.0f;

    /* JADX INFO: renamed from: q */
    private float f32252q = 0.0f;

    /* JADX INFO: renamed from: r */
    private int f32253r = 0;

    /* JADX INFO: renamed from: x */
    private float f32259x = Float.NaN;

    /* JADX INFO: renamed from: y */
    private float f32260y = Float.NaN;

    /* JADX INFO: renamed from: z */
    private int f32261z = -1;

    /* JADX INFO: renamed from: A */
    LinkedHashMap f32234A = new LinkedHashMap();

    /* JADX INFO: renamed from: B */
    int f32235B = 0;

    /* JADX INFO: renamed from: C */
    double[] f32236C = new double[18];

    /* JADX INFO: renamed from: D */
    double[] f32237D = new double[18];

    MotionConstrainedPoint() {
    }

    /* JADX INFO: renamed from: d */
    private boolean m24551d(float f3, float f4) {
        if (Float.isNaN(f3) || Float.isNaN(f4)) {
            return Float.isNaN(f3) != Float.isNaN(f4);
        }
        return Math.abs(f3 - f4) > 1.0E-6f;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    public void m24552a(HashMap map, int i3) {
        for (String str : map.keySet()) {
            SplineSet splineSet = (SplineSet) map.get(str);
            str.hashCode();
            byte b3 = -1;
            switch (str.hashCode()) {
                case -1249320806:
                    if (str.equals("rotationX")) {
                        b3 = 0;
                    }
                    break;
                case -1249320805:
                    if (str.equals("rotationY")) {
                        b3 = 1;
                    }
                    break;
                case -1249320804:
                    if (str.equals("rotationZ")) {
                        b3 = 2;
                    }
                    break;
                case -1225497657:
                    if (str.equals("translationX")) {
                        b3 = 3;
                    }
                    break;
                case -1225497656:
                    if (str.equals("translationY")) {
                        b3 = 4;
                    }
                    break;
                case -1225497655:
                    if (str.equals("translationZ")) {
                        b3 = 5;
                    }
                    break;
                case -1001078227:
                    if (str.equals(NotificationCompat.CATEGORY_PROGRESS)) {
                        b3 = 6;
                    }
                    break;
                case -987906986:
                    if (str.equals("pivotX")) {
                        b3 = 7;
                    }
                    break;
                case -987906985:
                    if (str.equals("pivotY")) {
                        b3 = 8;
                    }
                    break;
                case -908189618:
                    if (str.equals("scaleX")) {
                        b3 = 9;
                    }
                    break;
                case -908189617:
                    if (str.equals("scaleY")) {
                        b3 = 10;
                    }
                    break;
                case 92909918:
                    if (str.equals("alpha")) {
                        b3 = Ascii.f52493VT;
                    }
                    break;
                case 803192288:
                    if (str.equals("pathRotate")) {
                        b3 = Ascii.f52482FF;
                    }
                    break;
            }
            switch (b3) {
                case 0:
                    splineSet.mo24699e(i3, Float.isNaN(this.f32244i) ? 0.0f : this.f32244i);
                    break;
                case 1:
                    splineSet.mo24699e(i3, Float.isNaN(this.f32245j) ? 0.0f : this.f32245j);
                    break;
                case 2:
                    splineSet.mo24699e(i3, Float.isNaN(this.f32243h) ? 0.0f : this.f32243h);
                    break;
                case 3:
                    splineSet.mo24699e(i3, Float.isNaN(this.f32250o) ? 0.0f : this.f32250o);
                    break;
                case 4:
                    splineSet.mo24699e(i3, Float.isNaN(this.f32251p) ? 0.0f : this.f32251p);
                    break;
                case 5:
                    splineSet.mo24699e(i3, Float.isNaN(this.f32252q) ? 0.0f : this.f32252q);
                    break;
                case 6:
                    splineSet.mo24699e(i3, Float.isNaN(this.f32260y) ? 0.0f : this.f32260y);
                    break;
                case 7:
                    splineSet.mo24699e(i3, Float.isNaN(this.f32248m) ? 0.0f : this.f32248m);
                    break;
                case 8:
                    splineSet.mo24699e(i3, Float.isNaN(this.f32249n) ? 0.0f : this.f32249n);
                    break;
                case 9:
                    splineSet.mo24699e(i3, Float.isNaN(this.f32246k) ? 1.0f : this.f32246k);
                    break;
                case 10:
                    splineSet.mo24699e(i3, Float.isNaN(this.f32247l) ? 1.0f : this.f32247l);
                    break;
                case 11:
                    splineSet.mo24699e(i3, Float.isNaN(this.f32238b) ? 1.0f : this.f32238b);
                    break;
                case 12:
                    splineSet.mo24699e(i3, Float.isNaN(this.f32259x) ? 0.0f : this.f32259x);
                    break;
                default:
                    if (str.startsWith(C13775l.f101747f)) {
                        String str2 = str.split(StringUtils.COMMA)[1];
                        if (this.f32234A.containsKey(str2)) {
                            CustomVariable customVariable = (CustomVariable) this.f32234A.get(str2);
                            if (splineSet instanceof SplineSet.CustomSpline) {
                                ((SplineSet.CustomSpline) splineSet).m24703i(i3, customVariable);
                            } else {
                                Utils.m24736a("MotionPaths", str + " ViewSpline not a CustomSet frame = " + i3 + ", value" + customVariable.m24511j() + splineSet);
                            }
                        }
                    } else {
                        Utils.m24736a("MotionPaths", "UNKNOWN spline " + str);
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m24553b(MotionWidget motionWidget) {
        this.f32240d = motionWidget.m24614z();
        this.f32238b = motionWidget.m24614z() != 4 ? 0.0f : motionWidget.m24595g();
        this.f32241f = false;
        this.f32243h = motionWidget.m24607s();
        this.f32244i = motionWidget.m24605q();
        this.f32245j = motionWidget.m24606r();
        this.f32246k = motionWidget.m24608t();
        this.f32247l = motionWidget.m24609u();
        this.f32248m = motionWidget.m24602n();
        this.f32249n = motionWidget.m24603o();
        this.f32250o = motionWidget.m24611w();
        this.f32251p = motionWidget.m24612x();
        this.f32252q = motionWidget.m24613y();
        for (String str : motionWidget.m24598j()) {
            CustomVariable customVariableM24597i = motionWidget.m24597i(str);
            if (customVariableM24597i != null && customVariableM24597i.m24513l()) {
                this.f32234A.put(str, customVariableM24597i);
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(MotionConstrainedPoint motionConstrainedPoint) {
        return Float.compare(this.f32254s, motionConstrainedPoint.f32254s);
    }

    /* JADX INFO: renamed from: e */
    void m24555e(MotionConstrainedPoint motionConstrainedPoint, HashSet hashSet) {
        if (m24551d(this.f32238b, motionConstrainedPoint.f32238b)) {
            hashSet.add("alpha");
        }
        if (m24551d(this.f32242g, motionConstrainedPoint.f32242g)) {
            hashSet.add("translationZ");
        }
        int i3 = this.f32240d;
        int i4 = motionConstrainedPoint.f32240d;
        if (i3 != i4 && this.f32239c == 0 && (i3 == 4 || i4 == 4)) {
            hashSet.add("alpha");
        }
        if (m24551d(this.f32243h, motionConstrainedPoint.f32243h)) {
            hashSet.add("rotationZ");
        }
        if (!Float.isNaN(this.f32259x) || !Float.isNaN(motionConstrainedPoint.f32259x)) {
            hashSet.add("pathRotate");
        }
        if (!Float.isNaN(this.f32260y) || !Float.isNaN(motionConstrainedPoint.f32260y)) {
            hashSet.add(NotificationCompat.CATEGORY_PROGRESS);
        }
        if (m24551d(this.f32244i, motionConstrainedPoint.f32244i)) {
            hashSet.add("rotationX");
        }
        if (m24551d(this.f32245j, motionConstrainedPoint.f32245j)) {
            hashSet.add("rotationY");
        }
        if (m24551d(this.f32248m, motionConstrainedPoint.f32248m)) {
            hashSet.add("pivotX");
        }
        if (m24551d(this.f32249n, motionConstrainedPoint.f32249n)) {
            hashSet.add("pivotY");
        }
        if (m24551d(this.f32246k, motionConstrainedPoint.f32246k)) {
            hashSet.add("scaleX");
        }
        if (m24551d(this.f32247l, motionConstrainedPoint.f32247l)) {
            hashSet.add("scaleY");
        }
        if (m24551d(this.f32250o, motionConstrainedPoint.f32250o)) {
            hashSet.add("translationX");
        }
        if (m24551d(this.f32251p, motionConstrainedPoint.f32251p)) {
            hashSet.add("translationY");
        }
        if (m24551d(this.f32252q, motionConstrainedPoint.f32252q)) {
            hashSet.add("translationZ");
        }
        if (m24551d(this.f32242g, motionConstrainedPoint.f32242g)) {
            hashSet.add("elevation");
        }
    }

    /* JADX INFO: renamed from: g */
    void m24556g(float f3, float f4, float f5, float f6) {
        this.f32255t = f3;
        this.f32256u = f4;
        this.f32257v = f5;
        this.f32258w = f6;
    }

    /* JADX INFO: renamed from: h */
    public void m24557h(MotionWidget motionWidget) {
        m24556g(motionWidget.m24578C(), motionWidget.m24579D(), motionWidget.m24577B(), motionWidget.m24599k());
        m24553b(motionWidget);
    }
}
