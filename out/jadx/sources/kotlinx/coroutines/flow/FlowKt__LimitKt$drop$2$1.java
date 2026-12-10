package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
final class FlowKt__LimitKt$drop$2$1<T> implements FlowCollector {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Ref.IntRef f181546b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ int f181547c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ FlowCollector f181548d;

    FlowKt__LimitKt$drop$2$1(Ref.IntRef intRef, int i3, FlowCollector flowCollector) {
        this.f181546b = intRef;
        this.f181547c = i3;
        this.f181548d = flowCollector;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        FlowKt__LimitKt$drop$2$1$emit$1 flowKt__LimitKt$drop$2$1$emit$1;
        if (continuation instanceof FlowKt__LimitKt$drop$2$1$emit$1) {
            flowKt__LimitKt$drop$2$1$emit$1 = (FlowKt__LimitKt$drop$2$1$emit$1) continuation;
            int i3 = flowKt__LimitKt$drop$2$1$emit$1.f181551n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                flowKt__LimitKt$drop$2$1$emit$1.f181551n = i3 - Integer.MIN_VALUE;
            } else {
                flowKt__LimitKt$drop$2$1$emit$1 = new FlowKt__LimitKt$drop$2$1$emit$1(this, continuation);
            }
        } else {
            flowKt__LimitKt$drop$2$1$emit$1 = new FlowKt__LimitKt$drop$2$1$emit$1(this, continuation);
        }
        Object obj2 = flowKt__LimitKt$drop$2$1$emit$1.f181549l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = flowKt__LimitKt$drop$2$1$emit$1.f181551n;
        if (i4 == 0) {
            ResultKt.m150695b(obj2);
            Ref.IntRef intRef = this.f181546b;
            int i5 = intRef.f175967b;
            if (i5 < this.f181547c) {
                intRef.f175967b = i5 + 1;
                return Unit.f175455a;
            }
            FlowCollector flowCollector = this.f181548d;
            flowKt__LimitKt$drop$2$1$emit$1.f181551n = 1;
            if (flowCollector.emit(obj, flowKt__LimitKt$drop$2$1$emit$1) == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj2);
        }
        return Unit.f175455a;
    }
}
