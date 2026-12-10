package org.apache.commons.lang3.concurrent;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.apache.commons.lang3.Validate;

/* JADX INFO: loaded from: classes10.dex */
public class ConcurrentUtils {

    /* JADX INFO: loaded from: classes8.dex */
    static final class ConstantFuture<T> implements Future<T> {

        /* JADX INFO: renamed from: b */
        private final Object f185626b;

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z2) {
            return false;
        }

        @Override // java.util.concurrent.Future
        public Object get() {
            return this.f185626b;
        }

        @Override // java.util.concurrent.Future
        public Object get(long j3, TimeUnit timeUnit) {
            return this.f185626b;
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return false;
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    static Throwable m163308a(Throwable th) {
        Validate.m163118f((th == null || (th instanceof RuntimeException) || (th instanceof Error)) ? false : true, "Not a checked exception: " + th, new Object[0]);
        return th;
    }

    /* JADX INFO: renamed from: b */
    public static ConcurrentException m163309b(ExecutionException executionException) {
        if (executionException == null || executionException.getCause() == null) {
            return null;
        }
        m163311d(executionException);
        return new ConcurrentException(executionException.getMessage(), executionException.getCause());
    }

    /* JADX INFO: renamed from: c */
    public static void m163310c(ExecutionException executionException) throws ConcurrentException {
        ConcurrentException concurrentExceptionM163309b = m163309b(executionException);
        if (concurrentExceptionM163309b != null) {
            throw concurrentExceptionM163309b;
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m163311d(ExecutionException executionException) {
        if (executionException.getCause() instanceof RuntimeException) {
            throw ((RuntimeException) executionException.getCause());
        }
        if (executionException.getCause() instanceof Error) {
            throw ((Error) executionException.getCause());
        }
    }
}
