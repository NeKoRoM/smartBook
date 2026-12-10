package io.reactivex.internal.schedulers;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes8.dex */
public final class ScheduledDirectTask extends AbstractDirectTask implements Callable<Void> {
    public ScheduledDirectTask(Runnable runnable) {
        super(runnable);
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Void call() {
        this.f174837c = Thread.currentThread();
        try {
            this.f174836b.run();
            return null;
        } finally {
            lazySet(AbstractDirectTask.f174834d);
            this.f174837c = null;
        }
    }
}
