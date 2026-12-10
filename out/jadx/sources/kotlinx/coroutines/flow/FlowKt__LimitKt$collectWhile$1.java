package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 176)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__LimitKt", m151441f = "Limit.kt", m151442l = {133}, m151443m = "collectWhile")
final class FlowKt__LimitKt$collectWhile$1<T> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f181536l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f181537m;

    /* JADX INFO: renamed from: n */
    int f181538n;

    FlowKt__LimitKt$collectWhile$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181537m = obj;
        this.f181538n |= Integer.MIN_VALUE;
        return FlowKt__LimitKt.m159176b(null, null, this);
    }
}
