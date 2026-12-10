package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.motion.utils.ViewSpline;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.app.NotificationCompat;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.C14170v8;
import com.json.mediationsdk.C13775l;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes4.dex */
class MotionConstrainedPoint implements Comparable<MotionConstrainedPoint> {

    /* JADX INFO: renamed from: F */
    static String[] f33498F = {C14170v8.h.f104147L, "x", "y", "width", "height", "pathRotate"};

    /* JADX INFO: renamed from: d */
    int f33506d;

    /* JADX INFO: renamed from: r */
    private Easing f33519r;

    /* JADX INFO: renamed from: t */
    private float f33521t;

    /* JADX INFO: renamed from: u */
    private float f33522u;

    /* JADX INFO: renamed from: v */
    private float f33523v;

    /* JADX INFO: renamed from: w */
    private float f33524w;

    /* JADX INFO: renamed from: x */
    private float f33525x;

    /* JADX INFO: renamed from: b */
    private float f33504b = 1.0f;

    /* JADX INFO: renamed from: c */
    int f33505c = 0;

    /* JADX INFO: renamed from: f */
    private boolean f33507f = false;

    /* JADX INFO: renamed from: g */
    private float f33508g = 0.0f;

    /* JADX INFO: renamed from: h */
    private float f33509h = 0.0f;

    /* JADX INFO: renamed from: i */
    private float f33510i = 0.0f;

    /* JADX INFO: renamed from: j */
    public float f33511j = 0.0f;

    /* JADX INFO: renamed from: k */
    private float f33512k = 1.0f;

    /* JADX INFO: renamed from: l */
    private float f33513l = 1.0f;

    /* JADX INFO: renamed from: m */
    private float f33514m = Float.NaN;

    /* JADX INFO: renamed from: n */
    private float f33515n = Float.NaN;

    /* JADX INFO: renamed from: o */
    private float f33516o = 0.0f;

    /* JADX INFO: renamed from: p */
    private float f33517p = 0.0f;

    /* JADX INFO: renamed from: q */
    private float f33518q = 0.0f;

    /* JADX INFO: renamed from: s */
    private int f33520s = 0;

    /* JADX INFO: renamed from: y */
    private float f33526y = Float.NaN;

    /* JADX INFO: renamed from: z */
    private float f33527z = Float.NaN;

    /* JADX INFO: renamed from: A */
    private int f33499A = -1;

    /* JADX INFO: renamed from: B */
    LinkedHashMap f33500B = new LinkedHashMap();

    /* JADX INFO: renamed from: C */
    int f33501C = 0;

    /* JADX INFO: renamed from: D */
    double[] f33502D = new double[18];

    /* JADX INFO: renamed from: E */
    double[] f33503E = new double[18];

