package io.reactivex.internal.subscribers;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes9.dex */
public abstract class SinglePostCompleteSubscriber<T, R> extends AtomicLong implements FlowableSubscriber<T>, Subscription {

    /* JADX INFO: renamed from: b */
    protected final Subscriber f175005b;

    /* JADX INFO: renamed from: c */
    protected Subscription f175006c;

    /* JADX INFO: renamed from: d */
    protected Object f175007d;

    /* JADX INFO: renamed from: f */
    protected long f175008f;

    public SinglePostCompleteSubscriber(Subscriber subscriber) {
        this.f175005b = subscriber;
    }

    /* JADX INFO: renamed from: b */
    protected final void m150406b(Object obj) {
        long j3 = this.f175008f;
        if (j3 != 0) {
            BackpressureHelper.m150442e(this, j3);
        }
        while (true) {
            long j4 = get();
            if ((j4 & Long.MIN_VALUE) != 0) {
                mo149733c(obj);
                return;
            }
            if ((j4 & Long.MAX_VALUE) != 0) {
                lazySet(C16907C.TIME_UNSET);
                this.f175005b.onNext(obj);
                this.f175005b.onComplete();
                return;
            } else {
                this.f175007d = obj;
                if (compareAndSet(0L, Long.MIN_VALUE)) {
                    return;
                } else {
                    this.f175007d = null;
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    protected void mo149733c(Object obj) {
    }

    public void cancel() {
        this.f175006c.cancel();
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    /* JADX INFO: renamed from: e */
    public void mo149384e(Subscription subscription) {
        if (SubscriptionHelper.m150427k(this.f175006c, subscription)) {
            this.f175006c = subscription;
            this.f175005b.mo149384e(this);
        }
    }

    @Override // org.reactivestreams.Subscription
    public final void request(long j3) {
        long j4;
        if (SubscriptionHelper.m150426j(j3)) {
            do {
                j4 = get();
                if ((j4 & Long.MIN_VALUE) != 0) {
                    if (compareAndSet(Long.MIN_VALUE, C16907C.TIME_UNSET)) {
                        this.f175005b.onNext(this.f175007d);
                        this.f175005b.onComplete();
                        return;
                    }
                    return;
                }
            } while (!compareAndSet(j4, BackpressureHelper.m150440c(j4, j3)));
            this.f175006c.request(j3);
        }
    }
}
