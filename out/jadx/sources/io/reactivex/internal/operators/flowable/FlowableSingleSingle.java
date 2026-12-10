package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.NoSuchElementException;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableSingleSingle<T> extends Single<T> implements FuseToFlowable<T> {

    /* JADX INFO: renamed from: b */
    final Flowable f172140b;

    /* JADX INFO: renamed from: c */
    final Object f172141c;

    /* JADX INFO: loaded from: classes14.dex */
    static final class SingleElementSubscriber<T> implements FlowableSubscriber<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f172142b;

        /* JADX INFO: renamed from: c */
        final Object f172143c;

        /* JADX INFO: renamed from: d */
        Subscription f172144d;

        /* JADX INFO: renamed from: f */
        boolean f172145f;

        /* JADX INFO: renamed from: g */
        Object f172146g;

        SingleElementSubscriber(SingleObserver singleObserver, Object obj) {
            this.f172142b = singleObserver;
            this.f172143c = obj;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f172144d == SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f172144d.cancel();
            this.f172144d = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f172144d, subscription)) {
                this.f172144d = subscription;
                this.f172142b.mo149442a(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f172145f) {
                return;
            }
            this.f172145f = true;
            this.f172144d = SubscriptionHelper.CANCELLED;
            Object obj = this.f172146g;
            this.f172146g = null;
            if (obj == null) {
                obj = this.f172143c;
            }
            if (obj != null) {
                this.f172142b.onSuccess(obj);
            } else {
                this.f172142b.onError(new NoSuchElementException());
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f172145f) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f172145f = true;
            this.f172144d = SubscriptionHelper.CANCELLED;
            this.f172142b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f172145f) {
                return;
            }
            if (this.f172146g == null) {
                this.f172146g = obj;
                return;
            }
            this.f172145f = true;
            this.f172144d.cancel();
            this.f172144d = SubscriptionHelper.CANCELLED;
            this.f172142b.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        this.f172140b.m149379v(new SingleElementSubscriber(singleObserver, this.f172141c));
    }
}
