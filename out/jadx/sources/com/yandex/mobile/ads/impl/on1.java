package com.yandex.mobile.ads.impl;

import android.view.ViewTreeObserver;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class on1 implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22892zg f156402a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final so0 f156403b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final RunnableC22198a f156404c;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.on1$a */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class RunnableC22198a implements Runnable {

        /* JADX INFO: renamed from: b */
        @NotNull
        private final zk0 f156405b;

        public RunnableC22198a(@NotNull zk0 adView) {
            Intrinsics.m151744j(adView, "adView");
            this.f156405b = adView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a92.m133872a(this.f156405b, false);
        }
    }

    public on1(@NotNull zk0 adView, @NotNull C22892zg contentController, @NotNull so0 mainThreadHandler, @NotNull RunnableC22198a removePreviousBannerRunnable) {
        Intrinsics.m151744j(adView, "adView");
        Intrinsics.m151744j(contentController, "contentController");
        Intrinsics.m151744j(mainThreadHandler, "mainThreadHandler");
        Intrinsics.m151744j(removePreviousBannerRunnable, "removePreviousBannerRunnable");
        this.f156402a = contentController;
        this.f156403b = mainThreadHandler;
        this.f156404c = removePreviousBannerRunnable;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        dl0.m135499d(new Object[0]);
        this.f156402a.m134138m();
        this.f156403b.m140794a(this.f156404c);
        return true;
    }
}
