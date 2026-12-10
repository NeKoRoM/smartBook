package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 176)
public final class FlowKt__EmittersKt$unsafeTransform$1$1<T> implements FlowCollector {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Function3 f181499b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ FlowCollector f181500c;

    public FlowKt__EmittersKt$unsafeTransform$1$1(Function3 function3, FlowCollector flowCollector) {
        this.f181499b = function3;
        this.f181500c = flowCollector;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        FlowKt__EmittersKt$unsafeTransform$1$1$emit$1 flowKt__EmittersKt$unsafeTransform$1$1$emit$1;
        if (continuation instanceof FlowKt__EmittersKt$unsafeTransform$1$1$emit$1) {
            flowKt__EmittersKt$unsafeTransform$1$1$emit$1 = (FlowKt__EmittersKt$unsafeTransform$1$1$emit$1) continuation;
            int i3 = flowKt__EmittersKt$unsafeTransform$1$1$emit$1.f181503n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                flowKt__EmittersKt$unsafeTransform$1$1$emit$1.f181503n = i3 - Integer.MIN_VALUE;
            } else {
                flowKt__EmittersKt$unsafeTransform$1$1$emit$1 = new FlowKt__EmittersKt$unsafeTransform$1$1$emit$1(this, continuation);
            }
        } else {
            flowKt__EmittersKt$unsafeTransform$1$1$emit$1 = new FlowKt__EmittersKt$unsafeTransform$1$1$emit$1(this, continuation);
        }
        Object obj2 = flowKt__EmittersKt$unsafeTransform$1$1$emit$1.f181501l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = flowKt__EmittersKt$unsafeTransform$1$1$emit$1.f181503n;
        if (i4 == 0) {
            ResultKt.m150695b(obj2);
            Function3 function3 = this.f181499b;
            FlowCollector flowCollector = this.f181500c;
            flowKt__EmittersKt$unsafeTransform$1$1$emit$1.f181503n = 1;
            if (function3.invoke(flowCollector, obj, flowKt__EmittersKt$unsafeTransform$1$1$emit$1) == objF) {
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
