package com.google.mlkit.common.sdkinternal;

import com.google.android.gms.common.internal.Preconditions;
import java.io.Closeable;

/* JADX INFO: loaded from: classes4.dex */
final class zzx implements Closeable {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ TaskQueue f93464b;

    /* synthetic */ zzx(TaskQueue taskQueue, zzw zzwVar) {
        this.f93464b = taskQueue;
        Preconditions.checkState(((Thread) taskQueue.f93373d.getAndSet(Thread.currentThread())) == null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f93464b.f93373d.set(null);
        this.f93464b.m87794e();
    }
}
