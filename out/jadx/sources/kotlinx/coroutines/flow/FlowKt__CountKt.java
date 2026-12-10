package kotlinx.coroutines.flow;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a \u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086@¢\u0006\u0004\b\u0003\u0010\u0004\u001aD\u0010\n\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005H\u0086@¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/flow/Flow;", "", "a", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "predicate", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m150672k = 5, m150673mv = {2, 0, 0}, m150675xi = 48, m150676xs = "kotlinx/coroutines/flow/FlowKt")
final /* synthetic */ class FlowKt__CountKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m159146a(Flow flow, Continuation continuation) {
        FlowKt__CountKt$count$1 flowKt__CountKt$count$1;
        Ref.IntRef intRef;
        if (continuation instanceof FlowKt__CountKt$count$1) {
            flowKt__CountKt$count$1 = (FlowKt__CountKt$count$1) continuation;
            int i3 = flowKt__CountKt$count$1.f181384n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                flowKt__CountKt$count$1.f181384n = i3 - Integer.MIN_VALUE;
            } else {
                flowKt__CountKt$count$1 = new FlowKt__CountKt$count$1(continuation);
            }
        } else {
            flowKt__CountKt$count$1 = new FlowKt__CountKt$count$1(continuation);
        }
        Object obj = flowKt__CountKt$count$1.f181383m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = flowKt__CountKt$count$1.f181384n;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            final Ref.IntRef intRef2 = new Ref.IntRef();
            FlowCollector flowCollector = new FlowCollector() { // from class: kotlinx.coroutines.flow.FlowKt__CountKt$count$2
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation2) {
                    intRef2.f175967b++;
                    return Unit.f175455a;
                }
            };
            flowKt__CountKt$count$1.f181382l = intRef2;
            flowKt__CountKt$count$1.f181384n = 1;
            if (flow.collect(flowCollector, flowKt__CountKt$count$1) == objF) {
                return objF;
            }
            intRef = intRef2;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            intRef = (Ref.IntRef) flowKt__CountKt$count$1.f181382l;
            ResultKt.m150695b(obj);
        }
        return Boxing.m151437e(intRef.f175967b);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static final Object m159147b(Flow flow, Function2 function2, Continuation continuation) {
        FlowKt__CountKt$count$3 flowKt__CountKt$count$3;
        Ref.IntRef intRef;
        if (continuation instanceof FlowKt__CountKt$count$3) {
            flowKt__CountKt$count$3 = (FlowKt__CountKt$count$3) continuation;
            int i3 = flowKt__CountKt$count$3.f181388n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                flowKt__CountKt$count$3.f181388n = i3 - Integer.MIN_VALUE;
            } else {
                flowKt__CountKt$count$3 = new FlowKt__CountKt$count$3(continuation);
            }
        } else {
            flowKt__CountKt$count$3 = new FlowKt__CountKt$count$3(continuation);
        }
        Object obj = flowKt__CountKt$count$3.f181387m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = flowKt__CountKt$count$3.f181388n;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            Ref.IntRef intRef2 = new Ref.IntRef();
            FlowCollector flowKt__CountKt$count$4 = new FlowKt__CountKt$count$4(function2, intRef2);
            flowKt__CountKt$count$3.f181386l = intRef2;
            flowKt__CountKt$count$3.f181388n = 1;
            if (flow.collect(flowKt__CountKt$count$4, flowKt__CountKt$count$3) == objF) {
                return objF;
            }
            intRef = intRef2;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            intRef = (Ref.IntRef) flowKt__CountKt$count$3.f181386l;
            ResultKt.m150695b(obj);
        }
        return Boxing.m151437e(intRef.f175967b);
    }
}
