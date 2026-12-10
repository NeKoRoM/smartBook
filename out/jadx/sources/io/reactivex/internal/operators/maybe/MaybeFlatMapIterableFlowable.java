package io.reactivex.internal.operators.maybe;

import io.reactivex.Flowable;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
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

/* JADX INFO: loaded from: classes8.dex */
public final class MaybeFlatMapIterableFlowable<T, R> extends Flowable<R> {

    /* JADX INFO: renamed from: c */
    final MaybeSource f172687c;

    /* JADX INFO: renamed from: d */
    final Function f172688d;

    /* JADX INFO: loaded from: classes6.dex */
    static final class FlatMapIterableObserver<T, R> extends BasicIntQueueSubscription<R> implements MaybeObserver<T> {

        /* JADX INFO: renamed from: b */
        final Subscriber f172689b;

        /* JADX INFO: renamed from: c */
        final Function f172690c;

        /* JADX INFO: renamed from: d */
        final AtomicLong f172691d = new AtomicLong();

        /* JADX INFO: renamed from: f */
        Disposable f172692f;

        /* JADX INFO: renamed from: g */
        volatile Iterator f172693g;

        /* JADX INFO: renamed from: h */
        volatile boolean f172694h;

        /* JADX INFO: renamed from: i */
        boolean f172695i;

        FlatMapIterableObserver(Subscriber subscriber, Function function) {
            this.f172689b = subscriber;
            this.f172690c = function;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f172692f, disposable)) {
                this.f172692f = disposable;
                this.f172689b.mo149384e(this);
            }
        }

        /* JADX INFO: renamed from: c */
        void m149908c() {
            if (getAndIncrement() != 0) {
                return;
            }
            Subscriber subscriber = this.f172689b;
            Iterator it = this.f172693g;
            if (this.f172695i && it != null) {
                subscriber.onNext(null);
                subscriber.onComplete();
                return;
            }
            int iAddAndGet = 1;
            while (true) {
                if (it != null) {
                    long j3 = this.f172691d.get();
                    if (j3 == Long.MAX_VALUE) {
                        m149909d(subscriber, it);
                        return;
                    }
                    long j4 = 0;
                    while (j4 != j3) {
                        if (this.f172694h) {
                            return;
                        }
                        try {
                            subscriber.onNext(ObjectHelper.m149532d(it.next(), "The iterator returned a null value"));
                            if (this.f172694h) {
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
                        BackpressureHelper.m150442e(this.f172691d, j4);
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (it == null) {
                    it = this.f172693g;
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f172694h = true;
            this.f172692f.dispose();
            this.f172692f = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.f172693g = null;
        }

        /* JADX INFO: renamed from: d */
        void m149909d(Subscriber subscriber, Iterator it) {
            while (!this.f172694h) {
                try {
                    subscriber.onNext(it.next());
                    if (this.f172694h) {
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
            return this.f172693g == null;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* JADX INFO: renamed from: j */
        public int mo149502j(int i3) {
            if ((i3 & 2) == 0) {
                return 0;
            }
            this.f172695i = true;
            return 2;
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            this.f172689b.onComplete();
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            this.f172692f = DisposableHelper.DISPOSED;
            this.f172689b.onError(th);
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            try {
                Iterator<T> it = ((Iterable) this.f172690c.apply(obj)).iterator();
                if (!it.hasNext()) {
                    this.f172689b.onComplete();
                } else {
                    this.f172693g = it;
                    m149908c();
                }
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f172689b.onError(th);
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
            Iterator it = this.f172693g;
            if (it == null) {
                return null;
            }
            Object objM149532d = ObjectHelper.m149532d(it.next(), "The iterator returned a null value");
            if (!it.hasNext()) {
                this.f172693g = null;
            }
            return objM149532d;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this.f172691d, j3);
                m149908c();
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f172687c.mo149385b(new FlatMapIterableObserver(subscriber, this.f172688d));
    }
}
