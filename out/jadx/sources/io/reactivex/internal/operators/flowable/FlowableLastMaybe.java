package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes10.dex */
public final class FlowableLastMaybe<T> extends Maybe<T> {

    /* JADX INFO: renamed from: b */
    final Publisher f171726b;

    /* JADX INFO: loaded from: classes7.dex */
    static final class LastSubscriber<T> implements FlowableSubscriber<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f171727b;

        /* JADX INFO: renamed from: c */
        Subscription f171728c;

        /* JADX INFO: renamed from: d */
        Object f171729d;

        LastSubscriber(MaybeObserver maybeObserver) {
            this.f171727b = maybeObserver;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f171728c == SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f171728c.cancel();
            this.f171728c = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171728c, subscription)) {
                this.f171728c = subscription;
                this.f171727b.mo149387a(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f171728c = SubscriptionHelper.CANCELLED;
            Object obj = this.f171729d;
            if (obj == null) {
                this.f171727b.onComplete();
            } else {
                this.f171729d = null;
                this.f171727b.onSuccess(obj);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f171728c = SubscriptionHelper.CANCELLED;
            this.f171729d = null;
            this.f171727b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f171729d = obj;
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        this.f171726b.mo149366f(new LastSubscriber(maybeObserver));
    }
}
