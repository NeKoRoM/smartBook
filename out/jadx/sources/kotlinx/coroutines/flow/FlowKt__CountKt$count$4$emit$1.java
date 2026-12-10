package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__CountKt$count$4", m151441f = "Count.kt", m151442l = {26}, m151443m = "emit")
final class FlowKt__CountKt$count$4$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f181391l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f181392m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ FlowKt__CountKt$count$4 f181393n;

    /* JADX INFO: renamed from: o */
    int f181394o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowKt__CountKt$count$4$emit$1(FlowKt__CountKt$count$4 flowKt__CountKt$count$4, Continuation continuation) {
        super(continuation);
        this.f181393n = flowKt__CountKt$count$4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181392m = obj;
        this.f181394o |= Integer.MIN_VALUE;
        return this.f181393n.emit(null, this);
    }
}
