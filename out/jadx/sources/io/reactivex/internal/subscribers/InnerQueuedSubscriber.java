package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.QueueDrainHelper;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes12.dex */
public final class InnerQueuedSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T>, Subscription {

    /* JADX INFO: renamed from: b */
    final InnerQueuedSubscriberSupport f174987b;

    /* JADX INFO: renamed from: c */
    final int f174988c;

    /* JADX INFO: renamed from: d */
    final int f174989d;

    /* JADX INFO: renamed from: f */
    volatile SimpleQueue f174990f;

    /* JADX INFO: renamed from: g */
    volatile boolean f174991g;

    /* JADX INFO: renamed from: h */
    long f174992h;

    /* JADX INFO: renamed from: i */
    int f174993i;

    public InnerQueuedSubscriber(InnerQueuedSubscriberSupport innerQueuedSubscriberSupport, int i3) {
        this.f174987b = innerQueuedSubscriberSupport;
        this.f174988c = i3;
        this.f174989d = i3 - (i3 >> 2);
    }

    /* JADX INFO: renamed from: a */
    public boolean m150391a() {
        return this.f174991g;
    }

    /* JADX INFO: renamed from: b */
    public SimpleQueue m150392b() {
        return this.f174990f;
    }

    /* JADX INFO: renamed from: c */
    public void m150393c() {
        if (this.f174993i != 1) {
            long j3 = this.f174992h + 1;
            if (j3 != this.f174989d) {
                this.f174992h = j3;
            } else {
                this.f174992h = 0L;
                get().request(j3);
            }
        }
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        SubscriptionHelper.m150419a(this);
    }

    /* JADX INFO: renamed from: d */
    public void m150394d() {
        this.f174991g = true;
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    /* JADX INFO: renamed from: e */
    public void mo149384e(Subscription subscription) {
        if (SubscriptionHelper.m150424g(this, subscription)) {
            if (subscription instanceof QueueSubscription) {
                QueueSubscription queueSubscription = (QueueSubscription) subscription;
                int iMo149502j = queueSubscription.mo149502j(3);
                if (iMo149502j == 1) {
                    this.f174993i = iMo149502j;
                    this.f174990f = queueSubscription;
                    this.f174991g = true;
                    this.f174987b.mo149627a(this);
                    return;
                }
                if (iMo149502j == 2) {
                    this.f174993i = iMo149502j;
                    this.f174990f = queueSubscription;
                    QueueDrainHelper.m150500j(subscription, this.f174988c);
                    return;
                }
            }
            this.f174990f = QueueDrainHelper.m150493c(this.f174988c);
            QueueDrainHelper.m150500j(subscription, this.f174988c);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        this.f174987b.mo149627a(this);
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th) {
        this.f174987b.mo149628b(this, th);
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(Object obj) {
        if (this.f174993i == 0) {
            this.f174987b.mo149630d(this, obj);
        } else {
            this.f174987b.mo149629c();
        }
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j3) {
        if (this.f174993i != 1) {
            long j4 = this.f174992h + j3;
            if (j4 < this.f174989d) {
                this.f174992h = j4;
            } else {
                this.f174992h = 0L;
                get().request(j4);
            }
        }
    }
}
