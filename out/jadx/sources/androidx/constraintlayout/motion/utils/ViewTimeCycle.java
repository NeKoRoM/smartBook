package androidx.constraintlayout.motion.utils;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.CurveFit;
import androidx.constraintlayout.core.motion.utils.KeyCache;
import androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.core.app.NotificationCompat;
import com.applovin.exoplayer2.common.base.Ascii;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class ViewTimeCycle extends TimeCycleSplineSet {

    /* JADX INFO: loaded from: classes3.dex */
    static class AlphaSet extends ViewTimeCycle {
        AlphaSet() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewTimeCycle
        /* JADX INFO: renamed from: i */
        public boolean mo25595i(View view, float f3, long j3, KeyCache keyCache) {
            view.setAlpha(m25594f(f3, j3, view, keyCache));
            return this.f32547h;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class CustomSet extends ViewTimeCycle {

        /* JADX INFO: renamed from: l */
        String f33383l;

        /* JADX INFO: renamed from: m */
        SparseArray f33384m;

        /* JADX INFO: renamed from: n */
        SparseArray f33385n = new SparseArray();

        /* JADX INFO: renamed from: o */
        float[] f33386o;

        /* JADX INFO: renamed from: p */
        float[] f33387p;

        public CustomSet(String str, SparseArray sparseArray) {
            this.f33383l = str.split(StringUtils.COMMA)[1];
            this.f33384m = sparseArray;
        }

        @Override // androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet
        /* JADX INFO: renamed from: b */
        public void mo24720b(int i3, float f3, float f4, int i4, float f5) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        @Override // androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet
        /* JADX INFO: renamed from: e */
        public void mo24723e(int i3) {
            int size = this.f33384m.size();
            int iM26104h = ((ConstraintAttribute) this.f33384m.valueAt(0)).m26104h();
            double[] dArr = new double[size];
            int i4 = iM26104h + 2;
            this.f33386o = new float[i4];
            this.f33387p = new float[iM26104h];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, i4);
            for (int i5 = 0; i5 < size; i5++) {
                int iKeyAt = this.f33384m.keyAt(i5);
                ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f33384m.valueAt(i5);
                float[] fArr = (float[]) this.f33385n.valueAt(i5);
                dArr[i5] = ((double) iKeyAt) * 0.01d;
                constraintAttribute.m26102f(this.f33386o);
                int i6 = 0;
                while (true) {
                    float[] fArr2 = this.f33386o;
                    if (i6 < fArr2.length) {
                        dArr2[i5][i6] = fArr2[i6];
                        i6++;
                    }
                }
                double[] dArr3 = dArr2[i5];
                dArr3[iM26104h] = fArr[0];
                dArr3[iM26104h + 1] = fArr[1];
            }
            this.f32540a = CurveFit.m24645a(i3, dArr, dArr2);
        }

        @Override // androidx.constraintlayout.motion.utils.ViewTimeCycle
        /* JADX INFO: renamed from: i */
        public boolean mo25595i(View view, float f3, long j3, KeyCache keyCache) {
            this.f32540a.mo24630e(f3, this.f33386o);
            float[] fArr = this.f33386o;
            float f4 = fArr[fArr.length - 2];
            float f5 = fArr[fArr.length - 1];
            long j4 = j3 - this.last_time;
            if (Float.isNaN(this.last_cycle)) {
                this.last_cycle = keyCache.m24652a(view, this.f33383l, 0);
                if (Float.isNaN(this.last_cycle)) {
                    this.last_cycle = 0.0f;
                }
            }
            this.last_cycle = (float) ((((double) this.last_cycle) + ((j4 * 1.0E-9d) * ((double) f4))) % 1.0d);
            this.last_time = j3;
            float fM24719a = m24719a(this.last_cycle);
            this.f32547h = false;
            int i3 = 0;
            while (true) {
                float[] fArr2 = this.f33387p;
                if (i3 >= fArr2.length) {
                    break;
                }
                boolean z2 = this.f32547h;
                float f6 = this.f33386o[i3];
                this.f32547h = z2 | (((double) f6) != 0.0d);
                fArr2[i3] = (f6 * fM24719a) + f5;
                i3++;
            }
            CustomSupport.m25577b((ConstraintAttribute) this.f33384m.valueAt(0), view, this.f33387p);
            if (f4 != 0.0f) {
                this.f32547h = true;
            }
            return this.f32547h;
        }

        /* JADX INFO: renamed from: j */
        public void m25596j(int i3, ConstraintAttribute constraintAttribute, float f3, int i4, float f4) {
            this.f33384m.append(i3, constraintAttribute);
            this.f33385n.append(i3, new float[]{f3, f4});
            this.f32541b = Math.max(this.f32541b, i4);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class ElevationSet extends ViewTimeCycle {
        ElevationSet() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewTimeCycle
        /* JADX INFO: renamed from: i */
        public boolean mo25595i(View view, float f3, long j3, KeyCache keyCache) {
            view.setElevation(m25594f(f3, j3, view, keyCache));
            return this.f32547h;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public static class PathRotate extends ViewTimeCycle {
        @Override // androidx.constraintlayout.motion.utils.ViewTimeCycle
        /* JADX INFO: renamed from: i */
        public boolean mo25595i(View view, float f3, long j3, KeyCache keyCache) {
            return this.f32547h;
        }

        /* JADX INFO: renamed from: j */
        public boolean m25597j(View view, KeyCache keyCache, float f3, long j3, double d3, double d4) {
            view.setRotation(m25594f(f3, j3, view, keyCache) + ((float) Math.toDegrees(Math.atan2(d4, d3))));
            return this.f32547h;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class ProgressSet extends ViewTimeCycle {

        /* JADX INFO: renamed from: l */
        boolean f33388l = false;

        ProgressSet() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewTimeCycle
        /* JADX INFO: renamed from: i */
        public boolean mo25595i(View view, float f3, long j3, KeyCache keyCache) {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(m25594f(f3, j3, view, keyCache));
            } else {
                if (this.f33388l) {
                    return false;
                }
                try {
                    method = view.getClass().getMethod("setProgress", Float.TYPE);
                } catch (NoSuchMethodException unused) {
                    this.f33388l = true;
                    method = null;
                }
                Method method2 = method;
                if (method2 != null) {
                    try {
                        method2.invoke(view, Float.valueOf(m25594f(f3, j3, view, keyCache)));
                    } catch (IllegalAccessException e3) {
                        Log.e("ViewTimeCycle", "unable to setProgress", e3);
                    } catch (InvocationTargetException e4) {
                        Log.e("ViewTimeCycle", "unable to setProgress", e4);
                    }
                }
            }
            return this.f32547h;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class RotationSet extends ViewTimeCycle {
        RotationSet() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewTimeCycle
        /* JADX INFO: renamed from: i */
        public boolean mo25595i(View view, float f3, long j3, KeyCache keyCache) {
            view.setRotation(m25594f(f3, j3, view, keyCache));
            return this.f32547h;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static class RotationXset extends ViewTimeCycle {
        RotationXset() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewTimeCycle
        /* JADX INFO: renamed from: i */
        public boolean mo25595i(View view, float f3, long j3, KeyCache keyCache) {
            view.setRotationX(m25594f(f3, j3, view, keyCache));
            return this.f32547h;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static class RotationYset extends ViewTimeCycle {
        RotationYset() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewTimeCycle
        /* JADX INFO: renamed from: i */
        public boolean mo25595i(View view, float f3, long j3, KeyCache keyCache) {
            view.setRotationY(m25594f(f3, j3, view, keyCache));
            return this.f32547h;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class ScaleXset extends ViewTimeCycle {
        ScaleXset() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewTimeCycle
        /* JADX INFO: renamed from: i */
        public boolean mo25595i(View view, float f3, long j3, KeyCache keyCache) {
            view.setScaleX(m25594f(f3, j3, view, keyCache));
            return this.f32547h;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class ScaleYset extends ViewTimeCycle {
        ScaleYset() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewTimeCycle
        /* JADX INFO: renamed from: i */
        public boolean mo25595i(View view, float f3, long j3, KeyCache keyCache) {
            view.setScaleY(m25594f(f3, j3, view, keyCache));
            return this.f32547h;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class TranslationXset extends ViewTimeCycle {
        TranslationXset() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewTimeCycle
        /* JADX INFO: renamed from: i */
        public boolean mo25595i(View view, float f3, long j3, KeyCache keyCache) {
            view.setTranslationX(m25594f(f3, j3, view, keyCache));
            return this.f32547h;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static class TranslationYset extends ViewTimeCycle {
        TranslationYset() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewTimeCycle
        /* JADX INFO: renamed from: i */
        public boolean mo25595i(View view, float f3, long j3, KeyCache keyCache) {
            view.setTranslationY(m25594f(f3, j3, view, keyCache));
            return this.f32547h;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static class TranslationZset extends ViewTimeCycle {
        TranslationZset() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewTimeCycle
        /* JADX INFO: renamed from: i */
        public boolean mo25595i(View view, float f3, long j3, KeyCache keyCache) {
            view.setTranslationZ(m25594f(f3, j3, view, keyCache));
            return this.f32547h;
        }
    }

    /* JADX INFO: renamed from: g */
    public static ViewTimeCycle m25592g(String str, SparseArray sparseArray) {
        return new CustomSet(str, sparseArray);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: h */
    public static ViewTimeCycle m25593h(String str, long j3) {
        ViewTimeCycle rotationXset;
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
        }
        switch (b3) {
            case 0:
                rotationXset = new RotationXset();
                break;
            case 1:
                rotationXset = new RotationYset();
                break;
            case 2:
                rotationXset = new TranslationXset();
                break;
            case 3:
                rotationXset = new TranslationYset();
                break;
            case 4:
                rotationXset = new TranslationZset();
                break;
            case 5:
                rotationXset = new ProgressSet();
                break;
            case 6:
                rotationXset = new ScaleXset();
                break;
            case 7:
                rotationXset = new ScaleYset();
                break;
            case 8:
                rotationXset = new RotationSet();
                break;
            case 9:
                rotationXset = new ElevationSet();
                break;
            case 10:
                rotationXset = new PathRotate();
                break;
            case 11:
                rotationXset = new AlphaSet();
                break;
            default:
                return null;
        }
        rotationXset.m24721c(j3);
        return rotationXset;
    }

    /* JADX INFO: renamed from: f */
    public float m25594f(float f3, long j3, View view, KeyCache keyCache) {
        this.f32540a.mo24630e(f3, this.f32546g);
        float[] fArr = this.f32546g;
        float f4 = fArr[1];
        if (f4 == 0.0f) {
            this.f32547h = false;
            return fArr[2];
        }
        if (Float.isNaN(this.last_cycle)) {
            this.last_cycle = keyCache.m24652a(view, this.f32545f, 0);
            if (Float.isNaN(this.last_cycle)) {
                this.last_cycle = 0.0f;
            }
        }
        this.last_cycle = (float) ((((double) this.last_cycle) + (((j3 - this.last_time) * 1.0E-9d) * ((double) f4))) % 1.0d);
        keyCache.m24653b(view, this.f32545f, 0, this.last_cycle);
        this.last_time = j3;
        float f5 = this.f32546g[0];
        float fM24719a = (m24719a(this.last_cycle) * f5) + this.f32546g[2];
        this.f32547h = (f5 == 0.0f && f4 == 0.0f) ? false : true;
        return fM24719a;
    }

    /* JADX INFO: renamed from: i */
    public abstract boolean mo25595i(View view, float f3, long j3, KeyCache keyCache);
}
