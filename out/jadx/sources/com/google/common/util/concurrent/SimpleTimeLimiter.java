package com.google.common.util.concurrent;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.collect.ObjectArrays;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes10.dex */
@Beta
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public final class SimpleTimeLimiter implements TimeLimiter {

    /* JADX INFO: renamed from: a */
    private final ExecutorService f88584a;

    /* JADX INFO: renamed from: com.google.common.util.concurrent.SimpleTimeLimiter$1 */
    /* JADX INFO: loaded from: classes.dex */
    class C114751 implements InvocationHandler {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Object f88585a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ long f88586b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ TimeUnit f88587c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Set f88588d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ SimpleTimeLimiter f88589e;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static /* synthetic */ Object m82219b(Method method, Object obj, Object[] objArr) throws Exception {
            try {
                return method.invoke(obj, objArr);
            } catch (InvocationTargetException e3) {
                throw SimpleTimeLimiter.m82217e(e3, false);
            }
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, final Method method, final Object[] objArr) {
            final Object obj2 = this.f88585a;
            return this.f88589e.m82215c(new Callable() { // from class: com.google.common.util.concurrent.d
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return SimpleTimeLimiter.C114751.m82219b(method, obj2, objArr);
                }
            }, this.f88586b, this.f88587c, this.f88588d.contains(method));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public Object m82215c(Callable callable, long j3, TimeUnit timeUnit, boolean z2) throws Exception {
        Preconditions.m79303q(callable);
        Preconditions.m79303q(timeUnit);
        m82216d(j3);
        Future futureSubmit = this.f88584a.submit(callable);
        try {
            if (!z2) {
                return Uninterruptibles.m82234b(futureSubmit, j3, timeUnit);
            }
            try {
                return futureSubmit.get(j3, timeUnit);
            } catch (InterruptedException e3) {
                futureSubmit.cancel(true);
                throw e3;
            }
        } catch (ExecutionException e4) {
            throw m82217e(e4, true);
        } catch (TimeoutException e5) {
            futureSubmit.cancel(true);
            throw new UncheckedTimeoutException(e5);
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m82216d(long j3) {
        Preconditions.m79295i(j3 > 0, "timeout must be positive: %s", j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static Exception m82217e(Exception exc, boolean z2) throws Exception {
        Throwable cause = exc.getCause();
        if (cause == null) {
            throw exc;
        }
        if (z2) {
            cause.setStackTrace((StackTraceElement[]) ObjectArrays.m80859d(cause.getStackTrace(), exc.getStackTrace(), StackTraceElement.class));
        }
        if (cause instanceof Exception) {
            throw ((Exception) cause);
        }
        if (cause instanceof Error) {
            throw ((Error) cause);
        }
        throw exc;
    }
}
