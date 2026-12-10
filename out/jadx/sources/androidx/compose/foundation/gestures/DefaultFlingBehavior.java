package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.p005ui.MotionDurationScale;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001c\u0010\u000b\u001a\u00020\u0003*\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u000b\u0010\fR(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013R\"\u0010\u001a\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m150671d2 = {"Landroidx/compose/foundation/gestures/DefaultFlingBehavior;", "Landroidx/compose/foundation/gestures/FlingBehavior;", "Landroidx/compose/animation/core/DecayAnimationSpec;", "", "flingDecay", "Landroidx/compose/ui/MotionDurationScale;", "motionDurationScale", "<init>", "(Landroidx/compose/animation/core/DecayAnimationSpec;Landroidx/compose/ui/MotionDurationScale;)V", "Landroidx/compose/foundation/gestures/ScrollScope;", "initialVelocity", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/foundation/gestures/ScrollScope;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroidx/compose/animation/core/DecayAnimationSpec;", "c", "()Landroidx/compose/animation/core/DecayAnimationSpec;", "e", "(Landroidx/compose/animation/core/DecayAnimationSpec;)V", "Landroidx/compose/ui/MotionDurationScale;", "", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()I", "f", "(I)V", "lastAnimationCycleCount", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class DefaultFlingBehavior implements FlingBehavior {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private DecayAnimationSpec flingDecay;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final MotionDurationScale motionDurationScale;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int lastAnimationCycleCount;

    public DefaultFlingBehavior(DecayAnimationSpec decayAnimationSpec, MotionDurationScale motionDurationScale) {
        this.flingDecay = decayAnimationSpec;
        this.motionDurationScale = motionDurationScale;
    }

    public /* synthetic */ DefaultFlingBehavior(DecayAnimationSpec decayAnimationSpec, MotionDurationScale motionDurationScale, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(decayAnimationSpec, (i3 & 2) != 0 ? ScrollableKt.m4731e() : motionDurationScale);
    }

    @Override // androidx.compose.foundation.gestures.FlingBehavior
    /* JADX INFO: renamed from: b */
    public Object mo4555b(ScrollScope scrollScope, float f3, Continuation continuation) {
        this.lastAnimationCycleCount = 0;
        return BuildersKt.m158288g(this.motionDurationScale, new DefaultFlingBehavior$performFling$2(f3, this, scrollScope, null), continuation);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final DecayAnimationSpec getFlingDecay() {
        return this.flingDecay;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getLastAnimationCycleCount() {
        return this.lastAnimationCycleCount;
    }

    /* JADX INFO: renamed from: e */
    public final void m4558e(DecayAnimationSpec decayAnimationSpec) {
        this.flingDecay = decayAnimationSpec;
    }

    /* JADX INFO: renamed from: f */
    public final void m4559f(int i3) {
        this.lastAnimationCycleCount = i3;
    }
}
