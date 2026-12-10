package io.reactivex.internal.operators.mixed;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class MaybeFlatMapPublisher<T, R> extends Flowable<R> {

    /* JADX INFO: renamed from: c */
    final MaybeSource f173001c;

    /* JADX INFO: renamed from: d */
    final Function f173002d;

    /* JADX INFO: loaded from: classes12.dex */
    static final class FlatMapPublisherSubscriber<T, R> extends AtomicReference<Subscription> implements FlowableSubscriber<R>, MaybeObserver<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f173003b;

        /* JADX INFO: renamed from: c */
        final Function f173004c;

        /* JADX INFO: renamed from: d */
        Disposable f173005d;

        /* JADX INFO: renamed from: f */
        final AtomicLong f173006f = new AtomicLong();

        FlatMapPublisherSubscriber(Subscriber subscriber, Function function) {
            this.f173003b = subscriber;
            this.f173004c = function;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173005d, disposable)) {
                this.f173005d = disposable;
                this.f173003b.mo149384e(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f173005d.dispose();
            SubscriptionHelper.m150419a(this);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            SubscriptionHelper.m150421c(this, this.f173006f, subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f173003b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f173003b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f173003b.onNext(obj);
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            try {
                ((Publisher) ObjectHelper.m149532d(this.f173004c.apply(obj), "The mapper returned a null Publisher")).mo149366f(this);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f173003b.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            SubscriptionHelper.m150420b(this, this.f173006f, j3);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f173001c.mo149385b(new FlatMapPublisherSubscriber(subscriber, this.f173002d));
    }
}
