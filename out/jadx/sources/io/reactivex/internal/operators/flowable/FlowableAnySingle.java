package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableAnySingle<T> extends Single<Boolean> implements FuseToFlowable<Boolean> {

    /* JADX INFO: renamed from: b */
    final Flowable f171060b;

    /* JADX INFO: renamed from: c */
    final Predicate f171061c;

    /* JADX INFO: loaded from: classes2.dex */
    static final class AnySubscriber<T> implements FlowableSubscriber<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f171062b;

        /* JADX INFO: renamed from: c */
        final Predicate f171063c;

        /* JADX INFO: renamed from: d */
        Subscription f171064d;

        /* JADX INFO: renamed from: f */
        boolean f171065f;

        AnySubscriber(SingleObserver singleObserver, Predicate predicate) {
            this.f171062b = singleObserver;
            this.f171063c = predicate;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f171064d == SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f171064d.cancel();
            this.f171064d = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171064d, subscription)) {
                this.f171064d = subscription;
                this.f171062b.mo149442a(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f171065f) {
                return;
            }
            this.f171065f = true;
            this.f171064d = SubscriptionHelper.CANCELLED;
            this.f171062b.onSuccess(Boolean.FALSE);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f171065f) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f171065f = true;
            this.f171064d = SubscriptionHelper.CANCELLED;
            this.f171062b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f171065f) {
                return;
            }
            try {
                if (this.f171063c.test(obj)) {
                    this.f171065f = true;
                    this.f171064d.cancel();
                    this.f171064d = SubscriptionHelper.CANCELLED;
                    this.f171062b.onSuccess(Boolean.TRUE);
                }
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f171064d.cancel();
                this.f171064d = SubscriptionHelper.CANCELLED;
                onError(th);
            }
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        this.f171060b.m149379v(new AnySubscriber(singleObserver, this.f171061c));
    }
}
