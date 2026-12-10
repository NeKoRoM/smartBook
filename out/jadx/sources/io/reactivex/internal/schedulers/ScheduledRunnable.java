package io.reactivex.internal.schedulers;

import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableContainer;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes9.dex */
public final class ScheduledRunnable extends AtomicReferenceArray<Object> implements Runnable, Callable<Object>, Disposable {

    /* JADX INFO: renamed from: c */
    static final Object f174909c = new Object();

    /* JADX INFO: renamed from: d */
    static final Object f174910d = new Object();

    /* JADX INFO: renamed from: f */
    static final Object f174911f = new Object();

    /* JADX INFO: renamed from: g */
    static final Object f174912g = new Object();

    /* JADX INFO: renamed from: b */
    final Runnable f174913b;

    public ScheduledRunnable(Runnable runnable, DisposableContainer disposableContainer) {
        super(3);
        this.f174913b = runnable;
        lazySet(0, disposableContainer);
    }

    /* JADX INFO: renamed from: a */
    public void m150368a(Future future) {
        Object obj;
        do {
            obj = get(1);
            if (obj == f174912g) {
                return;
            }
            if (obj == f174910d) {
                future.cancel(false);
                return;
            } else if (obj == f174911f) {
                future.cancel(true);
                return;
            }
        } while (!compareAndSet(1, obj, future));
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        run();
        return null;
    }

    @Override // io.reactivex.disposables.Disposable
    /* JADX INFO: renamed from: d */
    public boolean mo149435d() {
        Object obj = get(0);
        return obj == f174909c || obj == f174912g;
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        while (true) {
            Object obj5 = get(1);
            if (obj5 == f174912g || obj5 == (obj3 = f174910d) || obj5 == (obj4 = f174911f)) {
                break;
            }
            boolean z2 = get(2) != Thread.currentThread();
            if (z2) {
                obj3 = obj4;
            }
            if (compareAndSet(1, obj5, obj3)) {
                if (obj5 == null) {
                    break;
                }
                ((Future) obj5).cancel(z2);
                break;
            }
        }
        do {
            obj = get(0);
            if (obj == f174912g || obj == (obj2 = f174909c) || obj == null) {
                return;
            }
        } while (!compareAndSet(0, obj, obj2));
        ((DisposableContainer) obj).mo149457b(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        Object obj;
        Object obj2;
        lazySet(2, Thread.currentThread());
        try {
            this.f174913b.run();
        } catch (Throwable th) {
            try {
                RxJavaPlugins.m150538s(th);
            } finally {
                lazySet(2, null);
                Object obj3 = get(0);
                if (obj3 != f174909c && compareAndSet(0, obj3, f174912g) && obj3 != null) {
                    ((DisposableContainer) obj3).mo149457b(this);
                }
                do {
                    obj = get(1);
                    if (obj == f174910d || obj == f174911f) {
                        break;
                    }
                } while (!compareAndSet(1, obj, f174912g));
            }
        }
        lazySet(2, null);
        Object obj4 = get(0);
        if (obj4 != f174909c && compareAndSet(0, obj4, f174912g) && obj4 != null) {
            ((DisposableContainer) obj4).mo149457b(this);
        }
        do {
            obj = get(1);
            Object obj5 = f174910d;
            if (obj == obj5) {
                return;
            } else {
                if (obj == obj2) {
                    return;
                }
            }
        } while (!compareAndSet(1, obj, f174912g));
    }
}
