package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.SupervisorKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class yo1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final lo1 f161501a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22874z4 f161502b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final c20 f161503c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C22737xa f161504d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final CoroutineScope f161505e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final Context f161506f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final InterfaceC22476t1 f161507g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final re0 f161508h;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final C21459db f161509i;

    /* JADX INFO: renamed from: j */
    @NotNull
    private final zn1 f161510j;

    /* JADX INFO: renamed from: k */
    @NotNull
    private final C21727he f161511k;

    /* JADX INFO: renamed from: l */
    @NotNull
    private final C21968l3 f161512l;

    /* JADX INFO: renamed from: m */
    @NotNull
    private final fq1 f161513m;

    /* JADX INFO: renamed from: n */
    @NotNull
    private final cp1 f161514n;

    /* JADX INFO: renamed from: o */
    @NotNull
    private final qe0 f161515o;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yo1$a */
    /* JADX INFO: loaded from: classes.dex */
    public interface InterfaceC22851a {
        /* JADX INFO: renamed from: a */
        void mo135529a(@NotNull C22224p3 c22224p3);

        /* JADX INFO: renamed from: a */
        void mo135530a(@NotNull C22737xa c22737xa, @NotNull b20 b20Var);
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yo1$b */
    /* JADX INFO: loaded from: classes3.dex */
    @DebugMetadata(m151440c = "com.monetization.ads.core.initializer.SdkInitializer$initialize$1", m151441f = "SdkInitializer.kt", m151442l = {77, 79, 80}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    static final class C22852b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b */
        C22874z4 f161516b;

        /* JADX INFO: renamed from: c */
        EnumC22809y4 f161517c;

        /* JADX INFO: renamed from: d */
        yo1 f161518d;

        /* JADX INFO: renamed from: e */
        int f161519e;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ InterfaceC22851a f161521g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22852b(InterfaceC22851a interfaceC22851a, Continuation<? super C22852b> continuation) {
            super(2, continuation);
            this.f161521g = interfaceC22851a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return yo1.this.new C22852b(this.f161521g, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return yo1.this.new C22852b(this.f161521g, (Continuation) obj2).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x008a A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:23:0x008b  */
        /* JADX WARN: Code duplicated, block: B:26:0x0096  */
        /* JADX WARN: Code duplicated, block: B:27:0x00c7  */
        /* JADX WARN: Code duplicated, block: B:29:0x00cb  */
        /* JADX WARN: Code duplicated, block: B:31:0x00e3  */
        /* JADX WARN: Code duplicated, block: B:32:0x00ee  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            C22874z4 c22874z4;
            yo1 yo1Var;
            EnumC22809y4 enumC22809y4;
            EnumC22809y4 enumC22809y5;
            C22874z4 c22874z5;
            EnumC22809y4 enumC22809y6;
            C22874z4 c22874z6;
            io1 io1Var;
            sa2 error;
            C22224p3 c22224p3M141003k;
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f161519e;
            if (i3 != 0) {
                if (i3 == 1) {
                    yo1Var = this.f161518d;
                    enumC22809y4 = this.f161517c;
                    c22874z4 = this.f161516b;
                    ResultKt.m150695b(obj);
                } else if (i3 == 2) {
                    yo1Var = this.f161518d;
                    enumC22809y5 = this.f161517c;
                    c22874z5 = this.f161516b;
                    ResultKt.m150695b(obj);
                    this.f161516b = c22874z5;
                    this.f161517c = enumC22809y5;
                    this.f161518d = null;
                    this.f161519e = 3;
                    obj = yo1.m143291b(yo1Var, this);
                    if (obj == objF) {
                        return objF;
                    }
                    enumC22809y6 = enumC22809y5;
                    c22874z6 = c22874z5;
                } else {
                    if (i3 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    enumC22809y6 = this.f161517c;
                    c22874z6 = this.f161516b;
                    ResultKt.m150695b(obj);
                }
                io1Var = (io1) obj;
                c22874z6.m143497a(enumC22809y6);
                if (io1Var instanceof io1.C21808b) {
                    yo1.this.f161514n.m134997a(((io1.C21808b) io1Var).m137559a());
                    yo1.this.f161513m.m136274a();
                    tw0.m141246a();
                    this.f161521g.mo135530a(yo1.this.f161504d, yo1.this.f161503c.m134686c());
                } else if (io1Var instanceof io1.C21807a) {
                    C21968l3 c21968l3 = yo1.this.f161512l;
                    error = ((io1.C21807a) io1Var).m137558a();
                    c21968l3.getClass();
                    Intrinsics.m151744j(error, "error");
                    if (error instanceof C21898k3) {
                        c22224p3M141003k = C22350r3.a.m140228a(null, ((C21898k3) error).m137914a());
                    } else {
                        c22224p3M141003k = C22485t6.m141003k();
                    }
                    yo1.this.f161514n.m134996a(c22224p3M141003k);
                    this.f161521g.mo135529a(c22224p3M141003k);
                }
                yo1.this.f161511k.m136970a();
                return Unit.f175455a;
            }
            ResultKt.m150695b(obj);
            c22874z4 = yo1.this.f161502b;
            EnumC22809y4 adLoadingPhaseType = EnumC22809y4.f161263j;
            yo1Var = yo1.this;
            c22874z4.getClass();
            Intrinsics.m151744j(adLoadingPhaseType, "adLoadingPhaseType");
            c22874z4.m143499a(adLoadingPhaseType, null);
            yo1.m143299i(yo1Var);
            yo1.m143300j(yo1Var);
            yo1.m143298h(yo1Var);
            this.f161516b = c22874z4;
            this.f161517c = adLoadingPhaseType;
            this.f161518d = yo1Var;
            this.f161519e = 1;
            if (yo1.m143289a(yo1Var, this) == objF) {
                return objF;
            }
            enumC22809y4 = adLoadingPhaseType;
            yo1.m143301k(yo1Var);
            this.f161516b = c22874z4;
            this.f161517c = enumC22809y4;
            this.f161518d = yo1Var;
            this.f161519e = 2;
            if (yo1.m143293c(yo1Var, this) == objF) {
                return objF;
            }
            enumC22809y5 = enumC22809y4;
            c22874z5 = c22874z4;
            this.f161516b = c22874z5;
            this.f161517c = enumC22809y5;
            this.f161518d = null;
            this.f161519e = 3;
            obj = yo1.m143291b(yo1Var, this);
            if (obj == objF) {
                return objF;
            }
            enumC22809y6 = enumC22809y5;
            c22874z6 = c22874z5;
            io1Var = (io1) obj;
            c22874z6.m143497a(enumC22809y6);
            if (io1Var instanceof io1.C21808b) {
                yo1.this.f161514n.m134997a(((io1.C21808b) io1Var).m137559a());
                yo1.this.f161513m.m136274a();
                tw0.m141246a();
                this.f161521g.mo135530a(yo1.this.f161504d, yo1.this.f161503c.m134686c());
            } else if (io1Var instanceof io1.C21807a) {
                C21968l3 c21968l4 = yo1.this.f161512l;
                error = ((io1.C21807a) io1Var).m137558a();
                c21968l4.getClass();
                Intrinsics.m151744j(error, "error");
                if (error instanceof C21898k3) {
                    c22224p3M141003k = C22350r3.a.m140228a(null, ((C21898k3) error).m137914a());
                } else {
                    c22224p3M141003k = C22485t6.m141003k();
                }
                yo1.this.f161514n.m134996a(c22224p3M141003k);
                this.f161521g.mo135529a(c22224p3M141003k);
            }
            yo1.this.f161511k.m136970a();
            return Unit.f175455a;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ yo1(Context context, lo1 lo1Var, Executor executor, C22874z4 c22874z4, c20 c20Var, C22737xa c22737xa, int i3) {
        c20 c20VarM134688a;
        if ((i3 & 16) != 0) {
            int i4 = c20.f150733e;
            c20VarM134688a = c20.C21384a.m134688a(context);
        } else {
            c20VarM134688a = c20Var;
        }
        C22737xa c22737xa2 = (i3 & 32) != 0 ? new C22737xa() : c22737xa;
        CoroutineDispatcher coroutineDispatcherM158506b = ExecutorsKt.m158506b(executor);
        CoroutineScope coroutineScopeM158407a = CoroutineScopeKt.m158407a(coroutineDispatcherM158506b.plus(SupervisorKt.m158647b(null, 1, null)));
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this(context, lo1Var, executor, c22874z4, c20VarM134688a, c22737xa2, coroutineDispatcherM158506b, coroutineScopeM158407a, applicationContext, C21443d.m135172a(applicationContext, coroutineDispatcherM158506b), new re0(c20VarM134688a), new C21459db(coroutineDispatcherM158506b), new zn1(applicationContext, lo1Var, c20VarM134688a, c22737xa2, coroutineDispatcherM158506b), new C21727he(applicationContext, lo1Var), new C21968l3(), new fq1(applicationContext), new cp1(lo1Var.mo138625b()));
    }

    @JvmOverloads
    public yo1(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull Executor threadExecutor, @NotNull C22874z4 adLoadingPhasesManager, @NotNull c20 environmentController, @NotNull C22737xa advertisingConfiguration, @NotNull CoroutineDispatcher coroutineDispatcher, @NotNull CoroutineScope coroutineScope, @NotNull Context applicationContext, @NotNull InterfaceC22476t1 adBlockerController, @NotNull re0 identifiersLoader, @NotNull C21459db advertisingInfoLoader, @NotNull zn1 sdkConfigurationLoaderHolder, @NotNull C21727he appStartFalseClickTracker, @NotNull C21968l3 adFetchErrorProvider, @NotNull fq1 sdkVersionValidator, @NotNull cp1 sdkInitializerReporter) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(threadExecutor, "threadExecutor");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(environmentController, "environmentController");
        Intrinsics.m151744j(advertisingConfiguration, "advertisingConfiguration");
        Intrinsics.m151744j(coroutineDispatcher, "coroutineDispatcher");
        Intrinsics.m151744j(coroutineScope, "coroutineScope");
        Intrinsics.m151744j(applicationContext, "applicationContext");
        Intrinsics.m151744j(adBlockerController, "adBlockerController");
        Intrinsics.m151744j(identifiersLoader, "identifiersLoader");
        Intrinsics.m151744j(advertisingInfoLoader, "advertisingInfoLoader");
        Intrinsics.m151744j(sdkConfigurationLoaderHolder, "sdkConfigurationLoaderHolder");
        Intrinsics.m151744j(appStartFalseClickTracker, "appStartFalseClickTracker");
        Intrinsics.m151744j(adFetchErrorProvider, "adFetchErrorProvider");
        Intrinsics.m151744j(sdkVersionValidator, "sdkVersionValidator");
        Intrinsics.m151744j(sdkInitializerReporter, "sdkInitializerReporter");
        this.f161501a = sdkEnvironmentModule;
        this.f161502b = adLoadingPhasesManager;
        this.f161503c = environmentController;
        this.f161504d = advertisingConfiguration;
        this.f161505e = coroutineScope;
        this.f161506f = applicationContext;
        this.f161507g = adBlockerController;
        this.f161508h = identifiersLoader;
        this.f161509i = advertisingInfoLoader;
        this.f161510j = sdkConfigurationLoaderHolder;
        this.f161511k = appStartFalseClickTracker;
        this.f161512l = adFetchErrorProvider;
        this.f161513m = sdkVersionValidator;
        this.f161514n = sdkInitializerReporter;
        b20 b20VarM134686c = environmentController.m134686c();
        int i3 = wp1.f160607l;
        this.f161515o = new qe0(b20VarM134686c, new C21648g4(wp1.C22708a.m142505a()));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: a */
    public static final Object m143289a(yo1 yo1Var, Continuation continuation) {
        zo1 zo1Var;
        C22874z4 c22874z4;
        EnumC22809y4 enumC22809y4;
        yo1Var.getClass();
        if (continuation instanceof zo1) {
            zo1Var = (zo1) continuation;
            int i3 = zo1Var.f161981f;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                zo1Var.f161981f = i3 - Integer.MIN_VALUE;
            } else {
                zo1Var = new zo1(yo1Var, continuation);
            }
        } else {
            zo1Var = new zo1(yo1Var, continuation);
        }
        Object obj = zo1Var.f161979d;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = zo1Var.f161981f;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            C22874z4 c22874z5 = yo1Var.f161502b;
            EnumC22809y4 adLoadingPhaseType = EnumC22809y4.f161264k;
            c22874z5.getClass();
            Intrinsics.m151744j(adLoadingPhaseType, "adLoadingPhaseType");
            c22874z5.m143499a(adLoadingPhaseType, null);
            InterfaceC22476t1 interfaceC22476t1 = yo1Var.f161507g;
            zo1Var.f161977b = c22874z5;
            zo1Var.f161978c = adLoadingPhaseType;
            zo1Var.f161981f = 1;
            if (interfaceC22476t1.mo140928a(zo1Var) == objF) {
                return objF;
            }
            c22874z4 = c22874z5;
            enumC22809y4 = adLoadingPhaseType;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            enumC22809y4 = zo1Var.f161978c;
            c22874z4 = zo1Var.f161977b;
            ResultKt.m150695b(obj);
        }
        Unit unit = Unit.f175455a;
        c22874z4.m143497a(enumC22809y4);
        return unit;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: b */
    public static final Object m143291b(yo1 yo1Var, Continuation continuation) {
        ap1 ap1Var;
        C22874z4 c22874z4;
        EnumC22809y4 enumC22809y4;
        yo1Var.getClass();
        if (continuation instanceof ap1) {
            ap1Var = (ap1) continuation;
            int i3 = ap1Var.f150038f;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ap1Var.f150038f = i3 - Integer.MIN_VALUE;
            } else {
                ap1Var = new ap1(yo1Var, continuation);
            }
        } else {
            ap1Var = new ap1(yo1Var, continuation);
        }
        Object obj = ap1Var.f150036d;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = ap1Var.f150038f;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            C22874z4 c22874z5 = yo1Var.f161502b;
            EnumC22809y4 adLoadingPhaseType = EnumC22809y4.f161265l;
            c22874z5.getClass();
            Intrinsics.m151744j(adLoadingPhaseType, "adLoadingPhaseType");
            c22874z5.m143499a(adLoadingPhaseType, null);
            zn1 zn1Var = yo1Var.f161510j;
            ap1Var.f150034b = c22874z5;
            ap1Var.f150035c = adLoadingPhaseType;
            ap1Var.f150038f = 1;
            Object objM143600a = zn1Var.m143600a(ap1Var);
            if (objM143600a == objF) {
                return objF;
            }
            c22874z4 = c22874z5;
            obj = objM143600a;
            enumC22809y4 = adLoadingPhaseType;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            enumC22809y4 = ap1Var.f150035c;
            c22874z4 = ap1Var.f150034b;
            ResultKt.m150695b(obj);
        }
        io1 io1Var = (io1) obj;
        c22874z4.m143497a(enumC22809y4);
        return io1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: c */
    public static final Object m143293c(yo1 yo1Var, Continuation continuation) {
        bp1 bp1Var;
        EnumC22809y4 adLoadingPhaseType;
        C22874z4 c22874z4;
        yo1Var.getClass();
        if (continuation instanceof bp1) {
            bp1Var = (bp1) continuation;
            int i3 = bp1Var.f150576g;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bp1Var.f150576g = i3 - Integer.MIN_VALUE;
            } else {
                bp1Var = new bp1(yo1Var, continuation);
            }
        } else {
            bp1Var = new bp1(yo1Var, continuation);
        }
        Object obj = bp1Var.f150574e;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = bp1Var.f150576g;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            C22874z4 c22874z5 = yo1Var.f161502b;
            adLoadingPhaseType = EnumC22809y4.f161257d;
            c22874z5.getClass();
            Intrinsics.m151744j(adLoadingPhaseType, "adLoadingPhaseType");
            c22874z5.m143499a(adLoadingPhaseType, null);
            C21459db c21459db = yo1Var.f161509i;
            Context context = yo1Var.f161506f;
            bp1Var.f150571b = yo1Var;
            bp1Var.f150572c = c22874z5;
            bp1Var.f150573d = adLoadingPhaseType;
            bp1Var.f150576g = 1;
            Object objM135312a = c21459db.m135312a(context, bp1Var);
            if (objM135312a == objF) {
                return objF;
            }
            c22874z4 = c22874z5;
            obj = objM135312a;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            EnumC22809y4 enumC22809y4 = bp1Var.f150573d;
            c22874z4 = bp1Var.f150572c;
            yo1 yo1Var2 = bp1Var.f150571b;
            ResultKt.m150695b(obj);
            adLoadingPhaseType = enumC22809y4;
            yo1Var = yo1Var2;
        }
        C21320bb c21320bb = (C21320bb) obj;
        if (c21320bb != null) {
            yo1Var.f161504d.m142689a(c21320bb.m134283a());
            yo1Var.f161504d.m142691b(c21320bb.m134285c());
            yo1Var.f161504d.m142690a(c21320bb.m134284b());
        }
        Unit unit = Unit.f175455a;
        c22874z4.m143497a(adLoadingPhaseType);
        return unit;
    }

    /* JADX INFO: renamed from: h */
    public static final void m143298h(yo1 yo1Var) {
        C21858jc.m137729a(yo1Var.f161506f, yo1Var.f161501a.mo138625b());
    }

    /* JADX INFO: renamed from: i */
    public static final void m143299i(yo1 yo1Var) {
        yo1Var.getClass();
        int i3 = C22174oc.f156238b;
        C22174oc.m139401a(yo1Var.f161506f);
    }

    /* JADX INFO: renamed from: j */
    public static final void m143300j(yo1 yo1Var) {
        int i3 = x02.f160712c;
        x02.m142596a(yo1Var.f161506f, yo1Var.f161501a.mo138625b());
    }

    /* JADX INFO: renamed from: k */
    public static final void m143301k(yo1 yo1Var) {
        C22874z4 c22874z4 = yo1Var.f161502b;
        EnumC22809y4 adLoadingPhaseType = EnumC22809y4.f161262i;
        c22874z4.getClass();
        Intrinsics.m151744j(adLoadingPhaseType, "adLoadingPhaseType");
        c22874z4.m143499a(adLoadingPhaseType, null);
        yo1Var.f161515o.m140041a(yo1Var.f161506f, yo1Var.f161508h.m140296a());
        Unit unit = Unit.f175455a;
        c22874z4.m143497a(adLoadingPhaseType);
    }

    /* JADX INFO: renamed from: a */
    public final void m143302a() {
        JobKt__JobKt.m158548i(this.f161505e.getCoroutineContext(), null, 1, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m143303a(@NotNull InterfaceC22851a initializationListener) {
        Intrinsics.m151744j(initializationListener, "initializationListener");
        BuildersKt__Builders_commonKt.m158294d(this.f161505e, null, null, new C22852b(initializationListener, null), 3, null);
    }
}
