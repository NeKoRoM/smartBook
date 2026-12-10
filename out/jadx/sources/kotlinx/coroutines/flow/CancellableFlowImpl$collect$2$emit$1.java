package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.CancellableFlowImpl$collect$2", m151441f = "Context.kt", m151442l = {271}, m151443m = "emit")
final class CancellableFlowImpl$collect$2$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f181274l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ CancellableFlowImpl.C251442 f181275m;

    /* JADX INFO: renamed from: n */
    int f181276n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CancellableFlowImpl$collect$2$emit$1(CancellableFlowImpl.C251442 c251442, Continuation continuation) {
        super(continuation);
        this.f181275m = c251442;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181274l = obj;
        this.f181276n |= Integer.MIN_VALUE;
        return this.f181275m.emit(null, this);
    }
}
