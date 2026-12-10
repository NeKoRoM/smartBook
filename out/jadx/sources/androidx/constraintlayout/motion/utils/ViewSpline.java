package androidx.constraintlayout.motion.utils;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.CurveFit;
import androidx.constraintlayout.core.motion.utils.SplineSet;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.core.app.NotificationCompat;
import com.applovin.exoplayer2.common.base.Ascii;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes14.dex */
public abstract class ViewSpline extends SplineSet {

    /* JADX INFO: loaded from: classes3.dex */
    static class AlphaSet extends ViewSpline {
        AlphaSet() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewSpline
        /* JADX INFO: renamed from: k */
        public void mo25587k(View view, float f3) {
            view.setAlpha(m24697a(f3));
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class CustomSet extends ViewSpline {

        /* JADX INFO: renamed from: f */
        String f33374f;

        /* JADX INFO: renamed from: g */
        SparseArray f33375g;

        /* JADX INFO: renamed from: h */
        float[] f33376h;

        public CustomSet(String str, SparseArray sparseArray) {
            this.f33374f = str.split(StringUtils.COMMA)[1];
            this.f33375g = sparseArray;
        }

        @Override // androidx.constraintlayout.core.motion.utils.SplineSet
        /* JADX INFO: renamed from: e */
        public void mo24699e(int i3, float f3) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        @Override // androidx.constraintlayout.core.motion.utils.SplineSet
        /* JADX INFO: renamed from: h */
        public void mo24702h(int i3) {
            int size = this.f33375g.size();
            int iM26104h = ((ConstraintAttribute) this.f33375g.valueAt(0)).m26104h();
            double[] dArr = new double[size];
            this.f33376h = new float[iM26104h];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, iM26104h);
            for (int i4 = 0; i4 < size; i4++) {
                int iKeyAt = this.f33375g.keyAt(i4);
                ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f33375g.valueAt(i4);
                dArr[i4] = ((double) iKeyAt) * 0.01d;
                constraintAttribute.m26102f(this.f33376h);
                int i5 = 0;
                while (true) {
                    float[] fArr = this.f33376h;
                    if (i5 < fArr.length) {
                        dArr2[i4][i5] = fArr[i5];
                        i5++;
                    }
                }
            }
            this.f32492a = CurveFit.m24645a(i3, dArr, dArr2);
        }

        @Override // androidx.constraintlayout.motion.utils.ViewSpline
        /* JADX INFO: renamed from: k */
        public void mo25587k(View view, float f3) {
            this.f32492a.mo24630e(f3, this.f33376h);
            CustomSupport.m25577b((ConstraintAttribute) this.f33375g.valueAt(0), view, this.f33376h);
        }

        /* JADX INFO: renamed from: l */
        public void m25588l(int i3, ConstraintAttribute constraintAttribute) {
            this.f33375g.append(i3, constraintAttribute);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class ElevationSet extends ViewSpline {
        ElevationSet() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewSpline
        /* JADX INFO: renamed from: k */
        public void mo25587k(View view, float f3) {
            view.setElevation(m24697a(f3));
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public static class PathRotate extends ViewSpline {
        @Override // androidx.constraintlayout.motion.utils.ViewSpline
        /* JADX INFO: renamed from: k */
        public void mo25587k(View view, float f3) {
        }

        /* JADX INFO: renamed from: l */
        public void m25589l(View view, float f3, double d3, double d4) {
            view.setRotation(m24697a(f3) + ((float) Math.toDegrees(Math.atan2(d4, d3))));
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static class PivotXset extends ViewSpline {
        PivotXset() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewSpline
        /* JADX INFO: renamed from: k */
        public void mo25587k(View view, float f3) {
            view.setPivotX(m24697a(f3));
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class PivotYset extends ViewSpline {
        PivotYset() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewSpline
        /* JADX INFO: renamed from: k */
        public void mo25587k(View view, float f3) {
            view.setPivotY(m24697a(f3));
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class ProgressSet extends ViewSpline {

        /* JADX INFO: renamed from: f */
        boolean f33377f = false;

        ProgressSet() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewSpline
        /* JADX INFO: renamed from: k */
        public void mo25587k(View view, float f3) {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(m24697a(f3));
                return;
            }
            if (this.f33377f) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.f33377f = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(m24697a(f3)));
                } catch (IllegalAccessException e3) {
                    Log.e("ViewSpline", "unable to setProgress", e3);
                } catch (InvocationTargetException e4) {
                    Log.e("ViewSpline", "unable to setProgress", e4);
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class RotationSet extends ViewSpline {
        RotationSet() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewSpline
        /* JADX INFO: renamed from: k */
        public void mo25587k(View view, float f3) {
            view.setRotation(m24697a(f3));
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static class RotationXset extends ViewSpline {
        RotationXset() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewSpline
        /* JADX INFO: renamed from: k */
        public void mo25587k(View view, float f3) {
            view.setRotationX(m24697a(f3));
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static class RotationYset extends ViewSpline {
        RotationYset() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewSpline
        /* JADX INFO: renamed from: k */
        public void mo25587k(View view, float f3) {
            view.setRotationY(m24697a(f3));
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class ScaleXset extends ViewSpline {
        ScaleXset() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewSpline
        /* JADX INFO: renamed from: k */
        public void mo25587k(View view, float f3) {
            view.setScaleX(m24697a(f3));
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class ScaleYset extends ViewSpline {
        ScaleYset() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewSpline
        /* JADX INFO: renamed from: k */
        public void mo25587k(View view, float f3) {
            view.setScaleY(m24697a(f3));
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class TranslationXset extends ViewSpline {
        TranslationXset() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewSpline
        /* JADX INFO: renamed from: k */
        public void mo25587k(View view, float f3) {
            view.setTranslationX(m24697a(f3));
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class TranslationYset extends ViewSpline {
        TranslationYset() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewSpline
        /* JADX INFO: renamed from: k */
        public void mo25587k(View view, float f3) {
            view.setTranslationY(m24697a(f3));
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class TranslationZset extends ViewSpline {
        TranslationZset() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewSpline
        /* JADX INFO: renamed from: k */
        public void mo25587k(View view, float f3) {
            view.setTranslationZ(m24697a(f3));
        }
    }

    /* JADX INFO: renamed from: i */
    public static ViewSpline m25585i(String str, SparseArray sparseArray) {
        return new CustomSet(str, sparseArray);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: j */
    public static ViewSpline m25586j(String str) {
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
            case -797520672:
                if (str.equals("waveVariesBy")) {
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
            case 156108012:
                if (str.equals("waveOffset")) {
                    b3 = Ascii.f52489SI;
                }
                break;
        }
        switch (b3) {
            case 0:
                return new RotationXset();
            case 1:
                return new RotationYset();
            case 2:
                return new TranslationXset();
            case 3:
                return new TranslationYset();
            case 4:
                return new TranslationZset();
            case 5:
                return new ProgressSet();
            case 6:
                return new ScaleXset();
            case 7:
                return new ScaleYset();
            case 8:
                return new AlphaSet();
            case 9:
                return new PivotXset();
            case 10:
                return new PivotYset();
            case 11:
                return new RotationSet();
            case 12:
                return new ElevationSet();
            case 13:
                return new PathRotate();
            case 14:
                return new AlphaSet();
            case 15:
                return new AlphaSet();
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public abstract void mo25587k(View view, float f3);
}
