package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
final class FlowKt__TransformKt$runningFold$1$1<T> implements FlowCollector {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Ref.ObjectRef f181830b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Function3 f181831c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ FlowCollector f181832d;

    FlowKt__TransformKt$runningFold$1$1(Ref.ObjectRef objectRef, Function3 function3, FlowCollector flowCollector) {
        this.f181830b = objectRef;
        this.f181831c = function3;
        this.f181832d = flowCollector;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        FlowKt__TransformKt$runningFold$1$1$emit$1 flowKt__TransformKt$runningFold$1$1$emit$1;
        FlowKt__TransformKt$runningFold$1$1<T> flowKt__TransformKt$runningFold$1$1;
        Ref.ObjectRef objectRef;
        if (continuation instanceof FlowKt__TransformKt$runningFold$1$1$emit$1) {
            flowKt__TransformKt$runningFold$1$1$emit$1 = (FlowKt__TransformKt$runningFold$1$1$emit$1) continuation;
            int i3 = flowKt__TransformKt$runningFold$1$1$emit$1.f181837p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                flowKt__TransformKt$runningFold$1$1$emit$1.f181837p = i3 - Integer.MIN_VALUE;
            } else {
                flowKt__TransformKt$runningFold$1$1$emit$1 = new FlowKt__TransformKt$runningFold$1$1$emit$1(this, continuation);
            }
        } else {
            flowKt__TransformKt$runningFold$1$1$emit$1 = new FlowKt__TransformKt$runningFold$1$1$emit$1(this, continuation);
        }
        Object obj2 = flowKt__TransformKt$runningFold$1$1$emit$1.f181835n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = flowKt__TransformKt$runningFold$1$1$emit$1.f181837p;
        if (i4 != 0) {
            if (i4 == 1) {
                objectRef = (Ref.ObjectRef) flowKt__TransformKt$runningFold$1$1$emit$1.f181834m;
                flowKt__TransformKt$runningFold$1$1 = (FlowKt__TransformKt$runningFold$1$1) flowKt__TransformKt$runningFold$1$1$emit$1.f181833l;
                ResultKt.m150695b(obj2);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj2);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj2);
        Ref.ObjectRef objectRef2 = this.f181830b;
        Function3 function3 = this.f181831c;
        Object obj3 = objectRef2.f175969b;
        flowKt__TransformKt$runningFold$1$1$emit$1.f181833l = this;
        flowKt__TransformKt$runningFold$1$1$emit$1.f181834m = objectRef2;
        flowKt__TransformKt$runningFold$1$1$emit$1.f181837p = 1;
        Object objInvoke = function3.invoke(obj3, obj, flowKt__TransformKt$runningFold$1$1$emit$1);
        if (objInvoke == objF) {
            return objF;
        }
        flowKt__TransformKt$runningFold$1$1 = this;
        obj2 = objInvoke;
        objectRef = objectRef2;
        objectRef.f175969b = obj2;
        FlowCollector flowCollector = flowKt__TransformKt$runningFold$1$1.f181832d;
        Object obj4 = flowKt__TransformKt$runningFold$1$1.f181830b.f175969b;
        flowKt__TransformKt$runningFold$1$1$emit$1.f181833l = null;
        flowKt__TransformKt$runningFold$1$1$emit$1.f181834m = null;
        flowKt__TransformKt$runningFold$1$1$emit$1.f181837p = 2;
        if (flowCollector.emit(obj4, flowKt__TransformKt$runningFold$1$1$emit$1) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }
}
