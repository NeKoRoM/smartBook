package androidx.constraintlayout.core.motion.utils;

import androidx.core.app.NotificationCompat;
import com.json.mediationsdk.C13775l;

/* JADX INFO: loaded from: classes2.dex */
public interface TypedValues {

    /* JADX INFO: loaded from: classes7.dex */
    public interface AttributesType {

        /* JADX INFO: renamed from: a */
        public static final String[] f32570a = {"curveFit", "visibility", "alpha", "translationX", "translationY", "translationZ", "elevation", "rotationX", "rotationY", "rotationZ", "scaleX", "scaleY", "pivotX", "pivotY", NotificationCompat.CATEGORY_PROGRESS, "pathRotate", "easing", C13775l.f101747f, "frame", "target", "pivotTarget"};
    }

    /* JADX INFO: loaded from: classes5.dex */
    public interface Custom {
    }

    /* JADX INFO: loaded from: classes5.dex */
    public interface CycleType {

        /* JADX INFO: renamed from: a */
        public static final String[] f32571a = {"curveFit", "visibility", "alpha", "translationX", "translationY", "translationZ", "elevation", "rotationX", "rotationY", "rotationZ", "scaleX", "scaleY", "pivotX", "pivotY", NotificationCompat.CATEGORY_PROGRESS, "pathRotate", "easing", "waveShape", "customWave", "period", "offset", "phase"};
    }

    /* JADX INFO: loaded from: classes7.dex */
    public interface MotionScene {
    }

    /* JADX INFO: loaded from: classes7.dex */
    public interface MotionType {

        /* JADX INFO: renamed from: a */
        public static final String[] f32572a = {"Stagger", "PathRotate", "QuantizeMotionPhase", "TransitionEasing", "QuantizeInterpolator", "AnimateRelativeTo", "AnimateCircleAngleTo", "PathMotionArc", "DrawPath", "PolarRelativeTo", "QuantizeMotionSteps", "QuantizeInterpolatorType", "QuantizeInterpolatorID"};
    }

    /* JADX INFO: loaded from: classes5.dex */
    public interface OnSwipe {
    }

    /* JADX INFO: loaded from: classes5.dex */
    public interface PositionType {

        /* JADX INFO: renamed from: a */
        public static final String[] f32573a = {"transitionEasing", "drawPath", "percentWidth", "percentHeight", "sizePercent", "percentX", "percentY"};
    }

    /* JADX INFO: loaded from: classes7.dex */
    public interface TransitionType {
    }

    /* JADX INFO: loaded from: classes7.dex */
    public interface TriggerType {
    }

    /* JADX INFO: renamed from: a */
    boolean mo24530a(int i3, int i4);

    /* JADX INFO: renamed from: b */
    boolean mo24531b(int i3, float f3);

    /* JADX INFO: renamed from: c */
    boolean mo24532c(int i3, boolean z2);

    /* JADX INFO: renamed from: d */
    boolean mo24533d(int i3, String str);

    /* JADX INFO: renamed from: e */
    int mo24534e(String str);
}
