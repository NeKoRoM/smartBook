package io.reactivex.internal.schedulers;

import io.reactivex.Scheduler;

/* JADX INFO: loaded from: classes12.dex */
public interface SchedulerMultiWorkerSupport {

    /* JADX INFO: loaded from: classes4.dex */
    public interface WorkerCallback {
        /* JADX INFO: renamed from: a */
        void mo150282a(int i3, Scheduler.Worker worker);
    }

    /* JADX INFO: renamed from: a */
    void mo150347a(int i3, WorkerCallback workerCallback);
}
