package kotlinx.coroutines.flow;

import com.json.InterfaceC13347c3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import kotlinx.coroutines.flow.internal.FlowExceptions_commonKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@¢\u0006\u0002\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, m150671d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FlowKt__LimitKt$take$$inlined$unsafeFlow$1 implements Flow<Object> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Flow f181565b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ int f181566c;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1$1 */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1", m151441f = "Limit.kt", m151442l = {InterfaceC13347c3.d.b.INSTANCE_DESTROYED}, m151443m = "collect")
    public static final class C251651 extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        /* synthetic */ Object f181567l;

        /* JADX INFO: renamed from: m */
        int f181568m;

        /* JADX INFO: renamed from: o */
        Object f181570o;

        public C251651(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f181567l = obj;
            this.f181568m |= Integer.MIN_VALUE;
            return FlowKt__LimitKt$take$$inlined$unsafeFlow$1.this.collect(null, this);
        }
    }

    public FlowKt__LimitKt$take$$inlined$unsafeFlow$1(Flow flow, int i3) {
        this.f181565b = flow;
        this.f181566c = i3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.Flow
    public Object collect(FlowCollector flowCollector, Continuation continuation) {
        C251651 c251651;
        AbortFlowException e3;
        Object obj;
        if (continuation instanceof C251651) {
            c251651 = (C251651) continuation;
            int i3 = c251651.f181568m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c251651.f181568m = i3 - Integer.MIN_VALUE;
            } else {
                c251651 = new C251651(continuation);
            }
        } else {
            c251651 = new C251651(continuation);
        }
        Object obj2 = c251651.f181567l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c251651.f181568m;
        if (i4 == 0) {
            ResultKt.m150695b(obj2);
            Object obj3 = new Object();
            Ref.IntRef intRef = new Ref.IntRef();
            try {
                Flow flow = this.f181565b;
                FlowKt__LimitKt$take$2$1 flowKt__LimitKt$take$2$1 = new FlowKt__LimitKt$take$2$1(intRef, this.f181566c, flowCollector, obj3);
                c251651.f181570o = obj3;
                c251651.f181568m = 1;
                if (flow.collect(flowKt__LimitKt$take$2$1, c251651) == objF) {
                    return objF;
                }
            } catch (AbortFlowException e4) {
                e3 = e4;
                obj = obj3;
                FlowExceptions_commonKt.m159346a(e3, obj);
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = c251651.f181570o;
            try {
                ResultKt.m150695b(obj2);
            } catch (AbortFlowException e5) {
                e3 = e5;
                FlowExceptions_commonKt.m159346a(e3, obj);
            }
        }
        return Unit.f175455a;
    }
}
