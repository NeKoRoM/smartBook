package com.yandex.mobile.ads.impl;

import android.app.Activity;
import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.fe */
/* JADX INFO: loaded from: classes10.dex */
public final class C21598fe implements InterfaceC21811iq {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22826yd f152360a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ig1 f152361b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final vo0 f152362c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final ro0 f152363d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final AtomicBoolean f152364e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final C21684gq f152365f;

    public C21598fe(@NotNull Context context, @NotNull C22826yd appOpenAdContentController, @NotNull ig1 proxyAppOpenAdShowListener, @NotNull vo0 mainThreadUsageValidator, @NotNull ro0 mainThreadExecutor) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(appOpenAdContentController, "appOpenAdContentController");
        Intrinsics.m151744j(proxyAppOpenAdShowListener, "proxyAppOpenAdShowListener");
        Intrinsics.m151744j(mainThreadUsageValidator, "mainThreadUsageValidator");
        Intrinsics.m151744j(mainThreadExecutor, "mainThreadExecutor");
        this.f152360a = appOpenAdContentController;
        this.f152361b = proxyAppOpenAdShowListener;
        this.f152362c = mainThreadUsageValidator;
        this.f152363d = mainThreadExecutor;
        this.f152364e = new AtomicBoolean(false);
        this.f152365f = appOpenAdContentController.m143113n();
        appOpenAdContentController.m143112a(proxyAppOpenAdShowListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m136141a(C21598fe this$0, Activity activity) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(activity, "$activity");
        if (this$0.f152364e.getAndSet(true)) {
            this$0.f152361b.m137474a(C21906k6.m137934b());
            return;
        }
        Throwable thM150688e = Result.m150688e(this$0.f152360a.m143111a(activity));
        if (thM150688e != null) {
            this$0.f152361b.m137474a(new C21840j6(String.valueOf(thM150688e.getMessage())));
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21811iq
    /* JADX INFO: renamed from: a */
    public final void mo136143a(@Nullable md2 md2Var) {
        this.f152362c.m142103a();
        this.f152361b.m137475a(md2Var);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21811iq
    @NotNull
    public final C21684gq getInfo() {
        return this.f152365f;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21811iq
    public final void show(@NotNull final Activity activity) {
        Intrinsics.m151744j(activity, "activity");
        this.f152362c.m142103a();
        this.f152363d.m140430a(new Runnable() { // from class: com.yandex.mobile.ads.impl.ik2
            @Override // java.lang.Runnable
            public final void run() {
                C21598fe.m136141a(this.f153834b, activity);
            }
        });
    }
}
