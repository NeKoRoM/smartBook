package kotlinx.coroutines.flow;

import com.json.InterfaceC13347c3;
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

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@¢\u0006\u0002\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, m150671d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1 implements Flow<Object> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Flow f181504b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Function3 f181505c;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1$1 */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1", m151441f = "Errors.kt", m151442l = {InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR, InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS}, m151443m = "collect")
    public static final class C251631 extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        /* synthetic */ Object f181506l;

        /* JADX INFO: renamed from: m */
        int f181507m;

        /* JADX INFO: renamed from: o */
        Object f181509o;

        /* JADX INFO: renamed from: p */
        Object f181510p;

        public C251631(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f181506l = obj;
            this.f181507m |= Integer.MIN_VALUE;
            return FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1.this.collect(null, this);
        }
    }

    public FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1(Flow flow, Function3 function3) {
        this.f181504b = flow;
        this.f181505c = function3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.Flow
    public Object collect(FlowCollector flowCollector, Continuation continuation) {
        C251631 c251631;
        FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1 flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1;
        if (continuation instanceof C251631) {
            c251631 = (C251631) continuation;
            int i3 = c251631.f181507m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c251631.f181507m = i3 - Integer.MIN_VALUE;
            } else {
                c251631 = new C251631(continuation);
            }
        } else {
            c251631 = new C251631(continuation);
        }
        Object objM159107h = c251631.f181506l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c251631.f181507m;
        if (i4 != 0) {
            if (i4 == 1) {
                flowCollector = (FlowCollector) c251631.f181510p;
                flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1 = (FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1) c251631.f181509o;
                ResultKt.m150695b(objM159107h);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objM159107h);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(objM159107h);
        Flow flow = this.f181504b;
        c251631.f181509o = this;
        c251631.f181510p = flowCollector;
        c251631.f181507m = 1;
        objM159107h = FlowKt.m159107h(flow, flowCollector, c251631);
        if (objM159107h == objF) {
            return objF;
        }
        flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1 = this;
        Throwable th = (Throwable) objM159107h;
        if (th != null) {
            Function3 function3 = flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1.f181505c;
            c251631.f181509o = null;
            c251631.f181510p = null;
            c251631.f181507m = 2;
            InlineMarker.m151732c(6);
            Object objInvoke = function3.invoke(flowCollector, th, c251631);
            InlineMarker.m151732c(7);
            if (objInvoke == objF) {
                return objF;
            }
        }
        return Unit.f175455a;
    }
}
