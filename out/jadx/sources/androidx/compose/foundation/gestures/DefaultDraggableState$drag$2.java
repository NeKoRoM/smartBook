package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.MutatorMutex;
import com.unity3d.mediation.LevelPlayAdError;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.DefaultDraggableState$drag$2", m151441f = "Draggable.kt", m151442l = {LevelPlayAdError.ERROR_CODE_INVALID_AD_UNIT_ID}, m151443m = "invokeSuspend")
final class DefaultDraggableState$drag$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f6386l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DefaultDraggableState f6387m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ MutatePriority f6388n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function2 f6389o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DefaultDraggableState$drag$2(DefaultDraggableState defaultDraggableState, MutatePriority mutatePriority, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.f6387m = defaultDraggableState;
        this.f6388n = mutatePriority;
        this.f6389o = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DefaultDraggableState$drag$2(this.f6387m, this.f6388n, this.f6389o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DefaultDraggableState$drag$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f6386l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            MutatorMutex mutatorMutex = this.f6387m.scrollMutex;
            DragScope dragScope = this.f6387m.dragScope;
            MutatePriority mutatePriority = this.f6388n;
            Function2 function2 = this.f6389o;
            this.f6386l = 1;
            if (mutatorMutex.m4178f(dragScope, mutatePriority, function2, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
