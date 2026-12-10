package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
public final class ExecutionSequencer {

    /* JADX INFO: renamed from: a */
    private ThreadConfinedTaskQueue f88462a;

    /* JADX INFO: renamed from: com.google.common.util.concurrent.ExecutionSequencer$1 */
    /* JADX INFO: loaded from: classes13.dex */
    class C114541 implements AsyncCallable<Object> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Callable f88463a;

        @Override // com.google.common.util.concurrent.AsyncCallable
        public ListenableFuture call() {
            return Futures.m82129e(this.f88463a.call());
        }

        public String toString() {
            return this.f88463a.toString();
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.ExecutionSequencer$2 */
    /* JADX INFO: loaded from: classes11.dex */
    class C114552 implements AsyncCallable<Object> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ TaskNonReentrantExecutor f88464a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AsyncCallable f88465b;

        @Override // com.google.common.util.concurrent.AsyncCallable
        public ListenableFuture call() {
            return !this.f88464a.m82115b() ? Futures.m82127c() : this.f88465b.call();
        }

        public String toString() {
            return this.f88465b.toString();
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    enum RunningState {
        NOT_RUN,
        CANCELLED,
        STARTED
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static final class TaskNonReentrantExecutor extends AtomicReference<RunningState> implements Executor, Runnable {

        /* JADX INFO: renamed from: b */
        ExecutionSequencer f88470b;

        /* JADX INFO: renamed from: c */
        Executor f88471c;

        /* JADX INFO: renamed from: d */
        Runnable f88472d;

        /* JADX INFO: renamed from: f */
        Thread f88473f;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public boolean m82115b() {
            return compareAndSet(RunningState.NOT_RUN, RunningState.STARTED);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (get() == RunningState.CANCELLED) {
                this.f88471c = null;
                this.f88470b = null;
                return;
            }
            this.f88473f = Thread.currentThread();
            try {
                ExecutionSequencer executionSequencer = this.f88470b;
                Objects.requireNonNull(executionSequencer);
                ThreadConfinedTaskQueue threadConfinedTaskQueue = executionSequencer.f88462a;
                if (threadConfinedTaskQueue.f88474a == this.f88473f) {
                    this.f88470b = null;
                    Preconditions.m79309w(threadConfinedTaskQueue.f88475b == null);
                    threadConfinedTaskQueue.f88475b = runnable;
                    Executor executor = this.f88471c;
                    Objects.requireNonNull(executor);
                    threadConfinedTaskQueue.f88476c = executor;
                    this.f88471c = null;
                } else {
                    Executor executor2 = this.f88471c;
                    Objects.requireNonNull(executor2);
                    this.f88471c = null;
                    this.f88472d = runnable;
                    executor2.execute(this);
                }
            } finally {
                this.f88473f = null;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Executor executor;
            Thread threadCurrentThread = Thread.currentThread();
            C114541 c114541 = null;
            if (threadCurrentThread != this.f88473f) {
                Runnable runnable = this.f88472d;
                Objects.requireNonNull(runnable);
                this.f88472d = null;
                runnable.run();
                return;
            }
            ThreadConfinedTaskQueue threadConfinedTaskQueue = new ThreadConfinedTaskQueue(c114541);
            threadConfinedTaskQueue.f88474a = threadCurrentThread;
            ExecutionSequencer executionSequencer = this.f88470b;
            Objects.requireNonNull(executionSequencer);
            executionSequencer.f88462a = threadConfinedTaskQueue;
            this.f88470b = null;
            try {
                Runnable runnable2 = this.f88472d;
                Objects.requireNonNull(runnable2);
                this.f88472d = null;
                runnable2.run();
                while (true) {
                    Runnable runnable3 = threadConfinedTaskQueue.f88475b;
                    if (runnable3 == null || (executor = threadConfinedTaskQueue.f88476c) == null) {
                        break;
                    }
                    threadConfinedTaskQueue.f88475b = null;
                    threadConfinedTaskQueue.f88476c = null;
                    executor.execute(runnable3);
                }
                threadConfinedTaskQueue.f88474a = null;
            } catch (Throwable th) {
                threadConfinedTaskQueue.f88474a = null;
                throw th;
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class ThreadConfinedTaskQueue {

        /* JADX INFO: renamed from: a */
        Thread f88474a;

        /* JADX INFO: renamed from: b */
        Runnable f88475b;

        /* JADX INFO: renamed from: c */
        Executor f88476c;

        private ThreadConfinedTaskQueue() {
        }

        /* synthetic */ ThreadConfinedTaskQueue(C114541 c114541) {
            this();
        }
    }
}
