package com.google.mlkit.common.sdkinternal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
@KeepForSdk
public class TaskQueue {

    /* JADX INFO: renamed from: b */
    private boolean f93371b;

    /* JADX INFO: renamed from: a */
    private final Object f93370a = new Object();

    /* JADX INFO: renamed from: c */
    private final Queue f93372c = new ArrayDeque();

    /* JADX INFO: renamed from: d */
    private final AtomicReference f93373d = new AtomicReference();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public final void m87794e() {
        synchronized (this.f93370a) {
            try {
                if (this.f93372c.isEmpty()) {
                    this.f93371b = false;
                } else {
                    zzv zzvVar = (zzv) this.f93372c.remove();
                    m87795f(zzvVar.f93462a, zzvVar.f93463b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m87795f(Executor executor, final Runnable runnable) {
        try {
            executor.execute(new Runnable() { // from class: com.google.mlkit.common.sdkinternal.zzt
                @Override // java.lang.Runnable
                public final void run() {
                    zzx zzxVar = new zzx(this.f93460b, null);
                    try {
                        runnable.run();
                        zzxVar.close();
                    } catch (Throwable th) {
                        try {
                            zzxVar.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
            m87794e();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m87796a() {
        Preconditions.checkState(Thread.currentThread().equals(this.f93373d.get()));
    }

    /* JADX INFO: renamed from: b */
    public void m87797b(Executor executor, Runnable runnable) {
        synchronized (this.f93370a) {
            try {
                if (this.f93371b) {
                    this.f93372c.add(new zzv(executor, runnable, null));
                } else {
                    this.f93371b = true;
                    m87795f(executor, runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
