package com.yandex.mobile.ads.impl;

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
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class y50 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Flow<r50> f161285a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final i60 f161286b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final CoroutineScope f161287c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final Mutex f161288d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final MutableStateFlow<j60> f161289e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final StateFlow<q60> f161290f;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.y50$a */
    /* JADX INFO: loaded from: classes5.dex */
    @DebugMetadata(m151440c = "com.monetization.ads.feed.domain.FeedItemListUseCase$invoke$1", m151441f = "FeedItemListUseCase.kt", m151442l = {41}, m151443m = "invokeSuspend")
    static final class C22813a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b */
        int f161291b;

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.y50$a$a */
        /* JADX INFO: loaded from: classes4.dex */
        static final class a<T> implements FlowCollector {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ y50 f161293a;

            a(y50 y50Var) {
                this.f161293a = y50Var;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Object objM143081a;
                return ((((r50) obj) instanceof r50.C22354a) && (objM143081a = y50.m143081a(this.f161293a, continuation)) == IntrinsicsKt.m151432f()) ? objM143081a : Unit.f175455a;
            }
        }

        C22813a(Continuation<? super C22813a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return y50.this.new C22813a(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return y50.this.new C22813a((Continuation) obj2).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f161291b;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                Flow flow = y50.this.f161285a;
                a aVar = new a(y50.this);
                this.f161291b = 1;
                if (flow.collect(aVar, this) == objF) {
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

    public /* synthetic */ y50(MutableSharedFlow mutableSharedFlow, i60 i60Var) {
        this(mutableSharedFlow, i60Var, CoroutineScopeKt.m158407a(Dispatchers.m158453a().plus(SupervisorKt.m158647b(null, 1, null))));
    }

    public y50(@NotNull MutableSharedFlow feedInputEventFlow, @NotNull i60 repo, @NotNull CoroutineScope coroutineScope) {
        Intrinsics.m151744j(feedInputEventFlow, "feedInputEventFlow");
        Intrinsics.m151744j(repo, "repo");
        Intrinsics.m151744j(coroutineScope, "coroutineScope");
        this.f161285a = feedInputEventFlow;
        this.f161286b = repo;
        this.f161287c = coroutineScope;
        this.f161288d = MutexKt.m159734b(false, 1, null);
        j60.C21842b c21842b = j60.C21842b.f154073a;
        MutableStateFlow<j60> mutableStateFlowM159308a = StateFlowKt.m159308a(c21842b);
        this.f161289e = mutableStateFlowM159308a;
        this.f161290f = FlowKt.m159094Z(FlowKt.m159075G(mutableStateFlowM159308a, repo.m137237a(), new x50(null)), coroutineScope, SharingStarted.INSTANCE.m159297c(), new q60(c21842b, CollectionsKt.m151042n()));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: a */
    public static final Object m143081a(y50 y50Var, Continuation continuation) {
        z50 z50Var;
        Object value;
        Object value2;
        Object value3;
        y50Var.getClass();
        if (continuation instanceof z50) {
            z50Var = (z50) continuation;
            int i3 = z50Var.f161806e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                z50Var.f161806e = i3 - Integer.MIN_VALUE;
            } else {
                z50Var = new z50(y50Var, continuation);
            }
        } else {
            z50Var = new z50(y50Var, continuation);
        }
        Object objM137238b = z50Var.f161804c;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = z50Var.f161806e;
        if (i4 == 0) {
            ResultKt.m150695b(objM137238b);
            if (Mutex.DefaultImpls.m159708b(y50Var.f161288d, null, 1, null)) {
                MutableStateFlow<j60> mutableStateFlow = y50Var.f161289e;
                do {
                    value = mutableStateFlow.getValue();
                } while (!mutableStateFlow.compareAndSet(value, j60.C21844d.f154075a));
                i60 i60Var = y50Var.f161286b;
                z50Var.f161803b = y50Var;
                z50Var.f161806e = 1;
                objM137238b = i60Var.m137238b(z50Var);
                if (objM137238b == objF) {
                    return objF;
                }
            }
            return Unit.f175455a;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        y50Var = z50Var.f161803b;
        ResultKt.m150695b(objM137238b);
        y50 y50Var2 = y50Var;
        xe1 xe1Var = (xe1) objM137238b;
        if (xe1Var instanceof xe1.C22747a) {
            MutableStateFlow<j60> mutableStateFlow2 = y50Var2.f161289e;
            do {
                value3 = mutableStateFlow2.getValue();
            } while (!mutableStateFlow2.compareAndSet(value3, new j60.C21841a(((xe1.C22747a) xe1Var).m142718a())));
        } else {
            MutableStateFlow<j60> mutableStateFlow3 = y50Var2.f161289e;
            do {
                value2 = mutableStateFlow3.getValue();
            } while (!mutableStateFlow3.compareAndSet(value2, j60.C21843c.f154074a));
        }
        Mutex.DefaultImpls.m159709c(y50Var2.f161288d, null, 1, null);
        return Unit.f175455a;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final StateFlow<q60> m143083a() {
        BuildersKt__Builders_commonKt.m158294d(this.f161287c, null, null, new C22813a(null), 3, null);
        return this.f161290f;
    }
}
