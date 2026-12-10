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

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@¢\u0006\u0002\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, m150671d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3 implements Flow<Object> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Iterable f181303b;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3$1 */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3", m151441f = "Builders.kt", m151442l = {InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL}, m151443m = "collect")
    public static final class C251481 extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        /* synthetic */ Object f181304l;

        /* JADX INFO: renamed from: m */
        int f181305m;

        /* JADX INFO: renamed from: o */
        Object f181307o;

        /* JADX INFO: renamed from: p */
        Object f181308p;

        public C251481(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f181304l = obj;
            this.f181305m |= Integer.MIN_VALUE;
            return FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3.this.collect(null, this);
        }
    }

    public FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3(Iterable iterable) {
        this.f181303b = iterable;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.Flow
    public Object collect(FlowCollector flowCollector, Continuation continuation) {
        C251481 c251481;
        FlowCollector flowCollector2;
        Iterator it;
        if (continuation instanceof C251481) {
            c251481 = (C251481) continuation;
            int i3 = c251481.f181305m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c251481.f181305m = i3 - Integer.MIN_VALUE;
            } else {
                c251481 = new C251481(continuation);
            }
        } else {
            c251481 = new C251481(continuation);
        }
        Object obj = c251481.f181304l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c251481.f181305m;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            flowCollector2 = flowCollector;
            it = this.f181303b.iterator();
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) c251481.f181308p;
            FlowCollector flowCollector3 = (FlowCollector) c251481.f181307o;
            ResultKt.m150695b(obj);
            flowCollector2 = flowCollector3;
        }
        while (it.hasNext()) {
            Object next = it.next();
            c251481.f181307o = flowCollector2;
            c251481.f181308p = it;
            c251481.f181305m = 1;
            if (flowCollector2.emit(next, c251481) == objF) {
                return objF;
            }
        }
        return Unit.f175455a;
    }
}
