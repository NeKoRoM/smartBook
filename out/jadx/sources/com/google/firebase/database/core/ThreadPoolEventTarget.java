package com.google.firebase.database.core;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes3.dex */
class ThreadPoolEventTarget implements EventTarget {

    /* JADX INFO: renamed from: a */
    private final ThreadPoolExecutor f90536a;

    /* JADX INFO: renamed from: com.google.firebase.database.core.ThreadPoolEventTarget$1 */
    /* JADX INFO: loaded from: classes.dex */
    class ThreadFactoryC119861 implements ThreadFactory {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ThreadFactory f90537b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ThreadInitializer f90538c;

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = this.f90537b.newThread(runnable);
            this.f90538c.mo84405a(threadNewThread, "FirebaseDatabaseEventTarget");
            this.f90538c.mo84406b(threadNewThread, true);
            return threadNewThread;
        }
    }

    @Override // com.google.firebase.database.core.EventTarget
    /* JADX INFO: renamed from: a */
    public void mo83770a() {
        this.f90536a.setCorePoolSize(1);
    }

    @Override // com.google.firebase.database.core.EventTarget
    /* JADX INFO: renamed from: b */
    public void mo83771b(Runnable runnable) {
        this.f90536a.execute(runnable);
    }

    @Override // com.google.firebase.database.core.EventTarget
    public void shutdown() {
        this.f90536a.setCorePoolSize(0);
    }
}
