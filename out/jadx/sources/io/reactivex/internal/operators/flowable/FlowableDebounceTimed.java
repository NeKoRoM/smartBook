package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableDebounceTimed<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final long f171329d;

    /* JADX INFO: renamed from: f */
    final TimeUnit f171330f;

    /* JADX INFO: renamed from: g */
    final Scheduler f171331g;

    /* JADX INFO: loaded from: classes14.dex */
    static final class DebounceEmitter<T> extends AtomicReference<Disposable> implements Runnable, Disposable {

        /* JADX INFO: renamed from: b */
        final Object f171332b;

        /* JADX INFO: renamed from: c */
        final long f171333c;

        /* JADX INFO: renamed from: d */
        final DebounceTimedSubscriber f171334d;

        /* JADX INFO: renamed from: f */
        final AtomicBoolean f171335f = new AtomicBoolean();

        DebounceEmitter(Object obj, long j3, DebounceTimedSubscriber debounceTimedSubscriber) {
            this.f171332b = obj;
            this.f171333c = j3;
            this.f171334d = debounceTimedSubscriber;
        }

        /* JADX INFO: renamed from: a */
        void m149644a() {
            if (this.f171335f.compareAndSet(false, true)) {
                this.f171334d.m149646a(this.f171333c, this.f171332b, this);
            }
        }

        /* JADX INFO: renamed from: b */
        public void m149645b(Disposable disposable) {
            DisposableHelper.m149489c(this, disposable);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return get() == DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.m149487a(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            m149644a();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static final class DebounceTimedSubscriber<T> extends AtomicLong implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f171336b;

        /* JADX INFO: renamed from: c */
        final long f171337c;

        /* JADX INFO: renamed from: d */
        final TimeUnit f171338d;

        /* JADX INFO: renamed from: f */
        final Scheduler.Worker f171339f;

        /* JADX INFO: renamed from: g */
        Subscription f171340g;

        /* JADX INFO: renamed from: h */
        Disposable f171341h;

        /* JADX INFO: renamed from: i */
        volatile long f171342i;

        /* JADX INFO: renamed from: j */
        boolean f171343j;

        DebounceTimedSubscriber(Subscriber subscriber, long j3, TimeUnit timeUnit, Scheduler.Worker worker) {
            this.f171336b = subscriber;
            this.f171337c = j3;
            this.f171338d = timeUnit;
            this.f171339f = worker;
        }

        /* JADX INFO: renamed from: a */
        void m149646a(long j3, Object obj, DebounceEmitter debounceEmitter) {
            if (j3 == this.f171342i) {
                if (get() == 0) {
                    cancel();
                    this.f171336b.onError(new MissingBackpressureException("Could not deliver value due to lack of requests"));
                } else {
                    this.f171336b.onNext(obj);
                    BackpressureHelper.m150442e(this, 1L);
                    debounceEmitter.dispose();
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f171340g.cancel();
            this.f171339f.dispose();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171340g, subscription)) {
                this.f171340g = subscription;
                this.f171336b.mo149384e(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f171343j) {
                return;
            }
            this.f171343j = true;
            Disposable disposable = this.f171341h;
            if (disposable != null) {
                disposable.dispose();
            }
            DebounceEmitter debounceEmitter = (DebounceEmitter) disposable;
            if (debounceEmitter != null) {
                debounceEmitter.m149644a();
            }
            this.f171336b.onComplete();
            this.f171339f.dispose();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f171343j) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f171343j = true;
            Disposable disposable = this.f171341h;
            if (disposable != null) {
                disposable.dispose();
            }
            this.f171336b.onError(th);
            this.f171339f.dispose();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f171343j) {
                return;
            }
            long j3 = this.f171342i + 1;
            this.f171342i = j3;
            Disposable disposable = this.f171341h;
            if (disposable != null) {
                disposable.dispose();
            }
            DebounceEmitter debounceEmitter = new DebounceEmitter(obj, j3, this);
            this.f171341h = debounceEmitter;
            debounceEmitter.m149645b(this.f171339f.mo149438c(debounceEmitter, this.f171337c, this.f171338d));
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this, j3);
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171006c.m149379v(new DebounceTimedSubscriber(new SerializedSubscriber(subscriber), this.f171329d, this.f171330f, this.f171331g.mo149430c()));
    }
}
