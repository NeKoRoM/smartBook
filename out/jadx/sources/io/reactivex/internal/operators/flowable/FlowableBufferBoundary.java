package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableBufferBoundary<T, U extends Collection<? super T>, Open, Close> extends AbstractFlowableWithUpstream<T, U> {

    /* JADX INFO: renamed from: d */
    final Callable f171099d;

    /* JADX INFO: renamed from: f */
    final Publisher f171100f;

    /* JADX INFO: renamed from: g */
    final Function f171101g;

    /* JADX INFO: loaded from: classes5.dex */
    static final class BufferBoundarySubscriber<T, C extends Collection<? super T>, Open, Close> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f171102b;

        /* JADX INFO: renamed from: c */
        final Callable f171103c;

        /* JADX INFO: renamed from: d */
        final Publisher f171104d;

        /* JADX INFO: renamed from: f */
        final Function f171105f;

        /* JADX INFO: renamed from: k */
        volatile boolean f171110k;

        /* JADX INFO: renamed from: m */
        volatile boolean f171112m;

        /* JADX INFO: renamed from: n */
        long f171113n;

        /* JADX INFO: renamed from: p */
        long f171115p;

        /* JADX INFO: renamed from: l */
        final SpscLinkedArrayQueue f171111l = new SpscLinkedArrayQueue(Flowable.m149361a());

        /* JADX INFO: renamed from: g */
        final CompositeDisposable f171106g = new CompositeDisposable();

        /* JADX INFO: renamed from: h */
        final AtomicLong f171107h = new AtomicLong();

        /* JADX INFO: renamed from: i */
        final AtomicReference f171108i = new AtomicReference();

        /* JADX INFO: renamed from: o */
        Map f171114o = new LinkedHashMap();

        /* JADX INFO: renamed from: j */
        final AtomicThrowable f171109j = new AtomicThrowable();

        /* JADX INFO: loaded from: classes12.dex */
        static final class BufferOpenSubscriber<Open> extends AtomicReference<Subscription> implements FlowableSubscriber<Open>, Disposable {

            /* JADX INFO: renamed from: b */
            final BufferBoundarySubscriber f171116b;

            BufferOpenSubscriber(BufferBoundarySubscriber bufferBoundarySubscriber) {
                this.f171116b = bufferBoundarySubscriber;
            }

            @Override // io.reactivex.disposables.Disposable
            /* JADX INFO: renamed from: d */
            public boolean mo149435d() {
                return get() == SubscriptionHelper.CANCELLED;
            }

            @Override // io.reactivex.disposables.Disposable
            public void dispose() {
                SubscriptionHelper.m150419a(this);
            }

            @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
            /* JADX INFO: renamed from: e */
            public void mo149384e(Subscription subscription) {
                SubscriptionHelper.m150425i(this, subscription, Long.MAX_VALUE);
            }

            @Override // org.reactivestreams.Subscriber
            public void onComplete() {
                lazySet(SubscriptionHelper.CANCELLED);
                this.f171116b.m149595f(this);
            }

            @Override // org.reactivestreams.Subscriber
            public void onError(Throwable th) {
                lazySet(SubscriptionHelper.CANCELLED);
                this.f171116b.m149591a(this, th);
            }

            @Override // org.reactivestreams.Subscriber
            public void onNext(Object obj) {
                this.f171116b.m149594d(obj);
            }
        }

        BufferBoundarySubscriber(Subscriber subscriber, Publisher publisher, Function function, Callable callable) {
            this.f171102b = subscriber;
            this.f171103c = callable;
            this.f171104d = publisher;
            this.f171105f = function;
        }

        /* JADX INFO: renamed from: a */
        void m149591a(Disposable disposable, Throwable th) {
            SubscriptionHelper.m150419a(this.f171108i);
            this.f171106g.mo149457b(disposable);
            onError(th);
        }

        /* JADX INFO: renamed from: b */
        void m149592b(BufferCloseSubscriber bufferCloseSubscriber, long j3) {
            boolean z2;
            this.f171106g.mo149457b(bufferCloseSubscriber);
            if (this.f171106g.m149461g() == 0) {
                SubscriptionHelper.m150419a(this.f171108i);
                z2 = true;
            } else {
                z2 = false;
            }
            synchronized (this) {
                try {
                    Map map = this.f171114o;
                    if (map == null) {
                        return;
                    }
                    this.f171111l.offer(map.remove(Long.valueOf(j3)));
                    if (z2) {
                        this.f171110k = true;
                    }
                    m149593c();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        void m149593c() {
            if (getAndIncrement() != 0) {
                return;
            }
            long j3 = this.f171115p;
            Subscriber subscriber = this.f171102b;
            SpscLinkedArrayQueue spscLinkedArrayQueue = this.f171111l;
            int iAddAndGet = 1;
            do {
                long j4 = this.f171107h.get();
                while (j3 != j4) {
                    if (this.f171112m) {
                        spscLinkedArrayQueue.clear();
                        return;
                    }
                    boolean z2 = this.f171110k;
                    if (z2 && this.f171109j.get() != null) {
                        spscLinkedArrayQueue.clear();
                        subscriber.onError(this.f171109j.m150437b());
                        return;
                    }
                    Collection collection = (Collection) spscLinkedArrayQueue.poll();
                    boolean z3 = collection == null;
                    if (z2 && z3) {
                        subscriber.onComplete();
                        return;
                    } else {
                        if (z3) {
                            break;
                        }
                        subscriber.onNext(collection);
                        j3++;
                    }
                }
                if (j3 == j4) {
                    if (this.f171112m) {
                        spscLinkedArrayQueue.clear();
                        return;
                    }
                    if (this.f171110k) {
                        if (this.f171109j.get() != null) {
                            spscLinkedArrayQueue.clear();
                            subscriber.onError(this.f171109j.m150437b());
                            return;
                        } else if (spscLinkedArrayQueue.isEmpty()) {
                            subscriber.onComplete();
                            return;
                        }
                    }
                }
                this.f171115p = j3;
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (SubscriptionHelper.m150419a(this.f171108i)) {
                this.f171112m = true;
                this.f171106g.dispose();
                synchronized (this) {
                    this.f171114o = null;
                }
                if (getAndIncrement() != 0) {
                    this.f171111l.clear();
                }
            }
        }

        /* JADX INFO: renamed from: d */
        void m149594d(Object obj) {
            try {
                Collection collection = (Collection) ObjectHelper.m149532d(this.f171103c.call(), "The bufferSupplier returned a null Collection");
                Publisher publisher = (Publisher) ObjectHelper.m149532d(this.f171105f.apply(obj), "The bufferClose returned a null Publisher");
                long j3 = this.f171113n;
                this.f171113n = 1 + j3;
                synchronized (this) {
                    try {
                        Map map = this.f171114o;
                        if (map == null) {
                            return;
                        }
                        map.put(Long.valueOf(j3), collection);
                        BufferCloseSubscriber bufferCloseSubscriber = new BufferCloseSubscriber(this, j3);
                        this.f171106g.mo149458c(bufferCloseSubscriber);
                        publisher.mo149366f(bufferCloseSubscriber);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                SubscriptionHelper.m150419a(this.f171108i);
                onError(th2);
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150424g(this.f171108i, subscription)) {
                BufferOpenSubscriber bufferOpenSubscriber = new BufferOpenSubscriber(this);
                this.f171106g.mo149458c(bufferOpenSubscriber);
                this.f171104d.mo149366f(bufferOpenSubscriber);
                subscription.request(Long.MAX_VALUE);
            }
        }

        /* JADX INFO: renamed from: f */
        void m149595f(BufferOpenSubscriber bufferOpenSubscriber) {
            this.f171106g.mo149457b(bufferOpenSubscriber);
            if (this.f171106g.m149461g() == 0) {
                SubscriptionHelper.m150419a(this.f171108i);
                this.f171110k = true;
                m149593c();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f171106g.dispose();
            synchronized (this) {
                try {
                    Map map = this.f171114o;
                    if (map == null) {
                        return;
                    }
                    Iterator it = map.values().iterator();
                    while (it.hasNext()) {
                        this.f171111l.offer((Collection) it.next());
                    }
                    this.f171114o = null;
                    this.f171110k = true;
                    m149593c();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (!this.f171109j.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f171106g.dispose();
            synchronized (this) {
                this.f171114o = null;
            }
            this.f171110k = true;
            m149593c();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            synchronized (this) {
                try {
                    Map map = this.f171114o;
                    if (map == null) {
                        return;
                    }
                    Iterator it = map.values().iterator();
                    while (it.hasNext()) {
                        ((Collection) it.next()).add(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            BackpressureHelper.m150438a(this.f171107h, j3);
            m149593c();
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class BufferCloseSubscriber<T, C extends Collection<? super T>> extends AtomicReference<Subscription> implements FlowableSubscriber<Object>, Disposable {

        /* JADX INFO: renamed from: b */
        final BufferBoundarySubscriber f171117b;

        /* JADX INFO: renamed from: c */
        final long f171118c;

        BufferCloseSubscriber(BufferBoundarySubscriber bufferBoundarySubscriber, long j3) {
            this.f171117b = bufferBoundarySubscriber;
            this.f171118c = j3;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return get() == SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            SubscriptionHelper.m150419a(this);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            SubscriptionHelper.m150425i(this, subscription, Long.MAX_VALUE);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            Subscription subscription = get();
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (subscription != subscriptionHelper) {
                lazySet(subscriptionHelper);
                this.f171117b.m149592b(this, this.f171118c);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            Subscription subscription = get();
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (subscription == subscriptionHelper) {
                RxJavaPlugins.m150538s(th);
            } else {
                lazySet(subscriptionHelper);
                this.f171117b.m149591a(this, th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            Subscription subscription = get();
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (subscription != subscriptionHelper) {
                lazySet(subscriptionHelper);
                subscription.cancel();
                this.f171117b.m149592b(this, this.f171118c);
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        BufferBoundarySubscriber bufferBoundarySubscriber = new BufferBoundarySubscriber(subscriber, this.f171100f, this.f171101g, this.f171099d);
        subscriber.mo149384e(bufferBoundarySubscriber);
        this.f171006c.m149379v(bufferBoundarySubscriber);
    }
}
