package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.p005ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.p005ui.input.pointer.PointerEvent;
import androidx.compose.p005ui.input.pointer.PointerEvent_androidKt;
import androidx.compose.p005ui.input.pointer.PointerInputChange;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGesturePointerInputBtf2$2", m151441f = "SelectionGestures.kt", m151442l = {209, 217, 220, 221}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class SelectionGesturesKt$selectionGesturePointerInputBtf2$2 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f11663l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f11664m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ClicksCounter f11665n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ MouseSelectionObserver f11666o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ TextDragObserver f11667p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SelectionGesturesKt$selectionGesturePointerInputBtf2$2(ClicksCounter clicksCounter, MouseSelectionObserver mouseSelectionObserver, TextDragObserver textDragObserver, Continuation continuation) {
        super(2, continuation);
        this.f11665n = clicksCounter;
        this.f11666o = mouseSelectionObserver;
        this.f11667p = textDragObserver;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SelectionGesturesKt$selectionGesturePointerInputBtf2$2 selectionGesturesKt$selectionGesturePointerInputBtf2$2 = new SelectionGesturesKt$selectionGesturePointerInputBtf2$2(this.f11665n, this.f11666o, this.f11667p, continuation);
        selectionGesturesKt$selectionGesturePointerInputBtf2$2.f11664m = obj;
        return selectionGesturesKt$selectionGesturePointerInputBtf2$2;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation continuation) {
        return ((SelectionGesturesKt$selectionGesturePointerInputBtf2$2) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0081  */
    /* JADX WARN: Code duplicated, block: B:32:0x0089  */
    /* JADX WARN: Code duplicated, block: B:34:0x0095 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x0096  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a2 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AwaitPointerEventScope awaitPointerEventScope;
        TextDragObserver textDragObserver;
        TextDragObserver textDragObserver2;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f11663l;
        if (i3 != 0) {
            if (i3 == 1) {
                awaitPointerEventScope = (AwaitPointerEventScope) this.f11664m;
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2 && i3 != 3 && i3 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        awaitPointerEventScope = (AwaitPointerEventScope) this.f11664m;
        this.f11664m = awaitPointerEventScope;
        this.f11663l = 1;
        obj = SelectionGesturesKt.m8720h(awaitPointerEventScope, this);
        if (obj == objF) {
            return objF;
        }
        PointerEvent pointerEvent = (PointerEvent) obj;
        this.f11665n.m8586d(pointerEvent);
        boolean zM8722j = SelectionGesturesKt.m8722j(pointerEvent);
        if (zM8722j && PointerEvent_androidKt.m19355b(pointerEvent.getButtons())) {
            List changes = pointerEvent.getChanges();
            int size = changes.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    MouseSelectionObserver mouseSelectionObserver = this.f11666o;
                    ClicksCounter clicksCounter = this.f11665n;
                    this.f11664m = null;
                    this.f11663l = 2;
                    if (SelectionGesturesKt.m8724l(awaitPointerEventScope, mouseSelectionObserver, clicksCounter, pointerEvent, this) == objF) {
                        return objF;
                    }
                } else {
                    if (((PointerInputChange) changes.get(i4)).m19410p()) {
                        break;
                    }
                    i4++;
                }
            }
            if (!zM8722j) {
                if (this.f11665n.getClicks() == 1) {
                    textDragObserver2 = this.f11667p;
                    this.f11664m = null;
                    this.f11663l = 3;
                    if (SelectionGesturesKt.m8728p(awaitPointerEventScope, textDragObserver2, pointerEvent, this) == objF) {
                        return objF;
                    }
                } else {
                    textDragObserver = this.f11667p;
                    this.f11664m = null;
                    this.f11663l = 4;
                    if (SelectionGesturesKt.m8729q(awaitPointerEventScope, textDragObserver, pointerEvent, this) == objF) {
                        return objF;
                    }
                }
            }
        } else if (!zM8722j) {
            if (this.f11665n.getClicks() == 1) {
                textDragObserver2 = this.f11667p;
                this.f11664m = null;
                this.f11663l = 3;
                if (SelectionGesturesKt.m8728p(awaitPointerEventScope, textDragObserver2, pointerEvent, this) == objF) {
                    return objF;
                }
            } else {
                textDragObserver = this.f11667p;
                this.f11664m = null;
                this.f11663l = 4;
                if (SelectionGesturesKt.m8729q(awaitPointerEventScope, textDragObserver, pointerEvent, this) == objF) {
                    return objF;
                }
            }
        }
        return Unit.f175455a;
    }
}
