package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.HoverableNode", m151441f = "Hoverable.kt", m151442l = {119}, m151443m = "emitExit")
final class HoverableNode$emitExit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f5833l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f5834m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ HoverableNode f5835n;

    /* JADX INFO: renamed from: o */
    int f5836o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HoverableNode$emitExit$1(HoverableNode hoverableNode, Continuation continuation) {
        super(continuation);
        this.f5835n = hoverableNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f5834m = obj;
        this.f5836o |= Integer.MIN_VALUE;
        return this.f5835n.m4088u2(this);
    }
}
