package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes13.dex */
public abstract class BasicFuseableSubscriber<T, R> implements FlowableSubscriber<T>, QueueSubscription<R> {

    /* JADX INFO: renamed from: b */
    protected final Subscriber f174961b;

    /* JADX INFO: renamed from: c */
    protected Subscription f174962c;

    /* JADX INFO: renamed from: d */
    protected QueueSubscription f174963d;

    /* JADX INFO: renamed from: f */
    protected boolean f174964f;

    /* JADX INFO: renamed from: g */
    protected int f174965g;

    public BasicFuseableSubscriber(Subscriber subscriber) {
        this.f174961b = subscriber;
    }

    /* JADX INFO: renamed from: a */
    protected void m150387a() {
    }

    /* JADX INFO: renamed from: b */
    protected boolean m150388b() {
        return true;
    }

    /* JADX INFO: renamed from: c */
    protected final void m150389c(Throwable th) {
        Exceptions.m149474b(th);
        this.f174962c.cancel();
        onError(th);
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        this.f174962c.cancel();
    }

    public void clear() {
        this.f174963d.clear();
    }

    /* JADX INFO: renamed from: d */
    protected final int m150390d(int i3) {
        QueueSubscription queueSubscription = this.f174963d;
        if (queueSubscription == null || (i3 & 4) != 0) {
            return 0;
        }
        int iMo149502j = queueSubscription.mo149502j(i3);
        if (iMo149502j != 0) {
            this.f174965g = iMo149502j;
        }
        return iMo149502j;
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    /* JADX INFO: renamed from: e */
    public final void mo149384e(Subscription subscription) {
        if (SubscriptionHelper.m150427k(this.f174962c, subscription)) {
            this.f174962c = subscription;
            if (subscription instanceof QueueSubscription) {
                this.f174963d = (QueueSubscription) subscription;
            }
            if (m150388b()) {
                this.f174961b.mo149384e(this);
                m150387a();
            }
        }
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean isEmpty() {
        return this.f174963d.isEmpty();
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        if (this.f174964f) {
            return;
        }
        this.f174964f = true;
        this.f174961b.onComplete();
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th) {
        if (this.f174964f) {
            RxJavaPlugins.m150538s(th);
        } else {
            this.f174964f = true;
            this.f174961b.onError(th);
        }
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j3) {
        this.f174962c.request(j3);
    }
}
