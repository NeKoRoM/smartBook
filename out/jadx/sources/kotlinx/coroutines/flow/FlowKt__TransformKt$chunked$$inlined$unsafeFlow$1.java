package kotlinx.coroutines.flow;

import com.json.InterfaceC13347c3;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@¢\u0006\u0002\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, m150671d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FlowKt__TransformKt$chunked$$inlined$unsafeFlow$1 implements Flow<List<Object>> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Flow f181732b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ int f181733c;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__TransformKt$chunked$$inlined$unsafeFlow$1$1 */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__TransformKt$chunked$$inlined$unsafeFlow$1", m151441f = "Transform.kt", m151442l = {InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS, 120}, m151443m = "collect")
    public static final class C251761 extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        /* synthetic */ Object f181734l;

        /* JADX INFO: renamed from: m */
        int f181735m;

        /* JADX INFO: renamed from: o */
        Object f181737o;

        /* JADX INFO: renamed from: p */
        Object f181738p;

        public C251761(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f181734l = obj;
            this.f181735m |= Integer.MIN_VALUE;
            return FlowKt__TransformKt$chunked$$inlined$unsafeFlow$1.this.collect(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.Flow
    public Object collect(FlowCollector flowCollector, Continuation continuation) {
        C251761 c251761;
        FlowCollector flowCollector2;
        Ref.ObjectRef objectRef;
        if (continuation instanceof C251761) {
            c251761 = (C251761) continuation;
            int i3 = c251761.f181735m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c251761.f181735m = i3 - Integer.MIN_VALUE;
            } else {
                c251761 = new C251761(continuation);
            }
        } else {
            c251761 = new C251761(continuation);
        }
        Object obj = c251761.f181734l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c251761.f181735m;
        if (i4 != 0) {
            if (i4 == 1) {
                objectRef = (Ref.ObjectRef) c251761.f181738p;
                flowCollector2 = (FlowCollector) c251761.f181737o;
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
        Flow flow = this.f181732b;
        FlowKt__TransformKt$chunked$2$1 flowKt__TransformKt$chunked$2$1 = new FlowKt__TransformKt$chunked$2$1(objectRef2, this.f181733c, flowCollector);
        c251761.f181737o = flowCollector;
        c251761.f181738p = objectRef2;
        c251761.f181735m = 1;
        if (flow.collect(flowKt__TransformKt$chunked$2$1, c251761) == objF) {
            return objF;
        }
        flowCollector2 = flowCollector;
        objectRef = objectRef2;
        ArrayList arrayList = (ArrayList) objectRef.f175969b;
        if (arrayList != null) {
            c251761.f181737o = null;
            c251761.f181738p = null;
            c251761.f181735m = 2;
            if (flowCollector2.emit(arrayList, c251761) == objF) {
                return objF;
            }
        }
        return Unit.f175455a;
    }
}