    /* JADX INFO: renamed from: e */
    private boolean m25754e(float f3, float f4) {
        if (Float.isNaN(f3) || Float.isNaN(f4)) {
            return Float.isNaN(f3) != Float.isNaN(f4);
        }
        return Math.abs(f3 - f4) > 1.0E-6f;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    public void m25755a(HashMap map, int i3) {
        for (String str : map.keySet()) {
            ViewSpline viewSpline = (ViewSpline) map.get(str);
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
                case -1225497657:
                    if (str.equals("translationX")) {
                        b3 = 2;
                    }
                    break;
                case -1225497656:
                    if (str.equals("translationY")) {
                        b3 = 3;
                    }
                    break;
                case -1225497655:
                    if (str.equals("translationZ")) {
                        b3 = 4;
                    }
                    break;
                case -1001078227:
                    if (str.equals(NotificationCompat.CATEGORY_PROGRESS)) {
                        b3 = 5;
                    }
                    break;
                case -908189618:
                    if (str.equals("scaleX")) {
                        b3 = 6;
                    }
                    break;
                case -908189617:
                    if (str.equals("scaleY")) {
                        b3 = 7;
                    }
                    break;
                case -760884510:
                    if (str.equals("transformPivotX")) {
                        b3 = 8;
                    }
                    break;
                case -760884509:
                    if (str.equals("transformPivotY")) {
                        b3 = 9;
                    }
                    break;
                case -40300674:
                    if (str.equals("rotation")) {
                        b3 = 10;
                    }
                    break;
                case -4379043:
                    if (str.equals("elevation")) {
                        b3 = Ascii.f52493VT;
                    }
                    break;
                case 37232917:
                    if (str.equals("transitionPathRotate")) {
                        b3 = Ascii.f52482FF;
                    }
                    break;
                case 92909918:
                    if (str.equals("alpha")) {
                        b3 = Ascii.f52480CR;
                    }
                    break;
            }
            switch (b3) {
                case 0:
                    viewSpline.mo24699e(i3, Float.isNaN(this.f33510i) ? 0.0f : this.f33510i);
                    break;
                case 1:
                    viewSpline.mo24699e(i3, Float.isNaN(this.f33511j) ? 0.0f : this.f33511j);
                    break;
                case 2:
                    viewSpline.mo24699e(i3, Float.isNaN(this.f33516o) ? 0.0f : this.f33516o);
                    break;
                case 3:
                    viewSpline.mo24699e(i3, Float.isNaN(this.f33517p) ? 0.0f : this.f33517p);
                    break;
                case 4:
                    viewSpline.mo24699e(i3, Float.isNaN(this.f33518q) ? 0.0f : this.f33518q);
                    break;
                case 5:
                    viewSpline.mo24699e(i3, Float.isNaN(this.f33527z) ? 0.0f : this.f33527z);
                    break;
                case 6:
                    viewSpline.mo24699e(i3, Float.isNaN(this.f33512k) ? 1.0f : this.f33512k);
                    break;
                case 7:
                    viewSpline.mo24699e(i3, Float.isNaN(this.f33513l) ? 1.0f : this.f33513l);
                    break;
                case 8:
                    viewSpline.mo24699e(i3, Float.isNaN(this.f33514m) ? 0.0f : this.f33514m);
                    break;
                case 9:
                    viewSpline.mo24699e(i3, Float.isNaN(this.f33515n) ? 0.0f : this.f33515n);
                    break;
                case 10:
                    viewSpline.mo24699e(i3, Float.isNaN(this.f33509h) ? 0.0f : this.f33509h);
                    break;
                case 11:
                    viewSpline.mo24699e(i3, Float.isNaN(this.f33508g) ? 0.0f : this.f33508g);
                    break;
                case 12:
                    viewSpline.mo24699e(i3, Float.isNaN(this.f33526y) ? 0.0f : this.f33526y);
                    break;
                case 13:
                    viewSpline.mo24699e(i3, Float.isNaN(this.f33504b) ? 1.0f : this.f33504b);
                    break;
                default:
                    if (str.startsWith(C13775l.f101747f)) {
                        String str2 = str.split(StringUtils.COMMA)[1];
                        if (this.f33500B.containsKey(str2)) {
                            ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f33500B.get(str2);
                            if (viewSpline instanceof ViewSpline.CustomSet) {
                                ((ViewSpline.CustomSet) viewSpline).m25588l(i3, constraintAttribute);
                            } else {
                                Log.e("MotionPaths", str + " ViewSpline not a CustomSet frame = " + i3 + ", value" + constraintAttribute.m26101e() + viewSpline);
                            }
                        }
                    } else {
                        Log.e("MotionPaths", "UNKNOWN spline " + str);
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m25756b(View view) {
        this.f33506d = view.getVisibility();
        this.f33504b = view.getVisibility() != 0 ? 0.0f : view.getAlpha();
        this.f33507f = false;
        this.f33508g = view.getElevation();
        this.f33509h = view.getRotation();
        this.f33510i = view.getRotationX();
        this.f33511j = view.getRotationY();
        this.f33512k = view.getScaleX();
        this.f33513l = view.getScaleY();
        this.f33514m = view.getPivotX();
        this.f33515n = view.getPivotY();
        this.f33516o = view.getTranslationX();
        this.f33517p = view.getTranslationY();
        this.f33518q = view.getTranslationZ();
    }

    /* JADX INFO: renamed from: c */
    public void m25757c(ConstraintSet.Constraint constraint) {
        ConstraintSet.PropertySet propertySet = constraint.f34104c;
        int i3 = propertySet.f34209c;
        this.f33505c = i3;
        int i4 = propertySet.f34208b;
        this.f33506d = i4;
        this.f33504b = (i4 == 0 || i3 != 0) ? propertySet.f34210d : 0.0f;
        ConstraintSet.Transform transform = constraint.f34107f;
        this.f33507f = transform.f34225m;
        this.f33508g = transform.f34226n;
        this.f33509h = transform.f34214b;
        this.f33510i = transform.f34215c;
        this.f33511j = transform.f34216d;
        this.f33512k = transform.f34217e;
        this.f33513l = transform.f34218f;
        this.f33514m = transform.f34219g;
        this.f33515n = transform.f34220h;
        this.f33516o = transform.f34222j;
        this.f33517p = transform.f34223k;
        this.f33518q = transform.f34224l;
        this.f33519r = Easing.m24647c(constraint.f34105d.f34196d);
        ConstraintSet.Motion motion = constraint.f34105d;
        this.f33526y = motion.f34201i;
        this.f33520s = motion.f34198f;
        this.f33499A = motion.f34194b;
        this.f33527z = constraint.f34104c.f34211e;
        for (String str : constraint.f34108g.keySet()) {
            ConstraintAttribute constraintAttribute = (ConstraintAttribute) constraint.f34108g.get(str);
            if (constraintAttribute.m26103g()) {
                this.f33500B.put(str, constraintAttribute);
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public int compareTo(MotionConstrainedPoint motionConstrainedPoint) {
        return Float.compare(this.f33521t, motionConstrainedPoint.f33521t);
    }

    /* JADX INFO: renamed from: g */
    void m25759g(MotionConstrainedPoint motionConstrainedPoint, HashSet hashSet) {
        if (m25754e(this.f33504b, motionConstrainedPoint.f33504b)) {
            hashSet.add("alpha");
        }
        if (m25754e(this.f33508g, motionConstrainedPoint.f33508g)) {
            hashSet.add("elevation");
        }
        int i3 = this.f33506d;
        int i4 = motionConstrainedPoint.f33506d;
        if (i3 != i4 && this.f33505c == 0 && (i3 == 0 || i4 == 0)) {
            hashSet.add("alpha");
        }
        if (m25754e(this.f33509h, motionConstrainedPoint.f33509h)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f33526y) || !Float.isNaN(motionConstrainedPoint.f33526y)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f33527z) || !Float.isNaN(motionConstrainedPoint.f33527z)) {
            hashSet.add(NotificationCompat.CATEGORY_PROGRESS);
        }
        if (m25754e(this.f33510i, motionConstrainedPoint.f33510i)) {
            hashSet.add("rotationX");
        }
        if (m25754e(this.f33511j, motionConstrainedPoint.f33511j)) {
            hashSet.add("rotationY");
        }
        if (m25754e(this.f33514m, motionConstrainedPoint.f33514m)) {
            hashSet.add("transformPivotX");
        }
        if (m25754e(this.f33515n, motionConstrainedPoint.f33515n)) {
            hashSet.add("transformPivotY");
        }
        if (m25754e(this.f33512k, motionConstrainedPoint.f33512k)) {
            hashSet.add("scaleX");
        }
        if (m25754e(this.f33513l, motionConstrainedPoint.f33513l)) {
            hashSet.add("scaleY");
        }
        if (m25754e(this.f33516o, motionConstrainedPoint.f33516o)) {
            hashSet.add("translationX");
        }
        if (m25754e(this.f33517p, motionConstrainedPoint.f33517p)) {
            hashSet.add("translationY");
        }
        if (m25754e(this.f33518q, motionConstrainedPoint.f33518q)) {
            hashSet.add("translationZ");
        }
    }

    /* JADX INFO: renamed from: h */
    void m25760h(float f3, float f4, float f5, float f6) {
        this.f33522u = f3;
        this.f33523v = f4;
        this.f33524w = f5;
        this.f33525x = f6;
    }

    /* JADX INFO: renamed from: i */
    public void m25761i(Rect rect, View view, int i3, float f3) {
        m25760h(rect.left, rect.top, rect.width(), rect.height());
        m25756b(view);
        this.f33514m = Float.NaN;
        this.f33515n = Float.NaN;
        if (i3 == 1) {
            this.f33509h = f3 - 90.0f;
        } else {
            if (i3 != 2) {
                return;
            }
            this.f33509h = f3 + 90.0f;
        }
    }

    /* JADX INFO: renamed from: j */
    public void m25762j(Rect rect, ConstraintSet constraintSet, int i3, int i4) {
        m25760h(rect.left, rect.top, rect.width(), rect.height());
        m25757c(constraintSet.m26159B(i4));
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        return;
                    }
                }
            }
            float f3 = this.f33509h + 90.0f;
            this.f33509h = f3;
            if (f3 > 180.0f) {
                this.f33509h = f3 - 360.0f;
                return;
            }
            return;
        }
        this.f33509h -= 90.0f;
    }

    /* JADX INFO: renamed from: k */
    public void m25763k(View view) {
        m25760h(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        m25756b(view);
    }
}
