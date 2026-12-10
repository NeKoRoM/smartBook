package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.j2objc.annotations.ReflectionSupport;
import com.json.C14170v8;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.AbstractOwnableSynchronizer;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes8.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
@ReflectionSupport
abstract class InterruptibleTask<T> extends AtomicReference<Runnable> implements Runnable {

    /* JADX INFO: renamed from: b */
    private static final Runnable f88505b;

    /* JADX INFO: renamed from: c */
    private static final Runnable f88506c;

    @VisibleForTesting
    static final class Blocker extends AbstractOwnableSynchronizer implements Runnable {

        /* JADX INFO: renamed from: b */
        private final InterruptibleTask f88507b;

        private Blocker(InterruptibleTask interruptibleTask) {
            this.f88507b = interruptibleTask;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m82147b(Thread thread) {
            super.setExclusiveOwnerThread(thread);
        }

        @Override // java.lang.Runnable
        public void run() {
        }

        public String toString() {
            return this.f88507b.toString();
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static final class DoNothingRunnable implements Runnable {
        private DoNothingRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    static {
        f88505b = new DoNothingRunnable();
        f88506c = new DoNothingRunnable();
    }

    InterruptibleTask() {
    }

    /* JADX INFO: renamed from: g */
    private void m82144g(Thread thread) {
        Runnable runnable = get();
        Blocker blocker = null;
        boolean z2 = false;
        int i3 = 0;
        while (true) {
            boolean z3 = runnable instanceof Blocker;
            if (!z3 && runnable != f88506c) {
                break;
            }
            if (z3) {
                blocker = (Blocker) runnable;
            }
            i3++;
            if (i3 > 1000) {
                Runnable runnable2 = f88506c;
                if (runnable == runnable2 || compareAndSet(runnable, runnable2)) {
                    z2 = Thread.interrupted() || z2;
                    LockSupport.park(blocker);
                }
            } else {
                Thread.yield();
            }
            runnable = get();
        }
        if (z2) {
            thread.interrupt();
        }
    }

    /* JADX INFO: renamed from: a */
    abstract void mo82089a(Throwable th);

    /* JADX INFO: renamed from: b */
    abstract void mo82090b(Object obj);

    /* JADX INFO: renamed from: c */
    final void m82145c() {
        Runnable runnable = get();
        if (runnable instanceof Thread) {
            Blocker blocker = new Blocker();
            blocker.m82147b(Thread.currentThread());
            if (compareAndSet(runnable, blocker)) {
                try {
                    ((Thread) runnable).interrupt();
                } finally {
                    if (getAndSet(f88505b) == f88506c) {
                        LockSupport.unpark((Thread) runnable);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    abstract boolean mo82091d();

    /* JADX INFO: renamed from: e */
    abstract Object mo82084e();

    /* JADX INFO: renamed from: f */
    abstract String mo82085f();

    @Override // java.lang.Runnable
    public final void run() {
        Thread threadCurrentThread = Thread.currentThread();
        Object objMo82084e = null;
        if (compareAndSet(null, threadCurrentThread)) {
            boolean zMo82091d = mo82091d();
            if (!zMo82091d) {
                try {
                    objMo82084e = mo82084e();
                } catch (Throwable th) {
                    if (!compareAndSet(threadCurrentThread, f88505b)) {
                        m82144g(threadCurrentThread);
                    }
                    if (zMo82091d) {
                        return;
                    }
                    mo82089a(th);
                    return;
                }
            }
            if (!compareAndSet(threadCurrentThread, f88505b)) {
                m82144g(threadCurrentThread);
            }
            if (zMo82091d) {
                return;
            }
            mo82090b(NullnessCasts.m82179a(objMo82084e));
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String string;
        Runnable runnable = get();
        if (runnable == f88505b) {
            string = "running=[DONE]";
        } else if (runnable instanceof Blocker) {
            string = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            String name = ((Thread) runnable).getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 21);
            sb.append("running=[RUNNING ON ");
            sb.append(name);
            sb.append(C14170v8.i.f104248e);
            string = sb.toString();
        } else {
            string = "running=[NOT STARTED YET]";
        }
        String strMo82085f = mo82085f();
        StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 2 + String.valueOf(strMo82085f).length());
        sb2.append(string);
        sb2.append(", ");
        sb2.append(strMo82085f);
        return sb2.toString();
    }
}
