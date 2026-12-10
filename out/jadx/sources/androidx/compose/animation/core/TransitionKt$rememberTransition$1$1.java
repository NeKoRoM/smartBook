package androidx.compose.animation.core;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.animation.core.TransitionKt$rememberTransition$1$1", m151441f = "Transition.kt", m151442l = {2191}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class TransitionKt$rememberTransition$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f5279l;

    /* JADX INFO: renamed from: m */
    Object f5280m;

    /* JADX INFO: renamed from: n */
    int f5281n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ TransitionState f5282o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TransitionKt$rememberTransition$1$1(TransitionState transitionState, Continuation continuation) {
        super(2, continuation);
        this.f5282o = transitionState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TransitionKt$rememberTransition$1$1(this.f5282o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((TransitionKt$rememberTransition$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Mutex compositionContinuationMutex;
        TransitionState transitionState;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f5281n;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            ((SeekableTransitionState) this.f5282o).m3481J();
            compositionContinuationMutex = ((SeekableTransitionState) this.f5282o).getCompositionContinuationMutex();
            TransitionState transitionState2 = this.f5282o;
            this.f5279l = compositionContinuationMutex;
            this.f5280m = transitionState2;
            this.f5281n = 1;
            if (compositionContinuationMutex.mo159705d(null, this) == objF) {
                return objF;
            }
            transitionState = transitionState2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            transitionState = (TransitionState) this.f5280m;
            compositionContinuationMutex = (Mutex) this.f5279l;
            ResultKt.m150695b(obj);
        }
        try {
            ((SeekableTransitionState) transitionState).m3483O(transitionState.mo3428b());
            CancellableContinuation compositionContinuation = ((SeekableTransitionState) transitionState).getCompositionContinuation();
            if (compositionContinuation != null) {
                Result.Companion companion = Result.INSTANCE;
                compositionContinuation.resumeWith(Result.m150685b(transitionState.mo3428b()));
            }
            ((SeekableTransitionState) transitionState).m3484P(null);
            Unit unit = Unit.f175455a;
            return Unit.f175455a;
        } finally {
            compositionContinuationMutex.mo159706e(null);
        }
    }
}
