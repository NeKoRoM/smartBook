package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.internal.NullSurrogateKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
final class FlowKt__ReduceKt$reduce$2<T> implements FlowCollector {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Ref.ObjectRef f181697b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Function3 f181698c;

    FlowKt__ReduceKt$reduce$2(Ref.ObjectRef objectRef, Function3 function3) {
        this.f181697b = objectRef;
        this.f181698c = function3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        FlowKt__ReduceKt$reduce$2$emit$1 flowKt__ReduceKt$reduce$2$emit$1;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        if (continuation instanceof FlowKt__ReduceKt$reduce$2$emit$1) {
            flowKt__ReduceKt$reduce$2$emit$1 = (FlowKt__ReduceKt$reduce$2$emit$1) continuation;
            int i3 = flowKt__ReduceKt$reduce$2$emit$1.f181702o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$reduce$2$emit$1.f181702o = i3 - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$reduce$2$emit$1 = new FlowKt__ReduceKt$reduce$2$emit$1(this, continuation);
            }
        } else {
            flowKt__ReduceKt$reduce$2$emit$1 = new FlowKt__ReduceKt$reduce$2$emit$1(this, continuation);
        }
        Object obj2 = flowKt__ReduceKt$reduce$2$emit$1.f181700m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = flowKt__ReduceKt$reduce$2$emit$1.f181702o;
        if (i4 == 0) {
            ResultKt.m150695b(obj2);
            objectRef = this.f181697b;
            Object obj3 = objectRef.f175969b;
            if (obj3 != NullSurrogateKt.f182189a) {
                Function3 function3 = this.f181698c;
                flowKt__ReduceKt$reduce$2$emit$1.f181699l = objectRef;
                flowKt__ReduceKt$reduce$2$emit$1.f181702o = 1;
                Object objInvoke = function3.invoke(obj3, obj, flowKt__ReduceKt$reduce$2$emit$1);
                if (objInvoke == objF) {
                    return objF;
                }
                obj2 = objInvoke;
                objectRef2 = objectRef;
            }
            objectRef.f175969b = obj;
            return Unit.f175455a;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        objectRef2 = (Ref.ObjectRef) flowKt__ReduceKt$reduce$2$emit$1.f181699l;
        ResultKt.m150695b(obj2);
        Object obj4 = obj2;
        objectRef = objectRef2;
        obj = obj4;
        objectRef.f175969b = obj;
        return Unit.f175455a;
    }
}
