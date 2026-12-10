package androidx.constraintlayout.compose;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.unit.Velocity;
import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred
@ExperimentalMotionApi
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\bø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006!"}, m150671d2 = {"Landroidx/constraintlayout/compose/TransitionHandler;", "", "Landroidx/constraintlayout/compose/MotionMeasurer;", "motionMeasurer", "Landroidx/compose/runtime/MutableFloatState;", "motionProgress", "<init>", "(Landroidx/constraintlayout/compose/MotionMeasurer;Landroidx/compose/runtime/MutableFloatState;)V", "Landroidx/compose/ui/geometry/Offset;", "offset", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(J)Z", "dragAmount", "", "g", "(J)V", "Landroidx/compose/ui/unit/Velocity;", "velocity", "e", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "()Z", "a", "Landroidx/constraintlayout/compose/MotionMeasurer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/runtime/MutableFloatState;", "Landroidx/constraintlayout/core/state/Transition;", "c", "()Landroidx/constraintlayout/core/state/Transition;", "transition", "constraintlayout-compose_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class TransitionHandler {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final MotionMeasurer motionMeasurer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final MutableFloatState motionProgress;

    public TransitionHandler(MotionMeasurer motionMeasurer, MutableFloatState mutableFloatState) {
        this.motionMeasurer = motionMeasurer;
        this.motionProgress = mutableFloatState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public final androidx.constraintlayout.core.state.Transition m24270c() {
        return this.motionMeasurer.getTransition();
    }

    /* JADX INFO: renamed from: d */
    public final boolean m24271d(long offset) {
        return m24270c().m24993I(Offset.m17462m(offset), Offset.m17463n(offset));
    }

    /* JADX INFO: renamed from: e */
    public final Object m24272e(final long j3, Continuation continuation) {
        Object objM15291c = MonotonicFrameClockKt.m15291c(new Function1<Long, Unit>() { // from class: androidx.constraintlayout.compose.TransitionHandler$onTouchUp$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m24276b(long j4) {
                this.f31629g.m24270c().m24996L(this.f31629g.motionProgress.mo15227c(), j4, Velocity.m23691h(j3), Velocity.m23692i(j3));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m24276b(((Number) obj).longValue());
                return Unit.f175455a;
            }
        }, continuation);
        return objM15291c == IntrinsicsKt.m151432f() ? objM15291c : Unit.f175455a;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m24273f() {
        return m24270c().m24994J(this.motionProgress.mo15227c());
    }

    /* JADX INFO: renamed from: g */
    public final void m24274g(long dragAmount) {
        this.motionProgress.mo15325o(RangesKt.m151911l(this.motionProgress.mo15227c() + m24270c().m25007o(this.motionProgress.mo15227c(), this.motionMeasurer.m24125o(), this.motionMeasurer.m24124n(), Offset.m17462m(dragAmount), Offset.m17463n(dragAmount)), 0.0f, 1.0f));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: h */
    public final Object m24275h(Continuation continuation) {
        TransitionHandler$updateProgressWhileTouchUp$1 transitionHandler$updateProgressWhileTouchUp$1;
        TransitionHandler transitionHandler;
        if (continuation instanceof TransitionHandler$updateProgressWhileTouchUp$1) {
            transitionHandler$updateProgressWhileTouchUp$1 = (TransitionHandler$updateProgressWhileTouchUp$1) continuation;
            int i3 = transitionHandler$updateProgressWhileTouchUp$1.f31634o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                transitionHandler$updateProgressWhileTouchUp$1.f31634o = i3 - Integer.MIN_VALUE;
            } else {
                transitionHandler$updateProgressWhileTouchUp$1 = new TransitionHandler$updateProgressWhileTouchUp$1(this, continuation);
            }
        } else {
            transitionHandler$updateProgressWhileTouchUp$1 = new TransitionHandler$updateProgressWhileTouchUp$1(this, continuation);
        }
        Object objM15291c = transitionHandler$updateProgressWhileTouchUp$1.f31632m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = transitionHandler$updateProgressWhileTouchUp$1.f31634o;
        if (i4 == 0) {
            ResultKt.m150695b(objM15291c);
            Function1<Long, Float> function1 = new Function1<Long, Float>() { // from class: androidx.constraintlayout.compose.TransitionHandler$updateProgressWhileTouchUp$newProgress$1
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final Float m24277b(long j3) {
                    return Float.valueOf(this.f31635g.m24270c().m24987C(j3));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return m24277b(((Number) obj).longValue());
                }
            };
            transitionHandler$updateProgressWhileTouchUp$1.f31631l = this;
            transitionHandler$updateProgressWhileTouchUp$1.f31634o = 1;
            objM15291c = MonotonicFrameClockKt.m15291c(function1, transitionHandler$updateProgressWhileTouchUp$1);
            if (objM15291c == objF) {
                return objF;
            }
            transitionHandler = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            transitionHandler = (TransitionHandler) transitionHandler$updateProgressWhileTouchUp$1.f31631l;
            ResultKt.m150695b(objM15291c);
        }
        transitionHandler.motionProgress.mo15325o(((Number) objM15291c).floatValue());
        return Unit.f175455a;
    }
}
