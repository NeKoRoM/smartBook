package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class s60 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f158225a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final MutableSharedFlow<r50> f158226b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final CoroutineScope f158227c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private InterfaceC22261pq f158228d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final StateFlow<q60> f158229e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final AtomicInteger f158230f;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.s60$a */
    /* JADX INFO: loaded from: classes4.dex */
    @DebugMetadata(m151440c = "com.monetization.ads.feed.ui.FeedViewModel$observeLoadingState$1", m151441f = "FeedViewModel.kt", m151442l = {93}, m151443m = "invokeSuspend")
    static final class C22423a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b */
        int f158231b;

        /* JADX INFO: renamed from: c */
        private /* synthetic */ Object f158232c;

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.s60$a$a */
        /* JADX INFO: loaded from: classes12.dex */
        static final class a extends Lambda implements Function1<q60, j60> {

            /* JADX INFO: renamed from: b */
            public static final a f158234b = new a();

            a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                q60 q60Var = (q60) obj;
                Intrinsics.m151744j(q60Var, "<name for destructuring parameter 0>");
                return q60Var.m139971a();
            }
        }

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.s60$a$b */
        /* JADX INFO: loaded from: classes13.dex */
        static final class b<T> implements FlowCollector {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ s60 f158235a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ CoroutineScope f158236b;

            b(s60 s60Var, CoroutineScope coroutineScope) {
                this.f158235a = s60Var;
                this.f158236b = coroutineScope;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                q60 q60Var = (q60) obj;
                j60 j60VarM139973c = q60Var.m139973c();
                if (j60VarM139973c instanceof j60.C21841a) {
                    C22224p3 c22224p3M137685a = ((j60.C21841a) q60Var.m139973c()).m137685a();
                    InterfaceC22261pq interfaceC22261pqM140651b = this.f158235a.m140651b();
                    if (interfaceC22261pqM140651b != null) {
                        interfaceC22261pqM140651b.mo136904a(c22224p3M137685a);
                    }
                    CoroutineScopeKt.m158411e(this.f158236b, c22224p3M137685a.m139732d(), null, 2, null);
                } else if (j60VarM139973c instanceof j60.C21843c) {
                    InterfaceC22261pq interfaceC22261pqM140651b2 = this.f158235a.m140651b();
                    if (interfaceC22261pqM140651b2 != null) {
                        interfaceC22261pqM140651b2.onAdLoaded();
                    }
                } else if (!(j60VarM139973c instanceof j60.C21842b)) {
                    boolean z2 = j60VarM139973c instanceof j60.C21844d;
                }
                return Unit.f175455a;
            }
        }

        C22423a(Continuation<? super C22423a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C22423a c22423a = s60.this.new C22423a(continuation);
            c22423a.f158232c = obj;
            return c22423a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C22423a c22423a = s60.this.new C22423a((Continuation) obj2);
            c22423a.f158232c = (CoroutineScope) obj;
            return c22423a.invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f158231b;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.f158232c;
                Flow flowM159119t = FlowKt.m159119t(s60.this.m140652c(), a.f158234b);
                b bVar = new b(s60.this, coroutineScope);
                this.f158231b = 1;
                if (flowM159119t.collect(bVar, this) == objF) {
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

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.s60$b */
    /* JADX INFO: loaded from: classes14.dex */
    @DebugMetadata(m151440c = "com.monetization.ads.feed.ui.FeedViewModel$onFeedItemVisible$1", m151441f = "FeedViewModel.kt", m151442l = {86}, m151443m = "invokeSuspend")
    static final class C22424b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b */
        int f158237b;

        C22424b(Continuation<? super C22424b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return s60.this.new C22424b(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return s60.this.new C22424b((Continuation) obj2).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f158237b;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                MutableSharedFlow mutableSharedFlow = s60.this.f158226b;
                r50.C22354a c22354a = r50.C22354a.f157568a;
                this.f158237b = 1;
                if (mutableSharedFlow.emit(c22354a, this) == objF) {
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

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.s60$c */
    /* JADX INFO: loaded from: classes6.dex */
    @DebugMetadata(m151440c = "com.monetization.ads.feed.ui.FeedViewModel$preloadAd$1", m151441f = "FeedViewModel.kt", m151442l = {77}, m151443m = "invokeSuspend")
    static final class C22425c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b */
        int f158239b;

        C22425c(Continuation<? super C22425c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return s60.this.new C22425c(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return s60.this.new C22425c((Continuation) obj2).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f158239b;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                MutableSharedFlow mutableSharedFlow = s60.this.f158226b;
                r50.C22354a c22354a = r50.C22354a.f157568a;
                this.f158239b = 1;
                if (mutableSharedFlow.emit(c22354a, this) == objF) {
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

    @JvmOverloads
    public s60(@NotNull Context appContext, @NotNull ze2 sdkEnvironmentModule, @NotNull C22422s6 adRequestData, @NotNull p50 divContextProvider, @NotNull q50 divViewPreloader, @NotNull C21645g3 adConfiguration, @NotNull MutableSharedFlow feedInputEventFlow, @NotNull b60 feedItemLoadControllerCreator, @NotNull c60 feedItemLoadDataSource, @NotNull g60 feedItemPreloadDataSource, @NotNull jv0 memoryUtils, @NotNull d60 loadEnoughMemoryValidator, @NotNull i60 feedItemsRepository, @NotNull y50 feedItemListUseCase, @NotNull CoroutineScope coroutineScope) {
        Intrinsics.m151744j(appContext, "appContext");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(adRequestData, "adRequestData");
        Intrinsics.m151744j(divContextProvider, "divContextProvider");
        Intrinsics.m151744j(divViewPreloader, "divViewPreloader");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(feedInputEventFlow, "feedInputEventFlow");
        Intrinsics.m151744j(feedItemLoadControllerCreator, "feedItemLoadControllerCreator");
        Intrinsics.m151744j(feedItemLoadDataSource, "feedItemLoadDataSource");
        Intrinsics.m151744j(feedItemPreloadDataSource, "feedItemPreloadDataSource");
        Intrinsics.m151744j(memoryUtils, "memoryUtils");
        Intrinsics.m151744j(loadEnoughMemoryValidator, "loadEnoughMemoryValidator");
        Intrinsics.m151744j(feedItemsRepository, "feedItemsRepository");
        Intrinsics.m151744j(feedItemListUseCase, "feedItemListUseCase");
        Intrinsics.m151744j(coroutineScope, "coroutineScope");
        this.f158225a = adConfiguration;
        this.f158226b = feedInputEventFlow;
        this.f158227c = coroutineScope;
        this.f158229e = feedItemListUseCase.m143083a();
        this.f158230f = new AtomicInteger(-1);
        m140647e();
    }

    /* JADX INFO: renamed from: e */
    private final void m140647e() {
        BuildersKt__Builders_commonKt.m158294d(this.f158227c, null, null, new C22423a(null), 3, null);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C21645g3 m140648a() {
        return this.f158225a;
    }

    /* JADX INFO: renamed from: a */
    public final void m140649a(int i3) {
        if ((((q60) this.f158229e.getValue()).m139973c() instanceof j60.C21841a) || i3 != this.f158230f.get()) {
            return;
        }
        this.f158230f.getAndIncrement();
        BuildersKt__Builders_commonKt.m158294d(this.f158227c, null, null, new C22424b(null), 3, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m140650a(@Nullable h50 h50Var) {
        this.f158228d = h50Var;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final InterfaceC22261pq m140651b() {
        return this.f158228d;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final StateFlow<q60> m140652c() {
        return this.f158229e;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final AtomicInteger m140653d() {
        return this.f158230f;
    }

    /* JADX INFO: renamed from: f */
    public final void m140654f() {
        if (((q60) this.f158229e.getValue()).m139972b().isEmpty() && this.f158230f.get() == -1 && !(((q60) this.f158229e.getValue()).m139973c() instanceof j60.C21841a)) {
            this.f158230f.getAndIncrement();
            BuildersKt__Builders_commonKt.m158294d(this.f158227c, null, null, new C22425c(null), 3, null);
            return;
        }
        C22224p3 c22224p3M141009q = C22485t6.m141009q();
        InterfaceC22261pq interfaceC22261pq = this.f158228d;
        if (interfaceC22261pq != null) {
            interfaceC22261pq.mo136904a(c22224p3M141009q);
        }
    }
}
