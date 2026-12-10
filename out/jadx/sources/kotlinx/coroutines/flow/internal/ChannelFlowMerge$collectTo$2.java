package kotlinx.coroutines.flow.internal;

import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.sync.Semaphore;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
final class ChannelFlowMerge$collectTo$2<T> implements FlowCollector {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Job f182077b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Semaphore f182078c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ ProducerScope f182079d;

    /* JADX INFO: renamed from: f */
    final /* synthetic */ SendingCollector f182080f;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.ChannelFlowMerge$collectTo$2$1 */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "kotlinx.coroutines.flow.internal.ChannelFlowMerge$collectTo$2$1", m151441f = "Merge.kt", m151442l = {RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH}, m151443m = "invokeSuspend")
    static final class C252141 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f182081l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ Flow f182082m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ SendingCollector f182083n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ Semaphore f182084o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C252141(Flow flow, SendingCollector sendingCollector, Semaphore semaphore, Continuation continuation) {
            super(2, continuation);
            this.f182082m = flow;
            this.f182083n = sendingCollector;
            this.f182084o = semaphore;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C252141(this.f182082m, this.f182083n, this.f182084o, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C252141) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f182081l;
            try {
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    Flow flow = this.f182082m;
                    SendingCollector sendingCollector = this.f182083n;
                    this.f182081l = 1;
                    if (flow.collect(sendingCollector, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
                this.f182084o.release();
                return Unit.f175455a;
            } catch (Throwable th) {
                this.f182084o.release();
                throw th;
            }
        }
    }

    ChannelFlowMerge$collectTo$2(Job job, Semaphore semaphore, ProducerScope producerScope, SendingCollector sendingCollector) {
        this.f182077b = job;
        this.f182078c = semaphore;
        this.f182079d = producerScope;
        this.f182080f = sendingCollector;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object emit(Flow flow, Continuation continuation) {
        ChannelFlowMerge$collectTo$2$emit$1 channelFlowMerge$collectTo$2$emit$1;
        ChannelFlowMerge$collectTo$2<T> channelFlowMerge$collectTo$2;
        if (continuation instanceof ChannelFlowMerge$collectTo$2$emit$1) {
            channelFlowMerge$collectTo$2$emit$1 = (ChannelFlowMerge$collectTo$2$emit$1) continuation;
            int i3 = channelFlowMerge$collectTo$2$emit$1.f182089p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                channelFlowMerge$collectTo$2$emit$1.f182089p = i3 - Integer.MIN_VALUE;
            } else {
                channelFlowMerge$collectTo$2$emit$1 = new ChannelFlowMerge$collectTo$2$emit$1(this, continuation);
            }
        } else {
            channelFlowMerge$collectTo$2$emit$1 = new ChannelFlowMerge$collectTo$2$emit$1(this, continuation);
        }
        Object obj = channelFlowMerge$collectTo$2$emit$1.f182087n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = channelFlowMerge$collectTo$2$emit$1.f182089p;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            Job job = this.f182077b;
            if (job != null) {
                JobKt.m158534m(job);
            }
            Semaphore semaphore = this.f182078c;
            channelFlowMerge$collectTo$2$emit$1.f182085l = this;
            channelFlowMerge$collectTo$2$emit$1.f182086m = flow;
            channelFlowMerge$collectTo$2$emit$1.f182089p = 1;
            if (semaphore.mo159738c(channelFlowMerge$collectTo$2$emit$1) == objF) {
                return objF;
            }
            channelFlowMerge$collectTo$2 = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            flow = (Flow) channelFlowMerge$collectTo$2$emit$1.f182086m;
            channelFlowMerge$collectTo$2 = (ChannelFlowMerge$collectTo$2) channelFlowMerge$collectTo$2$emit$1.f182085l;
            ResultKt.m150695b(obj);
        }
        BuildersKt__Builders_commonKt.m158294d(channelFlowMerge$collectTo$2.f182079d, null, null, new C252141(flow, channelFlowMerge$collectTo$2.f182080f, channelFlowMerge$collectTo$2.f182078c, null), 3, null);
        return Unit.f175455a;
    }
}
