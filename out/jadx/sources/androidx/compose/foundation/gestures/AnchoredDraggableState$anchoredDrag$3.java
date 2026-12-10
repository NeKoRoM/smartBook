package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.AnchoredDraggableState", m151441f = "AnchoredDraggable.kt", m151442l = {880}, m151443m = "anchoredDrag")
final class AnchoredDraggableState$anchoredDrag$3 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f6309l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f6310m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ AnchoredDraggableState f6311n;

    /* JADX INFO: renamed from: o */
    int f6312o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AnchoredDraggableState$anchoredDrag$3(AnchoredDraggableState anchoredDraggableState, Continuation continuation) {
        super(continuation);
        this.f6311n = anchoredDraggableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6310m = obj;
        this.f6312o |= Integer.MIN_VALUE;
        return this.f6311n.m4477i(null, null, null, this);
    }
}
