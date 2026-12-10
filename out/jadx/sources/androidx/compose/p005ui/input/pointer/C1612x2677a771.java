package androidx.compose.p005ui.input.pointer;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: renamed from: androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1 */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine", m151441f = "SuspendingPointerInputFilter.kt", m151442l = {753}, m151443m = "withTimeoutOrNull")
final class C1612x2677a771<T> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f27946l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine f27947m;

    /* JADX INFO: renamed from: n */
    int f27948n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1612x2677a771(SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine, Continuation continuation) {
        super(continuation);
        this.f27947m = pointerEventHandlerCoroutine;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f27946l = obj;
        this.f27948n |= Integer.MIN_VALUE;
        return this.f27947m.mo19263S0(0L, null, this);
    }
}
