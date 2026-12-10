package kotlinx.coroutines.flow;

import com.json.InterfaceC13347c3;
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
import kotlinx.coroutines.flow.internal.SafeCollector;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@¢\u0006\u0002\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, m150671d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 implements Flow<Object> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Function2 f181477b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Flow f181478c;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1 */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1", m151441f = "Emitters.kt", m151442l = {InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 116}, m151443m = "collect")
    public static final class C251601 extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        /* synthetic */ Object f181479l;

        /* JADX INFO: renamed from: m */
        int f181480m;

        /* JADX INFO: renamed from: o */
        Object f181482o;

        /* JADX INFO: renamed from: p */
        Object f181483p;

        /* JADX INFO: renamed from: q */
        Object f181484q;

        public C251601(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f181479l = obj;
            this.f181480m |= Integer.MIN_VALUE;
            return FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1.this.collect(null, this);
        }
    }

    public FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1(Function2 function2, Flow flow) {
        this.f181477b = function2;
        this.f181478c = flow;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0082 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.Flow
    public Object collect(FlowCollector flowCollector, Continuation continuation) throws Throwable {
        C251601 c251601;
        Throwable th;
        SafeCollector safeCollector;
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
        FlowCollector flowCollector2;
        Flow flow;
        if (continuation instanceof C251601) {
            c251601 = (C251601) continuation;
            int i3 = c251601.f181480m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c251601.f181480m = i3 - Integer.MIN_VALUE;
            } else {
                c251601 = new C251601(continuation);
            }
        } else {
            c251601 = new C251601(continuation);
        }
        Object obj = c251601.f181479l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c251601.f181480m;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            SafeCollector safeCollector2 = new SafeCollector(flowCollector, c251601.getContext());
            try {
                Function2 function2 = this.f181477b;
                c251601.f181482o = this;
                c251601.f181483p = flowCollector;
                c251601.f181484q = safeCollector2;
                c251601.f181480m = 1;
                InlineMarker.m151732c(6);
                Object objInvoke = function2.invoke(safeCollector2, c251601);
                InlineMarker.m151732c(7);
                if (objInvoke == objF) {
                    return objF;
                }
                flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 = this;
                flowCollector2 = flowCollector;
                safeCollector = safeCollector2;
                safeCollector.releaseIntercepted();
                flow = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1.f181478c;
                c251601.f181482o = null;
                c251601.f181483p = null;
                c251601.f181484q = null;
                c251601.f181480m = 2;
                if (flow.collect(flowCollector2, c251601) == objF) {
                    return objF;
                }
            } catch (Throwable th2) {
                th = th2;
                safeCollector = safeCollector2;
                safeCollector.releaseIntercepted();
                throw th;
            }
        } else if (i4 == 1) {
            safeCollector = (SafeCollector) c251601.f181484q;
            flowCollector2 = (FlowCollector) c251601.f181483p;
            flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 = (FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1) c251601.f181482o;
            try {
                ResultKt.m150695b(obj);
                safeCollector.releaseIntercepted();
                flow = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1.f181478c;
                c251601.f181482o = null;
                c251601.f181483p = null;
                c251601.f181484q = null;
                c251601.f181480m = 2;
                if (flow.collect(flowCollector2, c251601) == objF) {
                    return objF;
                }
            } catch (Throwable th3) {
                th = th3;
                safeCollector.releaseIntercepted();
                throw th;
            }
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
