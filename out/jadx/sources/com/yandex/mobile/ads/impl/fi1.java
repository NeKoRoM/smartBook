package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
public final class fi1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22295q6 f152409a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC21611b f152410b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Handler f152411c;

    /* JADX INFO: renamed from: d */
    private boolean f152412d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.fi1$a */
    /* JADX INFO: loaded from: classes3.dex */
    private final class RunnableC21610a implements Runnable {

        /* JADX INFO: renamed from: b */
        @NotNull
        private final C22295q6 f152413b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ fi1 f152414c;

        public RunnableC21610a(fi1 fi1Var, @NotNull C22295q6 adRenderingValidator) {
            Intrinsics.m151744j(adRenderingValidator, "adRenderingValidator");
            this.f152414c = fi1Var;
            this.f152413b = adRenderingValidator;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f152414c.f152412d) {
                return;
            }
            if (this.f152413b.m139970a()) {
                this.f152414c.f152412d = true;
                this.f152414c.f152410b.mo136191a();
            } else {
                this.f152414c.f152411c.postDelayed(new RunnableC21610a(this.f152414c, this.f152413b), 300L);
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.fi1$b */
    /* JADX INFO: loaded from: classes12.dex */
    public interface InterfaceC21611b {
        /* JADX INFO: renamed from: a */
        void mo136191a();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public fi1(@NotNull C22295q6 adRenderValidator, @NotNull InterfaceC21611b adRenderedListener) {
        this(adRenderValidator, adRenderedListener, new Handler(Looper.getMainLooper()));
        Intrinsics.m151744j(adRenderValidator, "adRenderValidator");
        Intrinsics.m151744j(adRenderedListener, "adRenderedListener");
    }

    public fi1(@NotNull C22295q6 adRenderValidator, @NotNull InterfaceC21611b adRenderedListener, @NotNull Handler handler) {
        Intrinsics.m151744j(adRenderValidator, "adRenderValidator");
        Intrinsics.m151744j(adRenderedListener, "adRenderedListener");
        Intrinsics.m151744j(handler, "handler");
        this.f152409a = adRenderValidator;
        this.f152410b = adRenderedListener;
        this.f152411c = handler;
    }

    /* JADX INFO: renamed from: a */
    public final void m136189a() {
        this.f152411c.post(new RunnableC21610a(this, this.f152409a));
    }

    /* JADX INFO: renamed from: b */
    public final void m136190b() {
        this.f152411c.removeCallbacksAndMessages(null);
    }
}
