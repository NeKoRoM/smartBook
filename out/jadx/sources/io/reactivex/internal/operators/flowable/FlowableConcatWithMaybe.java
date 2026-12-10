package io.reactivex.internal.operators.flowable;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableConcatWithMaybe<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final MaybeSource f171290d;

    /* JADX INFO: loaded from: classes11.dex */
    static final class ConcatWithSubscriber<T> extends SinglePostCompleteSubscriber<T, T> implements MaybeObserver<T> {

        /* JADX INFO: renamed from: g */
        final AtomicReference f171291g;

        /* JADX INFO: renamed from: h */
        MaybeSource f171292h;

        /* JADX INFO: renamed from: i */
        boolean f171293i;

        ConcatWithSubscriber(Subscriber subscriber, MaybeSource maybeSource) {
            super(subscriber);
            this.f171292h = maybeSource;
            this.f171291g = new AtomicReference();
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            DisposableHelper.m149492i(this.f171291g, disposable);
        }

        @Override // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber, org.reactivestreams.Subscription
        public void cancel() {
            super.cancel();
            DisposableHelper.m149487a(this.f171291g);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f171293i) {
                this.f175005b.onComplete();
                return;
            }
            this.f171293i = true;
            this.f175006c = SubscriptionHelper.CANCELLED;
            MaybeSource maybeSource = this.f171292h;
            this.f171292h = null;
            maybeSource.mo149385b(this);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f175005b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f175008f++;
            this.f175005b.onNext(obj);
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            m150406b(obj);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171006c.m149379v(new ConcatWithSubscriber(subscriber, this.f171290d));
    }
}
