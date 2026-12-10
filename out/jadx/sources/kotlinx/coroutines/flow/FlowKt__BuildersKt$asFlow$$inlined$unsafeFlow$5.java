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
import kotlin.sequences.Sequence;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@¢\u0006\u0002\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, m150671d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$5 implements Flow<Object> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Sequence f181315b;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$5$1 */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$5", m151441f = "Builders.kt", m151442l = {InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL}, m151443m = "collect")
    public static final class C251501 extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        /* synthetic */ Object f181316l;

        /* JADX INFO: renamed from: m */
        int f181317m;

        /* JADX INFO: renamed from: o */
        Object f181319o;

        /* JADX INFO: renamed from: p */
        Object f181320p;

        public C251501(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f181316l = obj;
            this.f181317m |= Integer.MIN_VALUE;
            return FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$5.this.collect(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.Flow
    public Object collect(FlowCollector flowCollector, Continuation continuation) {
        C251501 c251501;
        FlowCollector flowCollector2;
        Iterator f180295a;
        if (continuation instanceof C251501) {
            c251501 = (C251501) continuation;
            int i3 = c251501.f181317m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c251501.f181317m = i3 - Integer.MIN_VALUE;
            } else {
                c251501 = new C251501(continuation);
            }
        } else {
            c251501 = new C251501(continuation);
        }
        Object obj = c251501.f181316l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c251501.f181317m;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            flowCollector2 = flowCollector;
            f180295a = this.f181315b.getF180295a();
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f180295a = (Iterator) c251501.f181320p;
            FlowCollector flowCollector3 = (FlowCollector) c251501.f181319o;
            ResultKt.m150695b(obj);
            flowCollector2 = flowCollector3;
        }
        while (f180295a.hasNext()) {
            Object next = f180295a.next();
            c251501.f181319o = flowCollector2;
            c251501.f181320p = f180295a;
            c251501.f181317m = 1;
            if (flowCollector2.emit(next, c251501) == objF) {
                return objF;
            }
        }
        return Unit.f175455a;
    }
}
