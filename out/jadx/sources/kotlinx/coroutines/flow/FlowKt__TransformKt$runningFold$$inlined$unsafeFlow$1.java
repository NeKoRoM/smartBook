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
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@¢\u0006\u0002\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, m150671d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1 implements Flow<Object> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Object f181821b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Flow f181822c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ Function3 f181823d;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$1 */
    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1", m151441f = "Transform.kt", m151442l = {InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS, InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL}, m151443m = "collect")
    public static final class C251901 extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        /* synthetic */ Object f181824l;

        /* JADX INFO: renamed from: m */
        int f181825m;

        /* JADX INFO: renamed from: o */
        Object f181827o;

        /* JADX INFO: renamed from: p */
        Object f181828p;

        /* JADX INFO: renamed from: q */
        Object f181829q;

        public C251901(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f181824l = obj;
            this.f181825m |= Integer.MIN_VALUE;
            return FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1.this.collect(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.Flow
    public Object collect(FlowCollector flowCollector, Continuation continuation) {
        C251901 c251901;
        FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1 flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1;
        FlowCollector flowCollector2;
        Ref.ObjectRef objectRef;
        if (continuation instanceof C251901) {
            c251901 = (C251901) continuation;
            int i3 = c251901.f181825m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c251901.f181825m = i3 - Integer.MIN_VALUE;
            } else {
                c251901 = new C251901(continuation);
            }
        } else {
            c251901 = new C251901(continuation);
        }
        Object obj = c251901.f181824l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c251901.f181825m;
        if (i4 != 0) {
            if (i4 == 1) {
                objectRef = (Ref.ObjectRef) c251901.f181829q;
                flowCollector2 = (FlowCollector) c251901.f181828p;
                flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1 = (FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1) c251901.f181827o;
                ResultKt.m150695b(obj);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        Object obj2 = this.f181821b;
        objectRef2.f175969b = obj2;
        c251901.f181827o = this;
        c251901.f181828p = flowCollector;
        c251901.f181829q = objectRef2;
        c251901.f181825m = 1;
        if (flowCollector.emit(obj2, c251901) == objF) {
            return objF;
        }
        flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1 = this;
        flowCollector2 = flowCollector;
        objectRef = objectRef2;
        Flow flow = flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1.f181822c;
        FlowKt__TransformKt$runningFold$1$1 flowKt__TransformKt$runningFold$1$1 = new FlowKt__TransformKt$runningFold$1$1(objectRef, flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1.f181823d, flowCollector2);
        c251901.f181827o = null;
        c251901.f181828p = null;
        c251901.f181829q = null;
        c251901.f181825m = 2;
        if (flow.collect(flowKt__TransformKt$runningFold$1$1, c251901) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }
}
