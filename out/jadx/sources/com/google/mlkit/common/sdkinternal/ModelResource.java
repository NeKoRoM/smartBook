package com.google.mlkit.common.sdkinternal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_common.zzrr;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.mlkit.common.MlKitException;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes8.dex */
@KeepForSdk
public abstract class ModelResource {

    /* JADX INFO: renamed from: b */
    private final AtomicInteger f93328b = new AtomicInteger(0);

    /* JADX INFO: renamed from: c */
    private final AtomicBoolean f93329c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a */
    protected final TaskQueue f93327a = new TaskQueue();

    /* JADX INFO: renamed from: a */
    public Task m87762a(final Executor executor, final Callable callable, final CancellationToken cancellationToken) {
        Preconditions.checkState(this.f93328b.get() > 0);
        if (cancellationToken.isCancellationRequested()) {
            return Tasks.forCanceled();
        }
        final CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        this.f93327a.m87797b(new Executor() { // from class: com.google.mlkit.common.sdkinternal.zzm
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                try {
                    executor.execute(runnable);
                } catch (RuntimeException e3) {
                    if (cancellationToken.isCancellationRequested()) {
                        cancellationTokenSource.cancel();
                    } else {
                        taskCompletionSource.setException(e3);
                    }
                    throw e3;
                }
            }
        }, new Runnable() { // from class: com.google.mlkit.common.sdkinternal.zzn
            @Override // java.lang.Runnable
            public final void run() {
                this.f93453b.m87769h(cancellationToken, cancellationTokenSource, callable, taskCompletionSource);
            }
        });
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: renamed from: b */
    public boolean m87763b() {
        return this.f93329c.get();
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo87764c();

    /* JADX INFO: renamed from: d */
    public void m87765d() {
        this.f93328b.incrementAndGet();
    }

    /* JADX INFO: renamed from: e */
    protected abstract void mo87766e();

    /* JADX INFO: renamed from: f */
    public void m87767f(Executor executor) {
        m87768g(executor);
    }

    /* JADX INFO: renamed from: g */
    public Task m87768g(Executor executor) {
        Preconditions.checkState(this.f93328b.get() > 0);
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f93327a.m87797b(executor, new Runnable() { // from class: com.google.mlkit.common.sdkinternal.zzl
            @Override // java.lang.Runnable
            public final void run() {
                this.f93447b.m87770i(taskCompletionSource);
            }
        });
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: renamed from: h */
    final /* synthetic */ void m87769h(CancellationToken cancellationToken, CancellationTokenSource cancellationTokenSource, Callable callable, TaskCompletionSource taskCompletionSource) {
        try {
            if (cancellationToken.isCancellationRequested()) {
                cancellationTokenSource.cancel();
                return;
            }
            try {
                if (!this.f93329c.get()) {
                    mo87764c();
                    this.f93329c.set(true);
                }
                if (cancellationToken.isCancellationRequested()) {
                    cancellationTokenSource.cancel();
                    return;
                }
                Object objCall = callable.call();
                if (cancellationToken.isCancellationRequested()) {
                    cancellationTokenSource.cancel();
                } else {
                    taskCompletionSource.setResult(objCall);
                }
            } catch (RuntimeException e3) {
                throw new MlKitException("Internal error has occurred when executing ML Kit tasks", 13, e3);
            }
        } catch (Exception e4) {
            if (cancellationToken.isCancellationRequested()) {
                cancellationTokenSource.cancel();
            } else {
                taskCompletionSource.setException(e4);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    final /* synthetic */ void m87770i(TaskCompletionSource taskCompletionSource) {
        int iDecrementAndGet = this.f93328b.decrementAndGet();
        Preconditions.checkState(iDecrementAndGet >= 0);
        if (iDecrementAndGet == 0) {
            mo87766e();
            this.f93329c.set(false);
        }
        zzrr.zza();
        taskCompletionSource.setResult(null);
    }
}
