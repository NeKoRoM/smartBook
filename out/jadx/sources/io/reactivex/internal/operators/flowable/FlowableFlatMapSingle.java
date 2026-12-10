package io.reactivex.internal.operators.flowable;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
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
public final class FlowableFlatMapSingle<T, R> extends AbstractFlowableWithUpstream<T, R> {

    /* JADX INFO: renamed from: d */
    final Function f171528d;

    /* JADX INFO: renamed from: f */
    final boolean f171529f;

    /* JADX INFO: renamed from: g */
    final int f171530g;

    /* JADX INFO: loaded from: classes6.dex */
    static final class FlatMapSingleSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f171531b;

        /* JADX INFO: renamed from: c */
        final boolean f171532c;

        /* JADX INFO: renamed from: d */
        final int f171533d;

        /* JADX INFO: renamed from: j */
        final Function f171538j;

        /* JADX INFO: renamed from: l */
        Subscription f171540l;

        /* JADX INFO: renamed from: m */
        volatile boolean f171541m;

        /* JADX INFO: renamed from: f */
        final AtomicLong f171534f = new AtomicLong();

        /* JADX INFO: renamed from: g */
        final CompositeDisposable f171535g = new CompositeDisposable();

        /* JADX INFO: renamed from: i */
        final AtomicThrowable f171537i = new AtomicThrowable();

        /* JADX INFO: renamed from: h */
        final AtomicInteger f171536h = new AtomicInteger(1);

        /* JADX INFO: renamed from: k */
        final AtomicReference f171539k = new AtomicReference();

        /* JADX INFO: loaded from: classes11.dex */
        final class InnerObserver extends AtomicReference<Disposable> implements SingleObserver<R>, Disposable {
            InnerObserver() {
            }

            @Override // io.reactivex.SingleObserver
            /* JADX INFO: renamed from: a */
            public void mo149442a(Disposable disposable) {
                DisposableHelper.m149492i(this, disposable);
            }

            @Override // io.reactivex.disposables.Disposable
            /* JADX INFO: renamed from: d */
            public boolean mo149435d() {
                return DisposableHelper.m149488b(get());
            }

            @Override // io.reactivex.disposables.Disposable
            public void dispose() {
                DisposableHelper.m149487a(this);
            }

            @Override // io.reactivex.SingleObserver
            public void onError(Throwable th) {
                FlatMapSingleSubscriber.this.m149679f(this, th);
            }

            @Override // io.reactivex.SingleObserver
            public void onSuccess(Object obj) {
                FlatMapSingleSubscriber.this.m149680g(this, obj);
            }
        }

        FlatMapSingleSubscriber(Subscriber subscriber, Function function, boolean z2, int i3) {
            this.f171531b = subscriber;
            this.f171538j = function;
            this.f171532c = z2;
            this.f171533d = i3;
        }

        /* JADX INFO: renamed from: a */
        void m149675a() {
            SpscLinkedArrayQueue spscLinkedArrayQueue = (SpscLinkedArrayQueue) this.f171539k.get();
            if (spscLinkedArrayQueue != null) {
                spscLinkedArrayQueue.clear();
            }
        }

        /* JADX INFO: renamed from: b */
        void m149676b() {
            if (getAndIncrement() == 0) {
                m149677c();
            }
        }

