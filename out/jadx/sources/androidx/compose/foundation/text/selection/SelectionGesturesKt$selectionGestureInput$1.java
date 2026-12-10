package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.p005ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.p005ui.input.pointer.PointerEvent;
import androidx.compose.p005ui.input.pointer.PointerEvent_androidKt;
import androidx.compose.p005ui.input.pointer.PointerInputChange;
import androidx.compose.p005ui.input.pointer.PointerInputScope;
import com.json.InterfaceC13347c3;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1", m151441f = "SelectionGestures.kt", m151442l = {104}, m151443m = "invokeSuspend")
final class SelectionGesturesKt$selectionGestureInput$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f11654l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f11655m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ MouseSelectionObserver f11656n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ TextDragObserver f11657o;

    /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1$1 */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$selectionGestureInput$1$1", m151441f = "SelectionGestures.kt", m151442l = {105, InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL, 113}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    static final class C09681 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f11658l;

        /* JADX INFO: renamed from: m */
        private /* synthetic */ Object f11659m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ MouseSelectionObserver f11660n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ ClicksCounter f11661o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ TextDragObserver f11662p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09681(MouseSelectionObserver mouseSelectionObserver, ClicksCounter clicksCounter, TextDragObserver textDragObserver, Continuation continuation) {
            super(2, continuation);
            this.f11660n = mouseSelectionObserver;
            this.f11661o = clicksCounter;
            this.f11662p = textDragObserver;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C09681 c09681 = new C09681(this.f11660n, this.f11661o, this.f11662p, continuation);
            c09681.f11659m = obj;
            return c09681;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation continuation) {
            return ((C09681) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x007c  */
        /* JADX WARN: Code duplicated, block: B:32:0x0088 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AwaitPointerEventScope awaitPointerEventScope;
            TextDragObserver textDragObserver;
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f11658l;
            if (i3 != 0) {
                if (i3 == 1) {
                    awaitPointerEventScope = (AwaitPointerEventScope) this.f11659m;
                    ResultKt.m150695b(obj);
                } else {
                    if (i3 != 2 && i3 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
                return Unit.f175455a;
            }
            ResultKt.m150695b(obj);
            awaitPointerEventScope = (AwaitPointerEventScope) this.f11659m;
            this.f11659m = awaitPointerEventScope;
            this.f11658l = 1;
            obj = SelectionGesturesKt.m8720h(awaitPointerEventScope, this);
            if (obj == objF) {
                return objF;
            }
            PointerEvent pointerEvent = (PointerEvent) obj;
            if (SelectionGesturesKt.m8722j(pointerEvent) && PointerEvent_androidKt.m19355b(pointerEvent.getButtons())) {
                List changes = pointerEvent.getChanges();
                int size = changes.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size) {
                        MouseSelectionObserver mouseSelectionObserver = this.f11660n;
                        ClicksCounter clicksCounter = this.f11661o;
                        this.f11659m = null;
                        this.f11658l = 2;
                        if (SelectionGesturesKt.m8723k(awaitPointerEventScope, mouseSelectionObserver, clicksCounter, pointerEvent, this) == objF) {
                            return objF;
                        }
                    } else {
                        if (((PointerInputChange) changes.get(i4)).m19410p()) {
                            break;
                        }
                        i4++;
                    }
                }
                if (!SelectionGesturesKt.m8722j(pointerEvent)) {
                    textDragObserver = this.f11662p;
                    this.f11659m = null;
                    this.f11658l = 3;
                    if (SelectionGesturesKt.m8727o(awaitPointerEventScope, textDragObserver, pointerEvent, this) == objF) {
                        return objF;
                    }
                }
            } else if (!SelectionGesturesKt.m8722j(pointerEvent)) {
                textDragObserver = this.f11662p;
                this.f11659m = null;
                this.f11658l = 3;
                if (SelectionGesturesKt.m8727o(awaitPointerEventScope, textDragObserver, pointerEvent, this) == objF) {
                    return objF;
                }
            }
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SelectionGesturesKt$selectionGestureInput$1(MouseSelectionObserver mouseSelectionObserver, TextDragObserver textDragObserver, Continuation continuation) {
        super(2, continuation);
        this.f11656n = mouseSelectionObserver;
        this.f11657o = textDragObserver;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SelectionGesturesKt$selectionGestureInput$1 selectionGesturesKt$selectionGestureInput$1 = new SelectionGesturesKt$selectionGestureInput$1(this.f11656n, this.f11657o, continuation);
        selectionGesturesKt$selectionGestureInput$1.f11655m = obj;
        return selectionGesturesKt$selectionGestureInput$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        return ((SelectionGesturesKt$selectionGestureInput$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f11654l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            PointerInputScope pointerInputScope = (PointerInputScope) this.f11655m;
            C09681 c09681 = new C09681(this.f11656n, new ClicksCounter(pointerInputScope.getViewConfiguration()), this.f11657o, null);
            this.f11654l = 1;
            if (ForEachGestureKt.m4700d(pointerInputScope, c09681, this) == objF) {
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
