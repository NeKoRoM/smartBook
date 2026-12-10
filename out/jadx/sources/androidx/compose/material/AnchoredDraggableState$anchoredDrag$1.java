package androidx.compose.material;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material.AnchoredDraggableState", m151441f = "AnchoredDraggable.kt", m151442l = {539}, m151443m = "anchoredDrag")
final class AnchoredDraggableState$anchoredDrag$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f12014l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f12015m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ AnchoredDraggableState f12016n;

    /* JADX INFO: renamed from: o */
    int f12017o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnchoredDraggableState$anchoredDrag$1(AnchoredDraggableState anchoredDraggableState, Continuation continuation) {
        super(continuation);
        this.f12016n = anchoredDraggableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12015m = obj;
        this.f12017o |= Integer.MIN_VALUE;
        return this.f12016n.m9083i(null, null, this);
    }
}
