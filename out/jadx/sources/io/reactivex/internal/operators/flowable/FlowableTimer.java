package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableTimer extends Flowable<Long> {

    /* JADX INFO: renamed from: c */
    final Scheduler f172349c;

    /* JADX INFO: renamed from: d */
    final long f172350d;

    /* JADX INFO: renamed from: f */
    final TimeUnit f172351f;

    /* JADX INFO: loaded from: classes3.dex */
    static final class TimerSubscriber extends AtomicReference<Disposable> implements Subscription, Runnable {

        /* JADX INFO: renamed from: b */
        final Subscriber f172352b;

        /* JADX INFO: renamed from: c */
        volatile boolean f172353c;

        TimerSubscriber(Subscriber subscriber) {
            this.f172352b = subscriber;
        }

        /* JADX INFO: renamed from: a */
        public void m149856a(Disposable disposable) {
            DisposableHelper.m149493j(this, disposable);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            DisposableHelper.m149487a(this);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                this.f172353c = true;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (get() != DisposableHelper.DISPOSED) {
                if (!this.f172353c) {
                    lazySet(EmptyDisposable.INSTANCE);
                    this.f172352b.onError(new MissingBackpressureException("Can't deliver value due to lack of requests"));
                } else {
                    this.f172352b.onNext(0L);
                    lazySet(EmptyDisposable.INSTANCE);
                    this.f172352b.onComplete();
                }
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    public void mo149380w(Subscriber subscriber) {
        TimerSubscriber timerSubscriber = new TimerSubscriber(subscriber);
        subscriber.mo149384e(timerSubscriber);
        timerSubscriber.m149856a(this.f172349c.mo149433g(timerSubscriber, this.f172350d, this.f172351f));
    }
}
