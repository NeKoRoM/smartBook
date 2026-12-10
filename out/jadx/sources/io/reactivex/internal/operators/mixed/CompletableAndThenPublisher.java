package io.reactivex.internal.operators.mixed;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes12.dex */
public final class CompletableAndThenPublisher<R> extends Flowable<R> {

    /* JADX INFO: renamed from: c */
    final CompletableSource f172888c;

    /* JADX INFO: renamed from: d */
    final Publisher f172889d;

    /* JADX INFO: loaded from: classes3.dex */
    static final class AndThenPublisherSubscriber<R> extends AtomicReference<Subscription> implements FlowableSubscriber<R>, CompletableObserver, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f172890b;

        /* JADX INFO: renamed from: c */
        Publisher f172891c;

        /* JADX INFO: renamed from: d */
        Disposable f172892d;

        /* JADX INFO: renamed from: f */
        final AtomicLong f172893f = new AtomicLong();

        AndThenPublisherSubscriber(Subscriber subscriber, Publisher publisher) {
            this.f172890b = subscriber;
            this.f172891c = publisher;
        }

        @Override // io.reactivex.CompletableObserver
        /* JADX INFO: renamed from: a */
        public void mo149358a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f172892d, disposable)) {
                this.f172892d = disposable;
                this.f172890b.mo149384e(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f172892d.dispose();
            SubscriptionHelper.m150419a(this);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            SubscriptionHelper.m150421c(this, this.f172893f, subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            Publisher publisher = this.f172891c;
            if (publisher == null) {
                this.f172890b.onComplete();
            } else {
                this.f172891c = null;
                publisher.mo149366f(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f172890b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f172890b.onNext(obj);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            SubscriptionHelper.m150420b(this, this.f172893f, j3);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f172888c.mo149356b(new AndThenPublisherSubscriber(subscriber, this.f172889d));
    }
}
