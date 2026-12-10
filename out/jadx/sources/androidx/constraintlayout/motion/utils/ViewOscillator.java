package androidx.constraintlayout.motion.utils;

import android.util.Log;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.KeyCycleOscillator;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.core.app.NotificationCompat;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.mediationsdk.C13775l;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes9.dex */
public abstract class ViewOscillator extends KeyCycleOscillator {

    /* JADX INFO: loaded from: classes3.dex */
    static class AlphaSet extends ViewOscillator {
        AlphaSet() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewOscillator
        /* JADX INFO: renamed from: l */
        public void mo25583l(View view, float f3) {
            view.setAlpha(m24655a(f3));
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class CustomSet extends ViewOscillator {

        /* JADX INFO: renamed from: h */
        float[] f33371h = new float[1];

        /* JADX INFO: renamed from: i */
        protected ConstraintAttribute f33372i;

        CustomSet() {
        }

        @Override // androidx.constraintlayout.core.motion.utils.KeyCycleOscillator
        /* JADX INFO: renamed from: d */
        protected void mo24657d(Object obj) {
            this.f33372i = (ConstraintAttribute) obj;
        }

        @Override // androidx.constraintlayout.motion.utils.ViewOscillator
        /* JADX INFO: renamed from: l */
        public void mo25583l(View view, float f3) {
            this.f33371h[0] = m24655a(f3);
            CustomSupport.m25577b(this.f33372i, view, this.f33371h);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class ElevationSet extends ViewOscillator {
        ElevationSet() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewOscillator
        /* JADX INFO: renamed from: l */
        public void mo25583l(View view, float f3) {
            view.setElevation(m24655a(f3));
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public static class PathRotateSet extends ViewOscillator {
        @Override // androidx.constraintlayout.motion.utils.ViewOscillator
        /* JADX INFO: renamed from: l */
        public void mo25583l(View view, float f3) {
        }

        /* JADX INFO: renamed from: m */
        public void m25584m(View view, float f3, double d3, double d4) {
            view.setRotation(m24655a(f3) + ((float) Math.toDegrees(Math.atan2(d4, d3))));
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class ProgressSet extends ViewOscillator {

        /* JADX INFO: renamed from: h */
        boolean f33373h = false;

        ProgressSet() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewOscillator
        /* JADX INFO: renamed from: l */
        public void mo25583l(View view, float f3) {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(m24655a(f3));
                return;
            }
            if (this.f33373h) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.f33373h = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(m24655a(f3)));
                } catch (IllegalAccessException e3) {
                    Log.e("ViewOscillator", "unable to setProgress", e3);
                } catch (InvocationTargetException e4) {
                    Log.e("ViewOscillator", "unable to setProgress", e4);
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class RotationSet extends ViewOscillator {
        RotationSet() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewOscillator
        /* JADX INFO: renamed from: l */
        public void mo25583l(View view, float f3) {
            view.setRotation(m24655a(f3));
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class RotationXset extends ViewOscillator {
        RotationXset() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewOscillator
        /* JADX INFO: renamed from: l */
        public void mo25583l(View view, float f3) {
            view.setRotationX(m24655a(f3));
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static class RotationYset extends ViewOscillator {
        RotationYset() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewOscillator
        /* JADX INFO: renamed from: l */
        public void mo25583l(View view, float f3) {
            view.setRotationY(m24655a(f3));
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class ScaleXset extends ViewOscillator {
        ScaleXset() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewOscillator
        /* JADX INFO: renamed from: l */
        public void mo25583l(View view, float f3) {
            view.setScaleX(m24655a(f3));
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class ScaleYset extends ViewOscillator {
        ScaleYset() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewOscillator
        /* JADX INFO: renamed from: l */
        public void mo25583l(View view, float f3) {
            view.setScaleY(m24655a(f3));
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static class TranslationXset extends ViewOscillator {
        TranslationXset() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewOscillator
        /* JADX INFO: renamed from: l */
        public void mo25583l(View view, float f3) {
            view.setTranslationX(m24655a(f3));
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class TranslationYset extends ViewOscillator {
        TranslationYset() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewOscillator
        /* JADX INFO: renamed from: l */
        public void mo25583l(View view, float f3) {
            view.setTranslationY(m24655a(f3));
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static class TranslationZset extends ViewOscillator {
        TranslationZset() {
        }

        @Override // androidx.constraintlayout.motion.utils.ViewOscillator
        /* JADX INFO: renamed from: l */
        public void mo25583l(View view, float f3) {
            view.setTranslationZ(m24655a(f3));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: k */
    public static ViewOscillator m25582k(String str) {
        if (str.startsWith(C13775l.f101747f)) {
            return new CustomSet();
        }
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
            case -40300674:
                if (str.equals("rotation")) {
                    b3 = 9;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    b3 = 10;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    b3 = Ascii.f52493VT;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    b3 = Ascii.f52482FF;
                }
                break;
            case 156108012:
                if (str.equals("waveOffset")) {
                    b3 = Ascii.f52480CR;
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
                return new RotationSet();
            case 10:
                return new ElevationSet();
            case 11:
                return new PathRotateSet();
            case 12:
                return new AlphaSet();
            case 13:
                return new AlphaSet();
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public abstract void mo25583l(View view, float f3);
}
