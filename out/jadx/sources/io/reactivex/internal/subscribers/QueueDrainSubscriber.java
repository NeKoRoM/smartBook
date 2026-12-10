package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.QueueDrain;
import io.reactivex.internal.util.QueueDrainHelper;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes9.dex */
public abstract class QueueDrainSubscriber<T, U, V> extends QueueDrainSubscriberPad4 implements FlowableSubscriber<T>, QueueDrain<U, V> {

    /* JADX INFO: renamed from: d */
    protected final Subscriber f174998d;

    /* JADX INFO: renamed from: f */
    protected final SimplePlainQueue f174999f;

    /* JADX INFO: renamed from: g */
    protected volatile boolean f175000g;

    /* JADX INFO: renamed from: h */
    protected volatile boolean f175001h;

    /* JADX INFO: renamed from: i */
    protected Throwable f175002i;

    public QueueDrainSubscriber(Subscriber subscriber, SimplePlainQueue simplePlainQueue) {
        this.f174998d = subscriber;
        this.f174999f = simplePlainQueue;
    }

    @Override // io.reactivex.internal.util.QueueDrain
    /* JADX INFO: renamed from: A */
    public final Throwable mo150395A() {
        return this.f175002i;
    }

    @Override // io.reactivex.internal.util.QueueDrain
    /* JADX INFO: renamed from: a */
    public final long mo150396a(long j3) {
        return this.f175003c.addAndGet(-j3);
    }

    @Override // io.reactivex.internal.util.QueueDrain
    /* JADX INFO: renamed from: b */
    public final int mo150397b(int i3) {
        return this.f175004b.addAndGet(i3);
    }

    @Override // io.reactivex.internal.util.QueueDrain
    /* JADX INFO: renamed from: c */
    public final boolean mo150398c() {
        return this.f175001h;
    }

    @Override // io.reactivex.internal.util.QueueDrain
    /* JADX INFO: renamed from: f */
    public final boolean mo150399f() {
        return this.f175000g;
    }

    @Override // io.reactivex.internal.util.QueueDrain
    /* JADX INFO: renamed from: g */
    public final long mo150400g() {
        return this.f175003c.get();
    }

    /* JADX INFO: renamed from: h */
    public boolean mo149596h(Subscriber subscriber, Object obj) {
        return false;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m150401i() {
        return this.f175004b.getAndIncrement() == 0;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m150402j() {
        return this.f175004b.get() == 0 && this.f175004b.compareAndSet(0, 1);
    }

    /* JADX INFO: renamed from: k */
    protected final void m150403k(Object obj, boolean z2, Disposable disposable) {
        Subscriber subscriber = this.f174998d;
        SimplePlainQueue simplePlainQueue = this.f174999f;
        if (m150402j()) {
            long j3 = this.f175003c.get();
            if (j3 == 0) {
                disposable.dispose();
                subscriber.onError(new MissingBackpressureException("Could not emit buffer due to lack of requests"));
                return;
            } else {
                if (mo149596h(subscriber, obj) && j3 != Long.MAX_VALUE) {
                    mo150396a(1L);
                }
                if (mo150397b(-1) == 0) {
                    return;
                }
            }
        } else {
            simplePlainQueue.offer(obj);
            if (!m150401i()) {
                return;
            }
        }
        QueueDrainHelper.m150495e(simplePlainQueue, subscriber, z2, disposable, this);
    }

    /* JADX INFO: renamed from: l */
    protected final void m150404l(Object obj, boolean z2, Disposable disposable) {
        Subscriber subscriber = this.f174998d;
        SimplePlainQueue simplePlainQueue = this.f174999f;
        if (m150402j()) {
            long j3 = this.f175003c.get();
            if (j3 == 0) {
                this.f175000g = true;
                disposable.dispose();
                subscriber.onError(new MissingBackpressureException("Could not emit buffer due to lack of requests"));
                return;
            } else if (simplePlainQueue.isEmpty()) {
                if (mo149596h(subscriber, obj) && j3 != Long.MAX_VALUE) {
                    mo150396a(1L);
                }
                if (mo150397b(-1) == 0) {
                    return;
                }
            } else {
                simplePlainQueue.offer(obj);
            }
        } else {
            simplePlainQueue.offer(obj);
            if (!m150401i()) {
                return;
            }
        }
        QueueDrainHelper.m150495e(simplePlainQueue, subscriber, z2, disposable, this);
    }

    /* JADX INFO: renamed from: m */
    public final void m150405m(long j3) {
        if (SubscriptionHelper.m150426j(j3)) {
            BackpressureHelper.m150438a(this.f175003c, j3);
        }
    }
}
