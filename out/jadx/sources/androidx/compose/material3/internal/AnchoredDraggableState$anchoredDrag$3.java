package androidx.compose.material3.internal;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material3.internal.AnchoredDraggableState", m151441f = "AnchoredDraggable.kt", m151442l = {567}, m151443m = "anchoredDrag")
final class AnchoredDraggableState$anchoredDrag$3 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f22234l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f22235m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ AnchoredDraggableState f22236n;

    /* JADX INFO: renamed from: o */
    int f22237o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnchoredDraggableState$anchoredDrag$3(AnchoredDraggableState anchoredDraggableState, Continuation continuation) {
        super(continuation);
        this.f22236n = anchoredDraggableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f22235m = obj;
        this.f22237o |= Integer.MIN_VALUE;
        return this.f22236n.m13683j(null, null, null, this);
    }
}
