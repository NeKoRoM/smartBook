package androidx.compose.animation;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@ExperimentalSharedTransitionApi
@StabilityInferred
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u001c\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007R\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ3\u0010\u0010\u001a\u00020\u000f2\u001c\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007R\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cRW\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007R\b\u0012\u0004\u0012\u00020\u00050\u00042\u001c\u0010\u001d\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007R\b\u0012\u0004\u0012\u00020\u00050\u00048F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0019\u0010 \"\u0004\b!\u0010\"R+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000b8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R(\u0010-\u001a\b\u0012\u0004\u0012\u00020\b0(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010)\u001a\u0004\b\u001e\u0010*\"\u0004\b+\u0010,R;\u00103\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010.2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010.8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b/\u0010\u001f\u001a\u0004\b#\u00100\"\u0004\b1\u00102R\u0011\u00106\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b4\u00105R\u0013\u00109\u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b7\u00108R\u0011\u0010:\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b/\u00105¨\u0006;"}, m150671d2 = {"Landroidx/compose/animation/BoundsAnimation;", "", "Landroidx/compose/animation/SharedTransitionScope;", "transitionScope", "Landroidx/compose/animation/core/Transition;", "", "transition", "Landroidx/compose/animation/core/Transition$DeferredAnimation;", "Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/animation/core/AnimationVector4D;", "animation", "Landroidx/compose/animation/BoundsTransform;", "boundsTransform", "<init>", "(Landroidx/compose/animation/SharedTransitionScope;Landroidx/compose/animation/core/Transition;Landroidx/compose/animation/core/Transition$DeferredAnimation;Landroidx/compose/animation/BoundsTransform;)V", "", "m", "(Landroidx/compose/animation/core/Transition$DeferredAnimation;Landroidx/compose/animation/BoundsTransform;)V", "currentBounds", "targetBounds", "a", "(Landroidx/compose/ui/geometry/Rect;Landroidx/compose/ui/geometry/Rect;)V", "Landroidx/compose/animation/SharedTransitionScope;", "getTransitionScope", "()Landroidx/compose/animation/SharedTransitionScope;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/animation/core/Transition;", "g", "()Landroidx/compose/animation/core/Transition;", "<set-?>", "c", "Landroidx/compose/runtime/MutableState;", "()Landroidx/compose/animation/core/Transition$DeferredAnimation;", "j", "(Landroidx/compose/animation/core/Transition$DeferredAnimation;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "()Landroidx/compose/animation/BoundsTransform;", "l", "(Landroidx/compose/animation/BoundsTransform;)V", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "()Landroidx/compose/animation/core/FiniteAnimationSpec;", "setAnimationSpec", "(Landroidx/compose/animation/core/FiniteAnimationSpec;)V", "animationSpec", "Landroidx/compose/runtime/State;", "f", "()Landroidx/compose/runtime/State;", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/runtime/State;)V", "animationState", "i", "()Z", "isRunning", "h", "()Landroidx/compose/ui/geometry/Rect;", "value", "target", "animation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class BoundsAnimation {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SharedTransitionScope transitionScope;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Transition transition;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final MutableState animation;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final MutableState boundsTransform;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private FiniteAnimationSpec animationSpec = BoundsAnimationKt.f4432a;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final MutableState animationState = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);

    public BoundsAnimation(SharedTransitionScope sharedTransitionScope, Transition transition, Transition.DeferredAnimation deferredAnimation, BoundsTransform boundsTransform) {
        this.transitionScope = sharedTransitionScope;
        this.transition = transition;
        this.animation = SnapshotStateKt__SnapshotStateKt.m15856e(deferredAnimation, null, 2, null);
        this.boundsTransform = SnapshotStateKt__SnapshotStateKt.m15856e(boundsTransform, null, 2, null);
    }

    /* JADX INFO: renamed from: e */
    private final BoundsTransform m2792e() {
        return (BoundsTransform) this.boundsTransform.getValue();
    }

    /* JADX INFO: renamed from: j */
    private final void m2793j(Transition.DeferredAnimation deferredAnimation) {
        this.animation.setValue(deferredAnimation);
    }

    /* JADX INFO: renamed from: l */
    private final void m2794l(BoundsTransform boundsTransform) {
        this.boundsTransform.setValue(boundsTransform);
    }

    /* JADX INFO: renamed from: a */
    public final void m2795a(final Rect currentBounds, final Rect targetBounds) {
        if (this.transitionScope.mo3074m()) {
            if (m2798d() == null) {
                this.animationSpec = m2792e().mo2808a(currentBounds, targetBounds);
            }
            m2803k(m2796b().m3619a(new Function1<Transition.Segment<Boolean>, FiniteAnimationSpec<Rect>>() { // from class: androidx.compose.animation.BoundsAnimation$animate$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final FiniteAnimationSpec invoke(Transition.Segment segment) {
                    return this.f4428g.getAnimationSpec();
                }
            }, new Function1<Boolean, Rect>() { // from class: androidx.compose.animation.BoundsAnimation$animate$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final Rect m2806b(boolean z2) {
                    return z2 == ((Boolean) this.f4429g.getTransition().m3612q()).booleanValue() ? targetBounds : currentBounds;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return m2806b(((Boolean) obj).booleanValue());
                }
            }));
        }
    }

    /* JADX INFO: renamed from: b */
    public final Transition.DeferredAnimation m2796b() {
        return (Transition.DeferredAnimation) this.animation.getValue();
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final FiniteAnimationSpec getAnimationSpec() {
        return this.animationSpec;
    }

    /* JADX INFO: renamed from: d */
    public final State m2798d() {
        return (State) this.animationState.getValue();
    }

    /* JADX INFO: renamed from: f */
    public final boolean m2799f() {
        return ((Boolean) this.transition.m3612q()).booleanValue();
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Transition getTransition() {
        return this.transition;
    }

    /* JADX INFO: renamed from: h */
    public final Rect m2801h() {
        State stateM2798d;
        if (!this.transitionScope.mo3074m() || (stateM2798d = m2798d()) == null) {
            return null;
        }
        return (Rect) stateM2798d.getValue();
    }

    /* JADX INFO: renamed from: i */
    public final boolean m2802i() {
        Transition parentTransition = this.transition;
        while (parentTransition.getParentTransition() != null) {
            parentTransition = parentTransition.getParentTransition();
            Intrinsics.m151741g(parentTransition);
        }
        return !Intrinsics.m151739e(parentTransition.m3604i(), parentTransition.m3612q());
    }

    /* JADX INFO: renamed from: k */
    public final void m2803k(State state) {
        this.animationState.setValue(state);
    }

    /* JADX INFO: renamed from: m */
    public final void m2804m(Transition.DeferredAnimation animation, BoundsTransform boundsTransform) {
        if (!Intrinsics.m151739e(m2796b(), animation)) {
            m2793j(animation);
            m2803k(null);
            this.animationSpec = BoundsAnimationKt.f4432a;
        }
        m2794l(boundsTransform);
    }
}
