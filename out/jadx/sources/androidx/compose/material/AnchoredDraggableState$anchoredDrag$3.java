package androidx.compose.material;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material.AnchoredDraggableState", m151441f = "AnchoredDraggable.kt", m151442l = {585}, m151443m = "anchoredDrag")
final class AnchoredDraggableState$anchoredDrag$3 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f12026l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f12027m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ AnchoredDraggableState f12028n;

    /* JADX INFO: renamed from: o */
    int f12029o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnchoredDraggableState$anchoredDrag$3(AnchoredDraggableState anchoredDraggableState, Continuation continuation) {
        super(continuation);
        this.f12028n = anchoredDraggableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12027m = obj;
        this.f12029o |= Integer.MIN_VALUE;
        return this.f12028n.m9084j(null, null, null, this);
    }
}
