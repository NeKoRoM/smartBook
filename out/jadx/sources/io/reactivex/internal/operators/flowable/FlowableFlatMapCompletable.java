package io.reactivex.internal.operators.flowable;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes8.dex */
public final class FlowableFlatMapCompletable<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final Function f171483d;

    /* JADX INFO: renamed from: f */
    final int f171484f;

    /* JADX INFO: renamed from: g */
    final boolean f171485g;

    /* JADX INFO: loaded from: classes2.dex */
    static final class FlatMapCompletableMainSubscriber<T> extends BasicIntQueueSubscription<T> implements FlowableSubscriber<T> {

        /* JADX INFO: renamed from: b */
        final Subscriber f171486b;

        /* JADX INFO: renamed from: d */
        final Function f171488d;

        /* JADX INFO: renamed from: f */
        final boolean f171489f;

        /* JADX INFO: renamed from: h */
        final int f171491h;

        /* JADX INFO: renamed from: i */
        Subscription f171492i;

        /* JADX INFO: renamed from: j */
        volatile boolean f171493j;

        /* JADX INFO: renamed from: c */
        final AtomicThrowable f171487c = new AtomicThrowable();

        /* JADX INFO: renamed from: g */
        final CompositeDisposable f171490g = new CompositeDisposable();

        /* JADX INFO: loaded from: classes12.dex */
        final class InnerConsumer extends AtomicReference<Disposable> implements CompletableObserver, Disposable {
            InnerConsumer() {
            }

            @Override // io.reactivex.CompletableObserver
            /* JADX INFO: renamed from: a */
            public void mo149358a(Disposable disposable) {
                DisposableHelper.m149492i(this, disposable);
            }

            @Override // io.reactivex.disposables.Disposable
            /* JADX INFO: renamed from: d */
            public boolean mo149435d() {
                return DisposableHelper.m149488b(get());
            }

            @Override // io.reactivex.disposables.Disposable
            public void dispose() {
                DisposableHelper.m149487a(this);
            }

            @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
            public void onComplete() {
                FlatMapCompletableMainSubscriber.this.m149664d(this);
            }

            @Override // io.reactivex.CompletableObserver
            public void onError(Throwable th) {
                FlatMapCompletableMainSubscriber.this.m149665i(this, th);
            }
        }

        FlatMapCompletableMainSubscriber(Subscriber subscriber, Function function, boolean z2, int i3) {
            this.f171486b = subscriber;
            this.f171488d = function;
            this.f171489f = z2;
            this.f171491h = i3;
            lazySet(1);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f171493j = true;
            this.f171492i.cancel();
            this.f171490g.dispose();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
        }

        /* JADX INFO: renamed from: d */
        void m149664d(InnerConsumer innerConsumer) {
            this.f171490g.mo149457b(innerConsumer);
            onComplete();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171492i, subscription)) {
                this.f171492i = subscription;
                this.f171486b.mo149384e(this);
                int i3 = this.f171491h;
                if (i3 == Integer.MAX_VALUE) {
                    subscription.request(Long.MAX_VALUE);
                } else {
                    subscription.request(i3);
                }
            }
        }

        /* JADX INFO: renamed from: i */
        void m149665i(InnerConsumer innerConsumer, Throwable th) {
            this.f171490g.mo149457b(innerConsumer);
            onError(th);
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return true;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* JADX INFO: renamed from: j */
        public int mo149502j(int i3) {
            return i3 & 2;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (decrementAndGet() != 0) {
                if (this.f171491h != Integer.MAX_VALUE) {
                    this.f171492i.request(1L);
                }
            } else {
                Throwable thM150437b = this.f171487c.m150437b();
                if (thM150437b != null) {
                    this.f171486b.onError(thM150437b);
                } else {
                    this.f171486b.onComplete();
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (!this.f171487c.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (!this.f171489f) {
                cancel();
                if (getAndSet(0) > 0) {
                    this.f171486b.onError(this.f171487c.m150437b());
                    return;
                }
                return;
            }
            if (decrementAndGet() == 0) {
                this.f171486b.onError(this.f171487c.m150437b());
            } else if (this.f171491h != Integer.MAX_VALUE) {
                this.f171492i.request(1L);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            try {
                CompletableSource completableSource = (CompletableSource) ObjectHelper.m149532d(this.f171488d.apply(obj), "The mapper returned a null CompletableSource");
                getAndIncrement();
                InnerConsumer innerConsumer = new InnerConsumer();
                if (this.f171493j || !this.f171490g.mo149458c(innerConsumer)) {
                    return;
                }
                completableSource.mo149356b(innerConsumer);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f171492i.cancel();
                onError(th);
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
            return null;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171006c.m149379v(new FlatMapCompletableMainSubscriber(subscriber, this.f171483d, this.f171485g, this.f171484f));
    }
}
