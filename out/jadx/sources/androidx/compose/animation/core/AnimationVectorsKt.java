package androidx.compose.animation.core;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a-\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001d\u0010\u0013\u001a\u00028\u0000\"\b\b\u0000\u0010\u0012*\u00020\u0011*\u00028\u0000H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001d\u0010\u0015\u001a\u00028\u0000\"\b\b\u0000\u0010\u0012*\u00020\u0011*\u00028\u0000H\u0000¢\u0006\u0004\b\u0015\u0010\u0014\u001a%\u0010\u0018\u001a\u00020\u0017\"\b\b\u0000\u0010\u0012*\u00020\u0011*\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m150671d2 = {"", "v1", "Landroidx/compose/animation/core/AnimationVector1D;", "a", "(F)Landroidx/compose/animation/core/AnimationVector1D;", "v2", "Landroidx/compose/animation/core/AnimationVector2D;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(FF)Landroidx/compose/animation/core/AnimationVector2D;", "v3", "Landroidx/compose/animation/core/AnimationVector3D;", "c", "(FFF)Landroidx/compose/animation/core/AnimationVector3D;", "v4", "Landroidx/compose/animation/core/AnimationVector4D;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(FFFF)Landroidx/compose/animation/core/AnimationVector4D;", "Landroidx/compose/animation/core/AnimationVector;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "g", "(Landroidx/compose/animation/core/AnimationVector;)Landroidx/compose/animation/core/AnimationVector;", "e", "source", "", "f", "(Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)V", "animation-core_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class AnimationVectorsKt {
    /* JADX INFO: renamed from: a */
    public static final AnimationVector1D m3296a(float f3) {
        return new AnimationVector1D(f3);
    }

    /* JADX INFO: renamed from: b */
    public static final AnimationVector2D m3297b(float f3, float f4) {
        return new AnimationVector2D(f3, f4);
    }

    /* JADX INFO: renamed from: c */
    public static final AnimationVector3D m3298c(float f3, float f4, float f5) {
        return new AnimationVector3D(f3, f4, f5);
    }

    /* JADX INFO: renamed from: d */
    public static final AnimationVector4D m3299d(float f3, float f4, float f5, float f6) {
        return new AnimationVector4D(f3, f4, f5, f6);
    }

    /* JADX INFO: renamed from: e */
    public static final AnimationVector m3300e(AnimationVector animationVector) {
        AnimationVector animationVectorM3302g = m3302g(animationVector);
        int size = animationVectorM3302g.getSize();
        for (int i3 = 0; i3 < size; i3++) {
            animationVectorM3302g.mo3284e(i3, animationVector.mo3280a(i3));
        }
        return animationVectorM3302g;
    }

    /* JADX INFO: renamed from: f */
    public static final void m3301f(AnimationVector animationVector, AnimationVector animationVector2) {
        int size = animationVector.getSize();
        for (int i3 = 0; i3 < size; i3++) {
            animationVector.mo3284e(i3, animationVector2.mo3280a(i3));
        }
    }

    /* JADX INFO: renamed from: g */
    public static final AnimationVector m3302g(AnimationVector animationVector) {
        AnimationVector animationVectorMo3282c = animationVector.mo3282c();
        Intrinsics.m151742h(animationVectorMo3282c, "null cannot be cast to non-null type T of androidx.compose.animation.core.AnimationVectorsKt.newInstance");
        return animationVectorMo3282c;
    }
}
