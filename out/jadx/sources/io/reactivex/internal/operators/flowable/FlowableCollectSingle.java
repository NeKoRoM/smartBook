package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiConsumer;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableCollectSingle<T, U> extends Single<U> implements FuseToFlowable<U> {

    /* JADX INFO: renamed from: b */
    final Flowable f171195b;

    /* JADX INFO: renamed from: c */
    final Callable f171196c;

    /* JADX INFO: renamed from: d */
    final BiConsumer f171197d;

    /* JADX INFO: loaded from: classes14.dex */
    static final class CollectSubscriber<T, U> implements FlowableSubscriber<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f171198b;

        /* JADX INFO: renamed from: c */
        final BiConsumer f171199c;

        /* JADX INFO: renamed from: d */
        final Object f171200d;

        /* JADX INFO: renamed from: f */
        Subscription f171201f;

        /* JADX INFO: renamed from: g */
        boolean f171202g;

        CollectSubscriber(SingleObserver singleObserver, Object obj, BiConsumer biConsumer) {
            this.f171198b = singleObserver;
            this.f171199c = biConsumer;
            this.f171200d = obj;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f171201f == SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f171201f.cancel();
            this.f171201f = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171201f, subscription)) {
                this.f171201f = subscription;
                this.f171198b.mo149442a(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f171202g) {
                return;
            }
            this.f171202g = true;
            this.f171201f = SubscriptionHelper.CANCELLED;
            this.f171198b.onSuccess(this.f171200d);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f171202g) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f171202g = true;
            this.f171201f = SubscriptionHelper.CANCELLED;
            this.f171198b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f171202g) {
                return;
            }
            try {
                this.f171199c.accept(this.f171200d, obj);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f171201f.cancel();
                onError(th);
            }
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        try {
            this.f171195b.m149379v(new CollectSubscriber(singleObserver, ObjectHelper.m149532d(this.f171196c.call(), "The initialSupplier returned a null value"), this.f171197d));
        } catch (Throwable th) {
            EmptyDisposable.m149501p(th, singleObserver);
        }
    }
}
