package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", m151441f = "Reduce.kt", m151442l = {18}, m151443m = "reduce")
final class FlowKt__ReduceKt$reduce$1<S, T extends S> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f181694l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f181695m;

    /* JADX INFO: renamed from: n */
    int f181696n;

    FlowKt__ReduceKt$reduce$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181695m = obj;
        this.f181696n |= Integer.MIN_VALUE;
        return FlowKt.m159090V(null, null, this);
    }
}
