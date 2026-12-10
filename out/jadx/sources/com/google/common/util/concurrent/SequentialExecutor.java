package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import java.util.Deque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes12.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
final class SequentialExecutor implements Executor {

    /* JADX INFO: renamed from: h */
    private static final Logger f88546h = Logger.getLogger(SequentialExecutor.class.getName());

    /* JADX INFO: renamed from: b */
    private final Executor f88547b;

    /* JADX INFO: renamed from: c */
    private final Deque f88548c;

    /* JADX INFO: renamed from: d */
    private WorkerRunningState f88549d;

    /* JADX INFO: renamed from: f */
    private long f88550f;

    /* JADX INFO: renamed from: g */
    private final QueueWorker f88551g;

    /* JADX INFO: loaded from: classes3.dex */
    private final class QueueWorker implements Runnable {

        /* JADX INFO: renamed from: b */
        Runnable f88553b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ SequentialExecutor f88554c;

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
        
            r9.f88553b.run();
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0060, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0062, code lost:
        
            r3 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0063, code lost:
        
            r4 = com.google.common.util.concurrent.SequentialExecutor.f88546h;
            r5 = java.util.logging.Level.SEVERE;
            r6 = java.lang.String.valueOf(r9.f88553b);
            r8 = new java.lang.StringBuilder(r6.length() + 35);
            r8.append("Exception while executing runnable ");
            r8.append(r6);
            r4.log(r5, r8.toString(), (java.lang.Throwable) r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x008a, code lost:
        
            r9.f88553b = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x008c, code lost:
        
            throw r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:?, code lost:
        
            return;
         */
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void m82191a() {
            boolean z2 = false;
            boolean zInterrupted = false;
            while (true) {
                try {
                    synchronized (this.f88554c.f88548c) {
                        if (!z2) {
                            WorkerRunningState workerRunningState = this.f88554c.f88549d;
                            WorkerRunningState workerRunningState2 = WorkerRunningState.RUNNING;
                            if (workerRunningState != workerRunningState2) {
                                SequentialExecutor.m82189d(this.f88554c);
                                this.f88554c.f88549d = workerRunningState2;
                                z2 = true;
                            }
                        }
                        Runnable runnable = (Runnable) this.f88554c.f88548c.poll();
                        this.f88553b = runnable;
                        if (runnable == null) {
                            this.f88554c.f88549d = WorkerRunningState.IDLE;
                        }
                    }
                    if (zInterrupted) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                    return;
                    this.f88553b = null;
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
                m82191a();
            } catch (Error e3) {
                synchronized (this.f88554c.f88548c) {
                    this.f88554c.f88549d = WorkerRunningState.IDLE;
                    throw e3;
                }
            }
        }

        public String toString() {
            Runnable runnable = this.f88553b;
            if (runnable != null) {
                String strValueOf = String.valueOf(runnable);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 34);
                sb.append("SequentialExecutorWorker{running=");
                sb.append(strValueOf);
                sb.append("}");
                return sb.toString();
            }
            String strValueOf2 = String.valueOf(this.f88554c.f88549d);
            StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 32);
            sb2.append("SequentialExecutorWorker{state=");
            sb2.append(strValueOf2);
            sb2.append("}");
            return sb2.toString();
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    enum WorkerRunningState {
        IDLE,
        QUEUING,
        QUEUED,
        RUNNING
    }

    /* JADX INFO: renamed from: d */
    static /* synthetic */ long m82189d(SequentialExecutor sequentialExecutor) {
        long j3 = sequentialExecutor.f88550f;
        sequentialExecutor.f88550f = 1 + j3;
        return j3;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0061  */
    @Override // java.util.concurrent.Executor
    public void execute(final Runnable runnable) {
        WorkerRunningState workerRunningState;
        boolean z2;
        Preconditions.m79303q(runnable);
        synchronized (this.f88548c) {
            WorkerRunningState workerRunningState2 = this.f88549d;
            if (workerRunningState2 != WorkerRunningState.RUNNING && workerRunningState2 != (workerRunningState = WorkerRunningState.QUEUED)) {
                long j3 = this.f88550f;
                Runnable runnable2 = new Runnable(this) { // from class: com.google.common.util.concurrent.SequentialExecutor.1
                    @Override // java.lang.Runnable
                    public void run() {
                        runnable.run();
                    }

                    public String toString() {
                        return runnable.toString();
                    }
                };
                this.f88548c.add(runnable2);
                WorkerRunningState workerRunningState3 = WorkerRunningState.QUEUING;
                this.f88549d = workerRunningState3;
                try {
                    this.f88547b.execute(this.f88551g);
                    if (this.f88549d != workerRunningState3) {
                        return;
                    }
                    synchronized (this.f88548c) {
                        try {
                            if (this.f88550f == j3 && this.f88549d == workerRunningState3) {
                                this.f88549d = workerRunningState;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                } catch (Error | RuntimeException e3) {
                    synchronized (this.f88548c) {
                        try {
                            WorkerRunningState workerRunningState4 = this.f88549d;
                            if (workerRunningState4 != WorkerRunningState.IDLE && workerRunningState4 != WorkerRunningState.QUEUING) {
                                z2 = false;
                            } else if (this.f88548c.removeLastOccurrence(runnable2)) {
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
            this.f88548c.add(runnable);
        }
    }

    public String toString() {
        int iIdentityHashCode = System.identityHashCode(this);
        String strValueOf = String.valueOf(this.f88547b);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 32);
        sb.append("SequentialExecutor@");
        sb.append(iIdentityHashCode);
        sb.append("{");
        sb.append(strValueOf);
        sb.append("}");
        return sb.toString();
    }
}
