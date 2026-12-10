package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
final class FlowKt__MergeKt$flattenConcat$1$1<T> implements FlowCollector {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ FlowCollector f181623b;

    FlowKt__MergeKt$flattenConcat$1$1(FlowCollector flowCollector) {
        this.f181623b = flowCollector;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object emit(Flow flow, Continuation continuation) {
        FlowKt__MergeKt$flattenConcat$1$1$emit$1 flowKt__MergeKt$flattenConcat$1$1$emit$1;
        if (continuation instanceof FlowKt__MergeKt$flattenConcat$1$1$emit$1) {
            flowKt__MergeKt$flattenConcat$1$1$emit$1 = (FlowKt__MergeKt$flattenConcat$1$1$emit$1) continuation;
            int i3 = flowKt__MergeKt$flattenConcat$1$1$emit$1.f181626n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                flowKt__MergeKt$flattenConcat$1$1$emit$1.f181626n = i3 - Integer.MIN_VALUE;
            } else {
                flowKt__MergeKt$flattenConcat$1$1$emit$1 = new FlowKt__MergeKt$flattenConcat$1$1$emit$1(this, continuation);
            }
        } else {
            flowKt__MergeKt$flattenConcat$1$1$emit$1 = new FlowKt__MergeKt$flattenConcat$1$1$emit$1(this, continuation);
        }
        Object obj = flowKt__MergeKt$flattenConcat$1$1$emit$1.f181624l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = flowKt__MergeKt$flattenConcat$1$1$emit$1.f181626n;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            FlowCollector flowCollector = this.f181623b;
            flowKt__MergeKt$flattenConcat$1$1$emit$1.f181626n = 1;
            if (FlowKt.m159123x(flowCollector, flow, flowKt__MergeKt$flattenConcat$1$1$emit$1) == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
