package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.fuseable.HasUpstreamPublisher;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableReduceMaybe<T> extends Maybe<T> implements HasUpstreamPublisher<T>, FuseToFlowable<T> {

    /* JADX INFO: renamed from: b */
    final Flowable f171942b;

    /* JADX INFO: renamed from: c */
    final BiFunction f171943c;

    /* JADX INFO: loaded from: classes2.dex */
    static final class ReduceSubscriber<T> implements FlowableSubscriber<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f171944b;

        /* JADX INFO: renamed from: c */
        final BiFunction f171945c;

        /* JADX INFO: renamed from: d */
        Object f171946d;

        /* JADX INFO: renamed from: f */
        Subscription f171947f;

        /* JADX INFO: renamed from: g */
        boolean f171948g;

        ReduceSubscriber(MaybeObserver maybeObserver, BiFunction biFunction) {
            this.f171944b = maybeObserver;
            this.f171945c = biFunction;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f171948g;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f171947f.cancel();
            this.f171948g = true;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171947f, subscription)) {
                this.f171947f = subscription;
                this.f171944b.mo149387a(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f171948g) {
                return;
            }
            this.f171948g = true;
            Object obj = this.f171946d;
            if (obj != null) {
                this.f171944b.onSuccess(obj);
            } else {
                this.f171944b.onComplete();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f171948g) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f171948g = true;
                this.f171944b.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f171948g) {
                return;
            }
            Object obj2 = this.f171946d;
            if (obj2 == null) {
                this.f171946d = obj;
                return;
            }
            try {
                this.f171946d = ObjectHelper.m149532d(this.f171945c.apply(obj2, obj), "The reducer returned a null value");
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f171947f.cancel();
                onError(th);
            }
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        this.f171942b.m149379v(new ReduceSubscriber(maybeObserver, this.f171943c));
    }
}
