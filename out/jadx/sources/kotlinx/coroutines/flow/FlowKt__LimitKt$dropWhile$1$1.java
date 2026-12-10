package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
final class FlowKt__LimitKt$dropWhile$1$1<T> implements FlowCollector {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Ref.BooleanRef f181554b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ FlowCollector f181555c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ Function2 f181556d;

    FlowKt__LimitKt$dropWhile$1$1(Ref.BooleanRef booleanRef, FlowCollector flowCollector, Function2 function2) {
        this.f181554b = booleanRef;
        this.f181555c = flowCollector;
        this.f181556d = function2;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0074  */
    /* JADX WARN: Code duplicated, block: B:33:0x0087 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x008b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        FlowKt__LimitKt$dropWhile$1$1$emit$1 flowKt__LimitKt$dropWhile$1$1$emit$1;
        FlowKt__LimitKt$dropWhile$1$1<T> flowKt__LimitKt$dropWhile$1$1;
        FlowCollector flowCollector;
        if (continuation instanceof FlowKt__LimitKt$dropWhile$1$1$emit$1) {
            flowKt__LimitKt$dropWhile$1$1$emit$1 = (FlowKt__LimitKt$dropWhile$1$1$emit$1) continuation;
            int i3 = flowKt__LimitKt$dropWhile$1$1$emit$1.f181561p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                flowKt__LimitKt$dropWhile$1$1$emit$1.f181561p = i3 - Integer.MIN_VALUE;
            } else {
                flowKt__LimitKt$dropWhile$1$1$emit$1 = new FlowKt__LimitKt$dropWhile$1$1$emit$1(this, continuation);
            }
        } else {
            flowKt__LimitKt$dropWhile$1$1$emit$1 = new FlowKt__LimitKt$dropWhile$1$1$emit$1(this, continuation);
        }
        Object objInvoke = flowKt__LimitKt$dropWhile$1$1$emit$1.f181559n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = flowKt__LimitKt$dropWhile$1$1$emit$1.f181561p;
        if (i4 == 0) {
            ResultKt.m150695b(objInvoke);
            if (this.f181554b.f175962b) {
                FlowCollector flowCollector2 = this.f181555c;
                flowKt__LimitKt$dropWhile$1$1$emit$1.f181561p = 1;
                if (flowCollector2.emit(obj, flowKt__LimitKt$dropWhile$1$1$emit$1) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            }
            Function2 function2 = this.f181556d;
            flowKt__LimitKt$dropWhile$1$1$emit$1.f181557l = this;
            flowKt__LimitKt$dropWhile$1$1$emit$1.f181558m = obj;
            flowKt__LimitKt$dropWhile$1$1$emit$1.f181561p = 2;
            objInvoke = function2.invoke(obj, flowKt__LimitKt$dropWhile$1$1$emit$1);
            if (objInvoke == objF) {
                return objF;
            }
            flowKt__LimitKt$dropWhile$1$1 = this;
            if (!((Boolean) objInvoke).booleanValue()) {
                return Unit.f175455a;
            }
            flowKt__LimitKt$dropWhile$1$1.f181554b.f175962b = true;
            flowCollector = flowKt__LimitKt$dropWhile$1$1.f181555c;
            flowKt__LimitKt$dropWhile$1$1$emit$1.f181557l = null;
            flowKt__LimitKt$dropWhile$1$1$emit$1.f181558m = null;
            flowKt__LimitKt$dropWhile$1$1$emit$1.f181561p = 3;
            if (flowCollector.emit(obj, flowKt__LimitKt$dropWhile$1$1$emit$1) == objF) {
                return objF;
            }
        } else {
            if (i4 == 1) {
                ResultKt.m150695b(objInvoke);
                return Unit.f175455a;
            }
            if (i4 == 2) {
                obj = flowKt__LimitKt$dropWhile$1$1$emit$1.f181558m;
                flowKt__LimitKt$dropWhile$1$1 = (FlowKt__LimitKt$dropWhile$1$1) flowKt__LimitKt$dropWhile$1$1$emit$1.f181557l;
                ResultKt.m150695b(objInvoke);
                if (!((Boolean) objInvoke).booleanValue()) {
                    return Unit.f175455a;
                }
                flowKt__LimitKt$dropWhile$1$1.f181554b.f175962b = true;
                flowCollector = flowKt__LimitKt$dropWhile$1$1.f181555c;
                flowKt__LimitKt$dropWhile$1$1$emit$1.f181557l = null;
                flowKt__LimitKt$dropWhile$1$1$emit$1.f181558m = null;
                flowKt__LimitKt$dropWhile$1$1$emit$1.f181561p = 3;
                if (flowCollector.emit(obj, flowKt__LimitKt$dropWhile$1$1$emit$1) == objF) {
                    return objF;
                }
            } else {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objInvoke);
            }
        }
        return Unit.f175455a;
    }
}
