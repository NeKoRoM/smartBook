package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.view.View;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class ix0 implements InterfaceC21743hn {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final View f153961a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final o12 f153962b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Handler f153963c;

    /* JADX INFO: renamed from: d */
    private boolean f153964d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ix0$a */
    /* JADX INFO: loaded from: classes2.dex */
    private static final class RunnableC21819a implements Runnable {

        /* JADX INFO: renamed from: b */
        @NotNull
        private final WeakReference<View> f153965b;

        public RunnableC21819a(@NotNull View view) {
            Intrinsics.m151744j(view, "view");
            this.f153965b = new WeakReference<>(view);
        }

        @Override // java.lang.Runnable
        public final void run() {
            View view = this.f153965b.get();
            if (view != null) {
                view.setVisibility(0);
            }
        }
    }

    public ix0(@NotNull FrameLayout closeButton, @NotNull o12 useCustomCloseHandler, @NotNull Handler handler) {
        Intrinsics.m151744j(closeButton, "closeButton");
        Intrinsics.m151744j(useCustomCloseHandler, "useCustomCloseHandler");
        Intrinsics.m151744j(handler, "handler");
        this.f153961a = closeButton;
        this.f153962b = useCustomCloseHandler;
        this.f153963c = handler;
        mo137067d().setVisibility(8);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21743hn
    /* JADX INFO: renamed from: a */
    public final void mo137063a() {
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21743hn
    /* JADX INFO: renamed from: a */
    public final void mo137064a(boolean z2) {
        this.f153964d = true;
        this.f153963c.removeCallbacksAndMessages(null);
        o12 o12Var = this.f153962b;
        View closeButton = this.f153961a;
        o12Var.getClass();
        Intrinsics.m151744j(closeButton, "closeButton");
        closeButton.setVisibility(z2 ? 8 : 0);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21743hn
    /* JADX INFO: renamed from: b */
    public final void mo137065b() {
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21743hn
    /* JADX INFO: renamed from: c */
    public final void mo137066c() {
        if (this.f153964d) {
            return;
        }
        this.f153963c.postDelayed(new RunnableC21819a(this.f153961a), 200L);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21743hn
    @NotNull
    /* JADX INFO: renamed from: d */
    public final View mo137067d() {
        return this.f153961a;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21743hn
    public final void invalidate() {
    }
}
