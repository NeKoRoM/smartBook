package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__CountKt", m151441f = "Count.kt", m151442l = {25}, m151443m = "count")
final class FlowKt__CountKt$count$3<T> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f181386l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f181387m;

    /* JADX INFO: renamed from: n */
    int f181388n;

    FlowKt__CountKt$count$3(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181387m = obj;
        this.f181388n |= Integer.MIN_VALUE;
        return FlowKt.m159116q(null, null, this);
    }
}
