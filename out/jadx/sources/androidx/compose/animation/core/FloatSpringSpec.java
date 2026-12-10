package androidx.compose.animation.core;

import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\r\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u000f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ'\u0010\u0010\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0012\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001a¨\u0006\u001c"}, m150671d2 = {"Landroidx/compose/animation/core/FloatSpringSpec;", "Landroidx/compose/animation/core/FloatAnimationSpec;", "", "dampingRatio", "stiffness", "visibilityThreshold", "<init>", "(FFF)V", "", "playTimeNanos", "initialValue", "targetValue", "initialVelocity", "e", "(JFFF)F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(FFF)F", "c", "(FFF)J", "a", "F", "getDampingRatio", "()F", "getStiffness", "Landroidx/compose/animation/core/SpringSimulation;", "Landroidx/compose/animation/core/SpringSimulation;", "spring", "animation-core_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class FloatSpringSpec implements FloatAnimationSpec {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final float dampingRatio;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final float stiffness;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final float visibilityThreshold;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final SpringSimulation spring;

    public FloatSpringSpec(float f3, float f4, float f5) {
        this.dampingRatio = f3;
        this.stiffness = f4;
        this.visibilityThreshold = f5;
        SpringSimulation springSimulation = new SpringSimulation(1.0f);
        springSimulation.m3516d(f3);
        springSimulation.m3518f(f4);
        this.spring = springSimulation;
    }

    public /* synthetic */ FloatSpringSpec(float f3, float f4, float f5, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 1.0f : f3, (i3 & 2) != 0 ? 1500.0f : f4, (i3 & 4) != 0 ? 0.01f : f5);
    }

    @Override // androidx.compose.animation.core.AnimationSpec
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ VectorizedAnimationSpec mo3244a(TwoWayConverter twoWayConverter) {
        return mo3244a(twoWayConverter);
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec, androidx.compose.animation.core.AnimationSpec
    /* JADX INFO: renamed from: a */
    public /* synthetic */ VectorizedFloatAnimationSpec mo3244a(TwoWayConverter twoWayConverter) {
        return AbstractC0564j.m3757c(this, twoWayConverter);
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    /* JADX INFO: renamed from: b */
    public float mo3365b(long playTimeNanos, float initialValue, float targetValue, float initialVelocity) {
        this.spring.m3517e(targetValue);
        return Motion.m3423d(this.spring.m3519g(initialValue, initialVelocity, playTimeNanos / 1000000));
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    /* JADX INFO: renamed from: c */
    public long mo3366c(float initialValue, float targetValue, float initialVelocity) {
        float fM3515b = this.spring.m3515b();
        float dampingRatio = this.spring.getDampingRatio();
        float f3 = initialValue - targetValue;
        float f4 = this.visibilityThreshold;
        return SpringEstimationKt.m3507b(fM3515b, dampingRatio, initialVelocity / f4, f3 / f4, 1.0f) * 1000000;
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    /* JADX INFO: renamed from: d */
    public float mo3367d(float initialValue, float targetValue, float initialVelocity) {
        return 0.0f;
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    /* JADX INFO: renamed from: e */
    public float mo3368e(long playTimeNanos, float initialValue, float targetValue, float initialVelocity) {
        this.spring.m3517e(targetValue);
        return Motion.m3422c(this.spring.m3519g(initialValue, initialVelocity, playTimeNanos / 1000000));
    }
}
