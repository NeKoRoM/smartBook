package com.yandex.mobile.ads.impl;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class d01 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f151232a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22874z4 f151233b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Executor f151234c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final Context f151235d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final f01 f151236e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final k41 f151237f;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.d01$a */
    /* JADX INFO: loaded from: classes10.dex */
    @VisibleForTesting
    public final class RunnableC21445a implements Runnable {

        /* JADX INFO: renamed from: b */
        @NotNull
        private final C21976l7<?> f151238b;

        /* JADX INFO: renamed from: c */
        @Nullable
        private final s11 f151239c;

        /* JADX INFO: renamed from: d */
        @NotNull
        private final n01 f151240d;

        /* JADX INFO: renamed from: e */
        @NotNull
        private final c01 f151241e;

        /* JADX INFO: renamed from: f */
        @NotNull
        private final C22339qt f151242f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ d01 f151243g;

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.d01$a$a */
        /* JADX INFO: loaded from: classes5.dex */
        public final class a implements k41.InterfaceC21903a {

            /* JADX INFO: renamed from: a */
            @NotNull
            private final rz0 f151244a;

            /* JADX INFO: renamed from: b */
            @NotNull
            private final c01 f151245b;

            /* JADX INFO: renamed from: c */
            @NotNull
            private final C22874z4 f151246c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ RunnableC21445a f151247d;

            public a(RunnableC21445a runnableC21445a, @NotNull rz0 nativeAdBlock, @NotNull c01 nativeAdCreationListener, @NotNull C22874z4 adLoadingPhasesManager) {
                Intrinsics.m151744j(nativeAdBlock, "nativeAdBlock");
                Intrinsics.m151744j(nativeAdCreationListener, "nativeAdCreationListener");
                Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
                this.f151247d = runnableC21445a;
                this.f151244a = nativeAdBlock;
                this.f151245b = nativeAdCreationListener;
                this.f151246c = adLoadingPhasesManager;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: a */
            public static final void m135187a(d01 this$0, a this$1, hf0 imageProvider, RunnableC21445a this$2) {
                Intrinsics.m151744j(this$0, "this$0");
                Intrinsics.m151744j(this$1, "this$1");
                Intrinsics.m151744j(imageProvider, "$imageProvider");
                Intrinsics.m151744j(this$2, "this$2");
                this$0.f151236e.m136042a(this$0.f151235d, this$1.f151244a, imageProvider, this$2.f151240d, this$1.f151245b);
            }

            @Override // com.yandex.mobile.ads.impl.k41.InterfaceC21903a
            /* JADX INFO: renamed from: a */
            public final void mo135189a(@NotNull final hf0 imageProvider) {
                Intrinsics.m151744j(imageProvider, "imageProvider");
                this.f151246c.m143497a(EnumC22809y4.f161266m);
                Executor executor = this.f151247d.f151243g.f151234c;
                final RunnableC21445a runnableC21445a = this.f151247d;
                final d01 d01Var = runnableC21445a.f151243g;
                executor.execute(new Runnable() { // from class: com.yandex.mobile.ads.impl.kj2
                    @Override // java.lang.Runnable
                    public final void run() {
                        d01.RunnableC21445a.a.m135187a(d01Var, this, imageProvider, runnableC21445a);
                    }
                });
            }
        }

        public RunnableC21445a(d01 d01Var, @NotNull C21976l7<?> adResponse, @Nullable s11 s11Var, @NotNull n01 nativeAdFactoriesProvider, @NotNull c01 nativeAdCreationListener) {
            Intrinsics.m151744j(adResponse, "adResponse");
            Intrinsics.m151744j(nativeAdFactoriesProvider, "nativeAdFactoriesProvider");
            Intrinsics.m151744j(nativeAdCreationListener, "nativeAdCreationListener");
            this.f151243g = d01Var;
            this.f151238b = adResponse;
            this.f151239c = s11Var;
            this.f151240d = nativeAdFactoriesProvider;
            this.f151241e = nativeAdCreationListener;
            this.f151242f = new C22406rt(d01Var.f151235d, d01Var.f151232a, new rk1().m140385b(adResponse, d01Var.f151232a)).m140493a();
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                s11 s11Var = this.f151239c;
                if (s11Var == null) {
                    this.f151241e.mo133688a(C22485t6.m141001i());
                } else if (s11Var.m140599e().isEmpty()) {
                    this.f151241e.mo133688a(C22485t6.m141007o());
                } else {
                    rz0 rz0Var = new rz0(this.f151238b, this.f151243g.f151232a, this.f151239c);
                    a aVar = new a(this, rz0Var, this.f151241e, this.f151243g.f151233b);
                    C22874z4 c22874z4 = this.f151243g.f151233b;
                    EnumC22809y4 adLoadingPhaseType = EnumC22809y4.f161266m;
                    c22874z4.getClass();
                    Intrinsics.m151744j(adLoadingPhaseType, "adLoadingPhaseType");
                    c22874z4.m143499a(adLoadingPhaseType, null);
                    this.f151243g.f151237f.m137925a(this.f151243g.f151235d, this.f151243g.f151232a, rz0Var, aVar, this.f151242f);
                }
            } catch (Exception unused) {
                dl0.m135498c(new Object[0]);
                this.f151241e.mo133688a(C22485t6.m141001i());
            }
        }
    }

    public /* synthetic */ d01(Context context, lo1 lo1Var, C21645g3 c21645g3, C22874z4 c22874z4, Executor executor) {
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        q51 q51Var = new q51(context, c22874z4);
        a01 a01Var = new a01(q51Var);
        this(context, lo1Var, c21645g3, c22874z4, executor, applicationContext, q51Var, a01Var, new f01(c21645g3, lo1Var, a01Var), new k41(context, lo1Var, c22874z4, a01Var));
    }

    public d01(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull C21645g3 adConfiguration, @NotNull C22874z4 adLoadingPhasesManager, @NotNull Executor threadExecutor, @NotNull Context appContext, @NotNull q51 nativeVideoLoadController, @NotNull a01 nativeAdControllers, @NotNull f01 nativeAdCreator, @NotNull k41 nativeResourcesLoader) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(threadExecutor, "threadExecutor");
        Intrinsics.m151744j(appContext, "appContext");
        Intrinsics.m151744j(nativeVideoLoadController, "nativeVideoLoadController");
        Intrinsics.m151744j(nativeAdControllers, "nativeAdControllers");
        Intrinsics.m151744j(nativeAdCreator, "nativeAdCreator");
        Intrinsics.m151744j(nativeResourcesLoader, "nativeResourcesLoader");
        this.f151232a = adConfiguration;
        this.f151233b = adLoadingPhasesManager;
        this.f151234c = threadExecutor;
        this.f151235d = appContext;
        this.f151236e = nativeAdCreator;
        this.f151237f = nativeResourcesLoader;
    }

    /* JADX INFO: renamed from: a */
    public final void m135184a() {
        this.f151237f.m137924a();
    }

    /* JADX INFO: renamed from: a */
    public final void m135185a(@NotNull C21976l7<?> adResponse, @Nullable s11 s11Var, @NotNull n01 nativeAdFactoriesProvider, @NotNull c01 nativeAdCreationListener) {
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(nativeAdFactoriesProvider, "nativeAdFactoriesProvider");
        Intrinsics.m151744j(nativeAdCreationListener, "nativeAdCreationListener");
        this.f151234c.execute(new RunnableC21445a(this, adResponse, s11Var, nativeAdFactoriesProvider, nativeAdCreationListener));
    }
}
