package io.reactivex.internal.operators.flowable;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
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

/* JADX INFO: loaded from: classes10.dex */
public final class FlowableFlatMapMaybe<T, R> extends AbstractFlowableWithUpstream<T, R> {

    /* JADX INFO: renamed from: d */
    final Function f171508d;

    /* JADX INFO: renamed from: f */
    final boolean f171509f;

    /* JADX INFO: renamed from: g */
    final int f171510g;

    /* JADX INFO: loaded from: classes8.dex */
    static final class FlatMapMaybeSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f171511b;

        /* JADX INFO: renamed from: c */
        final boolean f171512c;

        /* JADX INFO: renamed from: d */
        final int f171513d;

        /* JADX INFO: renamed from: j */
        final Function f171518j;

        /* JADX INFO: renamed from: l */
        Subscription f171520l;

        /* JADX INFO: renamed from: m */
        volatile boolean f171521m;

        /* JADX INFO: renamed from: f */
        final AtomicLong f171514f = new AtomicLong();

        /* JADX INFO: renamed from: g */
        final CompositeDisposable f171515g = new CompositeDisposable();

        /* JADX INFO: renamed from: i */
        final AtomicThrowable f171517i = new AtomicThrowable();

        /* JADX INFO: renamed from: h */
        final AtomicInteger f171516h = new AtomicInteger(1);

        /* JADX INFO: renamed from: k */
        final AtomicReference f171519k = new AtomicReference();

        /* JADX INFO: loaded from: classes3.dex */
        final class InnerObserver extends AtomicReference<Disposable> implements MaybeObserver<R>, Disposable {
            InnerObserver() {
            }

            @Override // io.reactivex.MaybeObserver
            /* JADX INFO: renamed from: a */
            public void mo149387a(Disposable disposable) {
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

            @Override // io.reactivex.MaybeObserver
            public void onComplete() {
                FlatMapMaybeSubscriber.this.m149672f(this);
            }

            @Override // io.reactivex.MaybeObserver
            public void onError(Throwable th) {
                FlatMapMaybeSubscriber.this.m149673g(this, th);
            }

            @Override // io.reactivex.MaybeObserver
            public void onSuccess(Object obj) {
                FlatMapMaybeSubscriber.this.m149674i(this, obj);
            }
        }

        FlatMapMaybeSubscriber(Subscriber subscriber, Function function, boolean z2, int i3) {
            this.f171511b = subscriber;
            this.f171518j = function;
            this.f171512c = z2;
            this.f171513d = i3;
        }

        /* JADX INFO: renamed from: a */
        void m149668a() {
            SpscLinkedArrayQueue spscLinkedArrayQueue = (SpscLinkedArrayQueue) this.f171519k.get();
            if (spscLinkedArrayQueue != null) {
                spscLinkedArrayQueue.clear();
            }
        }

        /* JADX INFO: renamed from: b */
        void m149669b() {
            if (getAndIncrement() == 0) {
                m149670c();
            }
        }

