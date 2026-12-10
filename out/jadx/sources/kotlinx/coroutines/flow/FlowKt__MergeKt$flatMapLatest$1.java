package kotlinx.coroutines.flow;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0015\u0010\u0005\u001a\u0011H\u0003¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\bH\n"}, m150671d2 = {"<anonymous>", "", "R", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/flow/FlowCollector;", "it", "Lkotlin/ParameterName;", "name", "value"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 176)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapLatest$1", m151441f = "Merge.kt", m151442l = {PsExtractor.PRIVATE_STREAM_1, PsExtractor.PRIVATE_STREAM_1}, m151443m = "invokeSuspend")
public final class FlowKt__MergeKt$flatMapLatest$1 extends SuspendLambda implements Function3<FlowCollector<Object>, Object, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f181610l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f181611m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f181612n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function2 f181613o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__MergeKt$flatMapLatest$1(Function2 function2, Continuation continuation) {
        super(3, continuation);
        this.f181613o = function2;
    }

    @Override // kotlin.jvm.functions.Function3
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(FlowCollector flowCollector, Object obj, Continuation continuation) {
        FlowKt__MergeKt$flatMapLatest$1 flowKt__MergeKt$flatMapLatest$1 = new FlowKt__MergeKt$flatMapLatest$1(this.f181613o, continuation);
        flowKt__MergeKt$flatMapLatest$1.f181611m = flowCollector;
        flowKt__MergeKt$flatMapLatest$1.f181612n = obj;
        return flowKt__MergeKt$flatMapLatest$1.invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f181610l;
        if (i3 != 0) {
            if (i3 == 1) {
                flowCollector = (FlowCollector) this.f181611m;
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        flowCollector = (FlowCollector) this.f181611m;
        Object obj2 = this.f181612n;
        Function2 function2 = this.f181613o;
        this.f181611m = flowCollector;
        this.f181610l = 1;
        obj = function2.invoke(obj2, this);
        if (obj == objF) {
            return objF;
        }
        this.f181611m = null;
        this.f181610l = 2;
        if (FlowKt.m159123x(flowCollector, (Flow) obj, this) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }
}
