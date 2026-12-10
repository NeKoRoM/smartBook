package io.reactivex.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.ListCompositeDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.EndConsumerHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes8.dex */
public abstract class ResourceSubscriber<T> implements FlowableSubscriber<T>, Disposable {

    /* JADX INFO: renamed from: b */
    private final AtomicReference f175354b;

    /* JADX INFO: renamed from: c */
    private final ListCompositeDisposable f175355c;

    /* JADX INFO: renamed from: d */
    private final AtomicLong f175356d;

    /* JADX INFO: renamed from: a */
    protected void m150644a() {
        m150645b(Long.MAX_VALUE);
    }

    /* JADX INFO: renamed from: b */
    protected final void m150645b(long j3) {
        SubscriptionHelper.m150420b(this.f175354b, this.f175356d, j3);
    }

    @Override // io.reactivex.disposables.Disposable
    /* JADX INFO: renamed from: d */
    public final boolean mo149435d() {
        return this.f175354b.get() == SubscriptionHelper.CANCELLED;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        if (SubscriptionHelper.m150419a(this.f175354b)) {
            this.f175355c.dispose();
        }
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    /* JADX INFO: renamed from: e */
    public final void mo149384e(Subscription subscription) {
        if (EndConsumerHelper.m150452d(this.f175354b, subscription, getClass())) {
            long andSet = this.f175356d.getAndSet(0L);
            if (andSet != 0) {
                subscription.request(andSet);
            }
            m150644a();
        }
    }
}
