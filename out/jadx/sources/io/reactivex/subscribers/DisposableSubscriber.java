package io.reactivex.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.EndConsumerHelper;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes13.dex */
public abstract class DisposableSubscriber<T> implements FlowableSubscriber<T>, Disposable {

    /* JADX INFO: renamed from: b */
    final AtomicReference f175353b = new AtomicReference();

    /* JADX INFO: renamed from: a */
    protected final void m150642a() {
        dispose();
    }

    /* JADX INFO: renamed from: b */
    protected void m150643b() {
        ((Subscription) this.f175353b.get()).request(Long.MAX_VALUE);
    }

    @Override // io.reactivex.disposables.Disposable
    /* JADX INFO: renamed from: d */
    public final boolean mo149435d() {
        return this.f175353b.get() == SubscriptionHelper.CANCELLED;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        SubscriptionHelper.m150419a(this.f175353b);
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    /* JADX INFO: renamed from: e */
    public final void mo149384e(Subscription subscription) {
        if (EndConsumerHelper.m150452d(this.f175353b, subscription, getClass())) {
            m150643b();
        }
    }
}
