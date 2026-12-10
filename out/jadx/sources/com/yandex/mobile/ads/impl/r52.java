package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class r52 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final v72 f157569a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC22355a f157570b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Handler f157571c;

    /* JADX INFO: renamed from: d */
    private boolean f157572d;

    /* JADX INFO: renamed from: e */
    private boolean f157573e;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.r52$a */
    /* JADX INFO: loaded from: classes14.dex */
    public interface InterfaceC22355a {
        /* JADX INFO: renamed from: a */
        void mo139358a();
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.r52$b */
    /* JADX INFO: loaded from: classes4.dex */
    private final class RunnableC22356b implements Runnable {
        public RunnableC22356b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (r52.this.f157572d || !r52.this.f157569a.mo133851a()) {
                r52.this.f157571c.postDelayed(this, 200L);
                return;
            }
            r52.this.f157570b.mo139358a();
            r52.this.f157572d = true;
            r52.this.m140253b();
        }
    }

    public r52(@NotNull v72 renderValidator, @NotNull InterfaceC22355a renderingStartListener) {
        Intrinsics.m151744j(renderValidator, "renderValidator");
        Intrinsics.m151744j(renderingStartListener, "renderingStartListener");
        this.f157569a = renderValidator;
        this.f157570b = renderingStartListener;
        this.f157571c = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: a */
    public final void m140252a() {
        if (this.f157573e || this.f157572d) {
            return;
        }
        this.f157573e = true;
        this.f157571c.post(new RunnableC22356b());
    }

    /* JADX INFO: renamed from: b */
    public final void m140253b() {
        this.f157571c.removeCallbacksAndMessages(null);
        this.f157573e = false;
    }
}
