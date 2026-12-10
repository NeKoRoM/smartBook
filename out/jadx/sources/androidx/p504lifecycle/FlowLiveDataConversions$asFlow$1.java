package androidx.p504lifecycle;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.InterfaceC13347c3;
import io.appmetrica.analytics.BuildConfig;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/channels/ProducerScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1", m151441f = "FlowLiveData.kt", m151442l = {107, InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 113, BuildConfig.API_LEVEL}, m151443m = "invokeSuspend")
final class FlowLiveDataConversions$asFlow$1 extends SuspendLambda implements Function2<ProducerScope<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f38158l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f38159m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ LiveData f38160n;

    /* JADX INFO: renamed from: androidx.lifecycle.FlowLiveDataConversions$asFlow$1$1 */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1$1", m151441f = "FlowLiveData.kt", m151442l = {}, m151443m = "invokeSuspend")
    static final class C23651 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f38161l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ LiveData f38162m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Observer f38163n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C23651(LiveData liveData, Observer observer, Continuation continuation) {
            super(2, continuation);
            this.f38162m = liveData;
            this.f38163n = observer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C23651(this.f38162m, this.f38163n, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C23651) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            if (this.f38161l != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            this.f38162m.m31381j(this.f38163n);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.FlowLiveDataConversions$asFlow$1$2 */
    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1$2", m151441f = "FlowLiveData.kt", m151442l = {}, m151443m = "invokeSuspend")
    static final class C23662 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f38164l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ LiveData f38165m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Observer f38166n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C23662(LiveData liveData, Observer observer, Continuation continuation) {
            super(2, continuation);
            this.f38165m = liveData;
            this.f38166n = observer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C23662(this.f38165m, this.f38166n, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C23662) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            if (this.f38164l != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            this.f38165m.m31381j(this.f38166n);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.FlowLiveDataConversions$asFlow$1$3 */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1$3", m151441f = "FlowLiveData.kt", m151442l = {}, m151443m = "invokeSuspend")
    static final class C23673 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f38167l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ LiveData f38168m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Observer f38169n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C23673(LiveData liveData, Observer observer, Continuation continuation) {
            super(2, continuation);
            this.f38168m = liveData;
            this.f38169n = observer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C23673(this.f38168m, this.f38169n, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C23673) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            if (this.f38167l != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            this.f38168m.mo31383n(this.f38169n);
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowLiveDataConversions$asFlow$1(LiveData liveData, Continuation continuation) {
        super(2, continuation);
        this.f38160n = liveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final void m31320i(ProducerScope producerScope, Object obj) {
        producerScope.mo147629A(obj);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FlowLiveDataConversions$asFlow$1 flowLiveDataConversions$asFlow$1 = new FlowLiveDataConversions$asFlow$1(this.f38160n, continuation);
        flowLiveDataConversions$asFlow$1.f38159m = obj;
        return flowLiveDataConversions$asFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope producerScope, Continuation continuation) {
        return ((FlowLiveDataConversions$asFlow$1) create(producerScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008a A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.lifecycle.Observer] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v6 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Observer observer;
        Observer observer2;
        Object objF = IntrinsicsKt.m151432f();
        ?? r2 = this.f38158l;
        try {
            if (r2 != 0) {
                if (r2 == 1) {
                    Observer observer3 = (Observer) this.f38159m;
                    ResultKt.m150695b(obj);
                    observer = observer3;
                } else if (r2 == 2) {
                    Observer observer4 = (Observer) this.f38159m;
                    ResultKt.m150695b(obj);
                    observer2 = observer4;
                    this.f38159m = observer2;
                    this.f38158l = 3;
                    r2 = observer2;
                    if (DelayKt.m158437a(this) == objF) {
                        return objF;
                    }
                } else {
                    if (r2 != 3) {
                        if (r2 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Throwable th = (Throwable) this.f38159m;
                        ResultKt.m150695b(obj);
                        throw th;
                    }
                    Observer observer5 = (Observer) this.f38159m;
                    ResultKt.m150695b(obj);
                    r2 = observer5;
                }
                throw new KotlinNothingValueException();
            }
            ResultKt.m150695b(obj);
            final ProducerScope producerScope = (ProducerScope) this.f38159m;
            Observer observer6 = new Observer() { // from class: androidx.lifecycle.c
                @Override // androidx.p504lifecycle.Observer
                /* JADX INFO: renamed from: a */
                public final void mo30816a(Object obj2) {
                    FlowLiveDataConversions$asFlow$1.m31320i(producerScope, obj2);
                }
            };
            MainCoroutineDispatcher mainCoroutineDispatcherMo158676G0 = Dispatchers.m158455c().mo158676G0();
            C23651 c23651 = new C23651(this.f38160n, observer6, null);
            this.f38159m = observer6;
            this.f38158l = 1;
            observer = observer6;
            if (BuildersKt.m158288g(mainCoroutineDispatcherMo158676G0, c23651, this) == objF) {
                return objF;
            }
            MainCoroutineDispatcher mainCoroutineDispatcherMo158676G1 = Dispatchers.m158455c().mo158676G0();
            C23662 c23662 = new C23662(this.f38160n, observer, null);
            this.f38159m = observer;
            this.f38158l = 2;
            observer2 = observer;
            if (BuildersKt.m158288g(mainCoroutineDispatcherMo158676G1, c23662, this) == objF) {
                return objF;
            }
            this.f38159m = observer2;
            this.f38158l = 3;
            r2 = observer2;
            if (DelayKt.m158437a(this) == objF) {
                return objF;
            }
            throw new KotlinNothingValueException();
        } catch (Throwable th2) {
            CoroutineContext coroutineContextPlus = Dispatchers.m158455c().mo158676G0().plus(NonCancellable.f180804b);
            C23673 c23673 = new C23673(this.f38160n, r2, null);
            this.f38159m = th2;
            this.f38158l = 4;
            if (BuildersKt.m158288g(coroutineContextPlus, c23673, this) == objF) {
                return objF;
            }
            throw th2;
        }
    }
}
