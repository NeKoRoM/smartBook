package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 176)
public final class FlowKt__ReduceKt$fold$2<T> implements FlowCollector {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Ref.ObjectRef f181680b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Function3 f181681c;

    public FlowKt__ReduceKt$fold$2(Ref.ObjectRef objectRef, Function3 function3) {
        this.f181680b = objectRef;
        this.f181681c = function3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        FlowKt__ReduceKt$fold$2$emit$1 flowKt__ReduceKt$fold$2$emit$1;
        Ref.ObjectRef objectRef;
        if (continuation instanceof FlowKt__ReduceKt$fold$2$emit$1) {
            flowKt__ReduceKt$fold$2$emit$1 = (FlowKt__ReduceKt$fold$2$emit$1) continuation;
            int i3 = flowKt__ReduceKt$fold$2$emit$1.f181685o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$fold$2$emit$1.f181685o = i3 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$fold$2$emit$1 = new FlowKt__ReduceKt$fold$2$emit$1(this, continuation);
            }
        } else {
            flowKt__ReduceKt$fold$2$emit$1 = new FlowKt__ReduceKt$fold$2$emit$1(this, continuation);
        }
        Object obj2 = flowKt__ReduceKt$fold$2$emit$1.f181683m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = flowKt__ReduceKt$fold$2$emit$1.f181685o;
        if (i4 == 0) {
            ResultKt.m150695b(obj2);
            Ref.ObjectRef objectRef2 = this.f181680b;
            Function3 function3 = this.f181681c;
            Object obj3 = objectRef2.f175969b;
            flowKt__ReduceKt$fold$2$emit$1.f181682l = objectRef2;
            flowKt__ReduceKt$fold$2$emit$1.f181685o = 1;
            Object objInvoke = function3.invoke(obj3, obj, flowKt__ReduceKt$fold$2$emit$1);
            if (objInvoke == objF) {
                return objF;
            }
            obj2 = objInvoke;
            objectRef = objectRef2;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) flowKt__ReduceKt$fold$2$emit$1.f181682l;
            ResultKt.m150695b(obj2);
        }
        objectRef.f175969b = obj2;
        return Unit.f175455a;
    }
}