        /* JADX INFO: renamed from: c */
        void m149670c() {
            Subscriber subscriber = this.f171511b;
            AtomicInteger atomicInteger = this.f171516h;
            AtomicReference atomicReference = this.f171519k;
            int iAddAndGet = 1;
            do {
                long j3 = this.f171514f.get();
                long j4 = 0;
                while (true) {
                    if (j4 == j3) {
                        break;
                    }
                    if (this.f171521m) {
                        m149668a();
                        return;
                    }
                    if (!this.f171512c && this.f171517i.get() != null) {
                        Throwable thM150437b = this.f171517i.m150437b();
                        m149668a();
                        subscriber.onError(thM150437b);
                        return;
                    }
                    boolean z2 = atomicInteger.get() == 0;
                    SpscLinkedArrayQueue spscLinkedArrayQueue = (SpscLinkedArrayQueue) atomicReference.get();
                    Object objPoll = spscLinkedArrayQueue != null ? spscLinkedArrayQueue.poll() : null;
                    boolean z3 = objPoll == null;
                    if (z2 && z3) {
                        Throwable thM150437b2 = this.f171517i.m150437b();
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
                    if (this.f171521m) {
                        m149668a();
                        return;
                    }
                    if (!this.f171512c && this.f171517i.get() != null) {
                        Throwable thM150437b3 = this.f171517i.m150437b();
                        m149668a();
                        subscriber.onError(thM150437b3);
                        return;
                    }
                    boolean z4 = atomicInteger.get() == 0;
                    SpscLinkedArrayQueue spscLinkedArrayQueue2 = (SpscLinkedArrayQueue) atomicReference.get();
                    boolean z5 = spscLinkedArrayQueue2 == null || spscLinkedArrayQueue2.isEmpty();
                    if (z4 && z5) {
                        Throwable thM150437b4 = this.f171517i.m150437b();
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
                    BackpressureHelper.m150442e(this.f171514f, j4);
                    if (this.f171513d != Integer.MAX_VALUE) {
                        this.f171520l.request(j4);
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f171521m = true;
            this.f171520l.cancel();
            this.f171515g.dispose();
        }

        /* JADX INFO: renamed from: d */
        SpscLinkedArrayQueue m149671d() {
            SpscLinkedArrayQueue spscLinkedArrayQueue;
            do {
                SpscLinkedArrayQueue spscLinkedArrayQueue2 = (SpscLinkedArrayQueue) this.f171519k.get();
                if (spscLinkedArrayQueue2 != null) {
                    return spscLinkedArrayQueue2;
                }
                spscLinkedArrayQueue = new SpscLinkedArrayQueue(Flowable.m149361a());
            } while (!AbstractC0565k.m3758a(this.f171519k, null, spscLinkedArrayQueue));
            return spscLinkedArrayQueue;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171520l, subscription)) {
                this.f171520l = subscription;
                this.f171511b.mo149384e(this);
                int i3 = this.f171513d;
                if (i3 == Integer.MAX_VALUE) {
                    subscription.request(Long.MAX_VALUE);
                } else {
                    subscription.request(i3);
                }
            }
        }

        /* JADX INFO: renamed from: f */
        void m149672f(InnerObserver innerObserver) {
            this.f171515g.mo149457b(innerObserver);
            if (get() == 0) {
                if (compareAndSet(0, 1)) {
                    boolean z2 = this.f171516h.decrementAndGet() == 0;
                    SpscLinkedArrayQueue spscLinkedArrayQueue = (SpscLinkedArrayQueue) this.f171519k.get();
                    if (z2 && (spscLinkedArrayQueue == null || spscLinkedArrayQueue.isEmpty())) {
                        Throwable thM150437b = this.f171517i.m150437b();
                        if (thM150437b != null) {
                            this.f171511b.onError(thM150437b);
                            return;
                        } else {
                            this.f171511b.onComplete();
                            return;
                        }
                    }
                    if (this.f171513d != Integer.MAX_VALUE) {
                        this.f171520l.request(1L);
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                    m149670c();
                    return;
                }
            }
            this.f171516h.decrementAndGet();
            if (this.f171513d != Integer.MAX_VALUE) {
                this.f171520l.request(1L);
            }
            m149669b();
        }

        /* JADX INFO: renamed from: g */
        void m149673g(InnerObserver innerObserver, Throwable th) {
            this.f171515g.mo149457b(innerObserver);
            if (!this.f171517i.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (!this.f171512c) {
                this.f171520l.cancel();
                this.f171515g.dispose();
            } else if (this.f171513d != Integer.MAX_VALUE) {
                this.f171520l.request(1L);
            }
            this.f171516h.decrementAndGet();
            m149669b();
        }

        /* JADX WARN: Code duplicated, block: B:34:0x007a  */
        /* JADX WARN: Code duplicated, block: B:40:0x008e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:46:0x007f A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX INFO: renamed from: i */
        void m149674i(InnerObserver innerObserver, Object obj) {
            SpscLinkedArrayQueue spscLinkedArrayQueueM149671d;
            this.f171515g.mo149457b(innerObserver);
            if (get() == 0) {
                if (compareAndSet(0, 1)) {
                    boolean z2 = this.f171516h.decrementAndGet() == 0;
                    if (this.f171514f.get() != 0) {
                        this.f171511b.onNext(obj);
                        SpscLinkedArrayQueue spscLinkedArrayQueue = (SpscLinkedArrayQueue) this.f171519k.get();
                        if (z2 && (spscLinkedArrayQueue == null || spscLinkedArrayQueue.isEmpty())) {
                            Throwable thM150437b = this.f171517i.m150437b();
                            if (thM150437b != null) {
                                this.f171511b.onError(thM150437b);
                                return;
                            } else {
                                this.f171511b.onComplete();
                                return;
                            }
                        }
                        BackpressureHelper.m150442e(this.f171514f, 1L);
                        if (this.f171513d != Integer.MAX_VALUE) {
                            this.f171520l.request(1L);
                        }
                    } else {
                        SpscLinkedArrayQueue spscLinkedArrayQueueM149671d2 = m149671d();
                        synchronized (spscLinkedArrayQueueM149671d2) {
                            spscLinkedArrayQueueM149671d2.offer(obj);
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                } else {
                    spscLinkedArrayQueueM149671d = m149671d();
                    synchronized (spscLinkedArrayQueueM149671d) {
                        spscLinkedArrayQueueM149671d.offer(obj);
                    }
                    this.f171516h.decrementAndGet();
                    if (getAndIncrement() != 0) {
                        return;
                    }
                }
            } else {
                spscLinkedArrayQueueM149671d = m149671d();
                synchronized (spscLinkedArrayQueueM149671d) {
                    spscLinkedArrayQueueM149671d.offer(obj);
                    this.f171516h.decrementAndGet();
                    if (getAndIncrement() != 0) {
                        return;
                    }
                }
            }
            m149670c();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f171516h.decrementAndGet();
            m149669b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f171516h.decrementAndGet();
            if (!this.f171517i.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (!this.f171512c) {
                this.f171515g.dispose();
            }
            m149669b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            try {
                MaybeSource maybeSource = (MaybeSource) ObjectHelper.m149532d(this.f171518j.apply(obj), "The mapper returned a null MaybeSource");
                this.f171516h.getAndIncrement();
                InnerObserver innerObserver = new InnerObserver();
                if (this.f171521m || !this.f171515g.mo149458c(innerObserver)) {
                    return;
                }
                maybeSource.mo149385b(innerObserver);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f171520l.cancel();
                onError(th);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this.f171514f, j3);
                m149669b();
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171006c.m149379v(new FlatMapMaybeSubscriber(subscriber, this.f171508d, this.f171509f, this.f171510g));
    }
}
