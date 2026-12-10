package io.reactivex.disposables;

import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes2.dex */
final class SubscriptionDisposable extends ReferenceDisposable<Subscription> {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.reactivex.disposables.ReferenceDisposable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void mo149454a(Subscription subscription) {
        subscription.cancel();
    }
}
