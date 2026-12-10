package kotlinx.coroutines.flow;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
final class FlowKt__TransformKt$chunked$2$1<T> implements FlowCollector {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Ref.ObjectRef f181739b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ int f181740c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ FlowCollector f181741d;

    FlowKt__TransformKt$chunked$2$1(Ref.ObjectRef objectRef, int i3, FlowCollector flowCollector) {
        this.f181739b = objectRef;
        this.f181740c = i3;
        this.f181741d = flowCollector;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        FlowKt__TransformKt$chunked$2$1$emit$1 flowKt__TransformKt$chunked$2$1$emit$1;
        FlowKt__TransformKt$chunked$2$1<T> flowKt__TransformKt$chunked$2$1;
        if (continuation instanceof FlowKt__TransformKt$chunked$2$1$emit$1) {
            flowKt__TransformKt$chunked$2$1$emit$1 = (FlowKt__TransformKt$chunked$2$1$emit$1) continuation;
            int i3 = flowKt__TransformKt$chunked$2$1$emit$1.f181745o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                flowKt__TransformKt$chunked$2$1$emit$1.f181745o = i3 - Integer.MIN_VALUE;
            } else {
                flowKt__TransformKt$chunked$2$1$emit$1 = new FlowKt__TransformKt$chunked$2$1$emit$1(this, continuation);
            }
        } else {
            flowKt__TransformKt$chunked$2$1$emit$1 = new FlowKt__TransformKt$chunked$2$1$emit$1(this, continuation);
        }
        Object obj2 = flowKt__TransformKt$chunked$2$1$emit$1.f181743m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = flowKt__TransformKt$chunked$2$1$emit$1.f181745o;
        if (i4 == 0) {
            ResultKt.m150695b(obj2);
            ArrayList arrayList = (ArrayList) this.f181739b.f175969b;
            if (arrayList == null) {
                arrayList = new ArrayList(this.f181740c);
                this.f181739b.f175969b = arrayList;
            }
            arrayList.add(obj);
            if (arrayList.size() == this.f181740c) {
                FlowCollector flowCollector = this.f181741d;
                flowKt__TransformKt$chunked$2$1$emit$1.f181742l = this;
                flowKt__TransformKt$chunked$2$1$emit$1.f181745o = 1;
                if (flowCollector.emit(arrayList, flowKt__TransformKt$chunked$2$1$emit$1) == objF) {
                    return objF;
                }
                flowKt__TransformKt$chunked$2$1 = this;
            }
            return Unit.f175455a;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        flowKt__TransformKt$chunked$2$1 = (FlowKt__TransformKt$chunked$2$1) flowKt__TransformKt$chunked$2$1$emit$1.f181742l;
        ResultKt.m150695b(obj2);
        flowKt__TransformKt$chunked$2$1.f181739b.f175969b = null;
        return Unit.f175455a;
    }
}
