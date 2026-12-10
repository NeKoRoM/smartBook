package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableReduceSeedSingle<T, R> extends Single<R> {

    /* JADX INFO: renamed from: b */
    final Publisher f171949b;

    /* JADX INFO: renamed from: c */
    final Object f171950c;

    /* JADX INFO: renamed from: d */
    final BiFunction f171951d;

    /* JADX INFO: loaded from: classes11.dex */
    static final class ReduceSeedObserver<T, R> implements FlowableSubscriber<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f171952b;

        /* JADX INFO: renamed from: c */
        final BiFunction f171953c;

        /* JADX INFO: renamed from: d */
        Object f171954d;

        /* JADX INFO: renamed from: f */
        Subscription f171955f;

        ReduceSeedObserver(SingleObserver singleObserver, BiFunction biFunction, Object obj) {
            this.f171952b = singleObserver;
            this.f171954d = obj;
            this.f171953c = biFunction;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f171955f == SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f171955f.cancel();
            this.f171955f = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171955f, subscription)) {
                this.f171955f = subscription;
                this.f171952b.mo149442a(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            Object obj = this.f171954d;
            if (obj != null) {
                this.f171954d = null;
                this.f171955f = SubscriptionHelper.CANCELLED;
                this.f171952b.onSuccess(obj);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f171954d == null) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f171954d = null;
            this.f171955f = SubscriptionHelper.CANCELLED;
            this.f171952b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            Object obj2 = this.f171954d;
            if (obj2 != null) {
                try {
                    this.f171954d = ObjectHelper.m149532d(this.f171953c.apply(obj2, obj), "The reducer returned a null value");
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    this.f171955f.cancel();
                    onError(th);
                }
            }
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        this.f171949b.mo149366f(new ReduceSeedObserver(singleObserver, this.f171951d, this.f171950c));
    }
}
