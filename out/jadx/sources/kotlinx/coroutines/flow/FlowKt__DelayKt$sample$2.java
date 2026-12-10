package kotlinx.coroutines.flow;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.internal.NullSurrogateKt;
import kotlinx.coroutines.selects.SelectImplementation;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0005H\n"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/CoroutineScope;", "downstream", "Lkotlinx/coroutines/flow/FlowCollector;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2", m151441f = "Delay.kt", m151442l = {TTAdConstant.IMAGE_URL_CODE}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class FlowKt__DelayKt$sample$2 extends SuspendLambda implements Function3<CoroutineScope, FlowCollector<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f181420l;

    /* JADX INFO: renamed from: m */
    Object f181421m;

    /* JADX INFO: renamed from: n */
    int f181422n;

    /* JADX INFO: renamed from: o */
    private /* synthetic */ Object f181423o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f181424p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ long f181425q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ Flow f181426r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowKt__DelayKt$sample$2(long j3, Flow flow, Continuation continuation) {
        super(3, continuation);
        this.f181425q = j3;
        this.f181426r = flow;
    }

    @Override // kotlin.jvm.functions.Function3
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(CoroutineScope coroutineScope, FlowCollector flowCollector, Continuation continuation) {
        FlowKt__DelayKt$sample$2 flowKt__DelayKt$sample$2 = new FlowKt__DelayKt$sample$2(this.f181425q, this.f181426r, continuation);
        flowKt__DelayKt$sample$2.f181423o = coroutineScope;
        flowKt__DelayKt$sample$2.f181424p = flowCollector;
        return flowKt__DelayKt$sample$2.invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
        ReceiveChannel receiveChannelM159073E;
        ReceiveChannel receiveChannel;
        Ref.ObjectRef objectRef;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f181422n;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.f181423o;
            FlowCollector flowCollector2 = (FlowCollector) this.f181424p;
            ReceiveChannel receiveChannelM158984d = ProduceKt.m158984d(coroutineScope, null, -1, new FlowKt__DelayKt$sample$2$values$1(this.f181426r, null), 1, null);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            flowCollector = flowCollector2;
            receiveChannelM159073E = FlowKt.m159073E(coroutineScope, this.f181425q);
            receiveChannel = receiveChannelM158984d;
            objectRef = objectRef2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            receiveChannelM159073E = (ReceiveChannel) this.f181421m;
            objectRef = (Ref.ObjectRef) this.f181420l;
            receiveChannel = (ReceiveChannel) this.f181424p;
            flowCollector = (FlowCollector) this.f181423o;
            ResultKt.m150695b(obj);
        }
        while (objectRef.f175969b != NullSurrogateKt.f182191c) {
            SelectImplementation selectImplementation = new SelectImplementation(getContext());
            selectImplementation.mo159641g(receiveChannel.mo158811B(), new FlowKt__DelayKt$sample$2$1$1(objectRef, receiveChannelM159073E, null));
            selectImplementation.mo159641g(receiveChannelM159073E.mo158815F(), new FlowKt__DelayKt$sample$2$1$2(objectRef, flowCollector, null));
            this.f181423o = flowCollector;
            this.f181424p = receiveChannel;
            this.f181420l = objectRef;
            this.f181421m = receiveChannelM159073E;
            this.f181422n = 1;
            if (selectImplementation.mo159670p(this) == objF) {
                return objF;
            }
        }
        return Unit.f175455a;
    }
}
