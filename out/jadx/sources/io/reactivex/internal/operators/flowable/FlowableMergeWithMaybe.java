package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes14.dex */
public final class FlowableMergeWithMaybe<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final MaybeSource f171761d;

    /* JADX INFO: loaded from: classes5.dex */
    static final class MergeWithObserver<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f171762b;

        /* JADX INFO: renamed from: c */
        final AtomicReference f171763c = new AtomicReference();

        /* JADX INFO: renamed from: d */
        final OtherObserver f171764d = new OtherObserver(this);

        /* JADX INFO: renamed from: f */
        final AtomicThrowable f171765f = new AtomicThrowable();

        /* JADX INFO: renamed from: g */
        final AtomicLong f171766g = new AtomicLong();

        /* JADX INFO: renamed from: h */
        final int f171767h;

        /* JADX INFO: renamed from: i */
        final int f171768i;

        /* JADX INFO: renamed from: j */
        volatile SimplePlainQueue f171769j;

        /* JADX INFO: renamed from: k */
        Object f171770k;

        /* JADX INFO: renamed from: l */
        volatile boolean f171771l;

        /* JADX INFO: renamed from: m */
        volatile boolean f171772m;

        /* JADX INFO: renamed from: n */
        volatile int f171773n;

        /* JADX INFO: renamed from: o */
        long f171774o;

        /* JADX INFO: renamed from: p */
        int f171775p;

        /* JADX INFO: loaded from: classes11.dex */
        static final class OtherObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T> {

            /* JADX INFO: renamed from: b */
            final MergeWithObserver f171776b;

            OtherObserver(MergeWithObserver mergeWithObserver) {
                this.f171776b = mergeWithObserver;
            }

            @Override // io.reactivex.MaybeObserver
            /* JADX INFO: renamed from: a */
            public void mo149387a(Disposable disposable) {
                DisposableHelper.m149492i(this, disposable);
            }

            @Override // io.reactivex.MaybeObserver
            public void onComplete() {
                this.f171776b.m149740d();
            }

            @Override // io.reactivex.MaybeObserver
            public void onError(Throwable th) {
                this.f171776b.m149741f(th);
            }

            @Override // io.reactivex.MaybeObserver
            public void onSuccess(Object obj) {
                this.f171776b.m149742g(obj);
            }
        }

        MergeWithObserver(Subscriber subscriber) {
            this.f171762b = subscriber;
            int iM149361a = Flowable.m149361a();
            this.f171767h = iM149361a;
            this.f171768i = iM149361a - (iM149361a >> 2);
        }

        /* JADX INFO: renamed from: a */
        void m149737a() {
            if (getAndIncrement() == 0) {
                m149738b();
            }
        }

        /* JADX INFO: renamed from: b */
        void m149738b() {
            Subscriber subscriber = this.f171762b;
            long j3 = this.f171774o;
            int i3 = this.f171775p;
            int i4 = this.f171768i;
            int i5 = 1;
            int iAddAndGet = 1;
            while (true) {
                long j4 = this.f171766g.get();
                while (j3 != j4) {
                    if (this.f171771l) {
                        this.f171770k = null;
                        this.f171769j = null;
                        return;
                    }
                    if (this.f171765f.get() != null) {
                        this.f171770k = null;
                        this.f171769j = null;
                        subscriber.onError(this.f171765f.m150437b());
                        return;
                    }
                    int i6 = this.f171773n;
                    if (i6 == i5) {
                        Object obj = this.f171770k;
                        this.f171770k = null;
                        this.f171773n = 2;
                        subscriber.onNext(obj);
                        j3++;
                    } else {
                        boolean z2 = this.f171772m;
                        SimplePlainQueue simplePlainQueue = this.f171769j;
                        Object objPoll = simplePlainQueue != null ? simplePlainQueue.poll() : null;
                        boolean z3 = objPoll == null;
                        if (z2 && z3 && i6 == 2) {
                            this.f171769j = null;
                            subscriber.onComplete();
                            return;
                        } else {
                            if (z3) {
                                break;
                            }
                            subscriber.onNext(objPoll);
                            j3++;
                            i3++;
                            if (i3 == i4) {
                                ((Subscription) this.f171763c.get()).request(i4);
                                i3 = 0;
                            }
                            i5 = 1;
                        }
                    }
                }
                if (j3 == j4) {
                    if (this.f171771l) {
                        this.f171770k = null;
                        this.f171769j = null;
                        return;
                    }
                    if (this.f171765f.get() != null) {
                        this.f171770k = null;
                        this.f171769j = null;
                        subscriber.onError(this.f171765f.m150437b());
                        return;
                    }
                    boolean z4 = this.f171772m;
                    SimplePlainQueue simplePlainQueue2 = this.f171769j;
                    boolean z5 = simplePlainQueue2 == null || simplePlainQueue2.isEmpty();
                    if (z4 && z5 && this.f171773n == 2) {
                        this.f171769j = null;
                        subscriber.onComplete();
                        return;
                    }
                }
                this.f171774o = j3;
                this.f171775p = i3;
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                } else {
                    i5 = 1;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        SimplePlainQueue m149739c() {
            SimplePlainQueue simplePlainQueue = this.f171769j;
            if (simplePlainQueue != null) {
                return simplePlainQueue;
            }
            SpscArrayQueue spscArrayQueue = new SpscArrayQueue(Flowable.m149361a());
            this.f171769j = spscArrayQueue;
            return spscArrayQueue;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f171771l = true;
            SubscriptionHelper.m150419a(this.f171763c);
            DisposableHelper.m149487a(this.f171764d);
            if (getAndIncrement() == 0) {
                this.f171769j = null;
                this.f171770k = null;
            }
        }

        /* JADX INFO: renamed from: d */
        void m149740d() {
            this.f171773n = 2;
            m149737a();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            SubscriptionHelper.m150425i(this.f171763c, subscription, this.f171767h);
        }

        /* JADX INFO: renamed from: f */
        void m149741f(Throwable th) {
            if (!this.f171765f.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
            } else {
                SubscriptionHelper.m150419a(this.f171763c);
                m149737a();
            }
        }

        /* JADX INFO: renamed from: g */
        void m149742g(Object obj) {
            if (compareAndSet(0, 1)) {
                long j3 = this.f171774o;
                if (this.f171766g.get() != j3) {
                    this.f171774o = j3 + 1;
                    this.f171762b.onNext(obj);
                    this.f171773n = 2;
                } else {
                    this.f171770k = obj;
                    this.f171773n = 1;
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            } else {
                this.f171770k = obj;
                this.f171773n = 1;
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            m149738b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f171772m = true;
            m149737a();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (!this.f171765f.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
            } else {
                DisposableHelper.m149487a(this.f171764d);
                m149737a();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (compareAndSet(0, 1)) {
                long j3 = this.f171774o;
                if (this.f171766g.get() != j3) {
                    SimplePlainQueue simplePlainQueue = this.f171769j;
                    if (simplePlainQueue == null || simplePlainQueue.isEmpty()) {
                        this.f171774o = j3 + 1;
                        this.f171762b.onNext(obj);
                        int i3 = this.f171775p + 1;
                        if (i3 == this.f171768i) {
                            this.f171775p = 0;
                            ((Subscription) this.f171763c.get()).request(i3);
                        } else {
                            this.f171775p = i3;
                        }
                    } else {
                        simplePlainQueue.offer(obj);
                    }
                } else {
                    m149739c().offer(obj);
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                m149739c().offer(obj);
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            m149738b();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            BackpressureHelper.m150438a(this.f171766g, j3);
            m149737a();
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        MergeWithObserver mergeWithObserver = new MergeWithObserver(subscriber);
        subscriber.mo149384e(mergeWithObserver);
        this.f171006c.m149379v(mergeWithObserver);
        this.f171761d.mo149385b(mergeWithObserver.f171764d);
    }
}
