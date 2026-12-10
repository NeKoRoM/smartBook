package androidx.constraintlayout.core.motion.key;

import androidx.constraintlayout.core.motion.CustomVariable;
import androidx.constraintlayout.core.motion.utils.AbstractC1900a;
import androidx.constraintlayout.core.motion.utils.SplineSet;
import androidx.core.app.NotificationCompat;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.mediationsdk.C13775l;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class MotionKeyAttributes extends MotionKey {

    /* JADX INFO: renamed from: g */
    private String f32310g;

    /* JADX INFO: renamed from: h */
    private int f32311h = -1;

    /* JADX INFO: renamed from: i */
    private int f32312i = 0;

    /* JADX INFO: renamed from: j */
    private float f32313j = Float.NaN;

    /* JADX INFO: renamed from: k */
    private float f32314k = Float.NaN;

    /* JADX INFO: renamed from: l */
    private float f32315l = Float.NaN;

    /* JADX INFO: renamed from: m */
    private float f32316m = Float.NaN;

    /* JADX INFO: renamed from: n */
    private float f32317n = Float.NaN;

    /* JADX INFO: renamed from: o */
    private float f32318o = Float.NaN;

    /* JADX INFO: renamed from: p */
    private float f32319p = Float.NaN;

    /* JADX INFO: renamed from: q */
    private float f32320q = Float.NaN;

    /* JADX INFO: renamed from: r */
    private float f32321r = Float.NaN;

    /* JADX INFO: renamed from: s */
    private float f32322s = Float.NaN;

    /* JADX INFO: renamed from: t */
    private float f32323t = Float.NaN;

    /* JADX INFO: renamed from: u */
    private float f32324u = Float.NaN;

    /* JADX INFO: renamed from: v */
    private float f32325v = Float.NaN;

    /* JADX INFO: renamed from: w */
    private float f32326w = Float.NaN;

    public MotionKeyAttributes() {
        this.f32308d = 1;
        this.f32309e = new HashMap();
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey, androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: a */
    public boolean mo24530a(int i3, int i4) {
        if (i3 == 100) {
            this.f32305a = i4;
            return true;
        }
        if (i3 == 301) {
            this.f32311h = i4;
            return true;
        }
        if (i3 == 302) {
            this.f32312i = i4;
            return true;
        }
        if (mo24530a(i3, i4)) {
            return true;
        }
        return super.mo24530a(i3, i4);
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey, androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: b */
    public boolean mo24531b(int i3, float f3) {
        if (i3 == 100) {
            this.f32320q = f3;
            return true;
        }
        switch (i3) {
            case 303:
                this.f32313j = f3;
                return true;
            case 304:
                this.f32323t = f3;
                return true;
            case 305:
                this.f32324u = f3;
                return true;
            case 306:
                this.f32325v = f3;
                return true;
            case 307:
                this.f32314k = f3;
                return true;
            case 308:
                this.f32316m = f3;
                return true;
            case 309:
                this.f32317n = f3;
                return true;
            case 310:
                this.f32315l = f3;
                return true;
            case 311:
                this.f32321r = f3;
                return true;
            case 312:
                this.f32322s = f3;
                return true;
            case 313:
                this.f32318o = f3;
                return true;
            case 314:
                this.f32319p = f3;
                return true;
            case 315:
                this.f32326w = f3;
                return true;
            case 316:
                this.f32320q = f3;
                return true;
            default:
                return super.mo24531b(i3, f3);
        }
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey, androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: d */
    public boolean mo24533d(int i3, String str) {
        if (i3 == 101) {
            this.f32307c = str;
            return true;
        }
        if (i3 != 317) {
            return super.mo24533d(i3, str);
        }
        this.f32310g = str;
        return true;
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: e */
    public int mo24534e(String str) {
        return AbstractC1900a.m24745a(str);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.constraintlayout.core.motion.key.MotionKey
    /* JADX INFO: renamed from: f */
    public void mo24615f(HashMap map) {
        for (String str : map.keySet()) {
            SplineSet splineSet = (SplineSet) map.get(str);
            if (splineSet != null) {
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
                        case -4379043:
                            if (str.equals("elevation")) {
                                b3 = Ascii.f52493VT;
                            }
                            break;
                        case 92909918:
                            if (str.equals("alpha")) {
                                b3 = Ascii.f52482FF;
                            }
                            break;
                        case 803192288:
                            if (str.equals("pathRotate")) {
                                b3 = Ascii.f52480CR;
                            }
                            break;
                    }
                    switch (b3) {
                        case 0:
                            if (!Float.isNaN(this.f32316m)) {
                                splineSet.mo24699e(this.f32305a, this.f32316m);
                            }
                            break;
                        case 1:
                            if (!Float.isNaN(this.f32317n)) {
                                splineSet.mo24699e(this.f32305a, this.f32317n);
                            }
                            break;
                        case 2:
                            if (!Float.isNaN(this.f32315l)) {
                                splineSet.mo24699e(this.f32305a, this.f32315l);
                            }
                            break;
                        case 3:
                            if (!Float.isNaN(this.f32323t)) {
                                splineSet.mo24699e(this.f32305a, this.f32323t);
                            }
                            break;
                        case 4:
                            if (!Float.isNaN(this.f32324u)) {
                                splineSet.mo24699e(this.f32305a, this.f32324u);
                            }
                            break;
                        case 5:
                            if (!Float.isNaN(this.f32325v)) {
                                splineSet.mo24699e(this.f32305a, this.f32325v);
                            }
                            break;
                        case 6:
                            if (!Float.isNaN(this.f32326w)) {
                                splineSet.mo24699e(this.f32305a, this.f32326w);
                            }
                            break;
                        case 7:
                            if (!Float.isNaN(this.f32316m)) {
                                splineSet.mo24699e(this.f32305a, this.f32318o);
                            }
                            break;
                        case 8:
                            if (!Float.isNaN(this.f32317n)) {
                                splineSet.mo24699e(this.f32305a, this.f32319p);
                            }
                            break;
                        case 9:
                            if (!Float.isNaN(this.f32321r)) {
                                splineSet.mo24699e(this.f32305a, this.f32321r);
                            }
                            break;
                        case 10:
                            if (!Float.isNaN(this.f32322s)) {
                                splineSet.mo24699e(this.f32305a, this.f32322s);
                            }
                            break;
                        case 11:
                            if (!Float.isNaN(this.f32314k)) {
                                splineSet.mo24699e(this.f32305a, this.f32314k);
                            }
                            break;
                        case 12:
                            if (!Float.isNaN(this.f32313j)) {
                                splineSet.mo24699e(this.f32305a, this.f32313j);
                            }
                            break;
                        case 13:
                            if (!Float.isNaN(this.f32320q)) {
                                splineSet.mo24699e(this.f32305a, this.f32320q);
                            }
                            break;
                        default:
                            System.err.println("not supported by KeyAttributes " + str);
                            break;
                    }
                } else {
                    CustomVariable customVariable = (CustomVariable) this.f32309e.get(str.substring(7));
                    if (customVariable != null) {
                        ((SplineSet.CustomSpline) splineSet).m24703i(this.f32305a, customVariable);
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey
    /* JADX INFO: renamed from: g */
    public MotionKey clone() {
        return null;
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey
    /* JADX INFO: renamed from: i */
    public void mo24618i(HashSet hashSet) {
        if (!Float.isNaN(this.f32313j)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f32314k)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f32315l)) {
            hashSet.add("rotationZ");
        }
        if (!Float.isNaN(this.f32316m)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f32317n)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f32318o)) {
            hashSet.add("pivotX");
        }
        if (!Float.isNaN(this.f32319p)) {
            hashSet.add("pivotY");
        }
        if (!Float.isNaN(this.f32323t)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f32324u)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f32325v)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f32320q)) {
            hashSet.add("pathRotate");
        }
        if (!Float.isNaN(this.f32321r)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f32322s)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f32326w)) {
            hashSet.add(NotificationCompat.CATEGORY_PROGRESS);
        }
        if (this.f32309e.size() > 0) {
            Iterator it = this.f32309e.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + ((String) it.next()));
            }
        }
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey
    /* JADX INFO: renamed from: j */
    public void mo24619j(HashMap map) {
        if (!Float.isNaN(this.f32313j)) {
            map.put("alpha", Integer.valueOf(this.f32311h));
        }
        if (!Float.isNaN(this.f32314k)) {
            map.put("elevation", Integer.valueOf(this.f32311h));
        }
        if (!Float.isNaN(this.f32315l)) {
            map.put("rotationZ", Integer.valueOf(this.f32311h));
        }
        if (!Float.isNaN(this.f32316m)) {
            map.put("rotationX", Integer.valueOf(this.f32311h));
        }
        if (!Float.isNaN(this.f32317n)) {
            map.put("rotationY", Integer.valueOf(this.f32311h));
        }
        if (!Float.isNaN(this.f32318o)) {
            map.put("pivotX", Integer.valueOf(this.f32311h));
        }
        if (!Float.isNaN(this.f32319p)) {
            map.put("pivotY", Integer.valueOf(this.f32311h));
        }
        if (!Float.isNaN(this.f32323t)) {
            map.put("translationX", Integer.valueOf(this.f32311h));
        }
        if (!Float.isNaN(this.f32324u)) {
            map.put("translationY", Integer.valueOf(this.f32311h));
        }
        if (!Float.isNaN(this.f32325v)) {
            map.put("translationZ", Integer.valueOf(this.f32311h));
        }
        if (!Float.isNaN(this.f32320q)) {
            map.put("pathRotate", Integer.valueOf(this.f32311h));
        }
        if (!Float.isNaN(this.f32321r)) {
            map.put("scaleX", Integer.valueOf(this.f32311h));
        }
        if (!Float.isNaN(this.f32322s)) {
            map.put("scaleY", Integer.valueOf(this.f32311h));
        }
        if (!Float.isNaN(this.f32326w)) {
            map.put(NotificationCompat.CATEGORY_PROGRESS, Integer.valueOf(this.f32311h));
        }
        if (this.f32309e.size() > 0) {
            Iterator it = this.f32309e.keySet().iterator();
            while (it.hasNext()) {
                map.put("CUSTOM," + ((String) it.next()), Integer.valueOf(this.f32311h));
            }
        }
    }
}
