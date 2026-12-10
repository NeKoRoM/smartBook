package com.yandex.mobile.ads.impl;

import android.app.Activity;
import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public final class tl1 implements InterfaceC22519tr {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final nl1 f158834a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final mg1 f158835b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final vo0 f158836c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final ro0 f158837d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final AtomicBoolean f158838e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final C21684gq f158839f;

    public tl1(@NotNull Context context, @NotNull nl1 rewardedAdContentController, @NotNull mg1 proxyRewardedAdShowListener, @NotNull vo0 mainThreadUsageValidator, @NotNull ro0 mainThreadExecutor) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(rewardedAdContentController, "rewardedAdContentController");
        Intrinsics.m151744j(proxyRewardedAdShowListener, "proxyRewardedAdShowListener");
        Intrinsics.m151744j(mainThreadUsageValidator, "mainThreadUsageValidator");
        Intrinsics.m151744j(mainThreadExecutor, "mainThreadExecutor");
        this.f158834a = rewardedAdContentController;
        this.f158835b = proxyRewardedAdShowListener;
        this.f158836c = mainThreadUsageValidator;
        this.f158837d = mainThreadExecutor;
        this.f158838e = new AtomicBoolean(false);
        this.f158839f = rewardedAdContentController.m143113n();
        rewardedAdContentController.m139190a(proxyRewardedAdShowListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m141128a(tl1 this$0, Activity activity) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(activity, "$activity");
        if (this$0.f158838e.getAndSet(true)) {
            this$0.f158835b.m138886a(C21906k6.m137934b());
            return;
        }
        Throwable thM150688e = Result.m150688e(this$0.f158834a.m143111a(activity));
        if (thM150688e != null) {
            this$0.f158835b.m138886a(new C21840j6(String.valueOf(thM150688e.getMessage())));
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22519tr
    /* JADX INFO: renamed from: a */
    public final void mo141130a(@Nullable xe2 xe2Var) {
        this.f158836c.m142103a();
        this.f158835b.m138887a(xe2Var);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22519tr
    @NotNull
    public final C21684gq getInfo() {
        return this.f158839f;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22519tr
    public final void show(@NotNull final Activity activity) {
        Intrinsics.m151744j(activity, "activity");
        this.f158836c.m142103a();
        this.f158837d.m140430a(new Runnable() { // from class: com.yandex.mobile.ads.impl.nt2
            @Override // java.lang.Runnable
            public final void run() {
                tl1.m141128a(this.f156018b, activity);
            }
        });
    }
}
