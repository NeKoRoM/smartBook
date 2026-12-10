package androidx.constraintlayout.core.motion.key;

import androidx.constraintlayout.core.motion.CustomVariable;
import androidx.constraintlayout.core.motion.utils.AbstractC1901b;
import androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet;
import androidx.constraintlayout.core.motion.utils.Utils;
import androidx.core.app.NotificationCompat;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.mediationsdk.C13775l;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class MotionKeyTimeCycle extends MotionKey {

    /* JADX INFO: renamed from: g */
    private String f32359g;

    /* JADX INFO: renamed from: h */
    private int f32360h = -1;

    /* JADX INFO: renamed from: i */
    private float f32361i = Float.NaN;

    /* JADX INFO: renamed from: j */
    private float f32362j = Float.NaN;

    /* JADX INFO: renamed from: k */
    private float f32363k = Float.NaN;

    /* JADX INFO: renamed from: l */
    private float f32364l = Float.NaN;

    /* JADX INFO: renamed from: m */
    private float f32365m = Float.NaN;

    /* JADX INFO: renamed from: n */
    private float f32366n = Float.NaN;

    /* JADX INFO: renamed from: o */
    private float f32367o = Float.NaN;

    /* JADX INFO: renamed from: p */
    private float f32368p = Float.NaN;

    /* JADX INFO: renamed from: q */
    private float f32369q = Float.NaN;

    /* JADX INFO: renamed from: r */
    private float f32370r = Float.NaN;

    /* JADX INFO: renamed from: s */
    private float f32371s = Float.NaN;

    /* JADX INFO: renamed from: t */
    private float f32372t = Float.NaN;

    /* JADX INFO: renamed from: u */
    private int f32373u = 0;

    /* JADX INFO: renamed from: v */
    private String f32374v = null;

    /* JADX INFO: renamed from: w */
    private float f32375w = Float.NaN;

    /* JADX INFO: renamed from: x */
    private float f32376x = 0.0f;

    public MotionKeyTimeCycle() {
        this.f32308d = 3;
        this.f32309e = new HashMap();
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey, androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: a */
    public boolean mo24530a(int i3, int i4) {
        if (i3 == 100) {
            this.f32305a = i4;
            return true;
        }
        if (i3 != 421) {
            return super.mo24530a(i3, i4);
        }
        this.f32373u = i4;
        return true;
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey, androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: b */
    public boolean mo24531b(int i3, float f3) {
        if (i3 == 315) {
            this.f32372t = m24620k(Float.valueOf(f3));
            return true;
        }
        if (i3 == 401) {
            this.f32360h = m24621l(Float.valueOf(f3));
            return true;
        }
        if (i3 == 403) {
            this.f32361i = f3;
            return true;
        }
        if (i3 == 416) {
            this.f32366n = m24620k(Float.valueOf(f3));
            return true;
        }
        if (i3 == 423) {
            this.f32375w = m24620k(Float.valueOf(f3));
            return true;
        }
        if (i3 == 424) {
            this.f32376x = m24620k(Float.valueOf(f3));
            return true;
        }
        switch (i3) {
            case 304:
                this.f32369q = m24620k(Float.valueOf(f3));
                return true;
            case 305:
                this.f32370r = m24620k(Float.valueOf(f3));
                return true;
            case 306:
                this.f32371s = m24620k(Float.valueOf(f3));
                return true;
            case 307:
                this.f32362j = m24620k(Float.valueOf(f3));
                return true;
            case 308:
                this.f32364l = m24620k(Float.valueOf(f3));
                return true;
            case 309:
                this.f32365m = m24620k(Float.valueOf(f3));
                return true;
            case 310:
                this.f32363k = m24620k(Float.valueOf(f3));
                return true;
            case 311:
                this.f32367o = m24620k(Float.valueOf(f3));
                return true;
            case 312:
                this.f32368p = m24620k(Float.valueOf(f3));
                return true;
            default:
                return super.mo24531b(i3, f3);
        }
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey, androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: c */
    public boolean mo24532c(int i3, boolean z2) {
        return super.mo24532c(i3, z2);
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey, androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: d */
    public boolean mo24533d(int i3, String str) {
        if (i3 == 420) {
            this.f32359g = str;
            return true;
        }
        if (i3 != 421) {
            return super.mo24533d(i3, str);
        }
        this.f32373u = 7;
        this.f32374v = str;
        return true;
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: e */
    public int mo24534e(String str) {
        return AbstractC1901b.m24746a(str);
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey
    /* JADX INFO: renamed from: f */
    public void mo24615f(HashMap map) {
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey
    /* JADX INFO: renamed from: g */
    public MotionKey clone() {
        return new MotionKeyTimeCycle().m24625n(this);
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey
    /* JADX INFO: renamed from: i */
    public void mo24618i(HashSet hashSet) {
        if (!Float.isNaN(this.f32361i)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f32362j)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f32363k)) {
            hashSet.add("rotationZ");
        }
        if (!Float.isNaN(this.f32364l)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f32365m)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f32367o)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f32368p)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f32366n)) {
            hashSet.add("pathRotate");
        }
        if (!Float.isNaN(this.f32369q)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f32370r)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f32371s)) {
            hashSet.add("translationZ");
        }
        if (this.f32309e.size() > 0) {
            Iterator it = this.f32309e.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + ((String) it.next()));
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: m */
    public void m24624m(HashMap map) {
        for (String str : map.keySet()) {
            TimeCycleSplineSet timeCycleSplineSet = (TimeCycleSplineSet) map.get(str);
            if (timeCycleSplineSet != null) {
                if (!str.startsWith(C13775l.f101747f)) {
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
                        case -908189618:
                            if (str.equals("scaleX")) {
                                b3 = 7;
                            }
                            break;
                        case -908189617:
                            if (str.equals("scaleY")) {
                                b3 = 8;
                            }
                            break;
                        case -4379043:
                            if (str.equals("elevation")) {
                                b3 = 9;
                            }
                            break;
                        case 92909918:
                            if (str.equals("alpha")) {
                                b3 = 10;
                            }
                            break;
                        case 803192288:
                            if (str.equals("pathRotate")) {
                                b3 = Ascii.f52493VT;
                            }
                            break;
                    }
                    switch (b3) {
                        case 0:
                            if (!Float.isNaN(this.f32364l)) {
                                timeCycleSplineSet.mo24720b(this.f32305a, this.f32364l, this.f32375w, this.f32373u, this.f32376x);
                            }
                            break;
                        case 1:
                            if (!Float.isNaN(this.f32365m)) {
                                timeCycleSplineSet.mo24720b(this.f32305a, this.f32365m, this.f32375w, this.f32373u, this.f32376x);
                            }
                            break;
                        case 2:
                            if (!Float.isNaN(this.f32363k)) {
                                timeCycleSplineSet.mo24720b(this.f32305a, this.f32363k, this.f32375w, this.f32373u, this.f32376x);
                            }
                            break;
                        case 3:
                            if (!Float.isNaN(this.f32369q)) {
                                timeCycleSplineSet.mo24720b(this.f32305a, this.f32369q, this.f32375w, this.f32373u, this.f32376x);
                            }
                            break;
                        case 4:
                            if (!Float.isNaN(this.f32370r)) {
                                timeCycleSplineSet.mo24720b(this.f32305a, this.f32370r, this.f32375w, this.f32373u, this.f32376x);
                            }
                            break;
                        case 5:
                            if (!Float.isNaN(this.f32371s)) {
                                timeCycleSplineSet.mo24720b(this.f32305a, this.f32371s, this.f32375w, this.f32373u, this.f32376x);
                            }
                            break;
                        case 6:
                            if (!Float.isNaN(this.f32372t)) {
                                timeCycleSplineSet.mo24720b(this.f32305a, this.f32372t, this.f32375w, this.f32373u, this.f32376x);
                            }
                            break;
                        case 7:
                            if (!Float.isNaN(this.f32367o)) {
                                timeCycleSplineSet.mo24720b(this.f32305a, this.f32367o, this.f32375w, this.f32373u, this.f32376x);
                            }
                            break;
                        case 8:
                            if (!Float.isNaN(this.f32368p)) {
                                timeCycleSplineSet.mo24720b(this.f32305a, this.f32368p, this.f32375w, this.f32373u, this.f32376x);
                            }
                            break;
                        case 9:
                            if (!Float.isNaN(this.f32371s)) {
                                timeCycleSplineSet.mo24720b(this.f32305a, this.f32371s, this.f32375w, this.f32373u, this.f32376x);
                            }
                            break;
                        case 10:
                            if (!Float.isNaN(this.f32361i)) {
                                timeCycleSplineSet.mo24720b(this.f32305a, this.f32361i, this.f32375w, this.f32373u, this.f32376x);
                            }
                            break;
                        case 11:
                            if (!Float.isNaN(this.f32366n)) {
                                timeCycleSplineSet.mo24720b(this.f32305a, this.f32366n, this.f32375w, this.f32373u, this.f32376x);
                            }
                            break;
                        default:
                            Utils.m24736a("KeyTimeCycles", "UNKNOWN addValues \"" + str + "\"");
                            break;
                    }
                } else {
                    CustomVariable customVariable = (CustomVariable) this.f32309e.get(str.substring(7));
                    if (customVariable != null) {
                        ((TimeCycleSplineSet.CustomVarSet) timeCycleSplineSet).m24724f(this.f32305a, customVariable, this.f32375w, this.f32373u, this.f32376x);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public MotionKeyTimeCycle m24625n(MotionKey motionKey) {
        super.mo24617h(motionKey);
        MotionKeyTimeCycle motionKeyTimeCycle = (MotionKeyTimeCycle) motionKey;
        this.f32359g = motionKeyTimeCycle.f32359g;
        this.f32360h = motionKeyTimeCycle.f32360h;
        this.f32373u = motionKeyTimeCycle.f32373u;
        this.f32375w = motionKeyTimeCycle.f32375w;
        this.f32376x = motionKeyTimeCycle.f32376x;
        this.f32372t = motionKeyTimeCycle.f32372t;
        this.f32361i = motionKeyTimeCycle.f32361i;
        this.f32362j = motionKeyTimeCycle.f32362j;
        this.f32363k = motionKeyTimeCycle.f32363k;
        this.f32366n = motionKeyTimeCycle.f32366n;
        this.f32364l = motionKeyTimeCycle.f32364l;
        this.f32365m = motionKeyTimeCycle.f32365m;
        this.f32367o = motionKeyTimeCycle.f32367o;
        this.f32368p = motionKeyTimeCycle.f32368p;
        this.f32369q = motionKeyTimeCycle.f32369q;
        this.f32370r = motionKeyTimeCycle.f32370r;
        this.f32371s = motionKeyTimeCycle.f32371s;
        return this;
    }
}
