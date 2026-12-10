package io.reactivex.internal.schedulers;

import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes9.dex */
public final class ScheduledDirectPeriodicTask extends AbstractDirectTask implements Runnable {
    public ScheduledDirectPeriodicTask(Runnable runnable) {
        super(runnable);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f174837c = Thread.currentThread();
        try {
            this.f174836b.run();
            this.f174837c = null;
        } catch (Throwable th) {
            this.f174837c = null;
            lazySet(AbstractDirectTask.f174834d);
            RxJavaPlugins.m150538s(th);
        }
    }
}
