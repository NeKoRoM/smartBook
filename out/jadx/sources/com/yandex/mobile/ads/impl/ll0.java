package com.yandex.mobile.ads.impl;

import android.app.Activity;
import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ll0 implements InterfaceC21292ar {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final fl0 f155173a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final kg1 f155174b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final vo0 f155175c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final ro0 f155176d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final AtomicBoolean f155177e;

    public ll0(@NotNull Context context, @NotNull fl0 interstitialAdContentController, @NotNull kg1 proxyInterstitialAdShowListener, @NotNull vo0 mainThreadUsageValidator, @NotNull ro0 mainThreadExecutor) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(interstitialAdContentController, "interstitialAdContentController");
        Intrinsics.m151744j(proxyInterstitialAdShowListener, "proxyInterstitialAdShowListener");
        Intrinsics.m151744j(mainThreadUsageValidator, "mainThreadUsageValidator");
        Intrinsics.m151744j(mainThreadExecutor, "mainThreadExecutor");
        this.f155173a = interstitialAdContentController;
        this.f155174b = proxyInterstitialAdShowListener;
        this.f155175c = mainThreadUsageValidator;
        this.f155176d = mainThreadExecutor;
        this.f155177e = new AtomicBoolean(false);
        interstitialAdContentController.m143112a(proxyInterstitialAdShowListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m138618a(ll0 this$0, Activity activity) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(activity, "$activity");
        if (this$0.f155177e.getAndSet(true)) {
            this$0.f155174b.m138213a(C21906k6.m137934b());
            return;
        }
        Throwable thM150688e = Result.m150688e(this$0.f155173a.m143111a(activity));
        if (thM150688e != null) {
            this$0.f155174b.m138213a(new C21840j6(String.valueOf(thM150688e.getMessage())));
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21292ar
    /* JADX INFO: renamed from: a */
    public final void mo134079a(@Nullable ie2 ie2Var) {
        this.f155175c.m142103a();
        this.f155174b.m138212a(ie2Var);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21292ar
    @NotNull
    public final C21684gq getInfo() {
        return this.f155173a.m143113n();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21292ar
    public final void show(@NotNull final Activity activity) {
        Intrinsics.m151744j(activity, "activity");
        this.f155175c.m142103a();
        this.f155176d.m140430a(new Runnable() { // from class: com.yandex.mobile.ads.impl.fn2
            @Override // java.lang.Runnable
            public final void run() {
                ll0.m138618a(this.f152475b, activity);
            }
        });
    }
}
