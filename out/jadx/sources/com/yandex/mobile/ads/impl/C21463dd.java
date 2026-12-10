package com.yandex.mobile.ads.impl;

import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dd */
/* JADX INFO: loaded from: classes7.dex */
public final class C21463dd {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Executor f151420a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC22884zc f151421b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C21463dd() {
        this(xn0.C22772a.m142805a().m142804c(), C21263ad.m133919a());
        int i3 = xn0.f161007f;
    }

    public C21463dd(@NotNull Executor executor, @NotNull InterfaceC22884zc appMetricaAdapter) {
        Intrinsics.m151744j(executor, "executor");
        Intrinsics.m151744j(appMetricaAdapter, "appMetricaAdapter");
        this.f151420a = executor;
        this.f151421b = appMetricaAdapter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m135356a(C21463dd this$0, InterfaceC21402cd listener) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(listener, "$listener");
        try {
            this$0.f151421b.mo141055a(listener);
        } catch (Throwable th) {
            listener.mo134873a(th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m135358a(@NotNull final InterfaceC21402cd listener) {
        Intrinsics.m151744j(listener, "listener");
        this.f151420a.execute(new Runnable() { // from class: com.yandex.mobile.ads.impl.nj2
            @Override // java.lang.Runnable
            public final void run() {
                C21463dd.m135356a(this.f155938b, listener);
            }
        });
    }
}
