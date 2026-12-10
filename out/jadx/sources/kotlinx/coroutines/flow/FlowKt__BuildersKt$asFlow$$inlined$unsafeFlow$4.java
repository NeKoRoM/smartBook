package kotlinx.coroutines.flow;

import com.json.InterfaceC13347c3;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@¢\u0006\u0002\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, m150671d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$4 implements Flow<Object> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Iterator f181309b;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$4$1 */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$4", m151441f = "Builders.kt", m151442l = {InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL}, m151443m = "collect")
    public static final class C251491 extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        /* synthetic */ Object f181310l;

        /* JADX INFO: renamed from: m */
        int f181311m;

        /* JADX INFO: renamed from: o */
        Object f181313o;

        /* JADX INFO: renamed from: p */
        Object f181314p;

        public C251491(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f181310l = obj;
            this.f181311m |= Integer.MIN_VALUE;
            return FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$4.this.collect(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.Flow
    public Object collect(FlowCollector flowCollector, Continuation continuation) {
        C251491 c251491;
        FlowCollector flowCollector2;
        Iterator it;
        if (continuation instanceof C251491) {
            c251491 = (C251491) continuation;
            int i3 = c251491.f181311m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c251491.f181311m = i3 - Integer.MIN_VALUE;
            } else {
                c251491 = new C251491(continuation);
            }
        } else {
            c251491 = new C251491(continuation);
        }
        Object obj = c251491.f181310l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c251491.f181311m;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            flowCollector2 = flowCollector;
            it = this.f181309b;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) c251491.f181314p;
            FlowCollector flowCollector3 = (FlowCollector) c251491.f181313o;
            ResultKt.m150695b(obj);
            flowCollector2 = flowCollector3;
        }
        while (it.hasNext()) {
            Object next = it.next();
            c251491.f181313o = flowCollector2;
            c251491.f181314p = it;
            c251491.f181311m = 1;
            if (flowCollector2.emit(next, c251491) == objF) {
                return objF;
            }
        }
        return Unit.f175455a;
    }
}
