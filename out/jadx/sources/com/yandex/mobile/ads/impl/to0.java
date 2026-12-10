package com.yandex.mobile.ads.impl;

import android.os.Handler;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class to0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Handler f158853a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.to0$a */
    /* JADX INFO: loaded from: classes5.dex */
    private final class RunnableC22511a implements Runnable {

        /* JADX INFO: renamed from: b */
        private final long f158854b;

        /* JADX INFO: renamed from: c */
        @NotNull
        private final AbstractRunnableC22507tl f158855c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ to0 f158856d;

        public RunnableC22511a(to0 to0Var, long j3, @NotNull gy0 periodicJob) {
            Intrinsics.m151744j(periodicJob, "periodicJob");
            this.f158856d = to0Var;
            this.f158854b = j3;
            this.f158855c = periodicJob;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f158855c.m141127b()) {
                this.f158855c.run();
                this.f158856d.f158853a.postDelayed(this, this.f158854b);
            }
        }
    }

    public to0(@NotNull Handler mainThreadHandler) {
        Intrinsics.m151744j(mainThreadHandler, "mainThreadHandler");
        this.f158853a = mainThreadHandler;
    }

    /* JADX INFO: renamed from: a */
    public final void m141136a() {
        this.f158853a.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: renamed from: a */
    public final void m141137a(long j3, @NotNull gy0 periodicJob) {
        Intrinsics.m151744j(periodicJob, "periodicJob");
        if (periodicJob.m141127b()) {
            this.f158853a.postDelayed(new RunnableC22511a(this, j3, periodicJob), j3);
        }
    }
}
