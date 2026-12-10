package androidx.p504lifecycle.p505compose;

import androidx.compose.runtime.ProduceStateScope;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.RepeatOnLifecycleKt;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/compose/runtime/ProduceStateScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1", m151441f = "FlowExt.kt", m151442l = {172}, m151443m = "invokeSuspend")
final class FlowExtKt$collectAsStateWithLifecycle$1$1 extends SuspendLambda implements Function2<ProduceStateScope<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f38407l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f38408m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Lifecycle f38409n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Lifecycle.State f38410o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ CoroutineContext f38411p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Flow f38412q;

    /* JADX INFO: renamed from: androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1 */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1", m151441f = "FlowExt.kt", m151442l = {174, 175}, m151443m = "invokeSuspend")
    static final class C23831 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f38413l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ CoroutineContext f38414m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Flow f38415n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ ProduceStateScope f38416o;

        /* JADX INFO: renamed from: androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1$2, reason: invalid class name */
        /* JADX INFO: loaded from: classes5.dex */
        @Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1$1$2", m151441f = "FlowExt.kt", m151442l = {176}, m151443m = "invokeSuspend")
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            int f38418l;

            /* JADX INFO: renamed from: m */
            final /* synthetic */ Flow f38419m;

            /* JADX INFO: renamed from: n */
            final /* synthetic */ ProduceStateScope f38420n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(Flow flow, ProduceStateScope produceStateScope, Continuation continuation) {
                super(2, continuation);
                this.f38419m = flow;
                this.f38420n = produceStateScope;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.f38419m, this.f38420n, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f38418l;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    Flow flow = this.f38419m;
                    final ProduceStateScope produceStateScope = this.f38420n;
                    FlowCollector flowCollector = new FlowCollector() { // from class: androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle.1.1.1.2.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            produceStateScope.setValue(obj2);
                            return Unit.f175455a;
                        }
                    };
                    this.f38418l = 1;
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
        C23831(CoroutineContext coroutineContext, Flow flow, ProduceStateScope produceStateScope, Continuation continuation) {
            super(2, continuation);
            this.f38414m = coroutineContext;
            this.f38415n = flow;
            this.f38416o = produceStateScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C23831(this.f38414m, this.f38415n, this.f38416o, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C23831) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f38413l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                if (Intrinsics.m151739e(this.f38414m, EmptyCoroutineContext.f175698b)) {
                    Flow flow = this.f38415n;
                    final ProduceStateScope produceStateScope = this.f38416o;
                    FlowCollector flowCollector = new FlowCollector() { // from class: androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle.1.1.1.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            produceStateScope.setValue(obj2);
                            return Unit.f175455a;
                        }
                    };
                    this.f38413l = 1;
                    if (flow.collect(flowCollector, this) == objF) {
                        return objF;
                    }
                } else {
                    CoroutineContext coroutineContext = this.f38414m;
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.f38415n, this.f38416o, null);
                    this.f38413l = 2;
                    if (BuildersKt.m158288g(coroutineContext, anonymousClass2, this) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i3 != 1 && i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowExtKt$collectAsStateWithLifecycle$1$1(Lifecycle lifecycle, Lifecycle.State state, CoroutineContext coroutineContext, Flow flow, Continuation continuation) {
        super(2, continuation);
        this.f38409n = lifecycle;
        this.f38410o = state;
        this.f38411p = coroutineContext;
        this.f38412q = flow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FlowExtKt$collectAsStateWithLifecycle$1$1 flowExtKt$collectAsStateWithLifecycle$1$1 = new FlowExtKt$collectAsStateWithLifecycle$1$1(this.f38409n, this.f38410o, this.f38411p, this.f38412q, continuation);
        flowExtKt$collectAsStateWithLifecycle$1$1.f38408m = obj;
        return flowExtKt$collectAsStateWithLifecycle$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ProduceStateScope produceStateScope, Continuation continuation) {
        return ((FlowExtKt$collectAsStateWithLifecycle$1$1) create(produceStateScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f38407l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            ProduceStateScope produceStateScope = (ProduceStateScope) this.f38408m;
            Lifecycle lifecycle = this.f38409n;
            Lifecycle.State state = this.f38410o;
            C23831 c23831 = new C23831(this.f38411p, this.f38412q, produceStateScope, null);
            this.f38407l = 1;
            if (RepeatOnLifecycleKt.m31415a(lifecycle, state, c23831, this) == objF) {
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
