package androidx.compose.foundation.gestures;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/Drag2DScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.Draggable2DNode$drag$2", m151441f = "Draggable2D.kt", m151442l = {TTAdConstant.PACKAGE_NAME_CODE}, m151443m = "invokeSuspend")
final class Draggable2DNode$drag$2 extends SuspendLambda implements Function2<Drag2DScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f6675l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f6676m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function2 f6677n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Draggable2DNode f6678o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Draggable2DNode$drag$2(Function2 function2, Draggable2DNode draggable2DNode, Continuation continuation) {
        super(2, continuation);
        this.f6677n = function2;
        this.f6678o = draggable2DNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Draggable2DNode$drag$2 draggable2DNode$drag$2 = new Draggable2DNode$drag$2(this.f6677n, this.f6678o, continuation);
        draggable2DNode$drag$2.f6676m = obj;
        return draggable2DNode$drag$2;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Drag2DScope drag2DScope, Continuation continuation) {
        return ((Draggable2DNode$drag$2) create(drag2DScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f6675l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final Drag2DScope drag2DScope = (Drag2DScope) this.f6676m;
            Function2 function2 = this.f6677n;
            final Draggable2DNode draggable2DNode = this.f6678o;
            Function1<DragEvent.DragDelta, Unit> function1 = new Function1<DragEvent.DragDelta, Unit>() { // from class: androidx.compose.foundation.gestures.Draggable2DNode$drag$2.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m4662b(DragEvent.DragDelta dragDelta) {
                    drag2DScope.mo4548a(draggable2DNode.m4658Y2(dragDelta.getDelta()));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m4662b((DragEvent.DragDelta) obj2);
                    return Unit.f175455a;
                }
            };
            this.f6675l = 1;
            if (function2.invoke(function1, this) == objF) {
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
