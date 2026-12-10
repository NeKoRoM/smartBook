package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.DragGestureNode", m151441f = "Draggable.kt", m151442l = {558}, m151443m = "processDragStop")
final class DragGestureNode$processDragStop$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f6624l;

    /* JADX INFO: renamed from: m */
    Object f6625m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f6626n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ DragGestureNode f6627o;

    /* JADX INFO: renamed from: p */
    int f6628p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DragGestureNode$processDragStop$1(DragGestureNode dragGestureNode, Continuation continuation) {
        super(continuation);
        this.f6627o = dragGestureNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6626n = obj;
        this.f6628p |= Integer.MIN_VALUE;
        return this.f6627o.m4622O2(null, this);
    }
}
