package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.internal.NullSurrogateKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
final class FlowKt__TransformKt$runningReduce$1$1<T> implements FlowCollector {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Ref.ObjectRef f181840b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Function3 f181841c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ FlowCollector f181842d;

    FlowKt__TransformKt$runningReduce$1$1(Ref.ObjectRef objectRef, Function3 function3, FlowCollector flowCollector) {
        this.f181840b = objectRef;
        this.f181841c = function3;
        this.f181842d = flowCollector;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0078 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        FlowKt__TransformKt$runningReduce$1$1$emit$1 flowKt__TransformKt$runningReduce$1$1$emit$1;
        Ref.ObjectRef objectRef;
        FlowKt__TransformKt$runningReduce$1$1<T> flowKt__TransformKt$runningReduce$1$1;
        Ref.ObjectRef objectRef2;
        FlowCollector flowCollector;
        Object obj2;
        if (continuation instanceof FlowKt__TransformKt$runningReduce$1$1$emit$1) {
            flowKt__TransformKt$runningReduce$1$1$emit$1 = (FlowKt__TransformKt$runningReduce$1$1$emit$1) continuation;
            int i3 = flowKt__TransformKt$runningReduce$1$1$emit$1.f181847p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                flowKt__TransformKt$runningReduce$1$1$emit$1.f181847p = i3 - Integer.MIN_VALUE;
            } else {
                flowKt__TransformKt$runningReduce$1$1$emit$1 = new FlowKt__TransformKt$runningReduce$1$1$emit$1(this, continuation);
            }
        } else {
            flowKt__TransformKt$runningReduce$1$1$emit$1 = new FlowKt__TransformKt$runningReduce$1$1$emit$1(this, continuation);
        }
        Object obj3 = flowKt__TransformKt$runningReduce$1$1$emit$1.f181845n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = flowKt__TransformKt$runningReduce$1$1$emit$1.f181847p;
        if (i4 != 0) {
            if (i4 == 1) {
                objectRef2 = (Ref.ObjectRef) flowKt__TransformKt$runningReduce$1$1$emit$1.f181844m;
                flowKt__TransformKt$runningReduce$1$1 = (FlowKt__TransformKt$runningReduce$1$1) flowKt__TransformKt$runningReduce$1$1$emit$1.f181843l;
                ResultKt.m150695b(obj3);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj3);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj3);
        objectRef = this.f181840b;
        Object obj4 = objectRef.f175969b;
        if (obj4 == NullSurrogateKt.f182189a) {
            flowKt__TransformKt$runningReduce$1$1 = this;
        } else {
            Function3 function3 = this.f181841c;
            flowKt__TransformKt$runningReduce$1$1$emit$1.f181843l = this;
            flowKt__TransformKt$runningReduce$1$1$emit$1.f181844m = objectRef;
            flowKt__TransformKt$runningReduce$1$1$emit$1.f181847p = 1;
            Object objInvoke = function3.invoke(obj4, obj, flowKt__TransformKt$runningReduce$1$1$emit$1);
            if (objInvoke == objF) {
                return objF;
            }
            flowKt__TransformKt$runningReduce$1$1 = this;
            obj3 = objInvoke;
            objectRef2 = objectRef;
        }
        objectRef.f175969b = obj;
        flowCollector = flowKt__TransformKt$runningReduce$1$1.f181842d;
        obj2 = flowKt__TransformKt$runningReduce$1$1.f181840b.f175969b;
        flowKt__TransformKt$runningReduce$1$1$emit$1.f181843l = null;
        flowKt__TransformKt$runningReduce$1$1$emit$1.f181844m = null;
        flowKt__TransformKt$runningReduce$1$1$emit$1.f181847p = 2;
        if (flowCollector.emit(obj2, flowKt__TransformKt$runningReduce$1$1$emit$1) == objF) {
            return objF;
        }
        return Unit.f175455a;
        Object obj5 = obj3;
        objectRef = objectRef2;
        obj = obj5;
        objectRef.f175969b = obj;
        flowCollector = flowKt__TransformKt$runningReduce$1$1.f181842d;
        obj2 = flowKt__TransformKt$runningReduce$1$1.f181840b.f175969b;
        flowKt__TransformKt$runningReduce$1$1$emit$1.f181843l = null;
        flowKt__TransformKt$runningReduce$1$1$emit$1.f181844m = null;
        flowKt__TransformKt$runningReduce$1$1$emit$1.f181847p = 2;
        if (flowCollector.emit(obj2, flowKt__TransformKt$runningReduce$1$1$emit$1) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }
}
