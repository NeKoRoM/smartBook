package com.google.firebase.crashlytics.internal.concurrency;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public class CrashlyticsWorker implements Executor {

    /* JADX INFO: renamed from: b */
    private final ExecutorService f89313b;

    /* JADX INFO: renamed from: c */
    private final Object f89314c = new Object();

    /* JADX INFO: renamed from: d */
    private Task f89315d = Tasks.forResult(null);

    CrashlyticsWorker(ExecutorService executorService) {
        this.f89313b = executorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Task m83003d(Runnable runnable, Task task) {
        runnable.run();
        return Tasks.forResult(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static /* synthetic */ Task m83004e(Callable callable, Task task) {
        return (Task) callable.call();
    }

    /* JADX INFO: renamed from: c */
    public ExecutorService m83005c() {
        return this.f89313b;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f89313b.execute(runnable);
    }

    /* JADX INFO: renamed from: f */
    public Task m83006f(final Runnable runnable) {
        Task taskContinueWithTask;
        synchronized (this.f89314c) {
            taskContinueWithTask = this.f89315d.continueWithTask(this.f89313b, new Continuation() { // from class: com.google.firebase.crashlytics.internal.concurrency.c
                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    return CrashlyticsWorker.m83003d(runnable, task);
                }
            });
            this.f89315d = taskContinueWithTask;
        }
        return taskContinueWithTask;
    }

    /* JADX INFO: renamed from: g */
    public Task m83007g(final Callable callable) {
        Task taskContinueWithTask;
        synchronized (this.f89314c) {
            taskContinueWithTask = this.f89315d.continueWithTask(this.f89313b, new Continuation() { // from class: com.google.firebase.crashlytics.internal.concurrency.b
                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    return CrashlyticsWorker.m83004e(callable, task);
                }
            });
            this.f89315d = taskContinueWithTask;
        }
        return taskContinueWithTask;
    }
}
