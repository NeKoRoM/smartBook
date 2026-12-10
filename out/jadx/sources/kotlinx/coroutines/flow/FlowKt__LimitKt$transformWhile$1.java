package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import kotlinx.coroutines.flow.internal.FlowExceptions_commonKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\n"}, m150671d2 = {"<anonymous>", "", "R", "Lkotlinx/coroutines/flow/FlowCollector;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__LimitKt$transformWhile$1", m151441f = "Limit.kt", m151442l = {149}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class FlowKt__LimitKt$transformWhile$1 extends SuspendLambda implements Function2<FlowCollector<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f181591l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f181592m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Flow f181593n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function3 f181594o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowKt__LimitKt$transformWhile$1(Flow flow, Function3 function3, Continuation continuation) {
        super(2, continuation);
        this.f181593n = flow;
        this.f181594o = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FlowKt__LimitKt$transformWhile$1 flowKt__LimitKt$transformWhile$1 = new FlowKt__LimitKt$transformWhile$1(this.f181593n, this.f181594o, continuation);
        flowKt__LimitKt$transformWhile$1.f181592m = obj;
        return flowKt__LimitKt$transformWhile$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector flowCollector, Continuation continuation) {
        return ((FlowKt__LimitKt$transformWhile$1) create(flowCollector, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C25168xdf1aa1b6 c25168xdf1aa1b6;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f181591l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            FlowCollector flowCollector = (FlowCollector) this.f181592m;
            Flow flow = this.f181593n;
            C25168xdf1aa1b6 c25168xdf1aa1b7 = new C25168xdf1aa1b6(this.f181594o, flowCollector);
            try {
                this.f181592m = c25168xdf1aa1b7;
                this.f181591l = 1;
                if (flow.collect(c25168xdf1aa1b7, this) == objF) {
                    return objF;
                }
            } catch (AbortFlowException e3) {
                e = e3;
                c25168xdf1aa1b6 = c25168xdf1aa1b7;
                FlowExceptions_commonKt.m159346a(e, c25168xdf1aa1b6);
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c25168xdf1aa1b6 = (C25168xdf1aa1b6) this.f181592m;
            try {
                ResultKt.m150695b(obj);
            } catch (AbortFlowException e4) {
                e = e4;
                FlowExceptions_commonKt.m159346a(e, c25168xdf1aa1b6);
            }
        }
        return Unit.f175455a;
    }
}
