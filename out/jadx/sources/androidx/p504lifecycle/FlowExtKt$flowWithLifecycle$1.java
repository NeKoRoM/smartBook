package androidx.p504lifecycle;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/channels/ProducerScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1", m151441f = "FlowExt.kt", m151442l = {91}, m151443m = "invokeSuspend")
final class FlowExtKt$flowWithLifecycle$1 extends SuspendLambda implements Function2<ProducerScope<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f38149l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f38150m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Lifecycle f38151n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Lifecycle.State f38152o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Flow f38153p;

    /* JADX INFO: renamed from: androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1 */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1", m151441f = "FlowExt.kt", m151442l = {92}, m151443m = "invokeSuspend")
    static final class C23641 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f38154l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ Flow f38155m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ ProducerScope f38156n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C23641(Flow flow, ProducerScope producerScope, Continuation continuation) {
            super(2, continuation);
            this.f38155m = flow;
            this.f38156n = producerScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C23641(this.f38155m, this.f38156n, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C23641) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f38154l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                Flow flow = this.f38155m;
                final ProducerScope producerScope = this.f38156n;
                FlowCollector flowCollector = new FlowCollector() { // from class: androidx.lifecycle.FlowExtKt.flowWithLifecycle.1.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        Object objMo147631H = producerScope.mo147631H(obj2, continuation);
                        return objMo147631H == IntrinsicsKt.m151432f() ? objMo147631H : Unit.f175455a;
                    }
                };
                this.f38154l = 1;
                if (flow.collect(flowCollector, this) == objF) {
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
    FlowExtKt$flowWithLifecycle$1(Lifecycle lifecycle, Lifecycle.State state, Flow flow, Continuation continuation) {
        super(2, continuation);
        this.f38151n = lifecycle;
        this.f38152o = state;
        this.f38153p = flow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FlowExtKt$flowWithLifecycle$1 flowExtKt$flowWithLifecycle$1 = new FlowExtKt$flowWithLifecycle$1(this.f38151n, this.f38152o, this.f38153p, continuation);
        flowExtKt$flowWithLifecycle$1.f38150m = obj;
        return flowExtKt$flowWithLifecycle$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope producerScope, Continuation continuation) {
        return ((FlowExtKt$flowWithLifecycle$1) create(producerScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f38149l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            ProducerScope producerScope2 = (ProducerScope) this.f38150m;
            Lifecycle lifecycle = this.f38151n;
            Lifecycle.State state = this.f38152o;
            C23641 c23641 = new C23641(this.f38153p, producerScope2, null);
            this.f38150m = producerScope2;
            this.f38149l = 1;
            if (RepeatOnLifecycleKt.m31415a(lifecycle, state, c23641, this) == objF) {
                return objF;
            }
            producerScope = producerScope2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            producerScope = (ProducerScope) this.f38150m;
            ResultKt.m150695b(obj);
        }
        SendChannel.DefaultImpls.m158990a(producerScope, null, 1, null);
        return Unit.f175455a;
    }
}
