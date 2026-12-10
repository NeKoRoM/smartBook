package kotlinx.coroutines.flow.internal;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3", m151441f = "Merge.kt", m151442l = {23}, m151443m = "invokeSuspend")
final class ChannelFlowTransformLatest$flowCollect$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f182095l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f182096m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ChannelFlowTransformLatest f182097n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ FlowCollector f182098o;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1 */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    static final class C252151<T> implements FlowCollector {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Ref.ObjectRef f182099b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ CoroutineScope f182100c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ ChannelFlowTransformLatest f182101d;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ FlowCollector f182102f;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1$2, reason: invalid class name */
        /* JADX INFO: loaded from: classes10.dex */
        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1$2", m151441f = "Merge.kt", m151442l = {30}, m151443m = "invokeSuspend")
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            int f182103l;

            /* JADX INFO: renamed from: m */
            final /* synthetic */ ChannelFlowTransformLatest f182104m;

            /* JADX INFO: renamed from: n */
            final /* synthetic */ FlowCollector f182105n;

            /* JADX INFO: renamed from: o */
            final /* synthetic */ Object f182106o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(ChannelFlowTransformLatest channelFlowTransformLatest, FlowCollector flowCollector, Object obj, Continuation continuation) {
                super(2, continuation);
                this.f182104m = channelFlowTransformLatest;
                this.f182105n = flowCollector;
                this.f182106o = obj;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.f182104m, this.f182105n, this.f182106o, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f182103l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    Function3 function3 = this.f182104m.transform;
                    FlowCollector flowCollector = this.f182105n;
                    Object obj2 = this.f182106o;
                    this.f182103l = 1;
                    if (function3.invoke(flowCollector, obj2, this) == objF) {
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

        C252151(Ref.ObjectRef objectRef, CoroutineScope coroutineScope, ChannelFlowTransformLatest channelFlowTransformLatest, FlowCollector flowCollector) {
            this.f182099b = objectRef;
            this.f182100c = coroutineScope;
            this.f182101d = channelFlowTransformLatest;
            this.f182102f = flowCollector;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            ChannelFlowTransformLatest$flowCollect$3$1$emit$1 channelFlowTransformLatest$flowCollect$3$1$emit$1;
            C252151<T> c252151;
            if (continuation instanceof ChannelFlowTransformLatest$flowCollect$3$1$emit$1) {
                channelFlowTransformLatest$flowCollect$3$1$emit$1 = (ChannelFlowTransformLatest$flowCollect$3$1$emit$1) continuation;
                int i3 = channelFlowTransformLatest$flowCollect$3$1$emit$1.f182112q;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    channelFlowTransformLatest$flowCollect$3$1$emit$1.f182112q = i3 - Integer.MIN_VALUE;
                } else {
                    channelFlowTransformLatest$flowCollect$3$1$emit$1 = new ChannelFlowTransformLatest$flowCollect$3$1$emit$1(this, continuation);
                }
            } else {
                channelFlowTransformLatest$flowCollect$3$1$emit$1 = new ChannelFlowTransformLatest$flowCollect$3$1$emit$1(this, continuation);
            }
            Object obj2 = channelFlowTransformLatest$flowCollect$3$1$emit$1.f182110o;
            Object objF = IntrinsicsKt.m151432f();
            int i4 = channelFlowTransformLatest$flowCollect$3$1$emit$1.f182112q;
            if (i4 == 0) {
                ResultKt.m150695b(obj2);
                Job job = (Job) this.f182099b.f175969b;
                if (job != null) {
                    job.mo148631c(new ChildCancelledException());
                    channelFlowTransformLatest$flowCollect$3$1$emit$1.f182107l = this;
                    channelFlowTransformLatest$flowCollect$3$1$emit$1.f182108m = obj;
                    channelFlowTransformLatest$flowCollect$3$1$emit$1.f182109n = job;
                    channelFlowTransformLatest$flowCollect$3$1$emit$1.f182112q = 1;
                    if (job.mo148636r0(channelFlowTransformLatest$flowCollect$3$1$emit$1) == objF) {
                        return objF;
                    }
                }
                c252151 = this;
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = channelFlowTransformLatest$flowCollect$3$1$emit$1.f182108m;
                c252151 = (C252151) channelFlowTransformLatest$flowCollect$3$1$emit$1.f182107l;
                ResultKt.m150695b(obj2);
            }
            c252151.f182099b.f175969b = BuildersKt__Builders_commonKt.m158294d(c252151.f182100c, null, CoroutineStart.UNDISPATCHED, new AnonymousClass2(c252151.f182101d, c252151.f182102f, obj, null), 1, null);
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChannelFlowTransformLatest$flowCollect$3(ChannelFlowTransformLatest channelFlowTransformLatest, FlowCollector flowCollector, Continuation continuation) {
        super(2, continuation);
        this.f182097n = channelFlowTransformLatest;
        this.f182098o = flowCollector;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ChannelFlowTransformLatest$flowCollect$3 channelFlowTransformLatest$flowCollect$3 = new ChannelFlowTransformLatest$flowCollect$3(this.f182097n, this.f182098o, continuation);
        channelFlowTransformLatest$flowCollect$3.f182096m = obj;
        return channelFlowTransformLatest$flowCollect$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ChannelFlowTransformLatest$flowCollect$3) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f182095l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.f182096m;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ChannelFlowTransformLatest channelFlowTransformLatest = this.f182097n;
            Flow flow = channelFlowTransformLatest.flow;
            C252151 c252151 = new C252151(objectRef, coroutineScope, channelFlowTransformLatest, this.f182098o);
            this.f182095l = 1;
            if (flow.collect(c252151, this) == objF) {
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
