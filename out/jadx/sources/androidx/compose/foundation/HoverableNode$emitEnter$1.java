package androidx.compose.foundation;

import com.json.InterfaceC13347c3;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.HoverableNode", m151441f = "Hoverable.kt", m151442l = {InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL}, m151443m = "emitEnter")
final class HoverableNode$emitEnter$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f5828l;

    /* JADX INFO: renamed from: m */
    Object f5829m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f5830n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ HoverableNode f5831o;

    /* JADX INFO: renamed from: p */
    int f5832p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HoverableNode$emitEnter$1(HoverableNode hoverableNode, Continuation continuation) {
        super(continuation);
        this.f5831o = hoverableNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f5830n = obj;
        this.f5832p |= Integer.MIN_VALUE;
        return this.f5831o.m4087t2(this);
    }
}
