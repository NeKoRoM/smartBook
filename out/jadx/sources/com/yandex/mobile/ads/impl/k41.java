package com.yandex.mobile.ads.impl;

import android.content.Context;
import androidx.annotation.AnyThread;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class k41 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final e41 f154395a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final c51 f154396b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.k41$a */
    /* JADX INFO: loaded from: classes5.dex */
    @AnyThread
    public interface InterfaceC21903a {
        /* JADX INFO: renamed from: a */
        void mo135189a(@NotNull hf0 hf0Var);
    }

    public /* synthetic */ k41(Context context, lo1 lo1Var, C22874z4 c22874z4, a01 a01Var) {
        this(context, lo1Var, c22874z4, a01Var, new e41(context, c22874z4, a01Var), new c51(context, lo1Var.mo138624a()));
    }

    @JvmOverloads
    public k41(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull C22874z4 adLoadingPhasesManager, @NotNull a01 controllers, @NotNull e41 nativeMediaLoader, @NotNull c51 nativeVerificationResourcesLoader) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(controllers, "controllers");
        Intrinsics.m151744j(nativeMediaLoader, "nativeMediaLoader");
        Intrinsics.m151744j(nativeVerificationResourcesLoader, "nativeVerificationResourcesLoader");
        this.f154395a = nativeMediaLoader;
        this.f154396b = nativeVerificationResourcesLoader;
    }

    /* JADX INFO: renamed from: a */
    public final void m137924a() {
        this.f154395a.m135685a();
        this.f154396b.m134712a();
    }

    /* JADX INFO: renamed from: a */
    public final void m137925a(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull rz0 nativeAdBlock, @NotNull d01.RunnableC21445a.a listener, @NotNull C22339qt debugEventReporter) {
        j41 j41Var;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(nativeAdBlock, "nativeAdBlock");
        Intrinsics.m151744j(listener, "listener");
        Intrinsics.m151744j(debugEventReporter, "debugEventReporter");
        if (adConfiguration.m136577u()) {
            we1 we1Var = new we1(context);
            j41Var = new j41(listener, we1Var, 2);
            this.f154395a.m135686a(context, nativeAdBlock, we1Var, j41Var, debugEventReporter);
        } else {
            j41Var = new j41(listener, new C22765xk(context), 1);
        }
        this.f154396b.m134713a(nativeAdBlock, j41Var);
    }
}
