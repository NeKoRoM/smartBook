package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
final class FlowKt__EmittersKt$onEmpty$1$1<T> implements FlowCollector {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Ref.BooleanRef f181472b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ FlowCollector f181473c;

    FlowKt__EmittersKt$onEmpty$1$1(Ref.BooleanRef booleanRef, FlowCollector flowCollector) {
        this.f181472b = booleanRef;
        this.f181473c = flowCollector;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        FlowKt__EmittersKt$onEmpty$1$1$emit$1 flowKt__EmittersKt$onEmpty$1$1$emit$1;
        if (continuation instanceof FlowKt__EmittersKt$onEmpty$1$1$emit$1) {
            flowKt__EmittersKt$onEmpty$1$1$emit$1 = (FlowKt__EmittersKt$onEmpty$1$1$emit$1) continuation;
            int i3 = flowKt__EmittersKt$onEmpty$1$1$emit$1.f181476n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                flowKt__EmittersKt$onEmpty$1$1$emit$1.f181476n = i3 - Integer.MIN_VALUE;
            } else {
                flowKt__EmittersKt$onEmpty$1$1$emit$1 = new FlowKt__EmittersKt$onEmpty$1$1$emit$1(this, continuation);
            }
        } else {
            flowKt__EmittersKt$onEmpty$1$1$emit$1 = new FlowKt__EmittersKt$onEmpty$1$1$emit$1(this, continuation);
        }
        Object obj2 = flowKt__EmittersKt$onEmpty$1$1$emit$1.f181474l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = flowKt__EmittersKt$onEmpty$1$1$emit$1.f181476n;
        if (i4 == 0) {
            ResultKt.m150695b(obj2);
            this.f181472b.f175962b = false;
            FlowCollector flowCollector = this.f181473c;
            flowKt__EmittersKt$onEmpty$1$1$emit$1.f181476n = 1;
            if (flowCollector.emit(obj, flowKt__EmittersKt$onEmpty$1$1$emit$1) == objF) {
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
