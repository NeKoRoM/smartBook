package io.reactivex.internal.operators.flowable;

import io.reactivex.BackpressureOverflowStrategy;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Action;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableOnBackpressureBufferStrategy<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final long f171827d;

    /* JADX INFO: renamed from: f */
    final Action f171828f;

    /* JADX INFO: renamed from: g */
    final BackpressureOverflowStrategy f171829g;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.flowable.FlowableOnBackpressureBufferStrategy$1 */
    static /* synthetic */ class C247661 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f171830a;

        static {
            int[] iArr = new int[BackpressureOverflowStrategy.values().length];
            f171830a = iArr;
            try {
                iArr[BackpressureOverflowStrategy.DROP_LATEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f171830a[BackpressureOverflowStrategy.DROP_OLDEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class OnBackpressureBufferStrategySubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f171831b;

        /* JADX INFO: renamed from: c */
        final Action f171832c;

        /* JADX INFO: renamed from: d */
        final BackpressureOverflowStrategy f171833d;

        /* JADX INFO: renamed from: f */
        final long f171834f;

        /* JADX INFO: renamed from: g */
        final AtomicLong f171835g = new AtomicLong();

        /* JADX INFO: renamed from: h */
        final Deque f171836h = new ArrayDeque();

        /* JADX INFO: renamed from: i */
        Subscription f171837i;

        /* JADX INFO: renamed from: j */
        volatile boolean f171838j;

        /* JADX INFO: renamed from: k */
        volatile boolean f171839k;

        /* JADX INFO: renamed from: l */
        Throwable f171840l;

        OnBackpressureBufferStrategySubscriber(Subscriber subscriber, Action action, BackpressureOverflowStrategy backpressureOverflowStrategy, long j3) {
            this.f171831b = subscriber;
            this.f171832c = action;
            this.f171833d = backpressureOverflowStrategy;
            this.f171834f = j3;
        }

        /* JADX INFO: renamed from: a */
        void m149755a(Deque deque) {
            synchronized (deque) {
                deque.clear();
            }
        }

        /* JADX INFO: renamed from: b */
        void m149756b() {
            boolean zIsEmpty;
            Object objPoll;
            if (getAndIncrement() != 0) {
                return;
            }
            Deque deque = this.f171836h;
            Subscriber subscriber = this.f171831b;
            int iAddAndGet = 1;
            do {
                long j3 = this.f171835g.get();
                long j4 = 0;
                while (j4 != j3) {
                    if (this.f171838j) {
                        m149755a(deque);
                        return;
                    }
                    boolean z2 = this.f171839k;
                    synchronized (deque) {
                        objPoll = deque.poll();
                    }
                    boolean z3 = objPoll == null;
                    if (z2) {
                        Throwable th = this.f171840l;
                        if (th != null) {
                            m149755a(deque);
                            subscriber.onError(th);
                            return;
                        } else if (z3) {
                            subscriber.onComplete();
                            return;
                        }
                    }
                    if (z3) {
                        break;
                    }
                    subscriber.onNext(objPoll);
                    j4++;
                }
                if (j4 == j3) {
                    if (this.f171838j) {
                        m149755a(deque);
                        return;
                    }
                    boolean z4 = this.f171839k;
                    synchronized (deque) {
                        zIsEmpty = deque.isEmpty();
                    }
                    if (z4) {
                        Throwable th2 = this.f171840l;
                        if (th2 != null) {
                            m149755a(deque);
                            subscriber.onError(th2);
                            return;
                        } else if (zIsEmpty) {
                            subscriber.onComplete();
                            return;
                        }
                    }
                }
                if (j4 != 0) {
                    BackpressureHelper.m150442e(this.f171835g, j4);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f171838j = true;
            this.f171837i.cancel();
            if (getAndIncrement() == 0) {
                m149755a(this.f171836h);
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171837i, subscription)) {
                this.f171837i = subscription;
                this.f171831b.mo149384e(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f171839k = true;
            m149756b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f171839k) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f171840l = th;
            this.f171839k = true;
            m149756b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            boolean z2;
            boolean z3;
            if (this.f171839k) {
                return;
            }
            Deque deque = this.f171836h;
            synchronized (deque) {
                try {
                    z2 = false;
                    if (deque.size() == this.f171834f) {
                        int i3 = C247661.f171830a[this.f171833d.ordinal()];
                        z3 = true;
                        if (i3 == 1) {
                            deque.pollLast();
                            deque.offer(obj);
                        } else if (i3 == 2) {
                            deque.poll();
                            deque.offer(obj);
                        }
                        z3 = false;
                        z2 = true;
                    } else {
                        deque.offer(obj);
                        z3 = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!z2) {
                if (!z3) {
                    m149756b();
                    return;
                } else {
                    this.f171837i.cancel();
                    onError(new MissingBackpressureException());
                    return;
                }
            }
            Action action = this.f171832c;
            if (action != null) {
                try {
                    action.run();
                } catch (Throwable th2) {
                    Exceptions.m149474b(th2);
                    this.f171837i.cancel();
                    onError(th2);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this.f171835g, j3);
                m149756b();
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171006c.m149379v(new OnBackpressureBufferStrategySubscriber(subscriber, this.f171828f, this.f171829g, this.f171827d));
    }
}
