package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__CountKt", m151441f = "Count.kt", m151442l = {13}, m151443m = "count")
final class FlowKt__CountKt$count$1<T> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f181382l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f181383m;

    /* JADX INFO: renamed from: n */
    int f181384n;

    FlowKt__CountKt$count$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181383m = obj;
        this.f181384n |= Integer.MIN_VALUE;
        return FlowKt.m159115p(null, this);
    }
}
