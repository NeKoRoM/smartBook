package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Action;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableOnBackpressureBuffer<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final int f171813d;

    /* JADX INFO: renamed from: f */
    final boolean f171814f;

    /* JADX INFO: renamed from: g */
    final boolean f171815g;

    /* JADX INFO: renamed from: h */
    final Action f171816h;

    /* JADX INFO: loaded from: classes13.dex */
    static final class BackpressureBufferSubscriber<T> extends BasicIntQueueSubscription<T> implements FlowableSubscriber<T> {

        /* JADX INFO: renamed from: b */
        final Subscriber f171817b;

        /* JADX INFO: renamed from: c */
        final SimplePlainQueue f171818c;

        /* JADX INFO: renamed from: d */
        final boolean f171819d;

        /* JADX INFO: renamed from: f */
        final Action f171820f;

        /* JADX INFO: renamed from: g */
        Subscription f171821g;

        /* JADX INFO: renamed from: h */
        volatile boolean f171822h;

        /* JADX INFO: renamed from: i */
        volatile boolean f171823i;

        /* JADX INFO: renamed from: j */
        Throwable f171824j;

        /* JADX INFO: renamed from: k */
        final AtomicLong f171825k = new AtomicLong();

        /* JADX INFO: renamed from: l */
        boolean f171826l;

        BackpressureBufferSubscriber(Subscriber subscriber, int i3, boolean z2, boolean z3, Action action) {
            this.f171817b = subscriber;
            this.f171820f = action;
            this.f171819d = z3;
            this.f171818c = z2 ? new SpscLinkedArrayQueue(i3) : new SpscArrayQueue(i3);
        }

        /* JADX INFO: renamed from: c */
        void m149753c() {
            if (getAndIncrement() == 0) {
                SimplePlainQueue simplePlainQueue = this.f171818c;
                Subscriber subscriber = this.f171817b;
                int iAddAndGet = 1;
                while (!m149754d(this.f171823i, simplePlainQueue.isEmpty(), subscriber)) {
                    long j3 = this.f171825k.get();
                    long j4 = 0;
                    while (j4 != j3) {
                        boolean z2 = this.f171823i;
                        Object objPoll = simplePlainQueue.poll();
                        boolean z3 = objPoll == null;
                        if (m149754d(z2, z3, subscriber)) {
                            return;
                        }
                        if (z3) {
                            break;
                        }
                        subscriber.onNext(objPoll);
                        j4++;
                    }
                    if (j4 == j3 && m149754d(this.f171823i, simplePlainQueue.isEmpty(), subscriber)) {
                        return;
                    }
                    if (j4 != 0 && j3 != Long.MAX_VALUE) {
                        this.f171825k.addAndGet(-j4);
                    }
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f171822h) {
                return;
            }
            this.f171822h = true;
            this.f171821g.cancel();
            if (this.f171826l || getAndIncrement() != 0) {
                return;
            }
            this.f171818c.clear();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.f171818c.clear();
        }

        /* JADX INFO: renamed from: d */
        boolean m149754d(boolean z2, boolean z3, Subscriber subscriber) {
            if (this.f171822h) {
                this.f171818c.clear();
                return true;
            }
            if (!z2) {
                return false;
            }
            if (this.f171819d) {
                if (!z3) {
                    return false;
                }
                Throwable th = this.f171824j;
                if (th != null) {
                    subscriber.onError(th);
                } else {
                    subscriber.onComplete();
                }
                return true;
            }
            Throwable th2 = this.f171824j;
            if (th2 != null) {
                this.f171818c.clear();
                subscriber.onError(th2);
                return true;
            }
            if (!z3) {
                return false;
            }
            subscriber.onComplete();
            return true;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171821g, subscription)) {
                this.f171821g = subscription;
                this.f171817b.mo149384e(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.f171818c.isEmpty();
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* JADX INFO: renamed from: j */
        public int mo149502j(int i3) {
            if ((i3 & 2) == 0) {
                return 0;
            }
            this.f171826l = true;
            return 2;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f171823i = true;
            if (this.f171826l) {
                this.f171817b.onComplete();
            } else {
                m149753c();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f171824j = th;
            this.f171823i = true;
            if (this.f171826l) {
                this.f171817b.onError(th);
            } else {
                m149753c();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f171818c.offer(obj)) {
                if (this.f171826l) {
                    this.f171817b.onNext(null);
                    return;
                } else {
                    m149753c();
                    return;
                }
            }
            this.f171821g.cancel();
            MissingBackpressureException missingBackpressureException = new MissingBackpressureException("Buffer is full");
            try {
                this.f171820f.run();
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                missingBackpressureException.initCause(th);
            }
            onError(missingBackpressureException);
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
            return this.f171818c.poll();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (this.f171826l || !SubscriptionHelper.m150426j(j3)) {
                return;
            }
            BackpressureHelper.m150438a(this.f171825k, j3);
            m149753c();
        }
    }

    public FlowableOnBackpressureBuffer(Flowable flowable, int i3, boolean z2, boolean z3, Action action) {
        super(flowable);
        this.f171813d = i3;
        this.f171814f = z2;
        this.f171815g = z3;
        this.f171816h = action;
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171006c.m149379v(new BackpressureBufferSubscriber(subscriber, this.f171813d, this.f171814f, this.f171815g, this.f171816h));
    }
}
