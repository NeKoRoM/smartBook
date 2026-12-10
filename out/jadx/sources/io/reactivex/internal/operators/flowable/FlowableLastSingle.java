package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.NoSuchElementException;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableLastSingle<T> extends Single<T> {

    /* JADX INFO: renamed from: b */
    final Publisher f171730b;

    /* JADX INFO: renamed from: c */
    final Object f171731c;

    /* JADX INFO: loaded from: classes14.dex */
    static final class LastSubscriber<T> implements FlowableSubscriber<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f171732b;

        /* JADX INFO: renamed from: c */
        final Object f171733c;

        /* JADX INFO: renamed from: d */
        Subscription f171734d;

        /* JADX INFO: renamed from: f */
        Object f171735f;

        LastSubscriber(SingleObserver singleObserver, Object obj) {
            this.f171732b = singleObserver;
            this.f171733c = obj;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f171734d == SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f171734d.cancel();
            this.f171734d = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171734d, subscription)) {
                this.f171734d = subscription;
                this.f171732b.mo149442a(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f171734d = SubscriptionHelper.CANCELLED;
            Object obj = this.f171735f;
            if (obj != null) {
                this.f171735f = null;
                this.f171732b.onSuccess(obj);
                return;
            }
            Object obj2 = this.f171733c;
            if (obj2 != null) {
                this.f171732b.onSuccess(obj2);
            } else {
                this.f171732b.onError(new NoSuchElementException());
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f171734d = SubscriptionHelper.CANCELLED;
            this.f171735f = null;
            this.f171732b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f171735f = obj;
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        this.f171730b.mo149366f(new LastSubscriber(singleObserver, this.f171731c));
    }
}
