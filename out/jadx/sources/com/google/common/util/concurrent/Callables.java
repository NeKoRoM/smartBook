package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class Callables {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m82017c(Supplier supplier, Callable callable) {
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        boolean zM82021g = m82021g((String) supplier.get(), threadCurrentThread);
        try {
            return callable.call();
        } finally {
            if (zM82021g) {
                m82021g(name, threadCurrentThread);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m82018d(Supplier supplier, Runnable runnable) {
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        boolean zM82021g = m82021g((String) supplier.get(), threadCurrentThread);
        try {
            runnable.run();
        } finally {
            if (zM82021g) {
                m82021g(name, threadCurrentThread);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    static Runnable m82019e(final Runnable runnable, final Supplier supplier) {
        Preconditions.m79303q(supplier);
        Preconditions.m79303q(runnable);
        return new Runnable() { // from class: com.google.common.util.concurrent.b
            @Override // java.lang.Runnable
            public final void run() {
                Callables.m82018d(supplier, runnable);
            }
        };
    }

    /* JADX INFO: renamed from: f */
    static Callable m82020f(final Callable callable, final Supplier supplier) {
        Preconditions.m79303q(supplier);
        Preconditions.m79303q(callable);
        return new Callable() { // from class: com.google.common.util.concurrent.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Callables.m82017c(supplier, callable);
            }
        };
    }

    /* JADX INFO: renamed from: g */
    private static boolean m82021g(String str, Thread thread) {
        try {
            thread.setName(str);
            return true;
        } catch (SecurityException unused) {
            return false;
        }
    }
}
