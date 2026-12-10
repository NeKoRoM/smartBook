package androidx.compose.animation.core;

import androidx.compose.runtime.internal.StabilityInferred;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0011\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0013\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0015\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001d¨\u0006 "}, m150671d2 = {"Landroidx/compose/animation/core/FloatTweenSpec;", "Landroidx/compose/animation/core/FloatAnimationSpec;", "", IronSourceConstants.EVENTS_DURATION, "delay", "Landroidx/compose/animation/core/Easing;", "easing", "<init>", "(IILandroidx/compose/animation/core/Easing;)V", "", "playTimeNanos", "f", "(J)J", "", "initialValue", "targetValue", "initialVelocity", "e", "(JFFF)F", "c", "(FFF)J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "a", "I", "getDuration", "()I", "getDelay", "Landroidx/compose/animation/core/Easing;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "J", "durationNanos", "delayNanos", "animation-core_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FloatTweenSpec implements FloatAnimationSpec {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int duration;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int delay;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Easing easing;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final long durationNanos;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final long delayNanos;

    public FloatTweenSpec(int i3, int i4, Easing easing) {
        this.duration = i3;
        this.delay = i4;
        this.easing = easing;
        this.durationNanos = ((long) i3) * 1000000;
        this.delayNanos = ((long) i4) * 1000000;
    }

    /* JADX INFO: renamed from: f */
    private final long m3369f(long playTimeNanos) {
        return RangesKt.m151914o(playTimeNanos - this.delayNanos, 0L, this.durationNanos);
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
        long jM3369f = m3369f(playTimeNanos);
        if (jM3369f < 0) {
            return 0.0f;
        }
        if (jM3369f == 0) {
            return initialVelocity;
        }
        return (mo3368e(jM3369f, initialValue, targetValue, initialVelocity) - mo3368e(jM3369f - 1000000, initialValue, targetValue, initialVelocity)) * 1000.0f;
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    /* JADX INFO: renamed from: c */
    public long mo3366c(float initialValue, float targetValue, float initialVelocity) {
        return ((long) (this.delay + this.duration)) * 1000000;
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    /* JADX INFO: renamed from: d */
    public /* synthetic */ float mo3367d(float f3, float f4, float f5) {
        return AbstractC0564j.m3755a(this, f3, f4, f5);
    }

    @Override // androidx.compose.animation.core.FloatAnimationSpec
    /* JADX INFO: renamed from: e */
    public float mo3368e(long playTimeNanos, float initialValue, float targetValue, float initialVelocity) {
        float fM3369f = this.duration == 0 ? 1.0f : m3369f(playTimeNanos) / this.durationNanos;
        Easing easing = this.easing;
        if (fM3369f < 0.0f) {
            fM3369f = 0.0f;
        }
        return VectorConvertersKt.m3698k(initialValue, targetValue, easing.mo3339a(fM3369f <= 1.0f ? fM3369f : 1.0f));
    }
}
