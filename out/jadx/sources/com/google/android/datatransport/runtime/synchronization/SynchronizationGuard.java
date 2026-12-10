package com.google.android.datatransport.runtime.synchronization;

import androidx.annotation.WorkerThread;

/* JADX INFO: loaded from: classes3.dex */
@WorkerThread
public interface SynchronizationGuard {

    /* JADX INFO: loaded from: classes9.dex */
    public interface CriticalSection<T> {
        Object execute();
    }

    /* JADX INFO: renamed from: d */
    Object mo67104d(CriticalSection criticalSection);
}
