package io.reactivex.internal.schedulers;

import io.reactivex.Scheduler;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes4.dex */
public final class NewThreadScheduler extends Scheduler {

    /* JADX INFO: renamed from: f */
    private static final RxThreadFactory f174902f = new RxThreadFactory("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.newthread-priority", 5).intValue())));

    /* JADX INFO: renamed from: d */
    final ThreadFactory f174903d;

    public NewThreadScheduler() {
        this(f174902f);
    }

    public NewThreadScheduler(ThreadFactory threadFactory) {
        this.f174903d = threadFactory;
    }

    @Override // io.reactivex.Scheduler
    /* JADX INFO: renamed from: c */
    public Scheduler.Worker mo149430c() {
        return new NewThreadWorker(this.f174903d);
    }
}
