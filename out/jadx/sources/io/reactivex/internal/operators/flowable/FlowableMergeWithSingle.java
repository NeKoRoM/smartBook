package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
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

/* JADX INFO: loaded from: classes.dex */
public final class FlowableMergeWithSingle<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final SingleSource f171777d;

    /* JADX INFO: loaded from: classes7.dex */
    static final class MergeWithObserver<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f171778b;

        /* JADX INFO: renamed from: c */
        final AtomicReference f171779c = new AtomicReference();

        /* JADX INFO: renamed from: d */
        final OtherObserver f171780d = new OtherObserver(this);

        /* JADX INFO: renamed from: f */
        final AtomicThrowable f171781f = new AtomicThrowable();

        /* JADX INFO: renamed from: g */
        final AtomicLong f171782g = new AtomicLong();

        /* JADX INFO: renamed from: h */
        final int f171783h;

        /* JADX INFO: renamed from: i */
        final int f171784i;

        /* JADX INFO: renamed from: j */
        volatile SimplePlainQueue f171785j;

        /* JADX INFO: renamed from: k */
        Object f171786k;

        /* JADX INFO: renamed from: l */
        volatile boolean f171787l;

        /* JADX INFO: renamed from: m */
        volatile boolean f171788m;

        /* JADX INFO: renamed from: n */
        volatile int f171789n;

        /* JADX INFO: renamed from: o */
        long f171790o;

        /* JADX INFO: renamed from: p */
        int f171791p;

        /* JADX INFO: loaded from: classes12.dex */
        static final class OtherObserver<T> extends AtomicReference<Disposable> implements SingleObserver<T> {

            /* JADX INFO: renamed from: b */
            final MergeWithObserver f171792b;

            OtherObserver(MergeWithObserver mergeWithObserver) {
                this.f171792b = mergeWithObserver;
            }

            @Override // io.reactivex.SingleObserver
            /* JADX INFO: renamed from: a */
            public void mo149442a(Disposable disposable) {
                DisposableHelper.m149492i(this, disposable);
            }

            @Override // io.reactivex.SingleObserver
            public void onError(Throwable th) {
                this.f171792b.m149746d(th);
            }

            @Override // io.reactivex.SingleObserver
            public void onSuccess(Object obj) {
                this.f171792b.m149747f(obj);
            }
        }

        MergeWithObserver(Subscriber subscriber) {
            this.f171778b = subscriber;
            int iM149361a = Flowable.m149361a();
            this.f171783h = iM149361a;
            this.f171784i = iM149361a - (iM149361a >> 2);
        }

        /* JADX INFO: renamed from: a */
        void m149743a() {
            if (getAndIncrement() == 0) {
                m149744b();
            }
        }

        /* JADX INFO: renamed from: b */
        void m149744b() {
            Subscriber subscriber = this.f171778b;
            long j3 = this.f171790o;
            int i3 = this.f171791p;
            int i4 = this.f171784i;
            int i5 = 1;
            int iAddAndGet = 1;
            while (true) {
                long j4 = this.f171782g.get();
                while (j3 != j4) {
                    if (this.f171787l) {
                        this.f171786k = null;
                        this.f171785j = null;
                        return;
                    }
                    if (this.f171781f.get() != null) {
                        this.f171786k = null;
                        this.f171785j = null;
                        subscriber.onError(this.f171781f.m150437b());
                        return;
                    }
                    int i6 = this.f171789n;
                    if (i6 == i5) {
                        Object obj = this.f171786k;
                        this.f171786k = null;
                        this.f171789n = 2;
                        subscriber.onNext(obj);
                        j3++;
                    } else {
                        boolean z2 = this.f171788m;
                        SimplePlainQueue simplePlainQueue = this.f171785j;
                        Object objPoll = simplePlainQueue != null ? simplePlainQueue.poll() : null;
                        boolean z3 = objPoll == null;
                        if (z2 && z3 && i6 == 2) {
                            this.f171785j = null;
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
                                ((Subscription) this.f171779c.get()).request(i4);
                                i3 = 0;
                            }
                            i5 = 1;
                        }
                    }
                }
                if (j3 == j4) {
                    if (this.f171787l) {
                        this.f171786k = null;
                        this.f171785j = null;
                        return;
                    }
                    if (this.f171781f.get() != null) {
                        this.f171786k = null;
                        this.f171785j = null;
                        subscriber.onError(this.f171781f.m150437b());
                        return;
                    }
                    boolean z4 = this.f171788m;
                    SimplePlainQueue simplePlainQueue2 = this.f171785j;
                    boolean z5 = simplePlainQueue2 == null || simplePlainQueue2.isEmpty();
                    if (z4 && z5 && this.f171789n == 2) {
                        this.f171785j = null;
                        subscriber.onComplete();
                        return;
                    }
                }
                this.f171790o = j3;
                this.f171791p = i3;
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                } else {
                    i5 = 1;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        SimplePlainQueue m149745c() {
            SimplePlainQueue simplePlainQueue = this.f171785j;
            if (simplePlainQueue != null) {
                return simplePlainQueue;
            }
            SpscArrayQueue spscArrayQueue = new SpscArrayQueue(Flowable.m149361a());
            this.f171785j = spscArrayQueue;
            return spscArrayQueue;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f171787l = true;
            SubscriptionHelper.m150419a(this.f171779c);
            DisposableHelper.m149487a(this.f171780d);
            if (getAndIncrement() == 0) {
                this.f171785j = null;
                this.f171786k = null;
            }
        }

        /* JADX INFO: renamed from: d */
        void m149746d(Throwable th) {
            if (!this.f171781f.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
            } else {
                SubscriptionHelper.m150419a(this.f171779c);
                m149743a();
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            SubscriptionHelper.m150425i(this.f171779c, subscription, this.f171783h);
        }

        /* JADX INFO: renamed from: f */
        void m149747f(Object obj) {
            if (compareAndSet(0, 1)) {
                long j3 = this.f171790o;
                if (this.f171782g.get() != j3) {
                    this.f171790o = j3 + 1;
                    this.f171778b.onNext(obj);
                    this.f171789n = 2;
                } else {
                    this.f171786k = obj;
                    this.f171789n = 1;
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            } else {
                this.f171786k = obj;
                this.f171789n = 1;
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            m149744b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f171788m = true;
            m149743a();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (!this.f171781f.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
            } else {
                DisposableHelper.m149487a(this.f171780d);
                m149743a();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (compareAndSet(0, 1)) {
                long j3 = this.f171790o;
                if (this.f171782g.get() != j3) {
                    SimplePlainQueue simplePlainQueue = this.f171785j;
                    if (simplePlainQueue == null || simplePlainQueue.isEmpty()) {
                        this.f171790o = j3 + 1;
                        this.f171778b.onNext(obj);
                        int i3 = this.f171791p + 1;
                        if (i3 == this.f171784i) {
                            this.f171791p = 0;
                            ((Subscription) this.f171779c.get()).request(i3);
                        } else {
                            this.f171791p = i3;
                        }
                    } else {
                        simplePlainQueue.offer(obj);
                    }
                } else {
                    m149745c().offer(obj);
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                m149745c().offer(obj);
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            m149744b();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            BackpressureHelper.m150438a(this.f171782g, j3);
            m149743a();
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        MergeWithObserver mergeWithObserver = new MergeWithObserver(subscriber);
        subscriber.mo149384e(mergeWithObserver);
        this.f171006c.m149379v(mergeWithObserver);
        this.f171777d.mo149440b(mergeWithObserver.f171780d);
    }
}
