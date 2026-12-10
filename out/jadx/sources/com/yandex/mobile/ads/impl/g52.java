package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
public final class g52 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final v52 f152689a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC21651a f152690b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Handler f152691c;

    /* JADX INFO: renamed from: d */
    private boolean f152692d;

    /* JADX INFO: renamed from: e */
    private boolean f152693e;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.g52$a */
    /* JADX INFO: loaded from: classes12.dex */
    public interface InterfaceC21651a {
        /* JADX INFO: renamed from: b */
        void mo136606b();
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.g52$b */
    /* JADX INFO: loaded from: classes12.dex */
    private final class RunnableC21652b implements Runnable {
        public RunnableC21652b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (g52.this.f152692d || !g52.this.f152689a.m141914a(u52.f159125d)) {
                g52.this.f152691c.postDelayed(this, 200L);
                return;
            }
            g52.this.f152690b.mo136606b();
            g52.this.f152692d = true;
            g52.this.m136605b();
        }
    }

    public g52(@NotNull v52 statusController, @NotNull InterfaceC21651a preparedListener) {
        Intrinsics.m151744j(statusController, "statusController");
        Intrinsics.m151744j(preparedListener, "preparedListener");
        this.f152689a = statusController;
        this.f152690b = preparedListener;
        this.f152691c = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: a */
    public final void m136604a() {
        if (this.f152693e || this.f152692d) {
            return;
        }
        this.f152693e = true;
        this.f152691c.post(new RunnableC21652b());
    }

    /* JADX INFO: renamed from: b */
    public final void m136605b() {
        this.f152691c.removeCallbacksAndMessages(null);
        this.f152693e = false;
    }
}
