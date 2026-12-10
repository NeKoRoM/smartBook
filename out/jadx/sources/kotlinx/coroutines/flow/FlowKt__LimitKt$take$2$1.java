package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
final class FlowKt__LimitKt$take$2$1<T> implements FlowCollector {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Ref.IntRef f181571b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ int f181572c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ FlowCollector f181573d;

    /* JADX INFO: renamed from: f */
    final /* synthetic */ Object f181574f;

    FlowKt__LimitKt$take$2$1(Ref.IntRef intRef, int i3, FlowCollector flowCollector, Object obj) {
        this.f181571b = intRef;
        this.f181572c = i3;
        this.f181573d = flowCollector;
        this.f181574f = obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        FlowKt__LimitKt$take$2$1$emit$1 flowKt__LimitKt$take$2$1$emit$1;
        if (continuation instanceof FlowKt__LimitKt$take$2$1$emit$1) {
            flowKt__LimitKt$take$2$1$emit$1 = (FlowKt__LimitKt$take$2$1$emit$1) continuation;
            int i3 = flowKt__LimitKt$take$2$1$emit$1.f181577n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                flowKt__LimitKt$take$2$1$emit$1.f181577n = i3 - Integer.MIN_VALUE;
            } else {
                flowKt__LimitKt$take$2$1$emit$1 = new FlowKt__LimitKt$take$2$1$emit$1(this, continuation);
            }
        } else {
            flowKt__LimitKt$take$2$1$emit$1 = new FlowKt__LimitKt$take$2$1$emit$1(this, continuation);
        }
        Object obj2 = flowKt__LimitKt$take$2$1$emit$1.f181575l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = flowKt__LimitKt$take$2$1$emit$1.f181577n;
        if (i4 != 0) {
            if (i4 == 1) {
                ResultKt.m150695b(obj2);
                return Unit.f175455a;
            }
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj2);
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj2);
        Ref.IntRef intRef = this.f181571b;
        int i5 = intRef.f175967b + 1;
        intRef.f175967b = i5;
        if (i5 < this.f181572c) {
            FlowCollector flowCollector = this.f181573d;
            flowKt__LimitKt$take$2$1$emit$1.f181577n = 1;
            if (flowCollector.emit(obj, flowKt__LimitKt$take$2$1$emit$1) == objF) {
                return objF;
            }
            return Unit.f175455a;
        }
        FlowCollector flowCollector2 = this.f181573d;
        Object obj3 = this.f181574f;
        flowKt__LimitKt$take$2$1$emit$1.f181577n = 2;
        if (FlowKt__LimitKt.m159179e(flowCollector2, obj, obj3, flowKt__LimitKt$take$2$1$emit$1) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }
}
