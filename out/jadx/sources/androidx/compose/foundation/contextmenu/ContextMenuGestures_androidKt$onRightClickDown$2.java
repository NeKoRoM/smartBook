package androidx.compose.foundation.contextmenu;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.p005ui.input.pointer.PointerInputChange;
import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.contextmenu.ContextMenuGestures_androidKt$onRightClickDown$2", m151441f = "ContextMenuGestures.android.kt", m151442l = {IronSourceConstants.SET_WATERFALL_CONFIGURATION, IronSourceConstants.REGISTER_TRIGGER_FAIL}, m151443m = "invokeSuspend")
final class ContextMenuGestures_androidKt$onRightClickDown$2 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f6106l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f6107m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function1 f6108n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ContextMenuGestures_androidKt$onRightClickDown$2(Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.f6108n = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ContextMenuGestures_androidKt$onRightClickDown$2 contextMenuGestures_androidKt$onRightClickDown$2 = new ContextMenuGestures_androidKt$onRightClickDown$2(this.f6108n, continuation);
        contextMenuGestures_androidKt$onRightClickDown$2.f6107m = obj;
        return contextMenuGestures_androidKt$onRightClickDown$2;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation continuation) {
        return ((ContextMenuGestures_androidKt$onRightClickDown$2) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0057  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AwaitPointerEventScope awaitPointerEventScope;
        PointerInputChange pointerInputChange;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f6106l;
        if (i3 != 0) {
            if (i3 == 1) {
                awaitPointerEventScope = (AwaitPointerEventScope) this.f6107m;
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            pointerInputChange = (PointerInputChange) obj;
            if (pointerInputChange != null) {
                pointerInputChange.m19396a();
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        awaitPointerEventScope = (AwaitPointerEventScope) this.f6107m;
        this.f6107m = awaitPointerEventScope;
        this.f6106l = 1;
        obj = ContextMenuGestures_androidKt.m4320b(awaitPointerEventScope, this);
        if (obj == objF) {
            return objF;
        }
        PointerInputChange pointerInputChange2 = (PointerInputChange) obj;
        pointerInputChange2.m19396a();
        this.f6108n.invoke(Offset.m17453d(pointerInputChange2.getPosition()));
        this.f6107m = null;
        this.f6106l = 2;
        obj = TapGestureDetectorKt.m4808l(awaitPointerEventScope, null, this, 1, null);
        if (obj == objF) {
            return objF;
        }
        pointerInputChange = (PointerInputChange) obj;
        if (pointerInputChange != null) {
            pointerInputChange.m19396a();
        }
        return Unit.f175455a;
    }
}
