package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@¢\u0006\u0002\u0010\u0005¨\u0006\u0006¸\u0006\u0000"}, m150671d2 = {"kotlinx/coroutines/flow/FlowKt__LimitKt$collectWhile$collector$1", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FlowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1 implements FlowCollector<Object> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Function2 f181584b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ FlowCollector f181585c;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1$1 */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1", m151441f = "Limit.kt", m151442l = {131, 132}, m151443m = "emit")
    public static final class C251671 extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        Object f181586l;

        /* JADX INFO: renamed from: m */
        /* synthetic */ Object f181587m;

        /* JADX INFO: renamed from: n */
        int f181588n;

        /* JADX INFO: renamed from: p */
        Object f181590p;

        public C251671(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f181587m = obj;
            this.f181588n |= Integer.MIN_VALUE;
            return FlowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1.this.emit(null, this);
        }
    }

    public FlowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1(Function2 function2, FlowCollector flowCollector) {
        this.f181584b = function2;
        this.f181585c = flowCollector;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0081  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    public Object emit(Object obj, Continuation continuation) {
        C251671 c251671;
        Object obj2;
        Object obj3;
        FlowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1 flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1;
        if (continuation instanceof C251671) {
            c251671 = (C251671) continuation;
            int i3 = c251671.f181588n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c251671.f181588n = i3 - Integer.MIN_VALUE;
            } else {
                c251671 = new C251671(continuation);
            }
        } else {
            c251671 = new C251671(continuation);
        }
        Object obj4 = c251671.f181587m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c251671.f181588n;
        boolean z2 = true;
        if (i4 != 0) {
            if (i4 == 1) {
                Object obj5 = c251671.f181590p;
                FlowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1 flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$2 = (FlowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1) c251671.f181586l;
                ResultKt.m150695b(obj4);
                obj3 = obj5;
                flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1 = flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$2;
                obj2 = obj4;
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1 = (FlowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1) c251671.f181586l;
                ResultKt.m150695b(obj4);
            }
            if (z2) {
                return Unit.f175455a;
            }
            throw new AbortFlowException(flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1);
        }
        ResultKt.m150695b(obj4);
        Function2 function2 = this.f181584b;
        c251671.f181586l = this;
        c251671.f181590p = obj;
        c251671.f181588n = 1;
        InlineMarker.m151732c(6);
        Object objInvoke = function2.invoke(obj, c251671);
        InlineMarker.m151732c(7);
        if (objInvoke == objF) {
            return objF;
        }
        obj2 = objInvoke;
        obj3 = obj;
        flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1 = this;
        if (((Boolean) obj2).booleanValue()) {
            FlowCollector flowCollector = flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1.f181585c;
            c251671.f181586l = flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1;
            c251671.f181590p = null;
            c251671.f181588n = 2;
            if (flowCollector.emit(obj3, c251671) == objF) {
                return objF;
            }
        } else {
            z2 = false;
        }
        if (z2) {
            return Unit.f175455a;
        }
        throw new AbortFlowException(flowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1);
    }
}
