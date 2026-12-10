package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 176)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__LimitKt$collectWhile$collector$1", m151441f = "Limit.kt", m151442l = {127}, m151443m = "emit")
public final class FlowKt__LimitKt$collectWhile$collector$1$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f181540l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f181541m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ FlowKt__LimitKt$collectWhile$collector$1 f181542n;

    /* JADX INFO: renamed from: o */
    int f181543o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__LimitKt$collectWhile$collector$1$emit$1(FlowKt__LimitKt$collectWhile$collector$1 flowKt__LimitKt$collectWhile$collector$1, Continuation continuation) {
        super(continuation);
        this.f181542n = flowKt__LimitKt$collectWhile$collector$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181541m = obj;
        this.f181543o |= Integer.MIN_VALUE;
        return this.f181542n.emit(null, this);
    }
}
