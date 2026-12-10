package com.yandex.mobile.ads.impl;

import android.content.Context;
import androidx.annotation.MainThread;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ri */
/* JADX INFO: loaded from: classes5.dex */
public final class C22374ri implements rl1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f157757a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final vo0 f157758b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final ro0 f157759c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final ql1 f157760d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final CopyOnWriteArrayList<pl1> f157761e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private InterfaceC22649vr f157762f;

    @JvmOverloads
    public C22374ri(@NotNull Context context, @NotNull ze2 sdkEnvironmentModule, @NotNull vo0 mainThreadUsageValidator, @NotNull ro0 mainThreadExecutor, @NotNull ql1 adItemLoadControllerFactory) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(mainThreadUsageValidator, "mainThreadUsageValidator");
        Intrinsics.m151744j(mainThreadExecutor, "mainThreadExecutor");
        Intrinsics.m151744j(adItemLoadControllerFactory, "adItemLoadControllerFactory");
        this.f157757a = context;
        this.f157758b = mainThreadUsageValidator;
        this.f157759c = mainThreadExecutor;
        this.f157760d = adItemLoadControllerFactory;
        this.f157761e = new CopyOnWriteArrayList<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m140340a(C22374ri this$0, C22422s6 adRequestData) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adRequestData, "$adRequestData");
        pl1 pl1VarM140096a = this$0.f157760d.m140096a(this$0.f157757a, this$0, adRequestData, null);
        this$0.f157761e.add(pl1VarM140096a);
        pl1VarM140096a.mo134461a(adRequestData.m140623a());
        pl1VarM140096a.m139836a(this$0.f157762f);
        pl1VarM140096a.mo133682b(adRequestData);
    }

    @Override // com.yandex.mobile.ads.impl.rl1
    @MainThread
    /* JADX INFO: renamed from: a */
    public final void mo137053a() {
        this.f157758b.m142103a();
        this.f157759c.m140429a();
        for (pl1 pl1Var : this.f157761e) {
            pl1Var.m139836a((InterfaceC22649vr) null);
            pl1Var.mo134468d();
        }
        this.f157761e.clear();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22541u4
    /* JADX INFO: renamed from: a */
    public final void mo135491a(i90 i90Var) {
        pl1 loadController = (pl1) i90Var;
        Intrinsics.m151744j(loadController, "loadController");
        if (this.f157762f == null) {
            tk0.m141124c("RewardedAdLoader. RewardedAdLoadListener is null on finished ad loading. Please, keep active listener until ad loading finished or use cancelLoading().", new Object[0]);
        }
        loadController.m139836a((InterfaceC22649vr) null);
        this.f157761e.remove(loadController);
    }

    @Override // com.yandex.mobile.ads.impl.rl1
    @MainThread
    /* JADX INFO: renamed from: a */
    public final void mo137054a(@NotNull final C22422s6 adRequestData) {
        Intrinsics.m151744j(adRequestData, "adRequestData");
        this.f157758b.m142103a();
        if (this.f157762f == null) {
            tk0.m141124c("RewardedAdLoader. RewardedAdLoadListener is on loading start. Please, use setAdLoadListener before loading Ad.", new Object[0]);
        }
        this.f157759c.m140430a(new Runnable() { // from class: com.yandex.mobile.ads.impl.is2
            @Override // java.lang.Runnable
            public final void run() {
                C22374ri.m140340a(this.f153917b, adRequestData);
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.rl1
    @MainThread
    /* JADX INFO: renamed from: a */
    public final void mo137055a(@Nullable ye2 ye2Var) {
        this.f157758b.m142103a();
        this.f157762f = ye2Var;
        Iterator<pl1> it = this.f157761e.iterator();
        while (it.hasNext()) {
            it.next().m139836a((InterfaceC22649vr) ye2Var);
        }
    }
}
