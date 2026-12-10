package androidx.compose.foundation.gestures;

import androidx.compose.p005ui.unit.Velocity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.Draggable2DNode$onDragStopped$1", m151441f = "Draggable2D.kt", m151442l = {436}, m151443m = "invokeSuspend")
final class Draggable2DNode$onDragStopped$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f6685l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f6686m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Draggable2DNode f6687n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ long f6688o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Draggable2DNode$onDragStopped$1(Draggable2DNode draggable2DNode, long j3, Continuation continuation) {
        super(2, continuation);
        this.f6687n = draggable2DNode;
        this.f6688o = j3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Draggable2DNode$onDragStopped$1 draggable2DNode$onDragStopped$1 = new Draggable2DNode$onDragStopped$1(this.f6687n, this.f6688o, continuation);
        draggable2DNode$onDragStopped$1.f6686m = obj;
        return draggable2DNode$onDragStopped$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((Draggable2DNode$onDragStopped$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f6685l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.f6686m;
            Function3 function3 = this.f6687n.onDragStopped;
            Velocity velocityM23685b = Velocity.m23685b(this.f6687n.m4657X2(this.f6688o));
            this.f6685l = 1;
            if (function3.invoke(coroutineScope, velocityM23685b, this) == objF) {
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
