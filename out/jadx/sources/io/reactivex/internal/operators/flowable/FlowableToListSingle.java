package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.Collection;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableToListSingle<T, U extends Collection<? super T>> extends Single<U> implements FuseToFlowable<U> {

    /* JADX INFO: renamed from: b */
    final Flowable f172356b;

    /* JADX INFO: renamed from: c */
    final Callable f172357c;

    /* JADX INFO: loaded from: classes2.dex */
    static final class ToListSubscriber<T, U extends Collection<? super T>> implements FlowableSubscriber<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f172358b;

        /* JADX INFO: renamed from: c */
        Subscription f172359c;

        /* JADX INFO: renamed from: d */
        Collection f172360d;

        ToListSubscriber(SingleObserver singleObserver, Collection collection) {
            this.f172358b = singleObserver;
            this.f172360d = collection;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f172359c == SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f172359c.cancel();
            this.f172359c = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f172359c, subscription)) {
                this.f172359c = subscription;
                this.f172358b.mo149442a(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f172359c = SubscriptionHelper.CANCELLED;
            this.f172358b.onSuccess(this.f172360d);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f172360d = null;
            this.f172359c = SubscriptionHelper.CANCELLED;
            this.f172358b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f172360d.add(obj);
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        try {
            this.f172356b.m149379v(new ToListSubscriber(singleObserver, (Collection) ObjectHelper.m149532d(this.f172357c.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            EmptyDisposable.m149501p(th, singleObserver);
        }
    }
}
