package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class wo1 implements Runnable {

    /* JADX INFO: renamed from: f */
    @NotNull
    private static final CopyOnWriteArrayList<yo1> f160595f = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: b */
    @NotNull
    private final lo1 f160596b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Executor f160597c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final yo1.InterfaceC22851a f160598d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final Context f160599e;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wo1$a */
    /* JADX INFO: loaded from: classes.dex */
    public static final class C22706a implements yo1.InterfaceC22851a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ yo1 f160600a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ wo1 f160601b;

        C22706a(yo1 yo1Var, wo1 wo1Var) {
            this.f160600a = yo1Var;
            this.f160601b = wo1Var;
        }

        @Override // com.yandex.mobile.ads.impl.yo1.InterfaceC22851a
        /* JADX INFO: renamed from: a */
        public final void mo135529a(@NotNull C22224p3 error) {
            Intrinsics.m151744j(error, "error");
            wo1.f160595f.remove(this.f160600a);
            this.f160601b.f160598d.mo135529a(error);
        }

        @Override // com.yandex.mobile.ads.impl.yo1.InterfaceC22851a
        /* JADX INFO: renamed from: a */
        public final void mo135530a(@NotNull C22737xa advertisingConfiguration, @NotNull b20 environmentConfiguration) {
            Intrinsics.m151744j(advertisingConfiguration, "advertisingConfiguration");
            Intrinsics.m151744j(environmentConfiguration, "environmentConfiguration");
            wo1.f160595f.remove(this.f160600a);
            this.f160601b.f160598d.mo135530a(advertisingConfiguration, environmentConfiguration);
        }
    }

    public wo1(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull Executor executor, @NotNull yo1.InterfaceC22851a sdkInitializationListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(executor, "executor");
        Intrinsics.m151744j(sdkInitializationListener, "sdkInitializationListener");
        this.f160596b = sdkEnvironmentModule;
        this.f160597c = executor;
        this.f160598d = sdkInitializationListener;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this.f160599e = applicationContext;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yo1 yo1Var = new yo1(this.f160599e, this.f160596b, this.f160597c, new C22874z4(), null, null, 131056);
        f160595f.add(yo1Var);
        yo1Var.m143303a(new C22706a(yo1Var, this));
    }
}
