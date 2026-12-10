package com.google.firebase.crashlytics.internal.common;

import android.os.Process;

/* JADX INFO: loaded from: classes12.dex */
public abstract class BackgroundPriorityRunnable implements Runnable {
    /* JADX INFO: renamed from: a */
    protected abstract void mo82732a();

    @Override // java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(10);
        mo82732a();
    }
}
