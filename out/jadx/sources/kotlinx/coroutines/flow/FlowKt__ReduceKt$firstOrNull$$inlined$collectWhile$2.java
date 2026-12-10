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
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@¢\u0006\u0002\u0010\u0005¨\u0006\u0006¸\u0006\u0000"}, m150671d2 = {"kotlinx/coroutines/flow/FlowKt__LimitKt$collectWhile$collector$1", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2 implements FlowCollector<Object> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Function2 f181662b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Ref.ObjectRef f181663c;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2$1 */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2", m151441f = "Reduce.kt", m151442l = {131}, m151443m = "emit")
    public static final class C251721 extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        Object f181664l;

        /* JADX INFO: renamed from: m */
        /* synthetic */ Object f181665m;

        /* JADX INFO: renamed from: n */
        int f181666n;

        /* JADX INFO: renamed from: p */
        Object f181668p;

        public C251721(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f181665m = obj;
            this.f181666n |= Integer.MIN_VALUE;
            return FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2.this.emit(null, this);
        }
    }

    public FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2(Function2 function2, Ref.ObjectRef objectRef) {
        this.f181662b = function2;
        this.f181663c = objectRef;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    public Object emit(Object obj, Continuation continuation) {
        C251721 c251721;
        FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2 flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2;
        if (continuation instanceof C251721) {
            c251721 = (C251721) continuation;
            int i3 = c251721.f181666n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c251721.f181666n = i3 - Integer.MIN_VALUE;
            } else {
                c251721 = new C251721(continuation);
            }
        } else {
            c251721 = new C251721(continuation);
        }
        Object objInvoke = c251721.f181665m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c251721.f181666n;
        if (i4 == 0) {
            ResultKt.m150695b(objInvoke);
            Function2 function2 = this.f181662b;
            c251721.f181664l = this;
            c251721.f181668p = obj;
            c251721.f181666n = 1;
            InlineMarker.m151732c(6);
            objInvoke = function2.invoke(obj, c251721);
            InlineMarker.m151732c(7);
            if (objInvoke == objF) {
                return objF;
            }
            flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2 = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = c251721.f181668p;
            flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2 = (FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2) c251721.f181664l;
            ResultKt.m150695b(objInvoke);
        }
        if (!((Boolean) objInvoke).booleanValue()) {
            return Unit.f175455a;
        }
        flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2.f181663c.f175969b = obj;
        throw new AbortFlowException(flowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2);
    }
}
