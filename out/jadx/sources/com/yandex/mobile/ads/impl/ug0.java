package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class ug0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final bw0 f159204a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC22393rq f159205b;

    public ug0(@NotNull bw0 mobileAdsExecutor, @NotNull InterfaceC22393rq initializationListener) {
        Intrinsics.m151744j(mobileAdsExecutor, "mobileAdsExecutor");
        Intrinsics.m151744j(initializationListener, "initializationListener");
        this.f159204a = mobileAdsExecutor;
        this.f159205b = initializationListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m141411a(ug0 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.f159205b.onInitializationCompleted();
    }

    /* JADX INFO: renamed from: a */
    public final void m141413a() {
        this.f159204a.m134635b(new Runnable() { // from class: com.yandex.mobile.ads.impl.nu2
            @Override // java.lang.Runnable
            public final void run() {
                ug0.m141411a(this.f156030b);
            }
        });
    }
}
