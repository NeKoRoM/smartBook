package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableThrottleFirstTimed<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final long f172272d;

    /* JADX INFO: renamed from: f */
    final TimeUnit f172273f;

    /* JADX INFO: renamed from: g */
    final Scheduler f172274g;

    /* JADX INFO: loaded from: classes8.dex */
    static final class DebounceTimedSubscriber<T> extends AtomicLong implements FlowableSubscriber<T>, Subscription, Runnable {

        /* JADX INFO: renamed from: b */
        final Subscriber f172275b;

        /* JADX INFO: renamed from: c */
        final long f172276c;

        /* JADX INFO: renamed from: d */
        final TimeUnit f172277d;

        /* JADX INFO: renamed from: f */
        final Scheduler.Worker f172278f;

        /* JADX INFO: renamed from: g */
        Subscription f172279g;

        /* JADX INFO: renamed from: h */
        final SequentialDisposable f172280h = new SequentialDisposable();

        /* JADX INFO: renamed from: i */
        volatile boolean f172281i;

        /* JADX INFO: renamed from: j */
        boolean f172282j;

        DebounceTimedSubscriber(Subscriber subscriber, long j3, TimeUnit timeUnit, Scheduler.Worker worker) {
            this.f172275b = subscriber;
            this.f172276c = j3;
            this.f172277d = timeUnit;
            this.f172278f = worker;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f172279g.cancel();
            this.f172278f.dispose();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f172279g, subscription)) {
                this.f172279g = subscription;
                this.f172275b.mo149384e(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f172282j) {
                return;
            }
            this.f172282j = true;
            this.f172275b.onComplete();
            this.f172278f.dispose();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f172282j) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f172282j = true;
            this.f172275b.onError(th);
            this.f172278f.dispose();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f172282j || this.f172281i) {
                return;
            }
            this.f172281i = true;
            if (get() == 0) {
                this.f172282j = true;
                cancel();
                this.f172275b.onError(new MissingBackpressureException("Could not deliver value due to lack of requests"));
            } else {
                this.f172275b.onNext(obj);
                BackpressureHelper.m150442e(this, 1L);
                Disposable disposable = this.f172280h.get();
                if (disposable != null) {
                    disposable.dispose();
                }
                this.f172280h.m149505a(this.f172278f.mo149438c(this, this.f172276c, this.f172277d));
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this, j3);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f172281i = false;
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171006c.m149379v(new DebounceTimedSubscriber(new SerializedSubscriber(subscriber), this.f172272d, this.f172273f, this.f172274g.mo149430c()));
    }
}
