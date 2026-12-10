package io.reactivex.internal.operators.flowable;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes9.dex */
public final class FlowableConcatWithCompletable<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final CompletableSource f171285d;

    /* JADX INFO: loaded from: classes3.dex */
    static final class ConcatWithSubscriber<T> extends AtomicReference<Disposable> implements FlowableSubscriber<T>, CompletableObserver, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f171286b;

        /* JADX INFO: renamed from: c */
        Subscription f171287c;

        /* JADX INFO: renamed from: d */
        CompletableSource f171288d;

        /* JADX INFO: renamed from: f */
        boolean f171289f;

        ConcatWithSubscriber(Subscriber subscriber, CompletableSource completableSource) {
            this.f171286b = subscriber;
            this.f171288d = completableSource;
        }

        @Override // io.reactivex.CompletableObserver
        /* JADX INFO: renamed from: a */
        public void mo149358a(Disposable disposable) {
            DisposableHelper.m149492i(this, disposable);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f171287c.cancel();
            DisposableHelper.m149487a(this);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171287c, subscription)) {
                this.f171287c = subscription;
                this.f171286b.mo149384e(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f171289f) {
                this.f171286b.onComplete();
                return;
            }
            this.f171289f = true;
            this.f171287c = SubscriptionHelper.CANCELLED;
            CompletableSource completableSource = this.f171288d;
            this.f171288d = null;
            completableSource.mo149356b(this);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f171286b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f171286b.onNext(obj);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            this.f171287c.request(j3);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171006c.m149379v(new ConcatWithSubscriber(subscriber, this.f171285d));
    }
}
