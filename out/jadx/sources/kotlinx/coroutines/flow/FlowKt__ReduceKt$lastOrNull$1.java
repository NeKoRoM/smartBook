package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", m151441f = "Reduce.kt", m151442l = {163}, m151443m = "lastOrNull")
final class FlowKt__ReduceKt$lastOrNull$1<T> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f181690l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f181691m;

    /* JADX INFO: renamed from: n */
    int f181692n;

    FlowKt__ReduceKt$lastOrNull$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181691m = obj;
        this.f181692n |= Integer.MIN_VALUE;
        return FlowKt.m159079K(null, this);
    }
}
