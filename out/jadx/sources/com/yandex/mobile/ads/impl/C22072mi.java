package com.yandex.mobile.ads.impl;

import android.content.Context;
import androidx.annotation.MainThread;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.mi */
/* JADX INFO: loaded from: classes2.dex */
public final class C22072mi implements jl0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f155534a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final vo0 f155535b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final ro0 f155536c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final il0 f155537d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final CopyOnWriteArrayList<hl0> f155538e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private InterfaceC21422cr f155539f;

    @JvmOverloads
    public C22072mi(@NotNull Context context, @NotNull ze2 sdkEnvironmentModule, @NotNull vo0 mainThreadUsageValidator, @NotNull ro0 mainThreadExecutor, @NotNull il0 adItemLoadControllerFactory) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(mainThreadUsageValidator, "mainThreadUsageValidator");
        Intrinsics.m151744j(mainThreadExecutor, "mainThreadExecutor");
        Intrinsics.m151744j(adItemLoadControllerFactory, "adItemLoadControllerFactory");
        this.f155534a = context;
        this.f155535b = mainThreadUsageValidator;
        this.f155536c = mainThreadExecutor;
        this.f155537d = adItemLoadControllerFactory;
        this.f155538e = new CopyOnWriteArrayList<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m138895a(C22072mi this$0, C22422s6 adRequestData) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adRequestData, "$adRequestData");
        hl0 hl0VarM137538a = this$0.f155537d.m137538a(this$0.f155534a, this$0, adRequestData, null);
        this$0.f155538e.add(hl0VarM137538a);
        hl0VarM137538a.mo134461a(adRequestData.m140623a());
        hl0VarM137538a.m137058a(this$0.f155539f);
        hl0VarM137538a.mo133682b(adRequestData);
    }

    @Override // com.yandex.mobile.ads.impl.jl0
    @MainThread
    /* JADX INFO: renamed from: a */
    public final void mo136744a() {
        this.f155535b.m142103a();
        this.f155536c.m140429a();
        for (hl0 hl0Var : this.f155538e) {
            hl0Var.m137058a((InterfaceC21422cr) null);
            hl0Var.mo134468d();
        }
        this.f155538e.clear();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22541u4
    /* JADX INFO: renamed from: a */
    public final void mo135491a(i90 i90Var) {
        hl0 loadController = (hl0) i90Var;
        Intrinsics.m151744j(loadController, "loadController");
        if (this.f155539f == null) {
            tk0.m141124c("InterstitialAdLoader. InterstitialAdLoadListener is null on finished ad loading. Please, keep active listener until ad loading finished or use cancelLoading().", new Object[0]);
        }
        loadController.m137058a((InterfaceC21422cr) null);
        this.f155538e.remove(loadController);
    }

    @Override // com.yandex.mobile.ads.impl.jl0
    @MainThread
    /* JADX INFO: renamed from: a */
    public final void mo136745a(@Nullable je2 je2Var) {
        this.f155535b.m142103a();
        this.f155539f = je2Var;
        Iterator<hl0> it = this.f155538e.iterator();
        while (it.hasNext()) {
            it.next().m137058a((InterfaceC21422cr) je2Var);
        }
    }

    @Override // com.yandex.mobile.ads.impl.jl0
    @MainThread
    /* JADX INFO: renamed from: a */
    public final void mo136746a(@NotNull final C22422s6 adRequestData) {
        Intrinsics.m151744j(adRequestData, "adRequestData");
        this.f155535b.m142103a();
        if (this.f155539f == null) {
            tk0.m141124c("InterstitialAdLoader. InterstitialAdLoadListener is null on loading start. Please, use setAdLoadListener before loading Ad.", new Object[0]);
        }
        this.f155536c.m140430a(new Runnable() { // from class: com.yandex.mobile.ads.impl.bo2
            @Override // java.lang.Runnable
            public final void run() {
                C22072mi.m138895a(this.f150492b, adRequestData);
            }
        });
    }
}
