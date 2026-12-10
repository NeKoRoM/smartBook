package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", m151441f = "Reduce.kt", m151442l = {151}, m151443m = "last")
final class FlowKt__ReduceKt$last$1<T> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f181686l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f181687m;

    /* JADX INFO: renamed from: n */
    int f181688n;

    FlowKt__ReduceKt$last$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181687m = obj;
        this.f181688n |= Integer.MIN_VALUE;
        return FlowKt.m159078J(null, this);
    }
}
