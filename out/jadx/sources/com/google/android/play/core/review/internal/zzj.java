package com.google.android.play.core.review.internal;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes11.dex */
public abstract class zzj implements Runnable {

    /* JADX INFO: renamed from: b */
    private final TaskCompletionSource f85678b;

    zzj() {
        this.f85678b = null;
    }

    public zzj(TaskCompletionSource taskCompletionSource) {
        this.f85678b = taskCompletionSource;
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo79037a();

    /* JADX INFO: renamed from: b */
    final TaskCompletionSource m79038b() {
        return this.f85678b;
    }

    /* JADX INFO: renamed from: c */
    public final void m79039c(Exception exc) {
        TaskCompletionSource taskCompletionSource = this.f85678b;
        if (taskCompletionSource != null) {
            taskCompletionSource.trySetException(exc);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            mo79037a();
        } catch (Exception e3) {
            m79039c(e3);
        }
    }
}
