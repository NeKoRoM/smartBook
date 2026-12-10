package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.motion.utils.ViewTimeCycle;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.R;
import androidx.core.app.NotificationCompat;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.mediationsdk.C13775l;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public class KeyTimeCycle extends Key {

    /* JADX INFO: renamed from: g */
    private String f33457g;

    /* JADX INFO: renamed from: h */
    private int f33458h = -1;

    /* JADX INFO: renamed from: i */
    private float f33459i = Float.NaN;

    /* JADX INFO: renamed from: j */
    private float f33460j = Float.NaN;

    /* JADX INFO: renamed from: k */
    private float f33461k = Float.NaN;

    /* JADX INFO: renamed from: l */
    private float f33462l = Float.NaN;

    /* JADX INFO: renamed from: m */
    private float f33463m = Float.NaN;

    /* JADX INFO: renamed from: n */
    private float f33464n = Float.NaN;

    /* JADX INFO: renamed from: o */
    private float f33465o = Float.NaN;

    /* JADX INFO: renamed from: p */
    private float f33466p = Float.NaN;

    /* JADX INFO: renamed from: q */
    private float f33467q = Float.NaN;

    /* JADX INFO: renamed from: r */
    private float f33468r = Float.NaN;

    /* JADX INFO: renamed from: s */
    private float f33469s = Float.NaN;

    /* JADX INFO: renamed from: t */
    private float f33470t = Float.NaN;

    /* JADX INFO: renamed from: u */
    private int f33471u = 0;

    /* JADX INFO: renamed from: v */
    private String f33472v = null;

    /* JADX INFO: renamed from: w */
    private float f33473w = Float.NaN;

    /* JADX INFO: renamed from: x */
    private float f33474x = 0.0f;

    /* JADX INFO: loaded from: classes9.dex */
    private static class Loader {

        /* JADX INFO: renamed from: a */
        private static SparseIntArray f33475a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f33475a = sparseIntArray;
            sparseIntArray.append(R.styleable.f34254A6, 1);
            f33475a.append(R.styleable.f34362J6, 2);
            f33475a.append(R.styleable.f34314F6, 4);
            f33475a.append(R.styleable.f34326G6, 5);
            f33475a.append(R.styleable.f34338H6, 6);
            f33475a.append(R.styleable.f34290D6, 7);
            f33475a.append(R.styleable.f34430P6, 8);
            f33475a.append(R.styleable.f34419O6, 9);
            f33475a.append(R.styleable.f34408N6, 10);
            f33475a.append(R.styleable.f34386L6, 12);
            f33475a.append(R.styleable.f34374K6, 13);
            f33475a.append(R.styleable.f34302E6, 14);
            f33475a.append(R.styleable.f34266B6, 15);
            f33475a.append(R.styleable.f34278C6, 16);
            f33475a.append(R.styleable.f34350I6, 17);
            f33475a.append(R.styleable.f34397M6, 18);
            f33475a.append(R.styleable.f34452R6, 20);
            f33475a.append(R.styleable.f34441Q6, 21);
            f33475a.append(R.styleable.f34463S6, 19);
        }

        /* JADX INFO: renamed from: a */
        public static void m25736a(KeyTimeCycle keyTimeCycle, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArray.getIndex(i3);
                switch (f33475a.get(index)) {
                    case 1:
                        keyTimeCycle.f33459i = typedArray.getFloat(index, keyTimeCycle.f33459i);
                        break;
                    case 2:
                        keyTimeCycle.f33460j = typedArray.getDimension(index, keyTimeCycle.f33460j);
                        break;
                    case 3:
                    case 11:
                    default:
                        Log.e("KeyTimeCycle", "unused attribute 0x" + Integer.toHexString(index) + "   " + f33475a.get(index));
                        break;
                    case 4:
                        keyTimeCycle.f33461k = typedArray.getFloat(index, keyTimeCycle.f33461k);
                        break;
                    case 5:
                        keyTimeCycle.f33462l = typedArray.getFloat(index, keyTimeCycle.f33462l);
                        break;
                    case 6:
                        keyTimeCycle.f33463m = typedArray.getFloat(index, keyTimeCycle.f33463m);
                        break;
                    case 7:
                        keyTimeCycle.f33465o = typedArray.getFloat(index, keyTimeCycle.f33465o);
                        break;
                    case 8:
                        keyTimeCycle.f33464n = typedArray.getFloat(index, keyTimeCycle.f33464n);
                        break;
                    case 9:
                        keyTimeCycle.f33457g = typedArray.getString(index);
                        break;
                    case 10:
                        if (MotionLayout.f33571E0) {
                            int resourceId = typedArray.getResourceId(index, keyTimeCycle.f33398b);
                            keyTimeCycle.f33398b = resourceId;
                            if (resourceId == -1) {
                                keyTimeCycle.f33399c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            keyTimeCycle.f33399c = typedArray.getString(index);
                        } else {
                            keyTimeCycle.f33398b = typedArray.getResourceId(index, keyTimeCycle.f33398b);
                        }
                        break;
                    case 12:
                        keyTimeCycle.f33397a = typedArray.getInt(index, keyTimeCycle.f33397a);
                        break;
                    case 13:
                        keyTimeCycle.f33458h = typedArray.getInteger(index, keyTimeCycle.f33458h);
                        break;
                    case 14:
                        keyTimeCycle.f33466p = typedArray.getFloat(index, keyTimeCycle.f33466p);
                        break;
                    case 15:
                        keyTimeCycle.f33467q = typedArray.getDimension(index, keyTimeCycle.f33467q);
                        break;
                    case 16:
                        keyTimeCycle.f33468r = typedArray.getDimension(index, keyTimeCycle.f33468r);
                        break;
                    case 17:
                        keyTimeCycle.f33469s = typedArray.getDimension(index, keyTimeCycle.f33469s);
                        break;
                    case 18:
                        keyTimeCycle.f33470t = typedArray.getFloat(index, keyTimeCycle.f33470t);
                        break;
                    case 19:
                        if (typedArray.peekValue(index).type == 3) {
                            keyTimeCycle.f33472v = typedArray.getString(index);
                            keyTimeCycle.f33471u = 7;
                        } else {
                            keyTimeCycle.f33471u = typedArray.getInt(index, keyTimeCycle.f33471u);
                        }
                        break;
                    case 20:
                        keyTimeCycle.f33473w = typedArray.getFloat(index, keyTimeCycle.f33473w);
                        break;
                    case 21:
                        if (typedArray.peekValue(index).type == 5) {
                            keyTimeCycle.f33474x = typedArray.getDimension(index, keyTimeCycle.f33474x);
                        } else {
                            keyTimeCycle.f33474x = typedArray.getFloat(index, keyTimeCycle.f33474x);
                        }
                        break;
                }
            }
        }
    }

    public KeyTimeCycle() {
        this.f33400d = 3;
        this.f33401e = new HashMap();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: U */
    public void m25735U(HashMap map) {
        for (String str : map.keySet()) {
            ViewTimeCycle viewTimeCycle = (ViewTimeCycle) map.get(str);
            if (viewTimeCycle != null) {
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
                    }
                    switch (b3) {
                        case 0:
                            if (!Float.isNaN(this.f33462l)) {
                                viewTimeCycle.mo24720b(this.f33397a, this.f33462l, this.f33473w, this.f33471u, this.f33474x);
                            }
                            break;
                        case 1:
                            if (!Float.isNaN(this.f33463m)) {
                                viewTimeCycle.mo24720b(this.f33397a, this.f33463m, this.f33473w, this.f33471u, this.f33474x);
                            }
                            break;
                        case 2:
                            if (!Float.isNaN(this.f33467q)) {
                                viewTimeCycle.mo24720b(this.f33397a, this.f33467q, this.f33473w, this.f33471u, this.f33474x);
                            }
                            break;
                        case 3:
                            if (!Float.isNaN(this.f33468r)) {
                                viewTimeCycle.mo24720b(this.f33397a, this.f33468r, this.f33473w, this.f33471u, this.f33474x);
                            }
                            break;
                        case 4:
                            if (!Float.isNaN(this.f33469s)) {
                                viewTimeCycle.mo24720b(this.f33397a, this.f33469s, this.f33473w, this.f33471u, this.f33474x);
                            }
                            break;
                        case 5:
                            if (!Float.isNaN(this.f33470t)) {
                                viewTimeCycle.mo24720b(this.f33397a, this.f33470t, this.f33473w, this.f33471u, this.f33474x);
                            }
                            break;
                        case 6:
                            if (!Float.isNaN(this.f33465o)) {
                                viewTimeCycle.mo24720b(this.f33397a, this.f33465o, this.f33473w, this.f33471u, this.f33474x);
                            }
                            break;
                        case 7:
                            if (!Float.isNaN(this.f33466p)) {
                                viewTimeCycle.mo24720b(this.f33397a, this.f33466p, this.f33473w, this.f33471u, this.f33474x);
                            }
                            break;
                        case 8:
                            if (!Float.isNaN(this.f33461k)) {
                                viewTimeCycle.mo24720b(this.f33397a, this.f33461k, this.f33473w, this.f33471u, this.f33474x);
                            }
                            break;
                        case 9:
                            if (!Float.isNaN(this.f33460j)) {
                                viewTimeCycle.mo24720b(this.f33397a, this.f33460j, this.f33473w, this.f33471u, this.f33474x);
                            }
                            break;
                        case 10:
                            if (!Float.isNaN(this.f33464n)) {
                                viewTimeCycle.mo24720b(this.f33397a, this.f33464n, this.f33473w, this.f33471u, this.f33474x);
                            }
                            break;
                        case 11:
                            if (!Float.isNaN(this.f33459i)) {
                                viewTimeCycle.mo24720b(this.f33397a, this.f33459i, this.f33473w, this.f33471u, this.f33474x);
                            }
                            break;
                        default:
                            Log.e("KeyTimeCycles", "UNKNOWN addValues \"" + str + "\"");
                            break;
                    }
                } else {
                    ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f33401e.get(str.substring(7));
                    if (constraintAttribute != null) {
                        ((ViewTimeCycle.CustomSet) viewTimeCycle).m25596j(this.f33397a, constraintAttribute, this.f33473w, this.f33471u, this.f33474x);
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* JADX INFO: renamed from: a */
    public void mo25606a(HashMap map) {
        throw new IllegalArgumentException(" KeyTimeCycles do not support SplineSet");
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* JADX INFO: renamed from: b */
    public Key clone() {
        return new KeyTimeCycle().mo25608c(this);
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* JADX INFO: renamed from: c */
    public Key mo25608c(Key key) {
        super.mo25608c(key);
        KeyTimeCycle keyTimeCycle = (KeyTimeCycle) key;
        this.f33457g = keyTimeCycle.f33457g;
        this.f33458h = keyTimeCycle.f33458h;
        this.f33471u = keyTimeCycle.f33471u;
        this.f33473w = keyTimeCycle.f33473w;
        this.f33474x = keyTimeCycle.f33474x;
        this.f33470t = keyTimeCycle.f33470t;
        this.f33459i = keyTimeCycle.f33459i;
        this.f33460j = keyTimeCycle.f33460j;
        this.f33461k = keyTimeCycle.f33461k;
        this.f33464n = keyTimeCycle.f33464n;
        this.f33462l = keyTimeCycle.f33462l;
        this.f33463m = keyTimeCycle.f33463m;
        this.f33465o = keyTimeCycle.f33465o;
        this.f33466p = keyTimeCycle.f33466p;
        this.f33467q = keyTimeCycle.f33467q;
        this.f33468r = keyTimeCycle.f33468r;
        this.f33469s = keyTimeCycle.f33469s;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* JADX INFO: renamed from: d */
    public void mo25609d(HashSet hashSet) {
        if (!Float.isNaN(this.f33459i)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f33460j)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f33461k)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f33462l)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f33463m)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f33467q)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f33468r)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f33469s)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f33464n)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f33465o)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f33466p)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f33470t)) {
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
        Loader.m25736a(this, context.obtainStyledAttributes(attributeSet, R.styleable.f34851z6));
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* JADX INFO: renamed from: h */
    public void mo25613h(HashMap map) {
        if (this.f33458h == -1) {
            return;
        }
        if (!Float.isNaN(this.f33459i)) {
            map.put("alpha", Integer.valueOf(this.f33458h));
        }
        if (!Float.isNaN(this.f33460j)) {
            map.put("elevation", Integer.valueOf(this.f33458h));
        }
        if (!Float.isNaN(this.f33461k)) {
            map.put("rotation", Integer.valueOf(this.f33458h));
        }
        if (!Float.isNaN(this.f33462l)) {
            map.put("rotationX", Integer.valueOf(this.f33458h));
        }
        if (!Float.isNaN(this.f33463m)) {
            map.put("rotationY", Integer.valueOf(this.f33458h));
        }
        if (!Float.isNaN(this.f33467q)) {
            map.put("translationX", Integer.valueOf(this.f33458h));
        }
        if (!Float.isNaN(this.f33468r)) {
            map.put("translationY", Integer.valueOf(this.f33458h));
        }
        if (!Float.isNaN(this.f33469s)) {
            map.put("translationZ", Integer.valueOf(this.f33458h));
        }
        if (!Float.isNaN(this.f33464n)) {
            map.put("transitionPathRotate", Integer.valueOf(this.f33458h));
        }
        if (!Float.isNaN(this.f33465o)) {
            map.put("scaleX", Integer.valueOf(this.f33458h));
        }
        if (!Float.isNaN(this.f33465o)) {
            map.put("scaleY", Integer.valueOf(this.f33458h));
        }
        if (!Float.isNaN(this.f33470t)) {
            map.put(NotificationCompat.CATEGORY_PROGRESS, Integer.valueOf(this.f33458h));
        }
        if (this.f33401e.size() > 0) {
            Iterator it = this.f33401e.keySet().iterator();
            while (it.hasNext()) {
                map.put("CUSTOM," + ((String) it.next()), Integer.valueOf(this.f33458h));
            }
        }
    }
}
