package io.reactivex.internal.operators.single;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class SingleFlatMapPublisher<T, R> extends Flowable<R> {

    /* JADX INFO: renamed from: c */
    final SingleSource f174711c;

    /* JADX INFO: renamed from: d */
    final Function f174712d;

    /* JADX INFO: loaded from: classes12.dex */
    static final class SingleFlatMapPublisherObserver<S, T> extends AtomicLong implements SingleObserver<S>, FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f174713b;

        /* JADX INFO: renamed from: c */
        final Function f174714c;

        /* JADX INFO: renamed from: d */
        final AtomicReference f174715d = new AtomicReference();

        /* JADX INFO: renamed from: f */
        Disposable f174716f;

        SingleFlatMapPublisherObserver(Subscriber subscriber, Function function) {
            this.f174713b = subscriber;
            this.f174714c = function;
        }

        @Override // io.reactivex.SingleObserver
        /* JADX INFO: renamed from: a */
        public void mo149442a(Disposable disposable) {
            this.f174716f = disposable;
            this.f174713b.mo149384e(this);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f174716f.dispose();
            SubscriptionHelper.m150419a(this.f174715d);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            SubscriptionHelper.m150421c(this.f174715d, this, subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f174713b.onComplete();
        }

        @Override // io.reactivex.SingleObserver
        public void onError(Throwable th) {
            this.f174713b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f174713b.onNext(obj);
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(Object obj) {
            try {
                ((Publisher) ObjectHelper.m149532d(this.f174714c.apply(obj), "the mapper returned a null Publisher")).mo149366f(this);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f174713b.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            SubscriptionHelper.m150420b(this.f174715d, this, j3);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f174711c.mo149440b(new SingleFlatMapPublisherObserver(subscriber, this.f174712d));
    }
}
