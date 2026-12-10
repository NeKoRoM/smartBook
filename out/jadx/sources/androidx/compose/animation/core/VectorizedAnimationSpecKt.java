package androidx.compose.animation.core;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aC\u0010\b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\f\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\u000b\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\f\u0010\r\u001a3\u0010\u0013\u001a\u00020\u0012\"\b\b\u0000\u0010\u0001*\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Landroidx/compose/animation/core/AnimationVector;", "V", "Landroidx/compose/animation/core/VectorizedAnimationSpec;", "", "playTimeMillis", "start", TtmlNode.END, "startVelocity", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/animation/core/VectorizedAnimationSpec;JLandroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)Landroidx/compose/animation/core/AnimationVector;", "Landroidx/compose/animation/core/VectorizedDurationBasedAnimationSpec;", "playTime", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/animation/core/VectorizedDurationBasedAnimationSpec;J)J", "visibilityThreshold", "", "dampingRatio", "stiffness", "Landroidx/compose/animation/core/Animations;", "c", "(Landroidx/compose/animation/core/AnimationVector;FF)Landroidx/compose/animation/core/Animations;", "animation-core_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class VectorizedAnimationSpecKt {
    /* JADX INFO: renamed from: b */
    public static final long m3718b(VectorizedDurationBasedAnimationSpec vectorizedDurationBasedAnimationSpec, long j3) {
        return RangesKt.m151914o(j3 - ((long) vectorizedDurationBasedAnimationSpec.mo3728f()), 0L, vectorizedDurationBasedAnimationSpec.mo3729g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Animations m3719c(final AnimationVector animationVector, final float f3, final float f4) {
        return animationVector != null ? new Animations(animationVector, f3, f4) { // from class: androidx.compose.animation.core.VectorizedAnimationSpecKt$createSpringAnimations$1

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final List anims;

            {
                IntRange intRangeU = RangesKt.m151920u(0, animationVector.getSize());
                ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(intRangeU, 10));
                Iterator<Integer> it = intRangeU.iterator();
                while (it.hasNext()) {
                    arrayList.add(new FloatSpringSpec(f3, f4, animationVector.mo3280a(((IntIterator) it).mo2657a())));
                }
                this.anims = arrayList;
            }

            @Override // androidx.compose.animation.core.Animations
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public FloatSpringSpec get(int index) {
                return (FloatSpringSpec) this.anims.get(index);
            }
        } : new Animations(f3, f4) { // from class: androidx.compose.animation.core.VectorizedAnimationSpecKt$createSpringAnimations$2

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final FloatSpringSpec anim;

            {
                this.anim = new FloatSpringSpec(f3, f4, 0.0f, 4, null);
            }

            @Override // androidx.compose.animation.core.Animations
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public FloatSpringSpec get(int index) {
                return this.anim;
            }
        };
    }

    /* JADX INFO: renamed from: d */
    public static final AnimationVector m3720d(VectorizedAnimationSpec vectorizedAnimationSpec, long j3, AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        return vectorizedAnimationSpec.mo3530e(j3 * 1000000, animationVector, animationVector2, animationVector3);
    }
}
