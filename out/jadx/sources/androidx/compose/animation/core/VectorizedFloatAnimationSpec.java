package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes13.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0012\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0011\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ/\u0010\u0010\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0012\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\u0011J'\u0010\u0013\u001a\u00028\u00002\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001a\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0019R\u0016\u0010\u001b\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0019R\u0016\u0010\u001c\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019¨\u0006\u001d"}, m150671d2 = {"Landroidx/compose/animation/core/VectorizedFloatAnimationSpec;", "Landroidx/compose/animation/core/AnimationVector;", "V", "Landroidx/compose/animation/core/VectorizedFiniteAnimationSpec;", "Landroidx/compose/animation/core/Animations;", "anims", "<init>", "(Landroidx/compose/animation/core/Animations;)V", "Landroidx/compose/animation/core/FloatAnimationSpec;", "anim", "(Landroidx/compose/animation/core/FloatAnimationSpec;)V", "", "playTimeNanos", "initialValue", "targetValue", "initialVelocity", "e", "(JLandroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)Landroidx/compose/animation/core/AnimationVector;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)Landroidx/compose/animation/core/AnimationVector;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/AnimationVector;)J", "a", "Landroidx/compose/animation/core/Animations;", "Landroidx/compose/animation/core/AnimationVector;", "valueVector", "velocityVector", "endVelocityVector", "animation-core_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class VectorizedFloatAnimationSpec<V extends AnimationVector> implements VectorizedFiniteAnimationSpec<V> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Animations anims;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private AnimationVector valueVector;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private AnimationVector velocityVector;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private AnimationVector endVelocityVector;

    public VectorizedFloatAnimationSpec(Animations animations) {
        this.anims = animations;
    }

    public VectorizedFloatAnimationSpec(final FloatAnimationSpec floatAnimationSpec) {
        this(new Animations() { // from class: androidx.compose.animation.core.VectorizedFloatAnimationSpec.1
            @Override // androidx.compose.animation.core.Animations
            public FloatAnimationSpec get(int index) {
                return floatAnimationSpec;
            }
        });
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    /* JADX INFO: renamed from: a */
    public /* synthetic */ boolean mo3526a() {
        return AbstractC0569o.m3762a(this);
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    /* JADX INFO: renamed from: b */
    public AnimationVector mo3527b(AnimationVector initialValue, AnimationVector targetValue, AnimationVector initialVelocity) {
        if (this.endVelocityVector == null) {
            this.endVelocityVector = AnimationVectorsKt.m3302g(initialVelocity);
        }
        AnimationVector animationVector = this.endVelocityVector;
        if (animationVector == null) {
            Intrinsics.m151734B("endVelocityVector");
            animationVector = null;
        }
        int iMo3281b = animationVector.getSize();
        for (int i3 = 0; i3 < iMo3281b; i3++) {
            AnimationVector animationVector2 = this.endVelocityVector;
            if (animationVector2 == null) {
                Intrinsics.m151734B("endVelocityVector");
                animationVector2 = null;
            }
            animationVector2.mo3284e(i3, this.anims.get(i3).mo3367d(initialValue.mo3280a(i3), targetValue.mo3280a(i3), initialVelocity.mo3280a(i3)));
        }
        AnimationVector animationVector3 = this.endVelocityVector;
        if (animationVector3 != null) {
            return animationVector3;
        }
        Intrinsics.m151734B("endVelocityVector");
        return null;
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    /* JADX INFO: renamed from: c */
    public AnimationVector mo3528c(long playTimeNanos, AnimationVector initialValue, AnimationVector targetValue, AnimationVector initialVelocity) {
        if (this.velocityVector == null) {
            this.velocityVector = AnimationVectorsKt.m3302g(initialVelocity);
        }
        AnimationVector animationVector = this.velocityVector;
        if (animationVector == null) {
            Intrinsics.m151734B("velocityVector");
            animationVector = null;
        }
        int iMo3281b = animationVector.getSize();
        for (int i3 = 0; i3 < iMo3281b; i3++) {
            AnimationVector animationVector2 = this.velocityVector;
            if (animationVector2 == null) {
                Intrinsics.m151734B("velocityVector");
                animationVector2 = null;
            }
            animationVector2.mo3284e(i3, this.anims.get(i3).mo3365b(playTimeNanos, initialValue.mo3280a(i3), targetValue.mo3280a(i3), initialVelocity.mo3280a(i3)));
        }
        AnimationVector animationVector3 = this.velocityVector;
        if (animationVector3 != null) {
            return animationVector3;
        }
        Intrinsics.m151734B("velocityVector");
        return null;
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    /* JADX INFO: renamed from: d */
    public long mo3529d(AnimationVector initialValue, AnimationVector targetValue, AnimationVector initialVelocity) {
        Iterator<Integer> it = RangesKt.m151920u(0, initialValue.getSize()).iterator();
        long jMax = 0;
        while (it.hasNext()) {
            int iMo2657a = ((IntIterator) it).mo2657a();
            jMax = Math.max(jMax, this.anims.get(iMo2657a).mo3366c(initialValue.mo3280a(iMo2657a), targetValue.mo3280a(iMo2657a), initialVelocity.mo3280a(iMo2657a)));
        }
        return jMax;
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    /* JADX INFO: renamed from: e */
    public AnimationVector mo3530e(long playTimeNanos, AnimationVector initialValue, AnimationVector targetValue, AnimationVector initialVelocity) {
        if (this.valueVector == null) {
            this.valueVector = AnimationVectorsKt.m3302g(initialValue);
        }
        AnimationVector animationVector = this.valueVector;
        if (animationVector == null) {
            Intrinsics.m151734B("valueVector");
            animationVector = null;
        }
        int iMo3281b = animationVector.getSize();
        for (int i3 = 0; i3 < iMo3281b; i3++) {
            AnimationVector animationVector2 = this.valueVector;
            if (animationVector2 == null) {
                Intrinsics.m151734B("valueVector");
                animationVector2 = null;
            }
            animationVector2.mo3284e(i3, this.anims.get(i3).mo3368e(playTimeNanos, initialValue.mo3280a(i3), targetValue.mo3280a(i3), initialVelocity.mo3280a(i3)));
        }
        AnimationVector animationVector3 = this.valueVector;
        if (animationVector3 != null) {
            return animationVector3;
        }
        Intrinsics.m151734B("valueVector");
        return null;
    }
}
