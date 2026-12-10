package io.reactivex.internal.util;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.BooleanSupplier;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes12.dex */
public final class QueueDrainHelper {
    /* JADX INFO: renamed from: a */
    public static boolean m150491a(boolean z2, boolean z3, Observer observer, boolean z4, SimpleQueue simpleQueue, Disposable disposable, ObservableQueueDrain observableQueueDrain) {
        if (observableQueueDrain.mo149555f()) {
            simpleQueue.clear();
            disposable.dispose();
            return true;
        }
        if (!z2) {
            return false;
        }
        if (z4) {
            if (!z3) {
                return false;
            }
            if (disposable != null) {
                disposable.dispose();
            }
            Throwable thMo149551A = observableQueueDrain.mo149551A();
            if (thMo149551A != null) {
                observer.onError(thMo149551A);
            } else {
                observer.onComplete();
            }
            return true;
        }
        Throwable thMo149551A2 = observableQueueDrain.mo149551A();
        if (thMo149551A2 != null) {
            simpleQueue.clear();
            if (disposable != null) {
                disposable.dispose();
            }
            observer.onError(thMo149551A2);
            return true;
        }
        if (!z3) {
            return false;
        }
        if (disposable != null) {
            disposable.dispose();
        }
        observer.onComplete();
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m150492b(boolean z2, boolean z3, Subscriber subscriber, boolean z4, SimpleQueue simpleQueue, QueueDrain queueDrain) {
        if (queueDrain.mo150399f()) {
            simpleQueue.clear();
            return true;
        }
        if (!z2) {
            return false;
        }
        if (z4) {
            if (!z3) {
                return false;
            }
            Throwable thMo150395A = queueDrain.mo150395A();
            if (thMo150395A != null) {
                subscriber.onError(thMo150395A);
            } else {
                subscriber.onComplete();
            }
            return true;
        }
        Throwable thMo150395A2 = queueDrain.mo150395A();
        if (thMo150395A2 != null) {
            simpleQueue.clear();
            subscriber.onError(thMo150395A2);
            return true;
        }
        if (!z3) {
            return false;
        }
        subscriber.onComplete();
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static SimpleQueue m150493c(int i3) {
        return i3 < 0 ? new SpscLinkedArrayQueue(-i3) : new SpscArrayQueue(i3);
    }

    /* JADX INFO: renamed from: d */
    public static void m150494d(SimplePlainQueue simplePlainQueue, Observer observer, boolean z2, Disposable disposable, ObservableQueueDrain observableQueueDrain) {
        int iMo149552b = 1;
        while (!m150491a(observableQueueDrain.mo149553c(), simplePlainQueue.isEmpty(), observer, z2, simplePlainQueue, disposable, observableQueueDrain)) {
            while (true) {
                boolean zMo149553c = observableQueueDrain.mo149553c();
                Object objPoll = simplePlainQueue.poll();
                boolean z3 = objPoll == null;
                if (m150491a(zMo149553c, z3, observer, z2, simplePlainQueue, disposable, observableQueueDrain)) {
                    return;
                }
                if (z3) {
                    break;
                } else {
                    observableQueueDrain.mo149556g(observer, objPoll);
                }
            }
            iMo149552b = observableQueueDrain.mo149552b(-iMo149552b);
            if (iMo149552b == 0) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m150495e(SimplePlainQueue simplePlainQueue, Subscriber subscriber, boolean z2, Disposable disposable, QueueDrain queueDrain) {
        int iMo150397b = 1;
        while (true) {
            boolean zMo150398c = queueDrain.mo150398c();
            Object objPoll = simplePlainQueue.poll();
            boolean z3 = objPoll == null;
            if (m150492b(zMo150398c, z3, subscriber, z2, simplePlainQueue, queueDrain)) {
                if (disposable != null) {
                    disposable.dispose();
                    return;
                }
                return;
            } else if (z3) {
                iMo150397b = queueDrain.mo150397b(-iMo150397b);
                if (iMo150397b == 0) {
                    return;
                }
            } else {
                long jMo150400g = queueDrain.mo150400g();
                if (jMo150400g == 0) {
                    simplePlainQueue.clear();
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    subscriber.onError(new MissingBackpressureException("Could not emit value due to lack of requests."));
                    return;
                }
                if (queueDrain.mo149596h(subscriber, objPoll) && jMo150400g != Long.MAX_VALUE) {
                    queueDrain.mo150396a(1L);
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    static boolean m150496f(BooleanSupplier booleanSupplier) {
        try {
            return booleanSupplier.mo149477a();
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            return true;
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m150497g(Subscriber subscriber, Queue queue, AtomicLong atomicLong, BooleanSupplier booleanSupplier) {
        long j3;
        long j4;
        if (queue.isEmpty()) {
            subscriber.onComplete();
            return;
        }
        if (m150498h(atomicLong.get(), subscriber, queue, atomicLong, booleanSupplier)) {
            return;
        }
        do {
            j3 = atomicLong.get();
            if ((j3 & Long.MIN_VALUE) != 0) {
                return;
            } else {
                j4 = j3 | Long.MIN_VALUE;
            }
        } while (!atomicLong.compareAndSet(j3, j4));
        if (j3 != 0) {
            m150498h(j4, subscriber, queue, atomicLong, booleanSupplier);
        }
    }

    /* JADX INFO: renamed from: h */
    static boolean m150498h(long j3, Subscriber subscriber, Queue queue, AtomicLong atomicLong, BooleanSupplier booleanSupplier) {
        long j4 = j3 & Long.MIN_VALUE;
        while (true) {
            if (j4 != j3) {
                if (m150496f(booleanSupplier)) {
                    return true;
                }
                Object objPoll = queue.poll();
                if (objPoll == null) {
                    subscriber.onComplete();
                    return true;
                }
                subscriber.onNext(objPoll);
                j4++;
            } else {
                if (m150496f(booleanSupplier)) {
                    return true;
                }
                if (queue.isEmpty()) {
                    subscriber.onComplete();
                    return true;
                }
                j3 = atomicLong.get();
                if (j3 == j4) {
                    long jAddAndGet = atomicLong.addAndGet(-(j4 & Long.MAX_VALUE));
                    if ((Long.MAX_VALUE & jAddAndGet) == 0) {
                        return false;
                    }
                    j3 = jAddAndGet;
                    j4 = jAddAndGet & Long.MIN_VALUE;
                } else {
                    continue;
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static boolean m150499i(long j3, Subscriber subscriber, Queue queue, AtomicLong atomicLong, BooleanSupplier booleanSupplier) {
        long j4;
        do {
            j4 = atomicLong.get();
        } while (!atomicLong.compareAndSet(j4, BackpressureHelper.m150440c(Long.MAX_VALUE & j4, j3) | (j4 & Long.MIN_VALUE)));
        if (j4 != Long.MIN_VALUE) {
            return false;
        }
        m150498h(j3 | Long.MIN_VALUE, subscriber, queue, atomicLong, booleanSupplier);
        return true;
    }

    /* JADX INFO: renamed from: j */
    public static void m150500j(Subscription subscription, int i3) {
        subscription.request(i3 < 0 ? Long.MAX_VALUE : i3);
    }
}
