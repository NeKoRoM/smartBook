package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.LongPressTextDragObserverKt;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.p005ui.input.pointer.PointerInputScope;
import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$3$1$1$1$1$1$1", m151441f = "SelectionContainer.kt", m151442l = {IronSourceConstants.USING_CACHE_FOR_INIT_EVENT}, m151443m = "invokeSuspend")
final class SelectionContainerKt$SelectionContainer$3$1$1$1$1$1$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f11622l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f11623m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ TextDragObserver f11624n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SelectionContainerKt$SelectionContainer$3$1$1$1$1$1$1(TextDragObserver textDragObserver, Continuation continuation) {
        super(2, continuation);
        this.f11624n = textDragObserver;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SelectionContainerKt$SelectionContainer$3$1$1$1$1$1$1 selectionContainerKt$SelectionContainer$3$1$1$1$1$1$1 = new SelectionContainerKt$SelectionContainer$3$1$1$1$1$1$1(this.f11624n, continuation);
        selectionContainerKt$SelectionContainer$3$1$1$1$1$1$1.f11623m = obj;
        return selectionContainerKt$SelectionContainer$3$1$1$1$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        return ((SelectionContainerKt$SelectionContainer$3$1$1$1$1$1$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f11622l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            PointerInputScope pointerInputScope = (PointerInputScope) this.f11623m;
            TextDragObserver textDragObserver = this.f11624n;
            this.f11622l = 1;
            if (LongPressTextDragObserverKt.m7170c(pointerInputScope, textDragObserver, this) == objF) {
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
