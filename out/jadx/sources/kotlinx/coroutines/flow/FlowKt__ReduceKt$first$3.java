package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", m151441f = "Reduce.kt", m151442l = {179}, m151443m = "first")
final class FlowKt__ReduceKt$first$3<T> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f181656l;

    /* JADX INFO: renamed from: m */
    Object f181657m;

    /* JADX INFO: renamed from: n */
    Object f181658n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f181659o;

    /* JADX INFO: renamed from: p */
    int f181660p;

    FlowKt__ReduceKt$first$3(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181659o = obj;
        this.f181660p |= Integer.MIN_VALUE;
        return FlowKt.m159070B(null, null, this);
    }
}
