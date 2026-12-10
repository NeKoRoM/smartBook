package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.DragGestureNode", m151441f = "Draggable.kt", m151442l = {548, 551}, m151443m = "processDragStart")
final class DragGestureNode$processDragStart$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f6618l;

    /* JADX INFO: renamed from: m */
    Object f6619m;

    /* JADX INFO: renamed from: n */
    Object f6620n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f6621o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ DragGestureNode f6622p;

    /* JADX INFO: renamed from: q */
    int f6623q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DragGestureNode$processDragStart$1(DragGestureNode dragGestureNode, Continuation continuation) {
        super(continuation);
        this.f6622p = dragGestureNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6621o = obj;
        this.f6623q |= Integer.MIN_VALUE;
        return this.f6622p.m4621N2(null, this);
    }
}
