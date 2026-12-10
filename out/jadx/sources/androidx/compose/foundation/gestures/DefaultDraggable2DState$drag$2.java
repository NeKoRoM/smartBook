package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.MutatorMutex;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.DefaultDraggable2DState$drag$2", m151441f = "Draggable2D.kt", m151442l = {497}, m151443m = "invokeSuspend")
final class DefaultDraggable2DState$drag$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f6378l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DefaultDraggable2DState f6379m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ MutatePriority f6380n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function2 f6381o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DefaultDraggable2DState$drag$2(DefaultDraggable2DState defaultDraggable2DState, MutatePriority mutatePriority, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.f6379m = defaultDraggable2DState;
        this.f6380n = mutatePriority;
        this.f6381o = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DefaultDraggable2DState$drag$2(this.f6379m, this.f6380n, this.f6381o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DefaultDraggable2DState$drag$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f6378l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            MutatorMutex mutatorMutex = this.f6379m.drag2DMutex;
            Drag2DScope drag2DScope = this.f6379m.drag2DScope;
            MutatePriority mutatePriority = this.f6380n;
            Function2 function2 = this.f6381o;
            this.f6378l = 1;
            if (mutatorMutex.m4178f(drag2DScope, mutatePriority, function2, this) == objF) {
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
