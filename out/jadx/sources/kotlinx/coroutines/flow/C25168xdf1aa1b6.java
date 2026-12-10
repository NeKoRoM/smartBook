package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@¢\u0006\u0002\u0010\u0005¨\u0006\u0006¸\u0006\u0000"}, m150671d2 = {"kotlinx/coroutines/flow/FlowKt__LimitKt$collectWhile$collector$1", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class C25168xdf1aa1b6 implements FlowCollector<Object> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Function3 f181595b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ FlowCollector f181596c;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1", m151441f = "Limit.kt", m151442l = {131}, m151443m = "emit")
    public static final class AnonymousClass1 extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        Object f181597l;

        /* JADX INFO: renamed from: m */
        /* synthetic */ Object f181598m;

        /* JADX INFO: renamed from: n */
        int f181599n;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f181598m = obj;
            this.f181599n |= Integer.MIN_VALUE;
            return C25168xdf1aa1b6.this.emit(null, this);
        }
    }

    public C25168xdf1aa1b6(Function3 function3, FlowCollector flowCollector) {
        this.f181595b = function3;
        this.f181596c = flowCollector;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    public Object emit(Object obj, Continuation continuation) {
        AnonymousClass1 anonymousClass1;
        C25168xdf1aa1b6 c25168xdf1aa1b6;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i3 = anonymousClass1.f181599n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.f181599n = i3 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objInvoke = anonymousClass1.f181598m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = anonymousClass1.f181599n;
        if (i4 == 0) {
            ResultKt.m150695b(objInvoke);
            Function3 function3 = this.f181595b;
            FlowCollector flowCollector = this.f181596c;
            anonymousClass1.f181597l = this;
            anonymousClass1.f181599n = 1;
            InlineMarker.m151732c(6);
            objInvoke = function3.invoke(flowCollector, obj, anonymousClass1);
            InlineMarker.m151732c(7);
            if (objInvoke == objF) {
                return objF;
            }
            c25168xdf1aa1b6 = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c25168xdf1aa1b6 = (C25168xdf1aa1b6) anonymousClass1.f181597l;
            ResultKt.m150695b(objInvoke);
        }
        if (((Boolean) objInvoke).booleanValue()) {
            return Unit.f175455a;
        }
        throw new AbortFlowException(c25168xdf1aa1b6);
    }
}
