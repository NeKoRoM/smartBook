package androidx.compose.animation.core;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u001am\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00028\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00018\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f\u001a[\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u0003*\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u00032\b\b\u0002\u0010\u0004\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011\u001aI\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u00032\u0006\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\r2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015\u001ak\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00012\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00162\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00028\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0019\u001a5\u0010\u001a\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00162\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0004\b\u001a\u0010\u001b\"\u001d\u0010\u001e\u001a\u00020\t*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00038F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/compose/animation/core/AnimationVector;", "V", "Landroidx/compose/animation/core/AnimationState;", "value", "velocityVector", "", "lastFrameTimeNanos", "finishedTimeNanos", "", "isRunning", "f", "(Landroidx/compose/animation/core/AnimationState;Ljava/lang/Object;Landroidx/compose/animation/core/AnimationVector;JJZ)Landroidx/compose/animation/core/AnimationState;", "", "Landroidx/compose/animation/core/AnimationVector1D;", "velocity", "e", "(Landroidx/compose/animation/core/AnimationState;FFJJZ)Landroidx/compose/animation/core/AnimationState;", "initialValue", "initialVelocity", "a", "(FFJJZ)Landroidx/compose/animation/core/AnimationState;", "Landroidx/compose/animation/core/TwoWayConverter;", "typeConverter", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/Object;Ljava/lang/Object;JJZ)Landroidx/compose/animation/core/AnimationState;", "i", "(Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/Object;)Landroidx/compose/animation/core/AnimationVector;", "j", "(Landroidx/compose/animation/core/AnimationState;)Z", "isFinished", "animation-core_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AnimationStateKt {
    /* JADX INFO: renamed from: a */
    public static final AnimationState m3270a(float f3, float f4, long j3, long j4, boolean z2) {
        return new AnimationState(VectorConvertersKt.m3696i(FloatCompanionObject.f175956a), Float.valueOf(f3), AnimationVectorsKt.m3296a(f4), j3, j4, z2);
    }

    /* JADX INFO: renamed from: b */
    public static final AnimationState m3271b(TwoWayConverter twoWayConverter, Object obj, Object obj2, long j3, long j4, boolean z2) {
        return new AnimationState(twoWayConverter, obj, (AnimationVector) twoWayConverter.getConvertToVector().invoke(obj2), j3, j4, z2);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ AnimationState m3272c(float f3, float f4, long j3, long j4, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            f4 = 0.0f;
        }
        return m3270a(f3, f4, (i3 & 4) != 0 ? Long.MIN_VALUE : j3, (i3 & 8) == 0 ? j4 : Long.MIN_VALUE, (i3 & 16) != 0 ? false : z2);
    }

    /* JADX INFO: renamed from: e */
    public static final AnimationState m3274e(AnimationState animationState, float f3, float f4, long j3, long j4, boolean z2) {
        return new AnimationState(animationState.getTypeConverter(), Float.valueOf(f3), AnimationVectorsKt.m3296a(f4), j3, j4, z2);
    }

    /* JADX INFO: renamed from: f */
    public static final AnimationState m3275f(AnimationState animationState, Object obj, AnimationVector animationVector, long j3, long j4, boolean z2) {
        return new AnimationState(animationState.getTypeConverter(), obj, animationVector, j3, j4, z2);
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ AnimationState m3276g(AnimationState animationState, float f3, float f4, long j3, long j4, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            f3 = ((Number) animationState.getValue()).floatValue();
        }
        if ((i3 & 2) != 0) {
            f4 = ((AnimationVector1D) animationState.getVelocityVector()).getValue();
        }
        float f5 = f4;
        if ((i3 & 4) != 0) {
            j3 = animationState.getLastFrameTimeNanos();
        }
        long j5 = j3;
        if ((i3 & 8) != 0) {
            j4 = animationState.getFinishedTimeNanos();
        }
        long j6 = j4;
        if ((i3 & 16) != 0) {
            z2 = animationState.getIsRunning();
        }
        return m3274e(animationState, f3, f5, j5, j6, z2);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ AnimationState m3277h(AnimationState animationState, Object obj, AnimationVector animationVector, long j3, long j4, boolean z2, int i3, Object obj2) {
        if ((i3 & 1) != 0) {
            obj = animationState.getValue();
        }
        if ((i3 & 2) != 0) {
            animationVector = AnimationVectorsKt.m3300e(animationState.getVelocityVector());
        }
        AnimationVector animationVector2 = animationVector;
        if ((i3 & 4) != 0) {
            j3 = animationState.getLastFrameTimeNanos();
        }
        long j5 = j3;
        if ((i3 & 8) != 0) {
            j4 = animationState.getFinishedTimeNanos();
        }
        long j6 = j4;
        if ((i3 & 16) != 0) {
            z2 = animationState.getIsRunning();
        }
        return m3275f(animationState, obj, animationVector2, j5, j6, z2);
    }

    /* JADX INFO: renamed from: i */
    public static final AnimationVector m3278i(TwoWayConverter twoWayConverter, Object obj) {
        AnimationVector animationVector = (AnimationVector) twoWayConverter.getConvertToVector().invoke(obj);
        animationVector.mo3283d();
        return animationVector;
    }

    /* JADX INFO: renamed from: j */
    public static final boolean m3279j(AnimationState animationState) {
        return animationState.getFinishedTimeNanos() != Long.MIN_VALUE;
    }
}
