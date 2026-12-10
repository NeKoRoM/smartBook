package com.google.firebase.storage.internal;

import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.storage.StorageTaskScheduler;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class SmartHandler {

    /* JADX INFO: renamed from: b */
    static boolean f92549b;

    /* JADX INFO: renamed from: a */
    private final Executor f92550a;

    public SmartHandler(Executor executor) {
        if (executor != null) {
            this.f92550a = executor;
        } else if (f92549b) {
            this.f92550a = null;
        } else {
            this.f92550a = StorageTaskScheduler.m86963a().m86965b();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m87011a(Runnable runnable) {
        Preconditions.checkNotNull(runnable);
        Executor executor = this.f92550a;
        if (executor != null) {
            executor.execute(runnable);
        } else {
            StorageTaskScheduler.m86963a().m86966d(runnable);
        }
    }
}
