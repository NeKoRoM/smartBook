package io.reactivex.internal.util;

import io.reactivex.Observer;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes9.dex */
public final class HalfSerializer {
    /* JADX INFO: renamed from: a */
    public static void m150460a(Observer observer, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.getAndIncrement() == 0) {
            Throwable thM150437b = atomicThrowable.m150437b();
            if (thM150437b != null) {
                observer.onError(thM150437b);
            } else {
                observer.onComplete();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m150461b(Subscriber subscriber, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.getAndIncrement() == 0) {
            Throwable thM150437b = atomicThrowable.m150437b();
            if (thM150437b != null) {
                subscriber.onError(thM150437b);
            } else {
                subscriber.onComplete();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m150462c(Observer observer, Throwable th, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (!atomicThrowable.m150436a(th)) {
            RxJavaPlugins.m150538s(th);
        } else if (atomicInteger.getAndIncrement() == 0) {
            observer.onError(atomicThrowable.m150437b());
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m150463d(Subscriber subscriber, Throwable th, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (!atomicThrowable.m150436a(th)) {
            RxJavaPlugins.m150538s(th);
        } else if (atomicInteger.getAndIncrement() == 0) {
            subscriber.onError(atomicThrowable.m150437b());
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m150464e(Observer observer, Object obj, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1)) {
            observer.onNext(obj);
            if (atomicInteger.decrementAndGet() != 0) {
                Throwable thM150437b = atomicThrowable.m150437b();
                if (thM150437b != null) {
                    observer.onError(thM150437b);
                } else {
                    observer.onComplete();
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m150465f(Subscriber subscriber, Object obj, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1)) {
            subscriber.onNext(obj);
            if (atomicInteger.decrementAndGet() != 0) {
                Throwable thM150437b = atomicThrowable.m150437b();
                if (thM150437b != null) {
                    subscriber.onError(thM150437b);
                } else {
                    subscriber.onComplete();
                }
            }
        }
    }
}
