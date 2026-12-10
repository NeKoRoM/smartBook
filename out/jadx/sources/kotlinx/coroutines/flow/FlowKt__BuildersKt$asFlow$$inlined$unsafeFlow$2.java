package kotlinx.coroutines.flow;

import com.json.InterfaceC13347c3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@¢\u0006\u0002\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, m150671d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$2 implements Flow<Object> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Function1 f181298b;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$2$1 */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$2", m151441f = "Builders.kt", m151442l = {InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR, InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR}, m151443m = "collect")
    public static final class C251471 extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        /* synthetic */ Object f181299l;

        /* JADX INFO: renamed from: m */
        int f181300m;

        /* JADX INFO: renamed from: o */
        Object f181302o;

        public C251471(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f181299l = obj;
            this.f181300m |= Integer.MIN_VALUE;
            return FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$2.this.collect(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.Flow
    public Object collect(FlowCollector flowCollector, Continuation continuation) {
        C251471 c251471;
        if (continuation instanceof C251471) {
            c251471 = (C251471) continuation;
            int i3 = c251471.f181300m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c251471.f181300m = i3 - Integer.MIN_VALUE;
            } else {
                c251471 = new C251471(continuation);
            }
        } else {
            c251471 = new C251471(continuation);
        }
        Object objInvoke = c251471.f181299l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c251471.f181300m;
        if (i4 != 0) {
            if (i4 == 1) {
                flowCollector = (FlowCollector) c251471.f181302o;
                ResultKt.m150695b(objInvoke);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objInvoke);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(objInvoke);
        Function1 function1 = this.f181298b;
        c251471.f181302o = flowCollector;
        c251471.f181300m = 1;
        InlineMarker.m151732c(6);
        objInvoke = function1.invoke(c251471);
        InlineMarker.m151732c(7);
        if (objInvoke == objF) {
            return objF;
        }
        c251471.f181302o = null;
        c251471.f181300m = 2;
        if (flowCollector.emit(objInvoke, c251471) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }
}
