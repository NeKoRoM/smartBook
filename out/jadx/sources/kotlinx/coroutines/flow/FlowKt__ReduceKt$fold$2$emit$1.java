package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 176)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__ReduceKt$fold$2", m151441f = "Reduce.kt", m151442l = {41}, m151443m = "emit")
public final class FlowKt__ReduceKt$fold$2$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f181682l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f181683m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ FlowKt__ReduceKt$fold$2 f181684n;

    /* JADX INFO: renamed from: o */
    int f181685o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__ReduceKt$fold$2$emit$1(FlowKt__ReduceKt$fold$2 flowKt__ReduceKt$fold$2, Continuation continuation) {
        super(continuation);
        this.f181684n = flowKt__ReduceKt$fold$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181683m = obj;
        this.f181685o |= Integer.MIN_VALUE;
        return this.f181684n.emit(null, this);
    }
}
