package io.reactivex.internal.operators.maybe;

import io.reactivex.Flowable;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes13.dex */
public final class MaybeMergeArray<T> extends Flowable<T> {

    /* JADX INFO: renamed from: c */
    final MaybeSource[] f172761c;

    /* JADX INFO: loaded from: classes6.dex */
    static final class ClqSimpleQueue<T> extends ConcurrentLinkedQueue<T> implements SimpleQueueWithConsumerIndex<T> {

        /* JADX INFO: renamed from: b */
        int f172762b;

        /* JADX INFO: renamed from: c */
        final AtomicInteger f172763c = new AtomicInteger();

        ClqSimpleQueue() {
        }

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.SimpleQueueWithConsumerIndex
        /* JADX INFO: renamed from: g */
        public void mo149910g() {
            poll();
        }

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.SimpleQueueWithConsumerIndex
        /* JADX INFO: renamed from: k */
        public int mo149911k() {
            return this.f172762b;
        }

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.SimpleQueueWithConsumerIndex
        /* JADX INFO: renamed from: m */
        public int mo149912m() {
            return this.f172763c.get();
        }

        @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.Queue, io.reactivex.internal.fuseable.SimpleQueue
        public boolean offer(Object obj) {
            this.f172763c.getAndIncrement();
            return super.offer(obj);
        }

