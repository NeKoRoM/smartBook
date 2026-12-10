package kotlinx.coroutines.flow.internal;

import com.google.android.gms.drive.MetadataChangeSet;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.internal.ThreadContextKt;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1", m151441f = "Combine.kt", m151442l = {123}, m151443m = "invokeSuspend")
final class CombineKt$zipImpl$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f182140l;

    /* JADX INFO: renamed from: m */
    int f182141m;

    /* JADX INFO: renamed from: n */
    private /* synthetic */ Object f182142n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Flow f182143o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Flow f182144p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ FlowCollector f182145q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ Function3 f182146r;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2 */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m150671d2 = {"<anonymous>", "", "it"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2", m151441f = "Combine.kt", m151442l = {MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES}, m151443m = "invokeSuspend")
    static final class C252182 extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f182148l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ Flow f182149m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ CoroutineContext f182150n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ Object f182151o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ ReceiveChannel f182152p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ FlowCollector f182153q;

        /* JADX INFO: renamed from: r */
        final /* synthetic */ Function3 f182154r;

        /* JADX INFO: renamed from: s */
        final /* synthetic */ CompletableJob f182155s;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes12.dex */
        @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
        static final class AnonymousClass1<T> implements FlowCollector {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ CoroutineContext f182156b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ Object f182157c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ ReceiveChannel f182158d;

            /* JADX INFO: renamed from: f */
            final /* synthetic */ FlowCollector f182159f;

            /* JADX INFO: renamed from: g */
            final /* synthetic */ Function3 f182160g;

            /* JADX INFO: renamed from: h */
            final /* synthetic */ CompletableJob f182161h;

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: loaded from: classes8.dex */
            @Metadata(m150670d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m150671d2 = {"<anonymous>", "", "it"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
            @DebugMetadata(m151440c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$1", m151441f = "Combine.kt", m151442l = {WebSocketProtocol.PAYLOAD_SHORT, TsExtractor.TS_STREAM_TYPE_AC3, TsExtractor.TS_STREAM_TYPE_AC3}, m151443m = "invokeSuspend")
            @SourceDebugExtension
            static final class C284031 extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: l */
                Object f182162l;

                /* JADX INFO: renamed from: m */
                int f182163m;

                /* JADX INFO: renamed from: n */
                final /* synthetic */ ReceiveChannel f182164n;

                /* JADX INFO: renamed from: o */
                final /* synthetic */ FlowCollector f182165o;

                /* JADX INFO: renamed from: p */
                final /* synthetic */ Function3 f182166p;

                /* JADX INFO: renamed from: q */
                final /* synthetic */ Object f182167q;

                /* JADX INFO: renamed from: r */
                final /* synthetic */ CompletableJob f182168r;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C284031(ReceiveChannel receiveChannel, FlowCollector flowCollector, Function3 function3, Object obj, CompletableJob completableJob, Continuation continuation) {
                    super(2, continuation);
                    this.f182164n = receiveChannel;
                    this.f182165o = flowCollector;
                    this.f182166p = function3;
                    this.f182167q = obj;
                    this.f182168r = completableJob;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C284031(this.f182164n, this.f182165o, this.f182166p, this.f182167q, this.f182168r, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
                public final Object invoke(Unit unit, Continuation continuation) {
                    return ((C284031) create(unit, continuation)).invokeSuspend(Unit.f175455a);
                }

                /* JADX WARN: Code duplicated, block: B:29:0x0070 A[RETURN] */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objMo158813D;
                    FlowCollector flowCollector;
                    Object objF = IntrinsicsKt.m151432f();
                    int i3 = this.f182163m;
                    if (i3 != 0) {
                        if (i3 == 1) {
                            ResultKt.m150695b(obj);
                            objMo158813D = ((ChannelResult) obj).getHolder();
                        } else if (i3 == 2) {
                            flowCollector = (FlowCollector) this.f182162l;
                            ResultKt.m150695b(obj);
                            this.f182162l = null;
                            this.f182163m = 3;
                            if (flowCollector.emit(obj, this) == objF) {
                                return objF;
                            }
                        } else {
                            if (i3 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.m150695b(obj);
                        }
                        return Unit.f175455a;
                    }
                    ResultKt.m150695b(obj);
                    ReceiveChannel receiveChannel = this.f182164n;
                    this.f182163m = 1;
                    objMo158813D = receiveChannel.mo158813D(this);
                    if (objMo158813D == objF) {
                        return objF;
                    }
                    CompletableJob completableJob = this.f182168r;
                    if (objMo158813D instanceof ChannelResult.Failed) {
                        Throwable thM158896e = ChannelResult.m158896e(objMo158813D);
                        if (thM158896e == null) {
                            throw new AbortFlowException(completableJob);
                        }
                        throw thM158896e;
                    }
                    flowCollector = this.f182165o;
                    Function3 function3 = this.f182166p;
                    Object obj2 = this.f182167q;
                    if (objMo158813D == NullSurrogateKt.f182189a) {
                        objMo158813D = null;
                    }
                    this.f182162l = flowCollector;
                    this.f182163m = 2;
                    obj = function3.invoke(obj2, objMo158813D, this);
                    if (obj == objF) {
                        return objF;
                    }
                    this.f182162l = null;
                    this.f182163m = 3;
                    if (flowCollector.emit(obj, this) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                }
            }

            AnonymousClass1(CoroutineContext coroutineContext, Object obj, ReceiveChannel receiveChannel, FlowCollector flowCollector, Function3 function3, CompletableJob completableJob) {
                this.f182156b = coroutineContext;
                this.f182157c = obj;
                this.f182158d = receiveChannel;
                this.f182159f = flowCollector;
                this.f182160g = function3;
                this.f182161h = completableJob;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                CombineKt$zipImpl$1$1$2$1$emit$1 combineKt$zipImpl$1$1$2$1$emit$1;
                if (continuation instanceof CombineKt$zipImpl$1$1$2$1$emit$1) {
                    combineKt$zipImpl$1$1$2$1$emit$1 = (CombineKt$zipImpl$1$1$2$1$emit$1) continuation;
                    int i3 = combineKt$zipImpl$1$1$2$1$emit$1.f182171n;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        combineKt$zipImpl$1$1$2$1$emit$1.f182171n = i3 - Integer.MIN_VALUE;
                    } else {
                        combineKt$zipImpl$1$1$2$1$emit$1 = new CombineKt$zipImpl$1$1$2$1$emit$1(this, continuation);
                    }
                } else {
                    combineKt$zipImpl$1$1$2$1$emit$1 = new CombineKt$zipImpl$1$1$2$1$emit$1(this, continuation);
                }
                Object obj2 = combineKt$zipImpl$1$1$2$1$emit$1.f182169l;
                Object objF = IntrinsicsKt.m151432f();
                int i4 = combineKt$zipImpl$1$1$2$1$emit$1.f182171n;
                if (i4 == 0) {
                    ResultKt.m150695b(obj2);
                    CoroutineContext coroutineContext = this.f182156b;
                    Unit unit = Unit.f175455a;
                    Object obj3 = this.f182157c;
                    C284031 c284031 = new C284031(this.f182158d, this.f182159f, this.f182160g, obj, this.f182161h, null);
                    combineKt$zipImpl$1$1$2$1$emit$1.f182171n = 1;
                    if (ChannelFlowKt.m159331c(coroutineContext, unit, obj3, c284031, combineKt$zipImpl$1$1$2$1$emit$1) == objF) {
                        return objF;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj2);
                }
                return Unit.f175455a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C252182(Flow flow, CoroutineContext coroutineContext, Object obj, ReceiveChannel receiveChannel, FlowCollector flowCollector, Function3 function3, CompletableJob completableJob, Continuation continuation) {
            super(2, continuation);
            this.f182149m = flow;
            this.f182150n = coroutineContext;
            this.f182151o = obj;
            this.f182152p = receiveChannel;
            this.f182153q = flowCollector;
            this.f182154r = function3;
            this.f182155s = completableJob;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C252182(this.f182149m, this.f182150n, this.f182151o, this.f182152p, this.f182153q, this.f182154r, this.f182155s, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Unit unit, Continuation continuation) {
            return ((C252182) create(unit, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f182148l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                Flow flow = this.f182149m;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f182150n, this.f182151o, this.f182152p, this.f182153q, this.f182154r, this.f182155s);
                this.f182148l = 1;
                if (flow.collect(anonymousClass1, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CombineKt$zipImpl$1$1(Flow flow, Flow flow2, FlowCollector flowCollector, Function3 function3, Continuation continuation) {
        super(2, continuation);
        this.f182143o = flow;
        this.f182144p = flow2;
        this.f182145q = flowCollector;
        this.f182146r = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CombineKt$zipImpl$1$1 combineKt$zipImpl$1$1 = new CombineKt$zipImpl$1$1(this.f182143o, this.f182144p, this.f182145q, this.f182146r, continuation);
        combineKt$zipImpl$1$1.f182142n = obj;
        return combineKt$zipImpl$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((CombineKt$zipImpl$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        ReceiveChannel receiveChannel;
        ReceiveChannel receiveChannel2;
        CompletableJob completableJob;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f182141m;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.f182142n;
            ReceiveChannel receiveChannelM158984d = ProduceKt.m158984d(coroutineScope, null, 0, new CombineKt$zipImpl$1$1$second$1(this.f182143o, null), 3, null);
            final CompletableJob completableJobM158541b = JobKt__JobKt.m158541b(null, 1, null);
            Intrinsics.m151742h(receiveChannelM158984d, "null cannot be cast to non-null type kotlinx.coroutines.channels.SendChannel<*>");
            ((SendChannel) receiveChannelM158984d).mo147637z(new Function1<Throwable, Unit>() { // from class: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1.1
                /* JADX INFO: renamed from: b */
                public final void m159342b(Throwable th) {
                    if (completableJobM158541b.isActive()) {
                        completableJobM158541b.mo148631c(new AbortFlowException(completableJobM158541b));
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m159342b((Throwable) obj2);
                    return Unit.f175455a;
                }
            });
            try {
                CoroutineContext coroutineContext = coroutineScope.getCoroutineContext();
                Object objM159534g = ThreadContextKt.m159534g(coroutineContext);
                CoroutineContext coroutineContextPlus = coroutineScope.getCoroutineContext().plus(completableJobM158541b);
                Unit unit = Unit.f175455a;
                C252182 c252182 = new C252182(this.f182144p, coroutineContext, objM159534g, receiveChannelM158984d, this.f182145q, this.f182146r, completableJobM158541b, null);
                this.f182142n = receiveChannelM158984d;
                this.f182140l = completableJobM158541b;
                this.f182141m = 1;
                receiveChannel = receiveChannelM158984d;
                try {
                    if (ChannelFlowKt.m159332d(coroutineContextPlus, unit, null, c252182, this, 4, null) == objF) {
                        return objF;
                    }
                    receiveChannel2 = receiveChannel;
                } catch (AbortFlowException e3) {
                    e = e3;
                    receiveChannel2 = receiveChannel;
                    completableJob = completableJobM158541b;
                    FlowExceptions_commonKt.m159346a(e, completableJob);
                } catch (Throwable th) {
                    th = th;
                    receiveChannel2 = receiveChannel;
                    ReceiveChannel.DefaultImpls.m158988a(receiveChannel2, null, 1, null);
                    throw th;
                }
            } catch (AbortFlowException e4) {
                e = e4;
                receiveChannel = receiveChannelM158984d;
            } catch (Throwable th2) {
                th = th2;
                receiveChannel = receiveChannelM158984d;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            completableJob = (CompletableJob) this.f182140l;
            receiveChannel2 = (ReceiveChannel) this.f182142n;
            try {
                try {
                    ResultKt.m150695b(obj);
                } catch (AbortFlowException e5) {
                    e = e5;
                    FlowExceptions_commonKt.m159346a(e, completableJob);
                }
            } catch (Throwable th3) {
                th = th3;
                ReceiveChannel.DefaultImpls.m158988a(receiveChannel2, null, 1, null);
                throw th;
            }
        }
        ReceiveChannel.DefaultImpls.m158988a(receiveChannel2, null, 1, null);
        return Unit.f175455a;
    }
}
