package com.yandex.mobile.ads.impl;

import android.os.Handler;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gc */
/* JADX INFO: loaded from: classes12.dex */
public final class C21662gc {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final CoroutineContext f152736a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Handler f152737b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gc$a */
    /* JADX INFO: loaded from: classes10.dex */
    @DebugMetadata(m151440c = "com.monetization.ads.core.anr.AnrChecker$isAlive$2", m151441f = "AnrChecker.kt", m151442l = {20}, m151443m = "invokeSuspend")
    static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: b */
        int f152738b;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ long f152740d;

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gc$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes3.dex */
        @DebugMetadata(m151440c = "com.monetization.ads.core.anr.AnrChecker$isAlive$2$2", m151441f = "AnrChecker.kt", m151442l = {20}, m151443m = "invokeSuspend")
        static final class C28396a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: b */
            int f152741b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ CompletableDeferred<Unit> f152742c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C28396a(CompletableDeferred<Unit> completableDeferred, Continuation<? super C28396a> continuation) {
                super(2, continuation);
                this.f152742c = completableDeferred;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new C28396a(this.f152742c, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return new C28396a(this.f152742c, (Continuation) obj2).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objF = IntrinsicsKt.m151432f();
                int i3 = this.f152741b;
                if (i3 == 0) {
                    ResultKt.m150695b(obj);
                    CompletableDeferred<Unit> completableDeferred = this.f152742c;
                    this.f152741b = 1;
                    if (completableDeferred.mo158357d(this) == objF) {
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
        a(long j3, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f152740d = j3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m136637a(CompletableDeferred completableDeferred) {
            completableDeferred.mo158355w(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return C21662gc.this.new a(this.f152740d, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return C21662gc.this.new a(this.f152740d, (Continuation) obj2).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f152738b;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                final CompletableDeferred completableDeferredM158361b = CompletableDeferredKt.m158361b(null, 1, null);
                C21662gc.this.f152737b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.qk2
                    @Override // java.lang.Runnable
                    public final void run() {
                        C21662gc.a.m136637a(completableDeferredM158361b);
                    }
                });
                long j3 = this.f152740d;
                C28396a c28396a = new C28396a(completableDeferredM158361b, null);
                this.f152738b = 1;
                obj = TimeoutKt.m158663d(j3, c28396a, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Boxing.m151433a(obj != null);
        }
    }

    public C21662gc(@NotNull CoroutineContext coroutineContext, @NotNull Handler mainHandler) {
        Intrinsics.m151744j(coroutineContext, "coroutineContext");
        Intrinsics.m151744j(mainHandler, "mainHandler");
        this.f152736a = coroutineContext;
        this.f152737b = mainHandler;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Object m136636a(long j3, @NotNull Continuation<? super Boolean> continuation) {
        return BuildersKt.m158288g(this.f152736a, new a(j3, null), continuation);
    }
}
