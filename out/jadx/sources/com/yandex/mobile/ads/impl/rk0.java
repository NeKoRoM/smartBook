package com.yandex.mobile.ads.impl;

import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class rk0 extends i92 {

    /* JADX INFO: renamed from: b */
    @NotNull
    private final la0 f157798b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final sw1 f157799c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final ka0 f157800d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final ja0 f157801e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final ia0 f157802f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final ma0 f157803g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final C22714wu f157804h;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final C21659g9 f157805i;

    /* JADX INFO: renamed from: j */
    @NotNull
    private final C21457d9 f157806j;

    /* JADX INFO: renamed from: k */
    @NotNull
    private final C21253a9 f157807k;

    /* JADX INFO: renamed from: l */
    @NotNull
    private final av0 f157808l;

    /* JADX INFO: renamed from: m */
    @NotNull
    private final MutableStateFlow<C22408rv> f157809m;

    /* JADX INFO: renamed from: n */
    @NotNull
    private final StateFlow<C22408rv> f157810n;

    /* JADX INFO: renamed from: o */
    @NotNull
    private final Channel<InterfaceC22273pv> f157811o;

    /* JADX INFO: renamed from: p */
    @NotNull
    private final Flow<InterfaceC22273pv> f157812p;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rk0$a */
    /* JADX INFO: loaded from: classes7.dex */
    @DebugMetadata(m151440c = "com.yandex.mobile.ads.features.debugpanel.ui.viewmodel.IntegrationInspectorViewModel$sendEvent$1", m151441f = "IntegrationInspectorViewModel.kt", m151442l = {158}, m151443m = "invokeSuspend")
    static final class C22377a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b */
        int f157813b;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ InterfaceC22273pv f157815d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22377a(InterfaceC22273pv interfaceC22273pv, Continuation<? super C22377a> continuation) {
            super(2, continuation);
            this.f157815d = interfaceC22273pv;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return rk0.this.new C22377a(this.f157815d, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return rk0.this.new C22377a(this.f157815d, (Continuation) obj2).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f157813b;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                Channel channel = rk0.this.f157811o;
                InterfaceC22273pv interfaceC22273pv = this.f157815d;
                this.f157813b = 1;
                if (channel.mo147631H(interfaceC22273pv, this) == objF) {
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

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rk0$b */
    /* JADX INFO: loaded from: classes6.dex */
    @DebugMetadata(m151440c = "com.yandex.mobile.ads.features.debugpanel.ui.viewmodel.IntegrationInspectorViewModel$shareReport$1", m151441f = "IntegrationInspectorViewModel.kt", m151442l = {131}, m151443m = "invokeSuspend")
    static final class C22378b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b */
        int f157816b;

        C22378b(Continuation<? super C22378b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return rk0.this.new C22378b(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return rk0.this.new C22378b((Continuation) obj2).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            InterfaceC22273pv cVar;
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f157816b;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                la0 la0Var = rk0.this.f157798b;
                this.f157816b = 1;
                obj = la0Var.m138505a(this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            yg0 yg0Var = (yg0) obj;
            if (yg0Var instanceof yg0.C22838c) {
                cVar = new InterfaceC22273pv.d(((yg0.C22838c) yg0Var).m143239a());
            } else if (yg0Var instanceof yg0.C22836a) {
                cVar = new InterfaceC22273pv.c(((yg0.C22836a) yg0Var).m143238a());
            } else {
                if (!(yg0Var instanceof yg0.C22837b)) {
                    throw new NoWhenBranchMatchedException();
                }
                cVar = InterfaceC22273pv.b.f156967a;
            }
            rk0.this.m140361a(cVar);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rk0$c */
    /* JADX INFO: loaded from: classes12.dex */
    @DebugMetadata(m151440c = "com.yandex.mobile.ads.features.debugpanel.ui.viewmodel.IntegrationInspectorViewModel$showMessage$1", m151441f = "IntegrationInspectorViewModel.kt", m151442l = {144}, m151443m = "invokeSuspend")
    static final class C22379c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b */
        int f157818b;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ String f157820d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22379c(String str, Continuation<? super C22379c> continuation) {
            super(2, continuation);
            this.f157820d = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return rk0.this.new C22379c(this.f157820d, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return rk0.this.new C22379c(this.f157820d, (Continuation) obj2).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f157818b;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                Channel channel = rk0.this.f157811o;
                InterfaceC22273pv.e eVar = new InterfaceC22273pv.e(this.f157820d);
                this.f157818b = 1;
                if (channel.mo147631H(eVar, this) == objF) {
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

    public rk0(@NotNull la0 getInspectorReportUseCase, @NotNull sw1 switchDebugErrorIndicatorVisibilityUseCase, @NotNull ka0 getDebugPanelFeedDataUseCase, @NotNull ja0 getAdUnitsDataUseCase, @NotNull ia0 getAdUnitDataUseCase, @NotNull ma0 getMediationNetworkDataUseCase, @NotNull C22714wu debugPanelFeedUiMapper, @NotNull C21659g9 adUnitsUiMapper, @NotNull C21457d9 adUnitUiMapper, @NotNull C21253a9 adUnitMediationAdapterUiMapper, @NotNull av0 mediationNetworkUiMapper) {
        Intrinsics.m151744j(getInspectorReportUseCase, "getInspectorReportUseCase");
        Intrinsics.m151744j(switchDebugErrorIndicatorVisibilityUseCase, "switchDebugErrorIndicatorVisibilityUseCase");
        Intrinsics.m151744j(getDebugPanelFeedDataUseCase, "getDebugPanelFeedDataUseCase");
        Intrinsics.m151744j(getAdUnitsDataUseCase, "getAdUnitsDataUseCase");
        Intrinsics.m151744j(getAdUnitDataUseCase, "getAdUnitDataUseCase");
        Intrinsics.m151744j(getMediationNetworkDataUseCase, "getMediationNetworkDataUseCase");
        Intrinsics.m151744j(debugPanelFeedUiMapper, "debugPanelFeedUiMapper");
        Intrinsics.m151744j(adUnitsUiMapper, "adUnitsUiMapper");
        Intrinsics.m151744j(adUnitUiMapper, "adUnitUiMapper");
        Intrinsics.m151744j(adUnitMediationAdapterUiMapper, "adUnitMediationAdapterUiMapper");
        Intrinsics.m151744j(mediationNetworkUiMapper, "mediationNetworkUiMapper");
        this.f157798b = getInspectorReportUseCase;
        this.f157799c = switchDebugErrorIndicatorVisibilityUseCase;
        this.f157800d = getDebugPanelFeedDataUseCase;
        this.f157801e = getAdUnitsDataUseCase;
        this.f157802f = getAdUnitDataUseCase;
        this.f157803g = getMediationNetworkDataUseCase;
        this.f157804h = debugPanelFeedUiMapper;
        this.f157805i = adUnitsUiMapper;
        this.f157806j = adUnitUiMapper;
        this.f157807k = adUnitMediationAdapterUiMapper;
        this.f157808l = mediationNetworkUiMapper;
        MutableStateFlow<C22408rv> mutableStateFlowM159308a = StateFlowKt.m159308a(new C22408rv(null, AbstractC22407ru.d.f157991b, false, CollectionsKt.m151042n()));
        this.f157809m = mutableStateFlowM159308a;
        this.f157810n = FlowKt.m159099c(mutableStateFlowM159308a);
        Channel<InterfaceC22273pv> channelM158891b = ChannelKt.m158891b(0, null, null, 7, null);
        this.f157811o = channelM158891b;
        this.f157812p = FlowKt.m159089U(channelM158891b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final Job m140361a(InterfaceC22273pv interfaceC22273pv) {
        return BuildersKt__Builders_commonKt.m158294d(m137384b(), null, null, new C22377a(interfaceC22273pv, null), 3, null);
    }

    /* JADX INFO: renamed from: a */
    public static final void m140363a(rk0 rk0Var, C22408rv c22408rv) {
        Object value;
        MutableStateFlow<C22408rv> mutableStateFlow = rk0Var.f157809m;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, c22408rv));
    }

    /* JADX INFO: renamed from: a */
    private final void m140364a(String str) {
        BuildersKt__Builders_commonKt.m158294d(m137384b(), null, null, new C22379c(str, null), 3, null);
    }

    /* JADX INFO: renamed from: e */
    private final void m140369e() {
        BuildersKt__Builders_commonKt.m158294d(m137384b(), null, null, new C22378b(null), 3, null);
    }

    /* JADX INFO: renamed from: f */
    private final void m140371f() {
        BuildersKt__Builders_commonKt.m158294d(m137384b(), null, null, new sk0(this, false, null), 3, null);
    }

    /* JADX INFO: renamed from: m */
    public static final void m140378m(rk0 rk0Var) {
        Object value;
        C22408rv c22408rvM140507b = ((C22408rv) rk0Var.f157809m.getValue()).m140507b();
        if (c22408rvM140507b == null) {
            rk0Var.m140361a(InterfaceC22273pv.a.f156966a);
            return;
        }
        C22408rv c22408rvM140505a = C22408rv.m140505a(c22408rvM140507b, null, null, false, null, 11);
        MutableStateFlow<C22408rv> mutableStateFlow = rk0Var.f157809m;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, c22408rvM140505a));
    }

    /* JADX INFO: renamed from: a */
    public final void m140379a(@NotNull InterfaceC22211ov action) {
        Object value;
        Object value2;
        Object value3;
        Object value4;
        Intrinsics.m151744j(action, "action");
        if (action instanceof InterfaceC22211ov.a) {
            m140371f();
            return;
        }
        if (action instanceof InterfaceC22211ov.g) {
            m140369e();
            return;
        }
        if (action instanceof InterfaceC22211ov.e) {
            this.f157799c.m140884a();
            m140371f();
            return;
        }
        if (action instanceof InterfaceC22211ov.d) {
            C22408rv c22408rvM140507b = ((C22408rv) this.f157809m.getValue()).m140507b();
            if (c22408rvM140507b == null) {
                m140361a(InterfaceC22273pv.a.f156966a);
                return;
            }
            C22408rv c22408rvM140505a = C22408rv.m140505a(c22408rvM140507b, null, null, false, null, 11);
            MutableStateFlow<C22408rv> mutableStateFlow = this.f157809m;
            do {
                value4 = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value4, c22408rvM140505a));
            return;
        }
        if (action instanceof InterfaceC22211ov.c) {
            AbstractC22407ru.c cVar = AbstractC22407ru.c.f157990b;
            C22408rv c22408rv = (C22408rv) this.f157809m.getValue();
            C22408rv c22408rvM140505a2 = C22408rv.m140505a(c22408rv, c22408rv, cVar, false, null, 12);
            MutableStateFlow<C22408rv> mutableStateFlow2 = this.f157809m;
            do {
                value3 = mutableStateFlow2.getValue();
            } while (!mutableStateFlow2.compareAndSet(value3, c22408rvM140505a2));
            m140371f();
            return;
        }
        if (action instanceof InterfaceC22211ov.b) {
            AbstractC22407ru.a aVar = new AbstractC22407ru.a(((InterfaceC22211ov.b) action).m139544a());
            C22408rv c22408rv2 = (C22408rv) this.f157809m.getValue();
            C22408rv c22408rvM140505a3 = C22408rv.m140505a(c22408rv2, c22408rv2, aVar, false, null, 12);
            MutableStateFlow<C22408rv> mutableStateFlow3 = this.f157809m;
            do {
                value2 = mutableStateFlow3.getValue();
            } while (!mutableStateFlow3.compareAndSet(value2, c22408rvM140505a3));
            m140371f();
            return;
        }
        if (!(action instanceof InterfaceC22211ov.f)) {
            if (action instanceof InterfaceC22211ov.h) {
                m140364a(((InterfaceC22211ov.h) action).m139546a());
                return;
            }
            return;
        }
        AbstractC22407ru abstractC22407ruM140506a = ((C22408rv) this.f157809m.getValue()).m140506a();
        AbstractC22526tv.g gVarM139545a = ((InterfaceC22211ov.f) action).m139545a();
        AbstractC22407ru bVar = abstractC22407ruM140506a instanceof AbstractC22407ru.a ? new AbstractC22407ru.b(gVarM139545a) : new AbstractC22407ru.e(gVarM139545a.m141211f());
        C22408rv c22408rv3 = (C22408rv) this.f157809m.getValue();
        C22408rv c22408rvM140505a4 = C22408rv.m140505a(c22408rv3, c22408rv3, bVar, false, null, 12);
        MutableStateFlow<C22408rv> mutableStateFlow4 = this.f157809m;
        do {
            value = mutableStateFlow4.getValue();
        } while (!mutableStateFlow4.compareAndSet(value, c22408rvM140505a4));
        m140371f();
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final Flow<InterfaceC22273pv> m140380c() {
        return this.f157812p;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final StateFlow<C22408rv> m140381d() {
        return this.f157810n;
    }
}
