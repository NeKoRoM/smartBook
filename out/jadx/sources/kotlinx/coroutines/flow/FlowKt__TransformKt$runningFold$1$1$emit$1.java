package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$1$1", m151441f = "Transform.kt", m151442l = {105, 106}, m151443m = "emit")
final class FlowKt__TransformKt$runningFold$1$1$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f181833l;

    /* JADX INFO: renamed from: m */
    Object f181834m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f181835n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ FlowKt__TransformKt$runningFold$1$1 f181836o;

    /* JADX INFO: renamed from: p */
    int f181837p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowKt__TransformKt$runningFold$1$1$emit$1(FlowKt__TransformKt$runningFold$1$1 flowKt__TransformKt$runningFold$1$1, Continuation continuation) {
        super(continuation);
        this.f181836o = flowKt__TransformKt$runningFold$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181835n = obj;
        this.f181837p |= Integer.MIN_VALUE;
        return this.f181836o.emit(null, this);
    }
}
