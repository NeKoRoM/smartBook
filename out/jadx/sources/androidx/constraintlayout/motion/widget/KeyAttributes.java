package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.core.motion.utils.SplineSet;
import androidx.constraintlayout.motion.utils.ViewSpline;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.R;
import androidx.core.app.NotificationCompat;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.mediationsdk.C13775l;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class KeyAttributes extends Key {

    /* JADX INFO: renamed from: g */
    private String f33402g;

    /* JADX INFO: renamed from: h */
    private int f33403h = -1;

    /* JADX INFO: renamed from: i */
    private boolean f33404i = false;

    /* JADX INFO: renamed from: j */
    private float f33405j = Float.NaN;

    /* JADX INFO: renamed from: k */
    private float f33406k = Float.NaN;

    /* JADX INFO: renamed from: l */
    private float f33407l = Float.NaN;

    /* JADX INFO: renamed from: m */
    private float f33408m = Float.NaN;

    /* JADX INFO: renamed from: n */
    private float f33409n = Float.NaN;

    /* JADX INFO: renamed from: o */
    private float f33410o = Float.NaN;

    /* JADX INFO: renamed from: p */
    private float f33411p = Float.NaN;

    /* JADX INFO: renamed from: q */
    private float f33412q = Float.NaN;

    /* JADX INFO: renamed from: r */
    private float f33413r = Float.NaN;

    /* JADX INFO: renamed from: s */
    private float f33414s = Float.NaN;

    /* JADX INFO: renamed from: t */
    private float f33415t = Float.NaN;

    /* JADX INFO: renamed from: u */
    private float f33416u = Float.NaN;

    /* JADX INFO: renamed from: v */
    private float f33417v = Float.NaN;

    /* JADX INFO: renamed from: w */
    private float f33418w = Float.NaN;

    /* JADX INFO: loaded from: classes5.dex */
    private static class Loader {

        /* JADX INFO: renamed from: a */
        private static SparseIntArray f33419a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f33419a = sparseIntArray;
            sparseIntArray.append(R.styleable.f34802v5, 1);
            f33419a.append(R.styleable.f34325G5, 2);
            f33419a.append(R.styleable.f34277C5, 4);
            f33419a.append(R.styleable.f34289D5, 5);
            f33419a.append(R.styleable.f34301E5, 6);
            f33419a.append(R.styleable.f34814w5, 19);
            f33419a.append(R.styleable.f34826x5, 20);
            f33419a.append(R.styleable.f34253A5, 7);
            f33419a.append(R.styleable.f34396M5, 8);
            f33419a.append(R.styleable.f34385L5, 9);
            f33419a.append(R.styleable.f34373K5, 10);
            f33419a.append(R.styleable.f34349I5, 12);
            f33419a.append(R.styleable.f34337H5, 13);
            f33419a.append(R.styleable.f34265B5, 14);
            f33419a.append(R.styleable.f34838y5, 15);
            f33419a.append(R.styleable.f34850z5, 16);
            f33419a.append(R.styleable.f34313F5, 17);
            f33419a.append(R.styleable.f34361J5, 18);
        }

        /* JADX INFO: renamed from: a */
        public static void m25650a(KeyAttributes keyAttributes, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArray.getIndex(i3);
                switch (f33419a.get(index)) {
                    case 1:
                        keyAttributes.f33405j = typedArray.getFloat(index, keyAttributes.f33405j);
                        break;
                    case 2:
                        keyAttributes.f33406k = typedArray.getDimension(index, keyAttributes.f33406k);
                        break;
                    case 3:
                    case 11:
                    default:
                        Log.e("KeyAttribute", "unused attribute 0x" + Integer.toHexString(index) + "   " + f33419a.get(index));
                        break;
                    case 4:
                        keyAttributes.f33407l = typedArray.getFloat(index, keyAttributes.f33407l);
                        break;
                    case 5:
                        keyAttributes.f33408m = typedArray.getFloat(index, keyAttributes.f33408m);
                        break;
                    case 6:
                        keyAttributes.f33409n = typedArray.getFloat(index, keyAttributes.f33409n);
                        break;
                    case 7:
                        keyAttributes.f33413r = typedArray.getFloat(index, keyAttributes.f33413r);
                        break;
                    case 8:
                        keyAttributes.f33412q = typedArray.getFloat(index, keyAttributes.f33412q);
                        break;
                    case 9:
                        keyAttributes.f33402g = typedArray.getString(index);
                        break;
                    case 10:
                        if (MotionLayout.f33571E0) {
                            int resourceId = typedArray.getResourceId(index, keyAttributes.f33398b);
                            keyAttributes.f33398b = resourceId;
                            if (resourceId == -1) {
                                keyAttributes.f33399c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            keyAttributes.f33399c = typedArray.getString(index);
                        } else {
                            keyAttributes.f33398b = typedArray.getResourceId(index, keyAttributes.f33398b);
                        }
                        break;
                    case 12:
                        keyAttributes.f33397a = typedArray.getInt(index, keyAttributes.f33397a);
                        break;
                    case 13:
                        keyAttributes.f33403h = typedArray.getInteger(index, keyAttributes.f33403h);
                        break;
                    case 14:
                        keyAttributes.f33414s = typedArray.getFloat(index, keyAttributes.f33414s);
                        break;
                    case 15:
                        keyAttributes.f33415t = typedArray.getDimension(index, keyAttributes.f33415t);
                        break;
                    case 16:
                        keyAttributes.f33416u = typedArray.getDimension(index, keyAttributes.f33416u);
                        break;
                    case 17:
                        keyAttributes.f33417v = typedArray.getDimension(index, keyAttributes.f33417v);
                        break;
                    case 18:
                        keyAttributes.f33418w = typedArray.getFloat(index, keyAttributes.f33418w);
                        break;
                    case 19:
                        keyAttributes.f33410o = typedArray.getDimension(index, keyAttributes.f33410o);
                        break;
                    case 20:
                        keyAttributes.f33411p = typedArray.getDimension(index, keyAttributes.f33411p);
                        break;
                }
            }
        }
    }

    public KeyAttributes() {
        this.f33400d = 1;
        this.f33401e = new HashMap();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: R */
    public void m25649R(String str, Object obj) {
        str.hashCode();
        byte b3 = -1;
        switch (str.hashCode()) {
            case -1913008125:
                if (str.equals("motionProgress")) {
                    b3 = 0;
                }
                break;
            case -1812823328:
                if (str.equals("transitionEasing")) {
                    b3 = 1;
                }
                break;
            case -1249320806:
                if (str.equals("rotationX")) {
                    b3 = 2;
                }
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    b3 = 3;
                }
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    b3 = 4;
                }
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    b3 = 5;
                }
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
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
            case -760884510:
                if (str.equals("transformPivotX")) {
                    b3 = 9;
                }
                break;
            case -760884509:
                if (str.equals("transformPivotY")) {
                    b3 = 10;
                }
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    b3 = Ascii.f52493VT;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    b3 = Ascii.f52482FF;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    b3 = Ascii.f52480CR;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    b3 = Ascii.f52490SO;
                }
                break;
            case 579057826:
                if (str.equals("curveFit")) {
                    b3 = Ascii.f52489SI;
                }
                break;
            case 1941332754:
                if (str.equals("visibility")) {
                    b3 = Ascii.DLE;
                }
                break;
        }
        switch (b3) {
            case 0:
                this.f33418w = m25616k(obj);
                break;
            case 1:
                this.f33402g = obj.toString();
                break;
            case 2:
                this.f33408m = m25616k(obj);
                break;
            case 3:
                this.f33409n = m25616k(obj);
                break;
            case 4:
                this.f33415t = m25616k(obj);
                break;
            case 5:
                this.f33416u = m25616k(obj);
                break;
            case 6:
                this.f33417v = m25616k(obj);
                break;
            case 7:
                this.f33413r = m25616k(obj);
                break;
            case 8:
                this.f33414s = m25616k(obj);
                break;
            case 9:
                this.f33410o = m25616k(obj);
                break;
            case 10:
                this.f33411p = m25616k(obj);
                break;
            case 11:
                this.f33407l = m25616k(obj);
                break;
            case 12:
                this.f33406k = m25616k(obj);
                break;
            case 13:
                this.f33412q = m25616k(obj);
                break;
            case 14:
                this.f33405j = m25616k(obj);
                break;
            case 15:
                this.f33403h = m25617l(obj);
                break;
            case 16:
                this.f33404i = m25615j(obj);
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.constraintlayout.motion.widget.Key
    /* JADX INFO: renamed from: a */
    public void mo25606a(HashMap map) {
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
                            if (!Float.isNaN(this.f33408m)) {
                                splineSet.mo24699e(this.f33397a, this.f33408m);
                            }
                            break;
                        case 1:
                            if (!Float.isNaN(this.f33409n)) {
                                splineSet.mo24699e(this.f33397a, this.f33409n);
                            }
                            break;
                        case 2:
                            if (!Float.isNaN(this.f33415t)) {
                                splineSet.mo24699e(this.f33397a, this.f33415t);
                            }
                            break;
                        case 3:
                            if (!Float.isNaN(this.f33416u)) {
                                splineSet.mo24699e(this.f33397a, this.f33416u);
                            }
                            break;
                        case 4:
                            if (!Float.isNaN(this.f33417v)) {
                                splineSet.mo24699e(this.f33397a, this.f33417v);
                            }
                            break;
                        case 5:
                            if (!Float.isNaN(this.f33418w)) {
                                splineSet.mo24699e(this.f33397a, this.f33418w);
                            }
                            break;
                        case 6:
                            if (!Float.isNaN(this.f33413r)) {
                                splineSet.mo24699e(this.f33397a, this.f33413r);
                            }
                            break;
                        case 7:
                            if (!Float.isNaN(this.f33414s)) {
                                splineSet.mo24699e(this.f33397a, this.f33414s);
                            }
                            break;
                        case 8:
                            if (!Float.isNaN(this.f33408m)) {
                                splineSet.mo24699e(this.f33397a, this.f33410o);
                            }
                            break;
                        case 9:
                            if (!Float.isNaN(this.f33409n)) {
                                splineSet.mo24699e(this.f33397a, this.f33411p);
                            }
                            break;
                        case 10:
                            if (!Float.isNaN(this.f33407l)) {
                                splineSet.mo24699e(this.f33397a, this.f33407l);
                            }
                            break;
                        case 11:
                            if (!Float.isNaN(this.f33406k)) {
                                splineSet.mo24699e(this.f33397a, this.f33406k);
                            }
                            break;
                        case 12:
                            if (!Float.isNaN(this.f33412q)) {
                                splineSet.mo24699e(this.f33397a, this.f33412q);
                            }
                            break;
                        case 13:
                            if (!Float.isNaN(this.f33405j)) {
                                splineSet.mo24699e(this.f33397a, this.f33405j);
                            }
                            break;
                    }
                } else {
                    ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f33401e.get(str.substring(7));
                    if (constraintAttribute != null) {
                        ((ViewSpline.CustomSet) splineSet).m25588l(this.f33397a, constraintAttribute);
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* JADX INFO: renamed from: b */
    public Key clone() {
        return new KeyAttributes().mo25608c(this);
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* JADX INFO: renamed from: c */
    public Key mo25608c(Key key) {
        super.mo25608c(key);
        KeyAttributes keyAttributes = (KeyAttributes) key;
        this.f33403h = keyAttributes.f33403h;
        this.f33404i = keyAttributes.f33404i;
        this.f33405j = keyAttributes.f33405j;
        this.f33406k = keyAttributes.f33406k;
        this.f33407l = keyAttributes.f33407l;
        this.f33408m = keyAttributes.f33408m;
        this.f33409n = keyAttributes.f33409n;
        this.f33410o = keyAttributes.f33410o;
        this.f33411p = keyAttributes.f33411p;
        this.f33412q = keyAttributes.f33412q;
        this.f33413r = keyAttributes.f33413r;
        this.f33414s = keyAttributes.f33414s;
        this.f33415t = keyAttributes.f33415t;
        this.f33416u = keyAttributes.f33416u;
        this.f33417v = keyAttributes.f33417v;
        this.f33418w = keyAttributes.f33418w;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* JADX INFO: renamed from: d */
    public void mo25609d(HashSet hashSet) {
        if (!Float.isNaN(this.f33405j)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f33406k)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f33407l)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f33408m)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f33409n)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f33410o)) {
            hashSet.add("transformPivotX");
        }
        if (!Float.isNaN(this.f33411p)) {
            hashSet.add("transformPivotY");
        }
        if (!Float.isNaN(this.f33415t)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f33416u)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f33417v)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f33412q)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f33413r)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f33414s)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f33418w)) {
            hashSet.add(NotificationCompat.CATEGORY_PROGRESS);
        }
        if (this.f33401e.size() > 0) {
            Iterator it = this.f33401e.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + ((String) it.next()));
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* JADX INFO: renamed from: e */
    public void mo25610e(Context context, AttributeSet attributeSet) {
        Loader.m25650a(this, context.obtainStyledAttributes(attributeSet, R.styleable.f34790u5));
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* JADX INFO: renamed from: h */
    public void mo25613h(HashMap map) {
        if (this.f33403h == -1) {
            return;
        }
        if (!Float.isNaN(this.f33405j)) {
            map.put("alpha", Integer.valueOf(this.f33403h));
        }
        if (!Float.isNaN(this.f33406k)) {
            map.put("elevation", Integer.valueOf(this.f33403h));
        }
        if (!Float.isNaN(this.f33407l)) {
            map.put("rotation", Integer.valueOf(this.f33403h));
        }
        if (!Float.isNaN(this.f33408m)) {
            map.put("rotationX", Integer.valueOf(this.f33403h));
        }
        if (!Float.isNaN(this.f33409n)) {
            map.put("rotationY", Integer.valueOf(this.f33403h));
        }
        if (!Float.isNaN(this.f33410o)) {
            map.put("transformPivotX", Integer.valueOf(this.f33403h));
        }
        if (!Float.isNaN(this.f33411p)) {
            map.put("transformPivotY", Integer.valueOf(this.f33403h));
        }
        if (!Float.isNaN(this.f33415t)) {
            map.put("translationX", Integer.valueOf(this.f33403h));
        }
        if (!Float.isNaN(this.f33416u)) {
            map.put("translationY", Integer.valueOf(this.f33403h));
        }
        if (!Float.isNaN(this.f33417v)) {
            map.put("translationZ", Integer.valueOf(this.f33403h));
        }
        if (!Float.isNaN(this.f33412q)) {
            map.put("transitionPathRotate", Integer.valueOf(this.f33403h));
        }
        if (!Float.isNaN(this.f33413r)) {
            map.put("scaleX", Integer.valueOf(this.f33403h));
        }
        if (!Float.isNaN(this.f33414s)) {
            map.put("scaleY", Integer.valueOf(this.f33403h));
        }
        if (!Float.isNaN(this.f33418w)) {
            map.put(NotificationCompat.CATEGORY_PROGRESS, Integer.valueOf(this.f33403h));
        }
        if (this.f33401e.size() > 0) {
            Iterator it = this.f33401e.keySet().iterator();
            while (it.hasNext()) {
                map.put("CUSTOM," + ((String) it.next()), Integer.valueOf(this.f33403h));
            }
        }
    }
}
