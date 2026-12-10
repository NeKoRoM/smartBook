package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
final class FlowKt__CountKt$count$4<T> implements FlowCollector {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Function2 f181389b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Ref.IntRef f181390c;

    FlowKt__CountKt$count$4(Function2 function2, Ref.IntRef intRef) {
        this.f181389b = function2;
        this.f181390c = intRef;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        FlowKt__CountKt$count$4$emit$1 flowKt__CountKt$count$4$emit$1;
        FlowKt__CountKt$count$4<T> flowKt__CountKt$count$4;
        if (continuation instanceof FlowKt__CountKt$count$4$emit$1) {
            flowKt__CountKt$count$4$emit$1 = (FlowKt__CountKt$count$4$emit$1) continuation;
            int i3 = flowKt__CountKt$count$4$emit$1.f181394o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                flowKt__CountKt$count$4$emit$1.f181394o = i3 - Integer.MIN_VALUE;
            } else {
                flowKt__CountKt$count$4$emit$1 = new FlowKt__CountKt$count$4$emit$1(this, continuation);
            }
        } else {
            flowKt__CountKt$count$4$emit$1 = new FlowKt__CountKt$count$4$emit$1(this, continuation);
        }
        Object objInvoke = flowKt__CountKt$count$4$emit$1.f181392m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = flowKt__CountKt$count$4$emit$1.f181394o;
        if (i4 == 0) {
            ResultKt.m150695b(objInvoke);
            Function2 function2 = this.f181389b;
            flowKt__CountKt$count$4$emit$1.f181391l = this;
            flowKt__CountKt$count$4$emit$1.f181394o = 1;
            objInvoke = function2.invoke(obj, flowKt__CountKt$count$4$emit$1);
            if (objInvoke == objF) {
                return objF;
            }
            flowKt__CountKt$count$4 = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            flowKt__CountKt$count$4 = (FlowKt__CountKt$count$4) flowKt__CountKt$count$4$emit$1.f181391l;
            ResultKt.m150695b(objInvoke);
        }
        if (((Boolean) objInvoke).booleanValue()) {
            flowKt__CountKt$count$4.f181390c.f175967b++;
        }
        return Unit.f175455a;
    }
}
