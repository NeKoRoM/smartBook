package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
final class FlowKt__ErrorsKt$catchImpl$2<T> implements FlowCollector {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ FlowCollector f181514b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Ref.ObjectRef f181515c;

    FlowKt__ErrorsKt$catchImpl$2(FlowCollector flowCollector, Ref.ObjectRef objectRef) {
        this.f181514b = flowCollector;
        this.f181515c = objectRef;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) throws Throwable {
        FlowKt__ErrorsKt$catchImpl$2$emit$1 flowKt__ErrorsKt$catchImpl$2$emit$1;
        FlowKt__ErrorsKt$catchImpl$2<T> flowKt__ErrorsKt$catchImpl$2;
        if (continuation instanceof FlowKt__ErrorsKt$catchImpl$2$emit$1) {
            flowKt__ErrorsKt$catchImpl$2$emit$1 = (FlowKt__ErrorsKt$catchImpl$2$emit$1) continuation;
            int i3 = flowKt__ErrorsKt$catchImpl$2$emit$1.f181519o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                flowKt__ErrorsKt$catchImpl$2$emit$1.f181519o = i3 - Integer.MIN_VALUE;
            } else {
                flowKt__ErrorsKt$catchImpl$2$emit$1 = new FlowKt__ErrorsKt$catchImpl$2$emit$1(this, continuation);
            }
        } else {
            flowKt__ErrorsKt$catchImpl$2$emit$1 = new FlowKt__ErrorsKt$catchImpl$2$emit$1(this, continuation);
        }
        Object obj2 = flowKt__ErrorsKt$catchImpl$2$emit$1.f181517m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = flowKt__ErrorsKt$catchImpl$2$emit$1.f181519o;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            flowKt__ErrorsKt$catchImpl$2 = (FlowKt__ErrorsKt$catchImpl$2) flowKt__ErrorsKt$catchImpl$2$emit$1.f181516l;
            try {
                ResultKt.m150695b(obj2);
                return Unit.f175455a;
            } catch (Throwable th) {
                th = th;
                flowKt__ErrorsKt$catchImpl$2.f181515c.f175969b = th;
                throw th;
            }
        }
        ResultKt.m150695b(obj2);
        try {
            FlowCollector flowCollector = this.f181514b;
            flowKt__ErrorsKt$catchImpl$2$emit$1.f181516l = this;
            flowKt__ErrorsKt$catchImpl$2$emit$1.f181519o = 1;
            if (flowCollector.emit(obj, flowKt__ErrorsKt$catchImpl$2$emit$1) == objF) {
                return objF;
            }
            return Unit.f175455a;
        } catch (Throwable th2) {
            th = th2;
            flowKt__ErrorsKt$catchImpl$2 = this;
            flowKt__ErrorsKt$catchImpl$2.f181515c.f175969b = th;
            throw th;
        }
    }
}
