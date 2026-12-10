package io.reactivex.internal.subscriptions;

import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes13.dex */
public final class AsyncSubscription extends AtomicLong implements Subscription, Disposable {

    /* JADX INFO: renamed from: b */
    final AtomicReference f175017b;

    /* JADX INFO: renamed from: c */
    final AtomicReference f175018c;

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    /* JADX INFO: renamed from: d */
    public boolean mo149435d() {
        return this.f175017b.get() == SubscriptionHelper.CANCELLED;
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        SubscriptionHelper.m150419a(this.f175017b);
        DisposableHelper.m149487a(this.f175018c);
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j3) {
        SubscriptionHelper.m150420b(this.f175017b, this, j3);
    }
}
