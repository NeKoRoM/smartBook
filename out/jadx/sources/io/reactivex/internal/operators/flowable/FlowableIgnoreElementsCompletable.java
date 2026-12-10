package io.reactivex.internal.operators.flowable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableIgnoreElementsCompletable<T> extends Completable implements FuseToFlowable<T> {

    /* JADX INFO: renamed from: b */
    final Flowable f171655b;

    /* JADX INFO: loaded from: classes7.dex */
    static final class IgnoreElementsSubscriber<T> implements FlowableSubscriber<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final CompletableObserver f171656b;

        /* JADX INFO: renamed from: c */
        Subscription f171657c;

        IgnoreElementsSubscriber(CompletableObserver completableObserver) {
            this.f171656b = completableObserver;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f171657c == SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f171657c.cancel();
            this.f171657c = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171657c, subscription)) {
                this.f171657c = subscription;
                this.f171656b.mo149358a(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f171657c = SubscriptionHelper.CANCELLED;
            this.f171656b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f171657c = SubscriptionHelper.CANCELLED;
            this.f171656b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
        }
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    protected void mo149357c(CompletableObserver completableObserver) {
        this.f171655b.m149379v(new IgnoreElementsSubscriber(completableObserver));
    }
}
