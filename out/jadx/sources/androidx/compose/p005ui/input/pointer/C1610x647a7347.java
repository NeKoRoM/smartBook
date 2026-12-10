package androidx.compose.p005ui.input.pointer;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: renamed from: androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1 */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine", m151441f = "SuspendingPointerInputFilter.kt", m151442l = {782}, m151443m = "withTimeout")
final class C1610x647a7347<T> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f27939l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f27940m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine f27941n;

    /* JADX INFO: renamed from: o */
    int f27942o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1610x647a7347(SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine pointerEventHandlerCoroutine, Continuation continuation) {
        super(continuation);
        this.f27941n = pointerEventHandlerCoroutine;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f27940m = obj;
        this.f27942o |= Integer.MIN_VALUE;
        return this.f27941n.mo19266e0(0L, null, this);
    }
}
