package io.reactivex.internal.operators.single;

import io.reactivex.Flowable;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes.dex */
public final class SingleFlatMapIterableFlowable<T, R> extends Flowable<R> {

    /* JADX INFO: renamed from: c */
    final SingleSource f174688c;

    /* JADX INFO: renamed from: d */
    final Function f174689d;

    /* JADX INFO: loaded from: classes3.dex */
    static final class FlatMapIterableObserver<T, R> extends BasicIntQueueSubscription<R> implements SingleObserver<T> {

        /* JADX INFO: renamed from: b */
        final Subscriber f174690b;

        /* JADX INFO: renamed from: c */
        final Function f174691c;

        /* JADX INFO: renamed from: d */
        final AtomicLong f174692d = new AtomicLong();

        /* JADX INFO: renamed from: f */
        Disposable f174693f;

        /* JADX INFO: renamed from: g */
        volatile Iterator f174694g;

        /* JADX INFO: renamed from: h */
        volatile boolean f174695h;

        /* JADX INFO: renamed from: i */
        boolean f174696i;

        FlatMapIterableObserver(Subscriber subscriber, Function function) {
            this.f174690b = subscriber;
            this.f174691c = function;
        }

        @Override // io.reactivex.SingleObserver
        /* JADX INFO: renamed from: a */
        public void mo149442a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f174693f, disposable)) {
                this.f174693f = disposable;
                this.f174690b.mo149384e(this);
            }
        }

        /* JADX INFO: renamed from: c */
        void m150295c() {
            if (getAndIncrement() != 0) {
                return;
            }
            Subscriber subscriber = this.f174690b;
            Iterator it = this.f174694g;
            if (this.f174696i && it != null) {
                subscriber.onNext(null);
                subscriber.onComplete();
                return;
            }
            int iAddAndGet = 1;
            while (true) {
                if (it != null) {
                    long j3 = this.f174692d.get();
                    if (j3 == Long.MAX_VALUE) {
                        m150296d(subscriber, it);
                        return;
                    }
                    long j4 = 0;
                    while (j4 != j3) {
                        if (this.f174695h) {
                            return;
                        }
                        try {
                            subscriber.onNext(ObjectHelper.m149532d(it.next(), "The iterator returned a null value"));
                            if (this.f174695h) {
                                return;
                            }
                            j4++;
                            try {
                                if (!it.hasNext()) {
                                    subscriber.onComplete();
                                    return;
                                }
                            } catch (Throwable th) {
                                Exceptions.m149474b(th);
                                subscriber.onError(th);
                                return;
                            }
                        } catch (Throwable th2) {
                            Exceptions.m149474b(th2);
                            subscriber.onError(th2);
                            return;
                        }
                    }
                    if (j4 != 0) {
                        BackpressureHelper.m150442e(this.f174692d, j4);
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (it == null) {
                    it = this.f174694g;
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f174695h = true;
            this.f174693f.dispose();
            this.f174693f = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.f174694g = null;
        }

        /* JADX INFO: renamed from: d */
        void m150296d(Subscriber subscriber, Iterator it) {
            while (!this.f174695h) {
                try {
                    subscriber.onNext(it.next());
                    if (this.f174695h) {
                        return;
                    }
                    try {
                        if (!it.hasNext()) {
                            subscriber.onComplete();
                            return;
                        }
                    } catch (Throwable th) {
                        Exceptions.m149474b(th);
                        subscriber.onError(th);
                        return;
                    }
                } catch (Throwable th2) {
                    Exceptions.m149474b(th2);
                    subscriber.onError(th2);
                    return;
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.f174694g == null;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* JADX INFO: renamed from: j */
        public int mo149502j(int i3) {
            if ((i3 & 2) == 0) {
                return 0;
            }
            this.f174696i = true;
            return 2;
        }

        @Override // io.reactivex.SingleObserver
        public void onError(Throwable th) {
            this.f174693f = DisposableHelper.DISPOSED;
            this.f174690b.onError(th);
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(Object obj) {
            try {
                Iterator<T> it = ((Iterable) this.f174691c.apply(obj)).iterator();
                if (!it.hasNext()) {
                    this.f174690b.onComplete();
                } else {
                    this.f174694g = it;
                    m150295c();
                }
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f174690b.onError(th);
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
            Iterator it = this.f174694g;
            if (it == null) {
                return null;
            }
            Object objM149532d = ObjectHelper.m149532d(it.next(), "The iterator returned a null value");
            if (!it.hasNext()) {
                this.f174694g = null;
            }
            return objM149532d;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this.f174692d, j3);
                m150295c();
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f174688c.mo149440b(new FlatMapIterableObserver(subscriber, this.f174689d));
    }
}
