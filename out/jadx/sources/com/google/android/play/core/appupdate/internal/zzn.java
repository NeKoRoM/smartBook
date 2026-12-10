package com.google.android.play.core.appupdate.internal;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes14.dex */
public abstract class zzn implements Runnable {

    /* JADX INFO: renamed from: b */
    private final TaskCompletionSource f85543b;

    zzn() {
        this.f85543b = null;
    }

    public zzn(TaskCompletionSource taskCompletionSource) {
        this.f85543b = taskCompletionSource;
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo78951a();

    /* JADX INFO: renamed from: b */
    final TaskCompletionSource m78952b() {
        return this.f85543b;
    }

    /* JADX INFO: renamed from: c */
    public final void m78953c(Exception exc) {
        TaskCompletionSource taskCompletionSource = this.f85543b;
        if (taskCompletionSource != null) {
            taskCompletionSource.trySetException(exc);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            mo78951a();
        } catch (Exception e3) {
            m78953c(e3);
        }
    }
}
