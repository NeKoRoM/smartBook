package com.google.firebase.concurrent;

import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes12.dex */
final class SequentialExecutor implements Executor {

    /* JADX INFO: renamed from: h */
    private static final Logger f89024h = Logger.getLogger(SequentialExecutor.class.getName());

    /* JADX INFO: renamed from: b */
    private final Executor f89025b;

    /* JADX INFO: renamed from: c */
    private final Deque f89026c = new ArrayDeque();

    /* JADX INFO: renamed from: d */
    private WorkerRunningState f89027d = WorkerRunningState.IDLE;

    /* JADX INFO: renamed from: f */
    private long f89028f = 0;

    /* JADX INFO: renamed from: g */
    private final QueueWorker f89029g = new QueueWorker();

    /* JADX INFO: loaded from: classes5.dex */
    private final class QueueWorker implements Runnable {

        /* JADX INFO: renamed from: b */
        Runnable f89032b;

        private QueueWorker() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
        
            if (r1 == false) goto L51;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
        
            java.lang.Thread.currentThread().interrupt();
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x004e, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
        
            r1 = r1 | java.lang.Thread.interrupted();
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0056, code lost:
        
            r8.f89032b.run();
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0060, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0062, code lost:
        
            r3 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0063, code lost:
        
            com.google.firebase.concurrent.SequentialExecutor.f89024h.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + r8.f89032b, (java.lang.Throwable) r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0080, code lost:
        
            r8.f89032b = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0082, code lost:
        
            throw r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:?, code lost:
        
            return;
         */
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void m82645a() {
            boolean z2 = false;
            boolean zInterrupted = false;
            while (true) {
                try {
                    synchronized (SequentialExecutor.this.f89026c) {
                        if (!z2) {
                            WorkerRunningState workerRunningState = SequentialExecutor.this.f89027d;
                            WorkerRunningState workerRunningState2 = WorkerRunningState.RUNNING;
                            if (workerRunningState != workerRunningState2) {
                                SequentialExecutor.m82643d(SequentialExecutor.this);
                                SequentialExecutor.this.f89027d = workerRunningState2;
                                z2 = true;
                            }
                        }
                        Runnable runnable = (Runnable) SequentialExecutor.this.f89026c.poll();
                        this.f89032b = runnable;
                        if (runnable == null) {
                            SequentialExecutor.this.f89027d = WorkerRunningState.IDLE;
                        }
                    }
                    if (zInterrupted) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                    return;
                    this.f89032b = null;
                } catch (Throwable th) {
                    if (zInterrupted) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                m82645a();
            } catch (Error e3) {
                synchronized (SequentialExecutor.this.f89026c) {
                    SequentialExecutor.this.f89027d = WorkerRunningState.IDLE;
                    throw e3;
                }
            }
        }

        public String toString() {
            Runnable runnable = this.f89032b;
            if (runnable != null) {
                return "SequentialExecutorWorker{running=" + runnable + "}";
            }
            return "SequentialExecutorWorker{state=" + SequentialExecutor.this.f89027d + "}";
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    enum WorkerRunningState {
        IDLE,
        QUEUING,
        QUEUED,
        RUNNING
    }

    SequentialExecutor(Executor executor) {
        this.f89025b = (Executor) Preconditions.checkNotNull(executor);
    }

    /* JADX INFO: renamed from: d */
    static /* synthetic */ long m82643d(SequentialExecutor sequentialExecutor) {
        long j3 = sequentialExecutor.f89028f;
        sequentialExecutor.f89028f = 1 + j3;
        return j3;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0061  */
    @Override // java.util.concurrent.Executor
    public void execute(final Runnable runnable) {
        WorkerRunningState workerRunningState;
        boolean z2;
        Preconditions.checkNotNull(runnable);
        synchronized (this.f89026c) {
            WorkerRunningState workerRunningState2 = this.f89027d;
            if (workerRunningState2 != WorkerRunningState.RUNNING && workerRunningState2 != (workerRunningState = WorkerRunningState.QUEUED)) {
                long j3 = this.f89028f;
                Runnable runnable2 = new Runnable() { // from class: com.google.firebase.concurrent.SequentialExecutor.1
                    @Override // java.lang.Runnable
                    public void run() {
                        runnable.run();
                    }

                    public String toString() {
                        return runnable.toString();
                    }
                };
                this.f89026c.add(runnable2);
                WorkerRunningState workerRunningState3 = WorkerRunningState.QUEUING;
                this.f89027d = workerRunningState3;
                try {
                    this.f89025b.execute(this.f89029g);
                    if (this.f89027d != workerRunningState3) {
                        return;
                    }
                    synchronized (this.f89026c) {
                        try {
                            if (this.f89028f == j3 && this.f89027d == workerRunningState3) {
                                this.f89027d = workerRunningState;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                } catch (Error | RuntimeException e3) {
                    synchronized (this.f89026c) {
                        try {
                            WorkerRunningState workerRunningState4 = this.f89027d;
                            if (workerRunningState4 != WorkerRunningState.IDLE && workerRunningState4 != WorkerRunningState.QUEUING) {
                                z2 = false;
                            } else if (this.f89026c.removeLastOccurrence(runnable2)) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!(e3 instanceof RejectedExecutionException) || z2) {
                                throw e3;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    return;
                }
            }
            this.f89026c.add(runnable);
        }
    }

    public String toString() {
        return "SequentialExecutor@" + System.identityHashCode(this) + "{" + this.f89025b + "}";
    }
}
