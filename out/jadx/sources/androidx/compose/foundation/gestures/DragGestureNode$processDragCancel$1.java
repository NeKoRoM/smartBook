package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.DragGestureNode", m151441f = "Draggable.kt", m151442l = {566}, m151443m = "processDragCancel")
final class DragGestureNode$processDragCancel$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f6614l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f6615m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ DragGestureNode f6616n;

    /* JADX INFO: renamed from: o */
    int f6617o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DragGestureNode$processDragCancel$1(DragGestureNode dragGestureNode, Continuation continuation) {
        super(continuation);
        this.f6616n = dragGestureNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6615m = obj;
        this.f6617o |= Integer.MIN_VALUE;
        return this.f6616n.m4620M2(this);
    }
}
