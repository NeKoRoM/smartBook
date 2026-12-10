package io.reactivex.internal.operators.maybe;

import io.reactivex.Flowable;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes14.dex */
public final class MaybeConcatIterable<T> extends Flowable<T> {

    /* JADX INFO: renamed from: c */
    final Iterable f172592c;

    /* JADX INFO: loaded from: classes7.dex */
    static final class ConcatMaybeObserver<T> extends AtomicInteger implements MaybeObserver<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f172593b;

        /* JADX INFO: renamed from: g */
        final Iterator f172597g;

        /* JADX INFO: renamed from: h */
        long f172598h;

        /* JADX INFO: renamed from: c */
        final AtomicLong f172594c = new AtomicLong();

        /* JADX INFO: renamed from: f */
        final SequentialDisposable f172596f = new SequentialDisposable();

        /* JADX INFO: renamed from: d */
        final AtomicReference f172595d = new AtomicReference(NotificationLite.COMPLETE);

        ConcatMaybeObserver(Subscriber subscriber, Iterator it) {
            this.f172593b = subscriber;
            this.f172597g = it;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            this.f172596f.m149505a(disposable);
        }

        /* JADX INFO: renamed from: b */
        void m149897b() {
            if (getAndIncrement() != 0) {
                return;
            }
            AtomicReference atomicReference = this.f172595d;
            Subscriber subscriber = this.f172593b;
            SequentialDisposable sequentialDisposable = this.f172596f;
            while (!sequentialDisposable.mo149435d()) {
                Object obj = atomicReference.get();
                if (obj != null) {
                    if (obj != NotificationLite.COMPLETE) {
                        long j3 = this.f172598h;
                        if (j3 != this.f172594c.get()) {
                            this.f172598h = j3 + 1;
                            atomicReference.lazySet(null);
                            subscriber.onNext(obj);
                        }
                    } else {
                        atomicReference.lazySet(null);
                    }
                    if (!sequentialDisposable.mo149435d()) {
                        try {
                            if (this.f172597g.hasNext()) {
                                try {
                                    ((MaybeSource) ObjectHelper.m149532d(this.f172597g.next(), "The source Iterator returned a null MaybeSource")).mo149385b(this);
                                } catch (Throwable th) {
                                    Exceptions.m149474b(th);
                                    subscriber.onError(th);
                                    return;
                                }
                            } else {
                                subscriber.onComplete();
                            }
                        } catch (Throwable th2) {
                            Exceptions.m149474b(th2);
                            subscriber.onError(th2);
                            return;
                        }
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            atomicReference.lazySet(null);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f172596f.dispose();
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            this.f172595d.lazySet(NotificationLite.COMPLETE);
            m149897b();
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            this.f172593b.onError(th);
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            this.f172595d.lazySet(obj);
            m149897b();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this.f172594c, j3);
                m149897b();
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        try {
            ConcatMaybeObserver concatMaybeObserver = new ConcatMaybeObserver(subscriber, (Iterator) ObjectHelper.m149532d(this.f172592c.iterator(), "The sources Iterable returned a null Iterator"));
            subscriber.mo149384e(concatMaybeObserver);
            concatMaybeObserver.m149897b();
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            EmptySubscription.m150412b(th, subscriber);
        }
    }
}
