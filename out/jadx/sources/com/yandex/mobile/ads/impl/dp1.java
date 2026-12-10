package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.concurrent.ExecutorService;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class dp1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final yo1 f151635a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dp1$a */
    /* JADX INFO: loaded from: classes14.dex */
    static final class C21492a extends Lambda implements Function1<Throwable, Unit> {
        C21492a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            dp1.this.f151635a.m143302a();
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dp1$b */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class C21493b implements yo1.InterfaceC22851a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CancellableContinuation<Boolean> f151637a;

        C21493b(CancellableContinuationImpl cancellableContinuationImpl) {
            this.f151637a = cancellableContinuationImpl;
        }

        @Override // com.yandex.mobile.ads.impl.yo1.InterfaceC22851a
        /* JADX INFO: renamed from: a */
        public final void mo135529a(@NotNull C22224p3 error) {
            Intrinsics.m151744j(error, "error");
            if (this.f151637a.isActive()) {
                CancellableContinuation<Boolean> cancellableContinuation = this.f151637a;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m150685b(Boolean.FALSE));
            }
        }

        @Override // com.yandex.mobile.ads.impl.yo1.InterfaceC22851a
        /* JADX INFO: renamed from: a */
        public final void mo135530a(@NotNull C22737xa advertisingConfiguration, @NotNull b20 environmentConfiguration) {
            Intrinsics.m151744j(advertisingConfiguration, "advertisingConfiguration");
            Intrinsics.m151744j(environmentConfiguration, "environmentConfiguration");
            if (this.f151637a.isActive()) {
                CancellableContinuation<Boolean> cancellableContinuation = this.f151637a;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m150685b(Boolean.TRUE));
            }
        }
    }

    public /* synthetic */ dp1(Context context, ze2 ze2Var, ExecutorService executorService, C22874z4 c22874z4, c20 c20Var, C22737xa c22737xa) {
        this(context, ze2Var, executorService, c22874z4, c20Var, c22737xa, new yo1(context, ze2Var, executorService, c22874z4, c20Var, c22737xa, 131008));
    }

    public dp1(@NotNull Context context, @NotNull ze2 sdkEnvironmentModule, @NotNull ExecutorService executor, @NotNull C22874z4 adLoadingPhasesManager, @NotNull c20 environmentController, @NotNull C22737xa advertisingConfiguration, @NotNull yo1 sdkInitializer) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(executor, "executor");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(environmentController, "environmentController");
        Intrinsics.m151744j(advertisingConfiguration, "advertisingConfiguration");
        Intrinsics.m151744j(sdkInitializer, "sdkInitializer");
        this.f151635a = sdkInitializer;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Object m135528a(@NotNull Continuation<? super Boolean> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(continuation), 1);
        cancellableContinuationImpl.m158328C();
        cancellableContinuationImpl.mo158298O(new C21492a());
        this.f151635a.m143303a(new C21493b(cancellableContinuationImpl));
        Object objM158345v = cancellableContinuationImpl.m158345v();
        if (objM158345v == IntrinsicsKt.m151432f()) {
            DebugProbesKt.m151451c(continuation);
        }
        return objM158345v;
    }
}
