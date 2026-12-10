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
public final class FlowableElementAtSingle<T> extends Single<T> implements FuseToFlowable<T> {

    /* JADX INFO: renamed from: b */
    final Flowable f171438b;

    /* JADX INFO: renamed from: c */
    final long f171439c;

    /* JADX INFO: renamed from: d */
    final Object f171440d;

    /* JADX INFO: loaded from: classes14.dex */
    static final class ElementAtSubscriber<T> implements FlowableSubscriber<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f171441b;

        /* JADX INFO: renamed from: c */
        final long f171442c;

        /* JADX INFO: renamed from: d */
        final Object f171443d;

        /* JADX INFO: renamed from: f */
        Subscription f171444f;

        /* JADX INFO: renamed from: g */
        long f171445g;

        /* JADX INFO: renamed from: h */
        boolean f171446h;

        ElementAtSubscriber(SingleObserver singleObserver, long j3, Object obj) {
            this.f171441b = singleObserver;
            this.f171442c = j3;
            this.f171443d = obj;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f171444f == SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f171444f.cancel();
            this.f171444f = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171444f, subscription)) {
                this.f171444f = subscription;
                this.f171441b.mo149442a(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f171444f = SubscriptionHelper.CANCELLED;
            if (this.f171446h) {
                return;
            }
            this.f171446h = true;
            Object obj = this.f171443d;
            if (obj != null) {
                this.f171441b.onSuccess(obj);
            } else {
                this.f171441b.onError(new NoSuchElementException());
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f171446h) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f171446h = true;
            this.f171444f = SubscriptionHelper.CANCELLED;
            this.f171441b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f171446h) {
                return;
            }
            long j3 = this.f171445g;
            if (j3 != this.f171442c) {
                this.f171445g = j3 + 1;
                return;
            }
            this.f171446h = true;
            this.f171444f.cancel();
            this.f171444f = SubscriptionHelper.CANCELLED;
            this.f171441b.onSuccess(obj);
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        this.f171438b.m149379v(new ElementAtSubscriber(singleObserver, this.f171439c, this.f171440d));
    }
}