        @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.Queue, io.reactivex.internal.operators.maybe.MaybeMergeArray.SimpleQueueWithConsumerIndex, io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
            Object objPoll = super.poll();
            if (objPoll != null) {
                this.f172762b++;
            }
            return objPoll;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class MergeMaybeObserver<T> extends BasicIntQueueSubscription<T> implements MaybeObserver<T> {

        /* JADX INFO: renamed from: b */
        final Subscriber f172764b;

        /* JADX INFO: renamed from: f */
        final SimpleQueueWithConsumerIndex f172767f;

        /* JADX INFO: renamed from: h */
        final int f172769h;

        /* JADX INFO: renamed from: i */
        volatile boolean f172770i;

        /* JADX INFO: renamed from: j */
        boolean f172771j;

        /* JADX INFO: renamed from: k */
        long f172772k;

        /* JADX INFO: renamed from: c */
        final CompositeDisposable f172765c = new CompositeDisposable();

        /* JADX INFO: renamed from: d */
        final AtomicLong f172766d = new AtomicLong();

        /* JADX INFO: renamed from: g */
        final AtomicThrowable f172768g = new AtomicThrowable();

        MergeMaybeObserver(Subscriber subscriber, int i3, SimpleQueueWithConsumerIndex simpleQueueWithConsumerIndex) {
            this.f172764b = subscriber;
            this.f172769h = i3;
            this.f172767f = simpleQueueWithConsumerIndex;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            this.f172765c.mo149458c(disposable);
        }

        /* JADX INFO: renamed from: c */
        void m149913c() {
            if (getAndIncrement() != 0) {
                return;
            }
            if (this.f172771j) {
                m149914d();
            } else {
                m149915i();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f172770i) {
                return;
            }
            this.f172770i = true;
            this.f172765c.dispose();
            if (getAndIncrement() == 0) {
                this.f172767f.clear();
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.f172767f.clear();
        }

        /* JADX INFO: renamed from: d */
        void m149914d() {
            Subscriber subscriber = this.f172764b;
            SimpleQueueWithConsumerIndex simpleQueueWithConsumerIndex = this.f172767f;
            int iAddAndGet = 1;
            while (!this.f172770i) {
                Throwable th = this.f172768g.get();
                if (th != null) {
                    simpleQueueWithConsumerIndex.clear();
                    subscriber.onError(th);
                    return;
                }
                boolean z2 = simpleQueueWithConsumerIndex.mo149912m() == this.f172769h;
                if (!simpleQueueWithConsumerIndex.isEmpty()) {
                    subscriber.onNext(null);
                }
                if (z2) {
                    subscriber.onComplete();
                    return;
                } else {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            simpleQueueWithConsumerIndex.clear();
        }

        /* JADX INFO: renamed from: i */
        void m149915i() {
            Subscriber subscriber = this.f172764b;
            SimpleQueueWithConsumerIndex simpleQueueWithConsumerIndex = this.f172767f;
            long j3 = this.f172772k;
            int iAddAndGet = 1;
            do {
                long j4 = this.f172766d.get();
                while (j3 != j4) {
                    if (this.f172770i) {
                        simpleQueueWithConsumerIndex.clear();
                        return;
                    }
                    if (this.f172768g.get() != null) {
                        simpleQueueWithConsumerIndex.clear();
                        subscriber.onError(this.f172768g.m150437b());
                        return;
                    } else {
                        if (simpleQueueWithConsumerIndex.mo149911k() == this.f172769h) {
                            subscriber.onComplete();
                            return;
                        }
                        Object objPoll = simpleQueueWithConsumerIndex.poll();
                        if (objPoll == null) {
                            break;
                        } else if (objPoll != NotificationLite.COMPLETE) {
                            subscriber.onNext(objPoll);
                            j3++;
                        }
                    }
                }
                if (j3 == j4) {
                    if (this.f172768g.get() != null) {
                        simpleQueueWithConsumerIndex.clear();
                        subscriber.onError(this.f172768g.m150437b());
                        return;
                    } else {
                        while (simpleQueueWithConsumerIndex.peek() == NotificationLite.COMPLETE) {
                            simpleQueueWithConsumerIndex.mo149910g();
                        }
                        if (simpleQueueWithConsumerIndex.mo149911k() == this.f172769h) {
                            subscriber.onComplete();
                            return;
                        }
                    }
                }
                this.f172772k = j3;
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.f172767f.isEmpty();
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* JADX INFO: renamed from: j */
        public int mo149502j(int i3) {
            if ((i3 & 2) == 0) {
                return 0;
            }
            this.f172771j = true;
            return 2;
        }

        /* JADX INFO: renamed from: o */
        boolean m149916o() {
            return this.f172770i;
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            this.f172767f.offer(NotificationLite.COMPLETE);
            m149913c();
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            if (!this.f172768g.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f172765c.dispose();
            this.f172767f.offer(NotificationLite.COMPLETE);
            m149913c();
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            this.f172767f.offer(obj);
            m149913c();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
            Object objPoll;
            do {
                objPoll = this.f172767f.poll();
            } while (objPoll == NotificationLite.COMPLETE);
            return objPoll;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this.f172766d, j3);
                m149913c();
            }
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static final class MpscFillOnceSimpleQueue<T> extends AtomicReferenceArray<T> implements SimpleQueueWithConsumerIndex<T> {

        /* JADX INFO: renamed from: b */
        final AtomicInteger f172773b;

        /* JADX INFO: renamed from: c */
        int f172774c;

        MpscFillOnceSimpleQueue(int i3) {
            super(i3);
            this.f172773b = new AtomicInteger();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            while (poll() != null && !isEmpty()) {
            }
        }

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.SimpleQueueWithConsumerIndex
        /* JADX INFO: renamed from: g */
        public void mo149910g() {
            int i3 = this.f172774c;
            lazySet(i3, null);
            this.f172774c = i3 + 1;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.f172774c == mo149912m();
        }

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.SimpleQueueWithConsumerIndex
        /* JADX INFO: renamed from: k */
        public int mo149911k() {
            return this.f172774c;
        }

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.SimpleQueueWithConsumerIndex
        /* JADX INFO: renamed from: m */
        public int mo149912m() {
            return this.f172773b.get();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean offer(Object obj) {
            ObjectHelper.m149532d(obj, "value is null");
            int andIncrement = this.f172773b.getAndIncrement();
            if (andIncrement >= length()) {
                return false;
            }
            lazySet(andIncrement, obj);
            return true;
        }

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.SimpleQueueWithConsumerIndex
        public Object peek() {
            int i3 = this.f172774c;
            if (i3 == length()) {
                return null;
            }
            return get(i3);
        }

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.SimpleQueueWithConsumerIndex, java.util.Queue, io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
            int i3 = this.f172774c;
            if (i3 == length()) {
                return null;
            }
            AtomicInteger atomicInteger = this.f172773b;
            do {
                T t2 = get(i3);
                if (t2 != null) {
                    this.f172774c = i3 + 1;
                    lazySet(i3, null);
                    return t2;
                }
            } while (atomicInteger.get() != i3);
            return null;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    interface SimpleQueueWithConsumerIndex<T> extends SimpleQueue<T> {
        /* JADX INFO: renamed from: g */
        void mo149910g();

        /* JADX INFO: renamed from: k */
        int mo149911k();

        /* JADX INFO: renamed from: m */
        int mo149912m();

        Object peek();

        @Override // java.util.Queue, io.reactivex.internal.operators.maybe.MaybeMergeArray.SimpleQueueWithConsumerIndex, io.reactivex.internal.fuseable.SimpleQueue
        Object poll();
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        MaybeSource[] maybeSourceArr = this.f172761c;
        int length = maybeSourceArr.length;
        MergeMaybeObserver mergeMaybeObserver = new MergeMaybeObserver(subscriber, length, length <= Flowable.m149361a() ? new MpscFillOnceSimpleQueue(length) : new ClqSimpleQueue());
        subscriber.mo149384e(mergeMaybeObserver);
        AtomicThrowable atomicThrowable = mergeMaybeObserver.f172768g;
        for (MaybeSource maybeSource : maybeSourceArr) {
            if (mergeMaybeObserver.m149916o() || atomicThrowable.get() != null) {
                return;
            }
            maybeSource.mo149385b(mergeMaybeObserver);
        }
    }
}
