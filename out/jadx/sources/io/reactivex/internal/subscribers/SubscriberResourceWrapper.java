package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes10.dex */
public final class SubscriberResourceWrapper<T> extends AtomicReference<Disposable> implements FlowableSubscriber<T>, Disposable, Subscription {

    /* JADX INFO: renamed from: b */
    final Subscriber f175015b;

    /* JADX INFO: renamed from: c */
    final AtomicReference f175016c = new AtomicReference();

    public SubscriberResourceWrapper(Subscriber subscriber) {
        this.f175015b = subscriber;
    }

    /* JADX INFO: renamed from: a */
    public void m150407a(Disposable disposable) {
        DisposableHelper.m149491g(this, disposable);
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    /* JADX INFO: renamed from: d */
    public boolean mo149435d() {
        return this.f175016c.get() == SubscriptionHelper.CANCELLED;
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        SubscriptionHelper.m150419a(this.f175016c);
        DisposableHelper.m149487a(this);
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    /* JADX INFO: renamed from: e */
    public void mo149384e(Subscription subscription) {
        if (SubscriptionHelper.m150424g(this.f175016c, subscription)) {
            this.f175015b.mo149384e(this);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        DisposableHelper.m149487a(this);
        this.f175015b.onComplete();
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th) {
        DisposableHelper.m149487a(this);
        this.f175015b.onError(th);
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(Object obj) {
        this.f175015b.onNext(obj);
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j3) {
        if (SubscriptionHelper.m150426j(j3)) {
            ((Subscription) this.f175016c.get()).request(j3);
        }
    }
}
