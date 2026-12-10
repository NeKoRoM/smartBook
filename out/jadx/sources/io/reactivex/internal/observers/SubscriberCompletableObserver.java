package io.reactivex.internal.observers;

import io.reactivex.CompletableObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class SubscriberCompletableObserver<T> implements CompletableObserver, Subscription {

    /* JADX INFO: renamed from: b */
    final Subscriber f170815b;

    /* JADX INFO: renamed from: c */
    Disposable f170816c;

    public SubscriberCompletableObserver(Subscriber subscriber) {
        this.f170815b = subscriber;
    }

    @Override // io.reactivex.CompletableObserver
    /* JADX INFO: renamed from: a */
    public void mo149358a(Disposable disposable) {
        if (DisposableHelper.m149494k(this.f170816c, disposable)) {
            this.f170816c = disposable;
            this.f170815b.mo149384e(this);
        }
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        this.f170816c.dispose();
    }

    @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
    public void onComplete() {
        this.f170815b.onComplete();
    }

    @Override // io.reactivex.CompletableObserver
    public void onError(Throwable th) {
        this.f170815b.onError(th);
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j3) {
    }
}
