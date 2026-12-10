package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.core.motion.utils.SplineSet;
import androidx.constraintlayout.motion.utils.ViewOscillator;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.R;
import androidx.core.app.NotificationCompat;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.mediationsdk.C13775l;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class KeyCycle extends Key {

    /* JADX INFO: renamed from: g */
    private String f33420g = null;

    /* JADX INFO: renamed from: h */
    private int f33421h = 0;

    /* JADX INFO: renamed from: i */
    private int f33422i = -1;

    /* JADX INFO: renamed from: j */
    private String f33423j = null;

    /* JADX INFO: renamed from: k */
    private float f33424k = Float.NaN;

    /* JADX INFO: renamed from: l */
    private float f33425l = 0.0f;

    /* JADX INFO: renamed from: m */
    private float f33426m = 0.0f;

    /* JADX INFO: renamed from: n */
    private float f33427n = Float.NaN;

    /* JADX INFO: renamed from: o */
    private int f33428o = -1;

    /* JADX INFO: renamed from: p */
    private float f33429p = Float.NaN;

    /* JADX INFO: renamed from: q */
    private float f33430q = Float.NaN;

    /* JADX INFO: renamed from: r */
    private float f33431r = Float.NaN;

    /* JADX INFO: renamed from: s */
    private float f33432s = Float.NaN;

    /* JADX INFO: renamed from: t */
    private float f33433t = Float.NaN;

    /* JADX INFO: renamed from: u */
    private float f33434u = Float.NaN;

    /* JADX INFO: renamed from: v */
    private float f33435v = Float.NaN;

    /* JADX INFO: renamed from: w */
    private float f33436w = Float.NaN;

    /* JADX INFO: renamed from: x */
    private float f33437x = Float.NaN;

    /* JADX INFO: renamed from: y */
    private float f33438y = Float.NaN;

    /* JADX INFO: renamed from: z */
    private float f33439z = Float.NaN;

    /* JADX INFO: loaded from: classes7.dex */
    private static class Loader {

        /* JADX INFO: renamed from: a */
        private static SparseIntArray f33440a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f33440a = sparseIntArray;
            sparseIntArray.append(R.styleable.f34563b6, 1);
            f33440a.append(R.styleable.f34539Z5, 2);
            f33440a.append(R.styleable.f34575c6, 3);
            f33440a.append(R.styleable.f34528Y5, 4);
            f33440a.append(R.styleable.f34635h6, 5);
            f33440a.append(R.styleable.f34611f6, 6);
            f33440a.append(R.styleable.f34599e6, 7);
            f33440a.append(R.styleable.f34647i6, 8);
            f33440a.append(R.styleable.f34418O5, 9);
            f33440a.append(R.styleable.f34517X5, 10);
            f33440a.append(R.styleable.f34473T5, 11);
            f33440a.append(R.styleable.f34484U5, 12);
            f33440a.append(R.styleable.f34495V5, 13);
            f33440a.append(R.styleable.f34587d6, 14);
            f33440a.append(R.styleable.f34451R5, 15);
            f33440a.append(R.styleable.f34462S5, 16);
            f33440a.append(R.styleable.f34429P5, 17);
            f33440a.append(R.styleable.f34440Q5, 18);
            f33440a.append(R.styleable.f34506W5, 19);
            f33440a.append(R.styleable.f34551a6, 20);
            f33440a.append(R.styleable.f34623g6, 21);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static void m25692b(KeyCycle keyCycle, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArray.getIndex(i3);
                switch (f33440a.get(index)) {
                    case 1:
                        if (MotionLayout.f33571E0) {
                            int resourceId = typedArray.getResourceId(index, keyCycle.f33398b);
                            keyCycle.f33398b = resourceId;
                            if (resourceId == -1) {
                                keyCycle.f33399c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            keyCycle.f33399c = typedArray.getString(index);
                        } else {
                            keyCycle.f33398b = typedArray.getResourceId(index, keyCycle.f33398b);
                        }
                        break;
                    case 2:
                        keyCycle.f33397a = typedArray.getInt(index, keyCycle.f33397a);
                        break;
                    case 3:
                        keyCycle.f33420g = typedArray.getString(index);
                        break;
                    case 4:
                        keyCycle.f33421h = typedArray.getInteger(index, keyCycle.f33421h);
                        break;
                    case 5:
                        if (typedArray.peekValue(index).type == 3) {
                            keyCycle.f33423j = typedArray.getString(index);
                            keyCycle.f33422i = 7;
                        } else {
                            keyCycle.f33422i = typedArray.getInt(index, keyCycle.f33422i);
                        }
                        break;
                    case 6:
                        keyCycle.f33424k = typedArray.getFloat(index, keyCycle.f33424k);
                        break;
                    case 7:
                        if (typedArray.peekValue(index).type == 5) {
                            keyCycle.f33425l = typedArray.getDimension(index, keyCycle.f33425l);
                        } else {
                            keyCycle.f33425l = typedArray.getFloat(index, keyCycle.f33425l);
                        }
                        break;
                    case 8:
                        keyCycle.f33428o = typedArray.getInt(index, keyCycle.f33428o);
                        break;
                    case 9:
                        keyCycle.f33429p = typedArray.getFloat(index, keyCycle.f33429p);
                        break;
                    case 10:
                        keyCycle.f33430q = typedArray.getDimension(index, keyCycle.f33430q);
                        break;
                    case 11:
                        keyCycle.f33431r = typedArray.getFloat(index, keyCycle.f33431r);
                        break;
                    case 12:
                        keyCycle.f33433t = typedArray.getFloat(index, keyCycle.f33433t);
                        break;
                    case 13:
                        keyCycle.f33434u = typedArray.getFloat(index, keyCycle.f33434u);
                        break;
                    case 14:
                        keyCycle.f33432s = typedArray.getFloat(index, keyCycle.f33432s);
                        break;
                    case 15:
                        keyCycle.f33435v = typedArray.getFloat(index, keyCycle.f33435v);
                        break;
                    case 16:
                        keyCycle.f33436w = typedArray.getFloat(index, keyCycle.f33436w);
                        break;
                    case 17:
                        keyCycle.f33437x = typedArray.getDimension(index, keyCycle.f33437x);
                        break;
                    case 18:
                        keyCycle.f33438y = typedArray.getDimension(index, keyCycle.f33438y);
                        break;
                    case 19:
                        keyCycle.f33439z = typedArray.getDimension(index, keyCycle.f33439z);
                        break;
                    case 20:
                        keyCycle.f33427n = typedArray.getFloat(index, keyCycle.f33427n);
                        break;
                    case 21:
                        keyCycle.f33426m = typedArray.getFloat(index, keyCycle.f33426m) / 360.0f;
                        break;
                    default:
                        Log.e("KeyCycle", "unused attribute 0x" + Integer.toHexString(index) + "   " + f33440a.get(index));
                        break;
                }
            }
        }
    }

    public KeyCycle() {
        this.f33400d = 4;
        this.f33401e = new HashMap();
    }

    /* JADX INFO: renamed from: Y */
    public void m25689Y(HashMap map) {
        ViewOscillator viewOscillator;
        ViewOscillator viewOscillator2;
        for (String str : map.keySet()) {
            if (str.startsWith(C13775l.f101747f)) {
                ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f33401e.get(str.substring(7));
                if (constraintAttribute != null && constraintAttribute.m26100d() == ConstraintAttribute.AttributeType.FLOAT_TYPE && (viewOscillator = (ViewOscillator) map.get(str)) != null) {
                    viewOscillator.m24659f(this.f33397a, this.f33422i, this.f33423j, this.f33428o, this.f33424k, this.f33425l, this.f33426m, constraintAttribute.m26101e(), constraintAttribute);
                }
            } else {
                float fM25690Z = m25690Z(str);
                if (!Float.isNaN(fM25690Z) && (viewOscillator2 = (ViewOscillator) map.get(str)) != null) {
                    viewOscillator2.m24658e(this.f33397a, this.f33422i, this.f33423j, this.f33428o, this.f33424k, this.f33425l, this.f33426m, fM25690Z);
                }
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: Z */
    public float m25690Z(String str) {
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
            case -40300674:
                if (str.equals("rotation")) {
                    b3 = 8;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    b3 = 9;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    b3 = 10;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    b3 = Ascii.f52493VT;
                }
                break;
            case 156108012:
                if (str.equals("waveOffset")) {
                    b3 = Ascii.f52482FF;
                }
                break;
            case 1530034690:
                if (str.equals("wavePhase")) {
                    b3 = Ascii.f52480CR;
                }
                break;
        }
        switch (b3) {
            case 0:
                return this.f33433t;
            case 1:
                return this.f33434u;
            case 2:
                return this.f33437x;
            case 3:
                return this.f33438y;
            case 4:
                return this.f33439z;
            case 5:
                return this.f33427n;
            case 6:
                return this.f33435v;
            case 7:
                return this.f33436w;
            case 8:
                return this.f33431r;
            case 9:
                return this.f33430q;
            case 10:
                return this.f33432s;
            case 11:
                return this.f33429p;
            case 12:
                return this.f33425l;
            case 13:
                return this.f33426m;
            default:
                if (str.startsWith(C13775l.f101747f)) {
                    return Float.NaN;
                }
                Log.v("WARNING! KeyCycle", "  UNKNOWN  " + str);
                return Float.NaN;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.constraintlayout.motion.widget.Key
    /* JADX INFO: renamed from: a */
    public void mo25606a(HashMap map) {
        Debug.m25604g("KeyCycle", "add " + map.size() + " values", 2);
        for (String str : map.keySet()) {
            SplineSet splineSet = (SplineSet) map.get(str);
            if (splineSet != null) {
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
                    case -40300674:
                        if (str.equals("rotation")) {
                            b3 = 8;
                        }
                        break;
                    case -4379043:
                        if (str.equals("elevation")) {
                            b3 = 9;
                        }
                        break;
                    case 37232917:
                        if (str.equals("transitionPathRotate")) {
                            b3 = 10;
                        }
                        break;
                    case 92909918:
                        if (str.equals("alpha")) {
                            b3 = Ascii.f52493VT;
                        }
                        break;
                    case 156108012:
                        if (str.equals("waveOffset")) {
                            b3 = Ascii.f52482FF;
                        }
                        break;
                    case 1530034690:
                        if (str.equals("wavePhase")) {
                            b3 = Ascii.f52480CR;
                        }
                        break;
                }
                switch (b3) {
                    case 0:
                        splineSet.mo24699e(this.f33397a, this.f33433t);
                        break;
                    case 1:
                        splineSet.mo24699e(this.f33397a, this.f33434u);
                        break;
                    case 2:
                        splineSet.mo24699e(this.f33397a, this.f33437x);
                        break;
                    case 3:
                        splineSet.mo24699e(this.f33397a, this.f33438y);
                        break;
                    case 4:
                        splineSet.mo24699e(this.f33397a, this.f33439z);
                        break;
                    case 5:
                        splineSet.mo24699e(this.f33397a, this.f33427n);
                        break;
                    case 6:
                        splineSet.mo24699e(this.f33397a, this.f33435v);
                        break;
                    case 7:
                        splineSet.mo24699e(this.f33397a, this.f33436w);
                        break;
                    case 8:
                        splineSet.mo24699e(this.f33397a, this.f33431r);
                        break;
                    case 9:
                        splineSet.mo24699e(this.f33397a, this.f33430q);
                        break;
                    case 10:
                        splineSet.mo24699e(this.f33397a, this.f33432s);
                        break;
                    case 11:
                        splineSet.mo24699e(this.f33397a, this.f33429p);
                        break;
                    case 12:
                        splineSet.mo24699e(this.f33397a, this.f33425l);
                        break;
                    case 13:
                        splineSet.mo24699e(this.f33397a, this.f33426m);
                        break;
                    default:
                        if (!str.startsWith(C13775l.f101747f)) {
                            Log.v("WARNING KeyCycle", "  UNKNOWN  " + str);
                        }
                        break;
                }
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* JADX INFO: renamed from: b */
    public Key clone() {
        return new KeyCycle().mo25608c(this);
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* JADX INFO: renamed from: c */
    public Key mo25608c(Key key) {
        super.mo25608c(key);
        KeyCycle keyCycle = (KeyCycle) key;
        this.f33420g = keyCycle.f33420g;
        this.f33421h = keyCycle.f33421h;
        this.f33422i = keyCycle.f33422i;
        this.f33423j = keyCycle.f33423j;
        this.f33424k = keyCycle.f33424k;
        this.f33425l = keyCycle.f33425l;
        this.f33426m = keyCycle.f33426m;
        this.f33427n = keyCycle.f33427n;
        this.f33428o = keyCycle.f33428o;
        this.f33429p = keyCycle.f33429p;
        this.f33430q = keyCycle.f33430q;
        this.f33431r = keyCycle.f33431r;
        this.f33432s = keyCycle.f33432s;
        this.f33433t = keyCycle.f33433t;
        this.f33434u = keyCycle.f33434u;
        this.f33435v = keyCycle.f33435v;
        this.f33436w = keyCycle.f33436w;
        this.f33437x = keyCycle.f33437x;
        this.f33438y = keyCycle.f33438y;
        this.f33439z = keyCycle.f33439z;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* JADX INFO: renamed from: d */
    public void mo25609d(HashSet hashSet) {
        if (!Float.isNaN(this.f33429p)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f33430q)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f33431r)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f33433t)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f33434u)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f33435v)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f33436w)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f33432s)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f33437x)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f33438y)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f33439z)) {
            hashSet.add("translationZ");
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
        Loader.m25692b(this, context.obtainStyledAttributes(attributeSet, R.styleable.f34407N5));
    }
}
