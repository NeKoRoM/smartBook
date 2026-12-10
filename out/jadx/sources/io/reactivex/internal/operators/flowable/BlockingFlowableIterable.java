package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes10.dex */
public final class BlockingFlowableIterable<T> implements Iterable<T> {

    /* JADX INFO: renamed from: b */
    final Flowable f171007b;

    /* JADX INFO: renamed from: c */
    final int f171008c;

    /* JADX INFO: loaded from: classes8.dex */
    static final class BlockingFlowableIterator<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T>, Iterator<T>, Runnable, Disposable {

        /* JADX INFO: renamed from: b */
        final SpscArrayQueue f171009b;

        /* JADX INFO: renamed from: c */
        final long f171010c;

        /* JADX INFO: renamed from: d */
        final long f171011d;

        /* JADX INFO: renamed from: f */
        final Lock f171012f;

        /* JADX INFO: renamed from: g */
        final Condition f171013g;

        /* JADX INFO: renamed from: h */
        long f171014h;

        /* JADX INFO: renamed from: i */
        volatile boolean f171015i;

        /* JADX INFO: renamed from: j */
        volatile Throwable f171016j;

        BlockingFlowableIterator(int i3) {
            this.f171009b = new SpscArrayQueue(i3);
            this.f171010c = i3;
            this.f171011d = i3 - (i3 >> 2);
            ReentrantLock reentrantLock = new ReentrantLock();
            this.f171012f = reentrantLock;
            this.f171013g = reentrantLock.newCondition();
        }

        /* JADX INFO: renamed from: a */
        void m149582a() {
            this.f171012f.lock();
            try {
                this.f171013g.signalAll();
            } finally {
                this.f171012f.unlock();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return get() == SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            SubscriptionHelper.m150419a(this);
            m149582a();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            SubscriptionHelper.m150425i(this, subscription, this.f171010c);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (!mo149435d()) {
                boolean z2 = this.f171015i;
                boolean zIsEmpty = this.f171009b.isEmpty();
                if (z2) {
                    Throwable th = this.f171016j;
                    if (th != null) {
                        throw ExceptionHelper.m150459e(th);
                    }
                    if (zIsEmpty) {
                        return false;
                    }
                }
                if (!zIsEmpty) {
                    return true;
                }
                BlockingHelper.m150444a();
                this.f171012f.lock();
                while (!this.f171015i && this.f171009b.isEmpty() && !mo149435d()) {
                    try {
                        try {
                            this.f171013g.await();
                        } catch (InterruptedException e3) {
                            run();
                            throw ExceptionHelper.m150459e(e3);
                        }
                    } catch (Throwable th2) {
                        this.f171012f.unlock();
                        throw th2;
                    }
                }
                this.f171012f.unlock();
            }
            Throwable th3 = this.f171016j;
            if (th3 == null) {
                return false;
            }
            throw ExceptionHelper.m150459e(th3);
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Object objPoll = this.f171009b.poll();
            long j3 = this.f171014h + 1;
            if (j3 == this.f171011d) {
                this.f171014h = 0L;
                get().request(j3);
            } else {
                this.f171014h = j3;
            }
            return objPoll;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f171015i = true;
            m149582a();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f171016j = th;
            this.f171015i = true;
            m149582a();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f171009b.offer(obj)) {
                m149582a();
            } else {
                SubscriptionHelper.m150419a(this);
                onError(new MissingBackpressureException("Queue full?!"));
            }
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("remove");
        }

        @Override // java.lang.Runnable
        public void run() {
            SubscriptionHelper.m150419a(this);
            m149582a();
        }
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        BlockingFlowableIterator blockingFlowableIterator = new BlockingFlowableIterator(this.f171008c);
        this.f171007b.m149379v(blockingFlowableIterator);
        return blockingFlowableIterator;
    }
}
