package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes14.dex */
public final class FlowableSingleMaybe<T> extends Maybe<T> implements FuseToFlowable<T> {

    /* JADX INFO: renamed from: b */
    final Flowable f172135b;

    /* JADX INFO: loaded from: classes9.dex */
    static final class SingleElementSubscriber<T> implements FlowableSubscriber<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f172136b;

        /* JADX INFO: renamed from: c */
        Subscription f172137c;

        /* JADX INFO: renamed from: d */
        boolean f172138d;

        /* JADX INFO: renamed from: f */
        Object f172139f;

        SingleElementSubscriber(MaybeObserver maybeObserver) {
            this.f172136b = maybeObserver;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f172137c == SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f172137c.cancel();
            this.f172137c = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f172137c, subscription)) {
                this.f172137c = subscription;
                this.f172136b.mo149387a(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f172138d) {
                return;
            }
            this.f172138d = true;
            this.f172137c = SubscriptionHelper.CANCELLED;
            Object obj = this.f172139f;
            this.f172139f = null;
            if (obj == null) {
                this.f172136b.onComplete();
            } else {
                this.f172136b.onSuccess(obj);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f172138d) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f172138d = true;
            this.f172137c = SubscriptionHelper.CANCELLED;
            this.f172136b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f172138d) {
                return;
            }
            if (this.f172139f == null) {
                this.f172139f = obj;
                return;
            }
            this.f172138d = true;
            this.f172137c.cancel();
            this.f172137c = SubscriptionHelper.CANCELLED;
            this.f172136b.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        this.f172135b.m149379v(new SingleElementSubscriber(maybeObserver));
    }
}
