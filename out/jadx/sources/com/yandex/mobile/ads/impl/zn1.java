package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class zn1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final CoroutineDispatcher f161967a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final rq1 f161968b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final yn1 f161969c;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.zn1$a */
    /* JADX INFO: loaded from: classes4.dex */
    @DebugMetadata(m151440c = "com.monetization.ads.base.SdkConfigurationLoaderHolder$loadSdkConfiguration$2", m151441f = "SdkConfigurationLoaderHolder.kt", m151442l = {IronSourceConstants.SET_NETWORK_DATA}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    static final class C22901a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super io1>, Object> {

        /* JADX INFO: renamed from: b */
        int f161970b;

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.zn1$a$a */
        static final class a extends Lambda implements Function1<Throwable, Unit> {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ zn1 f161972b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(zn1 zn1Var) {
                super(1);
                this.f161972b = zn1Var;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                this.f161972b.f161969c.m143278a();
                return Unit.f175455a;
            }
        }

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.zn1$a$b */
        /* JADX INFO: loaded from: classes14.dex */
        public static final class b implements yn1.InterfaceC22849a {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ CancellableContinuation<io1> f161973a;

            b(CancellableContinuationImpl cancellableContinuationImpl) {
                this.f161973a = cancellableContinuationImpl;
            }

            @Override // com.yandex.mobile.ads.impl.yn1.InterfaceC22849a
            /* JADX INFO: renamed from: a */
            public final void mo143280a(@NotNull sa2 error) {
                Intrinsics.m151744j(error, "error");
                if (this.f161973a.isActive()) {
                    CancellableContinuation<io1> cancellableContinuation = this.f161973a;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m150685b(new io1.C21807a(error)));
                }
            }

            @Override // com.yandex.mobile.ads.impl.yn1.InterfaceC22849a
            /* JADX INFO: renamed from: a */
            public final void mo143281a(@NotNull un1 sdkConfiguration) {
                Intrinsics.m151744j(sdkConfiguration, "sdkConfiguration");
                if (this.f161973a.isActive()) {
                    CancellableContinuation<io1> cancellableContinuation = this.f161973a;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m150685b(new io1.C21808b(sdkConfiguration)));
                }
            }
        }

        C22901a(Continuation<? super C22901a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return zn1.this.new C22901a(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return zn1.this.new C22901a((Continuation) obj2).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f161970b;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                zn1 zn1Var = zn1.this;
                this.f161970b = 1;
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(this), 1);
                cancellableContinuationImpl.m158328C();
                cancellableContinuationImpl.mo158298O(new a(zn1Var));
                zn1Var.f161969c.m143279a(zn1Var.f161968b, new b(cancellableContinuationImpl));
                obj = cancellableContinuationImpl.m158345v();
                if (obj == IntrinsicsKt.m151432f()) {
                    DebugProbesKt.m151451c(this);
                }
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return obj;
        }
    }

    public /* synthetic */ zn1(Context context, lo1 lo1Var, c20 c20Var, C22737xa c22737xa, CoroutineDispatcher coroutineDispatcher) {
        rq1 rq1Var = new rq1();
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this(context, lo1Var, c20Var, c22737xa, coroutineDispatcher, rq1Var, new yn1(applicationContext, lo1Var.mo138625b(), c22737xa, c20Var));
    }

    public zn1(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull c20 environmentController, @NotNull C22737xa advertisingConfiguration, @NotNull CoroutineDispatcher coroutineDispatcher, @NotNull rq1 sensitiveModeChecker, @NotNull yn1 sdkConfigurationLoader) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(environmentController, "environmentController");
        Intrinsics.m151744j(advertisingConfiguration, "advertisingConfiguration");
        Intrinsics.m151744j(coroutineDispatcher, "coroutineDispatcher");
        Intrinsics.m151744j(sensitiveModeChecker, "sensitiveModeChecker");
        Intrinsics.m151744j(sdkConfigurationLoader, "sdkConfigurationLoader");
        this.f161967a = coroutineDispatcher;
        this.f161968b = sensitiveModeChecker;
        this.f161969c = sdkConfigurationLoader;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Object m143600a(@NotNull Continuation<? super io1> continuation) {
        return BuildersKt.m158288g(this.f161967a, new C22901a(null), continuation);
    }
}
