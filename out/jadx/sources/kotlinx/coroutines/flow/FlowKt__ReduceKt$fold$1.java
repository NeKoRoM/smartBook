package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 176)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", m151441f = "Reduce.kt", m151442l = {40}, m151443m = "fold")
final class FlowKt__ReduceKt$fold$1<T, R> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f181677l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f181678m;

    /* JADX INFO: renamed from: n */
    int f181679n;

    FlowKt__ReduceKt$fold$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181678m = obj;
        this.f181679n |= Integer.MIN_VALUE;
        return FlowKt__ReduceKt.m159195e(null, null, null, this);
    }
}
