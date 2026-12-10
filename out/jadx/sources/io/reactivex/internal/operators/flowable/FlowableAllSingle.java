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

/* JADX INFO: loaded from: classes9.dex */
public final class FlowableAllSingle<T> extends Single<Boolean> implements FuseToFlowable<Boolean> {

    /* JADX INFO: renamed from: b */
    final Flowable f171040b;

    /* JADX INFO: renamed from: c */
    final Predicate f171041c;

    /* JADX INFO: loaded from: classes2.dex */
    static final class AllSubscriber<T> implements FlowableSubscriber<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f171042b;

        /* JADX INFO: renamed from: c */
        final Predicate f171043c;

        /* JADX INFO: renamed from: d */
        Subscription f171044d;

        /* JADX INFO: renamed from: f */
        boolean f171045f;

        AllSubscriber(SingleObserver singleObserver, Predicate predicate) {
            this.f171042b = singleObserver;
            this.f171043c = predicate;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f171044d == SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f171044d.cancel();
            this.f171044d = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171044d, subscription)) {
                this.f171044d = subscription;
                this.f171042b.mo149442a(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f171045f) {
                return;
            }
            this.f171045f = true;
            this.f171044d = SubscriptionHelper.CANCELLED;
            this.f171042b.onSuccess(Boolean.TRUE);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f171045f) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f171045f = true;
            this.f171044d = SubscriptionHelper.CANCELLED;
            this.f171042b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f171045f) {
                return;
            }
            try {
                if (this.f171043c.test(obj)) {
                    return;
                }
                this.f171045f = true;
                this.f171044d.cancel();
                this.f171044d = SubscriptionHelper.CANCELLED;
                this.f171042b.onSuccess(Boolean.FALSE);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f171044d.cancel();
                this.f171044d = SubscriptionHelper.CANCELLED;
                onError(th);
            }
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        this.f171040b.m149379v(new AllSubscriber(singleObserver, this.f171041c));
    }
}
