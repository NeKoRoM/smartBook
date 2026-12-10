package io.reactivex.internal.subscribers;

import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes12.dex */
public abstract class BasicFuseableConditionalSubscriber<T, R> implements ConditionalSubscriber<T>, QueueSubscription<R> {

    /* JADX INFO: renamed from: b */
    protected final ConditionalSubscriber f174956b;

    /* JADX INFO: renamed from: c */
    protected Subscription f174957c;

    /* JADX INFO: renamed from: d */
    protected QueueSubscription f174958d;

    /* JADX INFO: renamed from: f */
    protected boolean f174959f;

    /* JADX INFO: renamed from: g */
    protected int f174960g;

    public BasicFuseableConditionalSubscriber(ConditionalSubscriber conditionalSubscriber) {
        this.f174956b = conditionalSubscriber;
    }

    /* JADX INFO: renamed from: a */
    protected void m150383a() {
    }

    /* JADX INFO: renamed from: b */
    protected boolean m150384b() {
        return true;
    }

    /* JADX INFO: renamed from: c */
    protected final void m150385c(Throwable th) {
        Exceptions.m149474b(th);
        this.f174957c.cancel();
        onError(th);
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        this.f174957c.cancel();
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public void clear() {
        this.f174958d.clear();
    }

    /* JADX INFO: renamed from: d */
    protected final int m150386d(int i3) {
        QueueSubscription queueSubscription = this.f174958d;
        if (queueSubscription == null || (i3 & 4) != 0) {
            return 0;
        }
        int iMo149502j = queueSubscription.mo149502j(i3);
        if (iMo149502j != 0) {
            this.f174960g = iMo149502j;
        }
        return iMo149502j;
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    /* JADX INFO: renamed from: e */
    public final void mo149384e(Subscription subscription) {
        if (SubscriptionHelper.m150427k(this.f174957c, subscription)) {
            this.f174957c = subscription;
            if (subscription instanceof QueueSubscription) {
                this.f174958d = (QueueSubscription) subscription;
            }
            if (m150384b()) {
                this.f174956b.mo149384e(this);
                m150383a();
            }
        }
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean isEmpty() {
        return this.f174958d.isEmpty();
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        if (this.f174959f) {
            return;
        }
        this.f174959f = true;
        this.f174956b.onComplete();
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th) {
        if (this.f174959f) {
            RxJavaPlugins.m150538s(th);
        } else {
            this.f174959f = true;
            this.f174956b.onError(th);
        }
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j3) {
        this.f174957c.request(j3);
    }
}
