package androidx.compose.animation.core;

/* JADX INFO: renamed from: androidx.compose.animation.core.j */
/* JADX INFO: loaded from: classes13.dex */
public abstract /* synthetic */ class AbstractC0564j {
    /* JADX INFO: renamed from: a */
    public static float m3755a(FloatAnimationSpec floatAnimationSpec, float f3, float f4, float f5) {
        return floatAnimationSpec.mo3365b(floatAnimationSpec.mo3366c(f3, f4, f5), f3, f4, f5);
    }

    /* JADX INFO: renamed from: c */
    public static VectorizedFloatAnimationSpec m3757c(FloatAnimationSpec floatAnimationSpec, TwoWayConverter twoWayConverter) {
        return new VectorizedFloatAnimationSpec(floatAnimationSpec);
    }
}
