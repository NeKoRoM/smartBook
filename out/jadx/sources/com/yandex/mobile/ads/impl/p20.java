package com.yandex.mobile.ads.impl;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class p20 implements sk1 {

    /* JADX INFO: renamed from: a */
    private final Executor f156553a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.p20$a */
    /* JADX INFO: loaded from: classes14.dex */
    final class ExecutorC22222a implements Executor {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Handler f156554a;

        ExecutorC22222a(Handler handler) {
            this.f156554a = handler;
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.f156554a.post(runnable);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.p20$b */
    /* JADX INFO: loaded from: classes8.dex */
    private static class RunnableC22223b implements Runnable {

        /* JADX INFO: renamed from: b */
        private final kj1 f156555b;

        /* JADX INFO: renamed from: c */
        private final kk1 f156556c;

        /* JADX INFO: renamed from: d */
        private final Runnable f156557d;

        public RunnableC22223b(kj1 kj1Var, kk1 kk1Var, Runnable runnable) {
            this.f156555b = kj1Var;
            this.f156556c = kk1Var;
            this.f156557d = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f156555b.m138258n()) {
                this.f156555b.m138249c("canceled-at-delivery");
                return;
            }
            kk1 kk1Var = this.f156556c;
            sa2 sa2Var = kk1Var.f154710c;
            if (sa2Var == null) {
                this.f156555b.mo134638a(kk1Var.f154708a);
            } else {
                this.f156555b.m138241a(sa2Var);
            }
            if (this.f156556c.f154711d) {
                this.f156555b.m138244a("intermediate-response");
            } else {
                this.f156555b.m138249c("done");
            }
            Runnable runnable = this.f156557d;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public p20(Handler handler) {
        this.f156553a = new ExecutorC22222a(handler);
    }

    /* JADX INFO: renamed from: a */
    public final void m139726a(kj1<?> kj1Var, kk1<?> kk1Var, Runnable runnable) {
        kj1Var.m138259o();
        kj1Var.m138244a("post-response");
        Executor executor = this.f156553a;
        ((ExecutorC22222a) executor).f156554a.post(new RunnableC22223b(kj1Var, kk1Var, runnable));
    }

    /* JADX INFO: renamed from: a */
    public final void m139727a(kj1<?> kj1Var, sa2 sa2Var) {
        kj1Var.m138244a("post-error");
        kk1 kk1VarM138270a = kk1.m138270a(sa2Var);
        Executor executor = this.f156553a;
        ((ExecutorC22222a) executor).f156554a.post(new RunnableC22223b(kj1Var, kk1VarM138270a, null));
    }
}
