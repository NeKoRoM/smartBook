package io.reactivex.internal.operators.parallel;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes7.dex */
public final class ParallelSortedJoin<T> extends Flowable<T> {

    /* JADX INFO: renamed from: c */
    final ParallelFlowable f174555c;

    /* JADX INFO: renamed from: d */
    final Comparator f174556d;

    /* JADX INFO: loaded from: classes.dex */
    static final class SortedJoinInnerSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<List<T>> {

        /* JADX INFO: renamed from: b */
        final SortedJoinSubscription f174557b;

        /* JADX INFO: renamed from: c */
        final int f174558c;

        SortedJoinInnerSubscriber(SortedJoinSubscription sortedJoinSubscription, int i3) {
            this.f174557b = sortedJoinSubscription;
            this.f174558c = i3;
        }

        /* JADX INFO: renamed from: a */
        void m150283a() {
            SubscriptionHelper.m150419a(this);
        }

        @Override // org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onNext(List list) {
            this.f174557b.m150288d(list, this.f174558c);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            SubscriptionHelper.m150425i(this, subscription, Long.MAX_VALUE);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f174557b.m150287c(th);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class SortedJoinSubscription<T> extends AtomicInteger implements Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f174559b;

        /* JADX INFO: renamed from: c */
        final SortedJoinInnerSubscriber[] f174560c;

        /* JADX INFO: renamed from: d */
        final List[] f174561d;

        /* JADX INFO: renamed from: f */
        final int[] f174562f;

        /* JADX INFO: renamed from: g */
        final Comparator f174563g;

        /* JADX INFO: renamed from: i */
        volatile boolean f174565i;

        /* JADX INFO: renamed from: h */
        final AtomicLong f174564h = new AtomicLong();

        /* JADX INFO: renamed from: j */
        final AtomicInteger f174566j = new AtomicInteger();

        /* JADX INFO: renamed from: k */
        final AtomicReference f174567k = new AtomicReference();

        SortedJoinSubscription(Subscriber subscriber, int i3, Comparator comparator) {
            this.f174559b = subscriber;
            this.f174563g = comparator;
            SortedJoinInnerSubscriber[] sortedJoinInnerSubscriberArr = new SortedJoinInnerSubscriber[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                sortedJoinInnerSubscriberArr[i4] = new SortedJoinInnerSubscriber(this, i4);
            }
            this.f174560c = sortedJoinInnerSubscriberArr;
            this.f174561d = new List[i3];
            this.f174562f = new int[i3];
            this.f174566j.lazySet(i3);
        }

        /* JADX INFO: renamed from: a */
        void m150285a() {
            for (SortedJoinInnerSubscriber sortedJoinInnerSubscriber : this.f174560c) {
                sortedJoinInnerSubscriber.m150283a();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: b */
        void m150286b() {
            int i3;
            if (getAndIncrement() != 0) {
                return;
            }
            Subscriber subscriber = this.f174559b;
            List[] listArr = this.f174561d;
            int[] iArr = this.f174562f;
            int length = iArr.length;
            int i4 = 1;
            while (true) {
                long j3 = this.f174564h.get();
                long j4 = 0;
                while (true) {
                    i3 = 0;
                    if (j4 != j3) {
                        if (this.f174565i) {
                            Arrays.fill(listArr, (Object) null);
                            return;
                        }
                        Throwable th = (Throwable) this.f174567k.get();
                        if (th != null) {
                            m150285a();
                            Arrays.fill(listArr, (Object) null);
                            subscriber.onError(th);
                            return;
                        }
                        int i5 = -1;
                        Object obj = null;
                        while (i3 < length) {
                            List list = listArr[i3];
                            int i6 = iArr[i3];
                            if (list.size() != i6) {
                                if (obj == null) {
                                    obj = list.get(i6);
                                } else {
                                    Object obj2 = list.get(i6);
                                    try {
                                        if (this.f174563g.compare(obj, obj2) > 0) {
                                            obj = obj2;
                                        }
                                    } catch (Throwable th2) {
                                        Exceptions.m149474b(th2);
                                        m150285a();
                                        Arrays.fill(listArr, (Object) null);
                                        if (!AbstractC0565k.m3758a(this.f174567k, null, th2)) {
                                            RxJavaPlugins.m150538s(th2);
                                        }
                                        subscriber.onError((Throwable) this.f174567k.get());
                                        return;
                                    }
                                }
                                i5 = i3;
                            }
                            i3++;
                        }
                        if (obj == null) {
                            Arrays.fill(listArr, (Object) null);
                            subscriber.onComplete();
                            return;
                        } else {
                            subscriber.onNext(obj);
                            iArr[i5] = iArr[i5] + 1;
                            j4++;
                        }
                    }
                }
                if (j4 == j3) {
                    if (this.f174565i) {
                        Arrays.fill(listArr, (Object) null);
                        return;
                    }
                    Throwable th3 = (Throwable) this.f174567k.get();
                    if (th3 != null) {
                        m150285a();
                        Arrays.fill(listArr, (Object) null);
                        subscriber.onError(th3);
                        return;
                    } else {
                        while (true) {
                            if (i3 >= length) {
                                Arrays.fill(listArr, (Object) null);
                                subscriber.onComplete();
                                return;
                            } else if (iArr[i3] != listArr[i3].size()) {
                                break;
                            } else {
                                i3++;
                            }
                        }
                    }
                }
                if (j4 != 0 && j3 != Long.MAX_VALUE) {
                    this.f174564h.addAndGet(-j4);
                }
                int iAddAndGet = get();
                if (iAddAndGet == i4 && (iAddAndGet = addAndGet(-i4)) == 0) {
                    return;
                } else {
                    i4 = iAddAndGet;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        void m150287c(Throwable th) {
            if (AbstractC0565k.m3758a(this.f174567k, null, th)) {
                m150286b();
            } else if (th != this.f174567k.get()) {
                RxJavaPlugins.m150538s(th);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f174565i) {
                return;
            }
            this.f174565i = true;
            m150285a();
            if (getAndIncrement() == 0) {
                Arrays.fill(this.f174561d, (Object) null);
            }
        }

        /* JADX INFO: renamed from: d */
        void m150288d(List list, int i3) {
            this.f174561d[i3] = list;
            if (this.f174566j.decrementAndGet() == 0) {
                m150286b();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this.f174564h, j3);
                if (this.f174566j.get() == 0) {
                    m150286b();
                }
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        SortedJoinSubscription sortedJoinSubscription = new SortedJoinSubscription(subscriber, this.f174555c.mo150253a(), this.f174556d);
        subscriber.mo149384e(sortedJoinSubscription);
        this.f174555c.mo150254b(sortedJoinSubscription.f174560c);
    }
}
