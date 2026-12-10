package com.json.environment.workerthread;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes13.dex */
public abstract class WorkerResult<T> {

    /* JADX INFO: loaded from: classes9.dex */
    public static final class Canceled<T> extends WorkerResult<T> {
        public Callable<T> callable;

        public Canceled(Callable<T> callable) {
            super();
            this.callable = callable;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    public static final class Completed<T> extends WorkerResult<T> {
        public T data;

        public Completed(T t2) {
            super();
            this.data = t2;
        }
    }

    public static final class Failed<T> extends WorkerResult<T> {
        public Callable<T> callable;
        public Exception exception;

        public Failed(Callable<T> callable, Exception exc) {
            super();
            this.callable = callable;
            this.exception = exc;
        }
    }

    private WorkerResult() {
    }
}
