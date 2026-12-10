package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__ReduceKt$reduce$2", m151441f = "Reduce.kt", m151442l = {21}, m151443m = "emit")
final class FlowKt__ReduceKt$reduce$2$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f181699l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f181700m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ FlowKt__ReduceKt$reduce$2 f181701n;

    /* JADX INFO: renamed from: o */
    int f181702o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowKt__ReduceKt$reduce$2$emit$1(FlowKt__ReduceKt$reduce$2 flowKt__ReduceKt$reduce$2, Continuation continuation) {
        super(continuation);
        this.f181701n = flowKt__ReduceKt$reduce$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181700m = obj;
        this.f181702o |= Integer.MIN_VALUE;
        return this.f181701n.emit(null, this);
    }
}
