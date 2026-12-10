package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.SubscribedFlowCollector", m151441f = "Share.kt", m151442l = {418, 422}, m151443m = "onSubscription")
final class SubscribedFlowCollector$onSubscription$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f182048l;

    /* JADX INFO: renamed from: m */
    Object f182049m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f182050n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ SubscribedFlowCollector f182051o;

    /* JADX INFO: renamed from: p */
    int f182052p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SubscribedFlowCollector$onSubscription$1(SubscribedFlowCollector subscribedFlowCollector, Continuation continuation) {
        super(continuation);
        this.f182051o = subscribedFlowCollector;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f182050n = obj;
        this.f182052p |= Integer.MIN_VALUE;
        return this.f182051o.m159318a(this);
    }
}
