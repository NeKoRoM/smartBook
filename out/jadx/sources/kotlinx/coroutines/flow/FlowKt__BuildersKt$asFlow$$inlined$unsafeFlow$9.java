package kotlinx.coroutines.flow;

import com.json.InterfaceC13347c3;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@¢\u0006\u0002\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, m150671d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$9 implements Flow<Integer> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ IntRange f181345b;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$9$1 */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$9", m151441f = "Builders.kt", m151442l = {InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL}, m151443m = "collect")
    public static final class C251541 extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        /* synthetic */ Object f181346l;

        /* JADX INFO: renamed from: m */
        int f181347m;

        /* JADX INFO: renamed from: o */
        Object f181349o;

        /* JADX INFO: renamed from: p */
        Object f181350p;

        public C251541(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f181346l = obj;
            this.f181347m |= Integer.MIN_VALUE;
            return FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$9.this.collect(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.Flow
    public Object collect(FlowCollector flowCollector, Continuation continuation) {
        C251541 c251541;
        FlowCollector flowCollector2;
        Iterator<Integer> it;
        if (continuation instanceof C251541) {
            c251541 = (C251541) continuation;
            int i3 = c251541.f181347m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c251541.f181347m = i3 - Integer.MIN_VALUE;
            } else {
                c251541 = new C251541(continuation);
            }
        } else {
            c251541 = new C251541(continuation);
        }
        Object obj = c251541.f181346l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c251541.f181347m;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            flowCollector2 = flowCollector;
            it = this.f181345b.iterator();
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) c251541.f181350p;
            FlowCollector flowCollector3 = (FlowCollector) c251541.f181349o;
            ResultKt.m150695b(obj);
            flowCollector2 = flowCollector3;
        }
        while (it.hasNext()) {
            Integer numM151437e = Boxing.m151437e(((IntIterator) it).mo2657a());
            c251541.f181349o = flowCollector2;
            c251541.f181350p = it;
            c251541.f181347m = 1;
            if (flowCollector2.emit(numM151437e, c251541) == objF) {
                return objF;
            }
        }
        return Unit.f175455a;
    }
}
