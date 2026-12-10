package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableCountSingle<T> extends Single<Long> implements FuseToFlowable<Long> {

    /* JADX INFO: renamed from: b */
    final Flowable f171299b;

    /* JADX INFO: loaded from: classes14.dex */
    static final class CountSubscriber implements FlowableSubscriber<Object>, Disposable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f171300b;

        /* JADX INFO: renamed from: c */
        Subscription f171301c;

        /* JADX INFO: renamed from: d */
        long f171302d;

        CountSubscriber(SingleObserver singleObserver) {
            this.f171300b = singleObserver;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f171301c == SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f171301c.cancel();
            this.f171301c = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171301c, subscription)) {
                this.f171301c = subscription;
                this.f171300b.mo149442a(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f171301c = SubscriptionHelper.CANCELLED;
            this.f171300b.onSuccess(Long.valueOf(this.f171302d));
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f171301c = SubscriptionHelper.CANCELLED;
            this.f171300b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f171302d++;
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        this.f171299b.m149379v(new CountSubscriber(singleObserver));
    }
}
