package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.p005ui.input.pointer.PointerEventKt;
import androidx.compose.p005ui.input.pointer.PointerInputChange;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionSubsequentPress$downResolution$1 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "Landroidx/compose/foundation/text/selection/DownResolution;", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionSubsequentPress$downResolution$1", m151441f = "SelectionGestures.kt", m151442l = {277}, m151443m = "invokeSuspend")
final class C0970xcb1d223 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super DownResolution>, Object> {

    /* JADX INFO: renamed from: l */
    int f11687l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f11688m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ long f11689n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Ref.LongRef f11690o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0970xcb1d223(long j3, Ref.LongRef longRef, Continuation continuation) {
        super(2, continuation);
        this.f11689n = j3;
        this.f11690o = longRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        C0970xcb1d223 c0970xcb1d223 = new C0970xcb1d223(this.f11689n, this.f11690o, continuation);
        c0970xcb1d223.f11688m = obj;
        return c0970xcb1d223;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation continuation) {
        return ((C0970xcb1d223) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AwaitPointerEventScope awaitPointerEventScope;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f11687l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            AwaitPointerEventScope awaitPointerEventScope2 = (AwaitPointerEventScope) this.f11688m;
            long j3 = this.f11689n;
            final Ref.LongRef longRef = this.f11690o;
            Function2<PointerInputChange, Offset, Unit> function2 = new Function2<PointerInputChange, Offset, Unit>() { // from class: androidx.compose.foundation.text.selection.SelectionGesturesKt$touchSelectionSubsequentPress$downResolution$1$firstDragPastSlop$1
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m8741b(PointerInputChange pointerInputChange, long j4) {
                    pointerInputChange.m19396a();
                    longRef.f175968b = j4;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    m8741b((PointerInputChange) obj2, ((Offset) obj3).getPackedValue());
                    return Unit.f175455a;
                }
            };
            this.f11688m = awaitPointerEventScope2;
            this.f11687l = 1;
            Object objM4585g = DragGestureDetectorKt.m4585g(awaitPointerEventScope2, j3, function2, this);
            if (objM4585g == objF) {
                return objF;
            }
            awaitPointerEventScope = awaitPointerEventScope2;
            obj = objM4585g;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            awaitPointerEventScope = (AwaitPointerEventScope) this.f11688m;
            ResultKt.m150695b(obj);
        }
        if (((PointerInputChange) obj) != null && OffsetKt.m17477c(this.f11690o.f175968b)) {
            return DownResolution.Drag;
        }
        PointerInputChange pointerInputChange = (PointerInputChange) CollectionsKt.m151148u0(awaitPointerEventScope.mo19268l1().getChanges());
        if (!PointerEventKt.m19325d(pointerInputChange)) {
            return DownResolution.Cancel;
        }
        pointerInputChange.m19396a();
        return DownResolution.Up;
    }
}
