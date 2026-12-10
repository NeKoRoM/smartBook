package io.reactivex.internal.operators.maybe;

import io.reactivex.Flowable;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class MaybeConcatArrayDelayError<T> extends Flowable<T> {

    /* JADX INFO: renamed from: c */
    final MaybeSource[] f172583c;

    /* JADX INFO: loaded from: classes8.dex */
    static final class ConcatMaybeObserver<T> extends AtomicInteger implements MaybeObserver<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f172584b;

        /* JADX INFO: renamed from: g */
        final MaybeSource[] f172588g;

        /* JADX INFO: renamed from: i */
        int f172590i;

        /* JADX INFO: renamed from: j */
        long f172591j;

        /* JADX INFO: renamed from: c */
        final AtomicLong f172585c = new AtomicLong();

        /* JADX INFO: renamed from: f */
        final SequentialDisposable f172587f = new SequentialDisposable();

        /* JADX INFO: renamed from: d */
        final AtomicReference f172586d = new AtomicReference(NotificationLite.COMPLETE);

        /* JADX INFO: renamed from: h */
        final AtomicThrowable f172589h = new AtomicThrowable();

        ConcatMaybeObserver(Subscriber subscriber, MaybeSource[] maybeSourceArr) {
            this.f172584b = subscriber;
            this.f172588g = maybeSourceArr;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            this.f172587f.m149505a(disposable);
        }

        /* JADX INFO: renamed from: b */
        void m149896b() {
            if (getAndIncrement() != 0) {
                return;
            }
            AtomicReference atomicReference = this.f172586d;
            Subscriber subscriber = this.f172584b;
            SequentialDisposable sequentialDisposable = this.f172587f;
            while (!sequentialDisposable.mo149435d()) {
                Object obj = atomicReference.get();
                if (obj != null) {
                    if (obj != NotificationLite.COMPLETE) {
                        long j3 = this.f172591j;
                        if (j3 != this.f172585c.get()) {
                            this.f172591j = j3 + 1;
                            atomicReference.lazySet(null);
                            subscriber.onNext(obj);
                        }
                    } else {
                        atomicReference.lazySet(null);
                    }
                    if (!sequentialDisposable.mo149435d()) {
                        int i3 = this.f172590i;
                        MaybeSource[] maybeSourceArr = this.f172588g;
                        if (i3 == maybeSourceArr.length) {
                            if (this.f172589h.get() != null) {
                                subscriber.onError(this.f172589h.m150437b());
                                return;
                            } else {
                                subscriber.onComplete();
                                return;
                            }
                        }
                        this.f172590i = i3 + 1;
                        maybeSourceArr[i3].mo149385b(this);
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
            this.f172587f.dispose();
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            this.f172586d.lazySet(NotificationLite.COMPLETE);
            m149896b();
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            this.f172586d.lazySet(NotificationLite.COMPLETE);
            if (this.f172589h.m150436a(th)) {
                m149896b();
            } else {
                RxJavaPlugins.m150538s(th);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            this.f172586d.lazySet(obj);
            m149896b();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this.f172585c, j3);
                m149896b();
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        ConcatMaybeObserver concatMaybeObserver = new ConcatMaybeObserver(subscriber, this.f172583c);
        subscriber.mo149384e(concatMaybeObserver);
        concatMaybeObserver.m149896b();
    }
}