        /* JADX INFO: renamed from: c */
        void m149677c() {
            Subscriber subscriber = this.f171531b;
            AtomicInteger atomicInteger = this.f171536h;
            AtomicReference atomicReference = this.f171539k;
            int iAddAndGet = 1;
            do {
                long j3 = this.f171534f.get();
                long j4 = 0;
                while (true) {
                    if (j4 == j3) {
                        break;
                    }
                    if (this.f171541m) {
                        m149675a();
                        return;
                    }
                    if (!this.f171532c && this.f171537i.get() != null) {
                        Throwable thM150437b = this.f171537i.m150437b();
                        m149675a();
                        subscriber.onError(thM150437b);
                        return;
                    }
                    boolean z2 = atomicInteger.get() == 0;
                    SpscLinkedArrayQueue spscLinkedArrayQueue = (SpscLinkedArrayQueue) atomicReference.get();
                    Object objPoll = spscLinkedArrayQueue != null ? spscLinkedArrayQueue.poll() : null;
                    boolean z3 = objPoll == null;
                    if (z2 && z3) {
                        Throwable thM150437b2 = this.f171537i.m150437b();
                        if (thM150437b2 != null) {
                            subscriber.onError(thM150437b2);
                            return;
                        } else {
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
                    if (this.f171541m) {
                        m149675a();
                        return;
                    }
                    if (!this.f171532c && this.f171537i.get() != null) {
                        Throwable thM150437b3 = this.f171537i.m150437b();
                        m149675a();
                        subscriber.onError(thM150437b3);
                        return;
                    }
                    boolean z4 = atomicInteger.get() == 0;
                    SpscLinkedArrayQueue spscLinkedArrayQueue2 = (SpscLinkedArrayQueue) atomicReference.get();
                    boolean z5 = spscLinkedArrayQueue2 == null || spscLinkedArrayQueue2.isEmpty();
                    if (z4 && z5) {
                        Throwable thM150437b4 = this.f171537i.m150437b();
                        if (thM150437b4 != null) {
                            subscriber.onError(thM150437b4);
                            return;
                        } else {
                            subscriber.onComplete();
                            return;
                        }
                    }
                }
                if (j4 != 0) {
                    BackpressureHelper.m150442e(this.f171534f, j4);
                    if (this.f171533d != Integer.MAX_VALUE) {
                        this.f171540l.request(j4);
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f171541m = true;
            this.f171540l.cancel();
            this.f171535g.dispose();
        }

        /* JADX INFO: renamed from: d */
        SpscLinkedArrayQueue m149678d() {
            SpscLinkedArrayQueue spscLinkedArrayQueue;
            do {
                SpscLinkedArrayQueue spscLinkedArrayQueue2 = (SpscLinkedArrayQueue) this.f171539k.get();
                if (spscLinkedArrayQueue2 != null) {
                    return spscLinkedArrayQueue2;
                }
                spscLinkedArrayQueue = new SpscLinkedArrayQueue(Flowable.m149361a());
            } while (!AbstractC0565k.m3758a(this.f171539k, null, spscLinkedArrayQueue));
            return spscLinkedArrayQueue;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171540l, subscription)) {
                this.f171540l = subscription;
                this.f171531b.mo149384e(this);
                int i3 = this.f171533d;
                if (i3 == Integer.MAX_VALUE) {
                    subscription.request(Long.MAX_VALUE);
                } else {
                    subscription.request(i3);
                }
            }
        }

        /* JADX INFO: renamed from: f */
        void m149679f(InnerObserver innerObserver, Throwable th) {
            this.f171535g.mo149457b(innerObserver);
            if (!this.f171537i.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (!this.f171532c) {
                this.f171540l.cancel();
                this.f171535g.dispose();
            } else if (this.f171533d != Integer.MAX_VALUE) {
                this.f171540l.request(1L);
            }
            this.f171536h.decrementAndGet();
            m149676b();
        }

        /* JADX WARN: Code duplicated, block: B:34:0x007a  */
        /* JADX WARN: Code duplicated, block: B:40:0x008e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:46:0x007f A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX INFO: renamed from: g */
        void m149680g(InnerObserver innerObserver, Object obj) {
            SpscLinkedArrayQueue spscLinkedArrayQueueM149678d;
            this.f171535g.mo149457b(innerObserver);
            if (get() == 0) {
                if (compareAndSet(0, 1)) {
                    boolean z2 = this.f171536h.decrementAndGet() == 0;
                    if (this.f171534f.get() != 0) {
                        this.f171531b.onNext(obj);
                        SpscLinkedArrayQueue spscLinkedArrayQueue = (SpscLinkedArrayQueue) this.f171539k.get();
                        if (z2 && (spscLinkedArrayQueue == null || spscLinkedArrayQueue.isEmpty())) {
                            Throwable thM150437b = this.f171537i.m150437b();
                            if (thM150437b != null) {
                                this.f171531b.onError(thM150437b);
                                return;
                            } else {
                                this.f171531b.onComplete();
                                return;
                            }
                        }
                        BackpressureHelper.m150442e(this.f171534f, 1L);
                        if (this.f171533d != Integer.MAX_VALUE) {
                            this.f171540l.request(1L);
                        }
                    } else {
                        SpscLinkedArrayQueue spscLinkedArrayQueueM149678d2 = m149678d();
                        synchronized (spscLinkedArrayQueueM149678d2) {
                            spscLinkedArrayQueueM149678d2.offer(obj);
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                } else {
                    spscLinkedArrayQueueM149678d = m149678d();
                    synchronized (spscLinkedArrayQueueM149678d) {
                        spscLinkedArrayQueueM149678d.offer(obj);
                    }
                    this.f171536h.decrementAndGet();
                    if (getAndIncrement() != 0) {
                        return;
                    }
                }
            } else {
                spscLinkedArrayQueueM149678d = m149678d();
                synchronized (spscLinkedArrayQueueM149678d) {
                    spscLinkedArrayQueueM149678d.offer(obj);
                    this.f171536h.decrementAndGet();
                    if (getAndIncrement() != 0) {
                        return;
                    }
                }
            }
            m149677c();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f171536h.decrementAndGet();
            m149676b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f171536h.decrementAndGet();
            if (!this.f171537i.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (!this.f171532c) {
                this.f171535g.dispose();
            }
            m149676b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            try {
                SingleSource singleSource = (SingleSource) ObjectHelper.m149532d(this.f171538j.apply(obj), "The mapper returned a null SingleSource");
                this.f171536h.getAndIncrement();
                InnerObserver innerObserver = new InnerObserver();
                if (this.f171541m || !this.f171535g.mo149458c(innerObserver)) {
                    return;
                }
                singleSource.mo149440b(innerObserver);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f171540l.cancel();
                onError(th);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this.f171534f, j3);
                m149676b();
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171006c.m149379v(new FlatMapSingleSubscriber(subscriber, this.f171528d, this.f171529f, this.f171530g));
    }
}
