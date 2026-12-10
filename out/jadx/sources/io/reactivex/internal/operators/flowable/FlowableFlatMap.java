package io.reactivex.internal.operators.flowable;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableFlatMap<T, U> extends AbstractFlowableWithUpstream<T, U> {

    /* JADX INFO: renamed from: d */
    final Function f171452d;

    /* JADX INFO: renamed from: f */
    final boolean f171453f;

    /* JADX INFO: renamed from: g */
    final int f171454g;

    /* JADX INFO: renamed from: h */
    final int f171455h;

    /* JADX INFO: loaded from: classes4.dex */
    static final class InnerSubscriber<T, U> extends AtomicReference<Subscription> implements FlowableSubscriber<U>, Disposable {

        /* JADX INFO: renamed from: b */
        final long f171456b;

        /* JADX INFO: renamed from: c */
        final MergeSubscriber f171457c;

        /* JADX INFO: renamed from: d */
        final int f171458d;

        /* JADX INFO: renamed from: f */
        final int f171459f;

        /* JADX INFO: renamed from: g */
        volatile boolean f171460g;

        /* JADX INFO: renamed from: h */
        volatile SimpleQueue f171461h;

        /* JADX INFO: renamed from: i */
        long f171462i;

        /* JADX INFO: renamed from: j */
        int f171463j;

        InnerSubscriber(MergeSubscriber mergeSubscriber, long j3) {
            this.f171456b = j3;
            this.f171457c = mergeSubscriber;
            int i3 = mergeSubscriber.f171470g;
            this.f171459f = i3;
            this.f171458d = i3 >> 2;
        }

        /* JADX INFO: renamed from: a */
        void m149651a(long j3) {
            if (this.f171463j != 1) {
                long j4 = this.f171462i + j3;
                if (j4 < this.f171458d) {
                    this.f171462i = j4;
                } else {
                    this.f171462i = 0L;
                    get().request(j4);
                }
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
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150424g(this, subscription)) {
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int iMo149502j = queueSubscription.mo149502j(7);
                    if (iMo149502j == 1) {
                        this.f171463j = iMo149502j;
                        this.f171461h = queueSubscription;
                        this.f171460g = true;
                        this.f171457c.m149656f();
                        return;
                    }
                    if (iMo149502j == 2) {
                        this.f171463j = iMo149502j;
                        this.f171461h = queueSubscription;
                    }
                }
                subscription.request(this.f171459f);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f171460g = true;
            this.f171457c.m149656f();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            lazySet(SubscriptionHelper.CANCELLED);
            this.f171457c.m149660k(this, th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f171463j != 2) {
                this.f171457c.m149662o(obj, this);
            } else {
                this.f171457c.m149656f();
            }
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class MergeSubscriber<T, U> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: t */
        static final InnerSubscriber[] f171464t = new InnerSubscriber[0];

        /* JADX INFO: renamed from: u */
        static final InnerSubscriber[] f171465u = new InnerSubscriber[0];

        /* JADX INFO: renamed from: b */
        final Subscriber f171466b;

        /* JADX INFO: renamed from: c */
        final Function f171467c;

        /* JADX INFO: renamed from: d */
        final boolean f171468d;

        /* JADX INFO: renamed from: f */
        final int f171469f;

        /* JADX INFO: renamed from: g */
        final int f171470g;

        /* JADX INFO: renamed from: h */
        volatile SimplePlainQueue f171471h;

        /* JADX INFO: renamed from: i */
        volatile boolean f171472i;

        /* JADX INFO: renamed from: j */
        final AtomicThrowable f171473j = new AtomicThrowable();

        /* JADX INFO: renamed from: k */
        volatile boolean f171474k;

        /* JADX INFO: renamed from: l */
        final AtomicReference f171475l;

        /* JADX INFO: renamed from: m */
        final AtomicLong f171476m;

        /* JADX INFO: renamed from: n */
        Subscription f171477n;

        /* JADX INFO: renamed from: o */
        long f171478o;

        /* JADX INFO: renamed from: p */
        long f171479p;

        /* JADX INFO: renamed from: q */
        int f171480q;

        /* JADX INFO: renamed from: r */
        int f171481r;

        /* JADX INFO: renamed from: s */
        final int f171482s;

        MergeSubscriber(Subscriber subscriber, Function function, boolean z2, int i3, int i4) {
            AtomicReference atomicReference = new AtomicReference();
            this.f171475l = atomicReference;
            this.f171476m = new AtomicLong();
            this.f171466b = subscriber;
            this.f171467c = function;
            this.f171468d = z2;
            this.f171469f = i3;
            this.f171470g = i4;
            this.f171482s = Math.max(1, i3 >> 1);
            atomicReference.lazySet(f171464t);
        }

        /* JADX INFO: renamed from: a */
        boolean m149652a(InnerSubscriber innerSubscriber) {
            InnerSubscriber[] innerSubscriberArr;
            InnerSubscriber[] innerSubscriberArr2;
            do {
                innerSubscriberArr = (InnerSubscriber[]) this.f171475l.get();
                if (innerSubscriberArr == f171465u) {
                    innerSubscriber.dispose();
                    return false;
                }
                int length = innerSubscriberArr.length;
                innerSubscriberArr2 = new InnerSubscriber[length + 1];
                System.arraycopy(innerSubscriberArr, 0, innerSubscriberArr2, 0, length);
                innerSubscriberArr2[length] = innerSubscriber;
            } while (!AbstractC0565k.m3758a(this.f171475l, innerSubscriberArr, innerSubscriberArr2));
            return true;
        }

        /* JADX INFO: renamed from: b */
        boolean m149653b() {
            if (this.f171474k) {
                m149654c();
                return true;
            }
            if (this.f171468d || this.f171473j.get() == null) {
                return false;
            }
            m149654c();
            Throwable thM150437b = this.f171473j.m150437b();
            if (thM150437b != ExceptionHelper.f175049a) {
                this.f171466b.onError(thM150437b);
            }
            return true;
        }

        /* JADX INFO: renamed from: c */
        void m149654c() {
            SimplePlainQueue simplePlainQueue = this.f171471h;
            if (simplePlainQueue != null) {
                simplePlainQueue.clear();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            SimplePlainQueue simplePlainQueue;
            if (this.f171474k) {
                return;
            }
            this.f171474k = true;
            this.f171477n.cancel();
            m149655d();
            if (getAndIncrement() != 0 || (simplePlainQueue = this.f171471h) == null) {
                return;
            }
            simplePlainQueue.clear();
        }

        /* JADX INFO: renamed from: d */
        void m149655d() {
            InnerSubscriber[] innerSubscriberArr;
            InnerSubscriber[] innerSubscriberArr2 = (InnerSubscriber[]) this.f171475l.get();
            InnerSubscriber[] innerSubscriberArr3 = f171465u;
            if (innerSubscriberArr2 == innerSubscriberArr3 || (innerSubscriberArr = (InnerSubscriber[]) this.f171475l.getAndSet(innerSubscriberArr3)) == innerSubscriberArr3) {
                return;
            }
            for (InnerSubscriber innerSubscriber : innerSubscriberArr) {
                innerSubscriber.dispose();
            }
            Throwable thM150437b = this.f171473j.m150437b();
            if (thM150437b == null || thM150437b == ExceptionHelper.f175049a) {
                return;
            }
            RxJavaPlugins.m150538s(thM150437b);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171477n, subscription)) {
                this.f171477n = subscription;
                this.f171466b.mo149384e(this);
                if (this.f171474k) {
                    return;
                }
                int i3 = this.f171469f;
                if (i3 == Integer.MAX_VALUE) {
                    subscription.request(Long.MAX_VALUE);
                } else {
                    subscription.request(i3);
                }
            }
        }

        /* JADX INFO: renamed from: f */
        void m149656f() {
            if (getAndIncrement() == 0) {
                m149657g();
            }
        }

        /* JADX INFO: renamed from: g */
        void m149657g() {
            long j3;
            long j4;
            boolean z2;
            InnerSubscriber[] innerSubscriberArr;
            int i3;
            long j5;
            Object obj;
            Subscriber subscriber = this.f171466b;
            int iAddAndGet = 1;
            while (!m149653b()) {
                SimplePlainQueue simplePlainQueue = this.f171471h;
                long jAddAndGet = this.f171476m.get();
                boolean z3 = jAddAndGet == Long.MAX_VALUE;
                long j6 = 0;
                long j7 = 0;
                if (simplePlainQueue != null) {
                    do {
                        long j8 = 0;
                        obj = null;
                        while (jAddAndGet != 0) {
                            Object objPoll = simplePlainQueue.poll();
                            if (m149653b()) {
                                return;
                            }
                            if (objPoll == null) {
                                obj = objPoll;
                                break;
                            }
                            subscriber.onNext(objPoll);
                            j7++;
                            j8++;
                            jAddAndGet--;
                            obj = objPoll;
                        }
                        if (j8 != 0) {
                            jAddAndGet = z3 ? Long.MAX_VALUE : this.f171476m.addAndGet(-j8);
                        }
                        if (jAddAndGet == 0) {
                            break;
                        }
                    } while (obj != null);
                }
                boolean z4 = this.f171472i;
                SimplePlainQueue simplePlainQueue2 = this.f171471h;
                InnerSubscriber[] innerSubscriberArr2 = (InnerSubscriber[]) this.f171475l.get();
                int length = innerSubscriberArr2.length;
                if (z4 && ((simplePlainQueue2 == null || simplePlainQueue2.isEmpty()) && length == 0)) {
                    Throwable thM150437b = this.f171473j.m150437b();
                    if (thM150437b != ExceptionHelper.f175049a) {
                        if (thM150437b == null) {
                            subscriber.onComplete();
                            return;
                        } else {
                            subscriber.onError(thM150437b);
                            return;
                        }
                    }
                    return;
                }
                int i4 = iAddAndGet;
                if (length != 0) {
                    long j9 = this.f171479p;
                    int i5 = this.f171480q;
                    if (length <= i5 || innerSubscriberArr2[i5].f171456b != j9) {
                        if (length <= i5) {
                            i5 = 0;
                        }
                        for (int i6 = 0; i6 < length && innerSubscriberArr2[i5].f171456b != j9; i6++) {
                            i5++;
                            if (i5 == length) {
                                i5 = 0;
                            }
                        }
                        this.f171480q = i5;
                        this.f171479p = innerSubscriberArr2[i5].f171456b;
                    }
                    int i7 = i5;
                    boolean z5 = false;
                    int i8 = 0;
                    while (true) {
                        if (i8 >= length) {
                            innerSubscriberArr = innerSubscriberArr2;
                            z2 = z5;
                            break;
                        }
                        if (m149653b()) {
                            return;
                        }
                        InnerSubscriber innerSubscriber = innerSubscriberArr2[i7];
                        Object objPoll2 = null;
                        while (!m149653b()) {
                            SimpleQueue simpleQueue = innerSubscriber.f171461h;
                            if (simpleQueue == null) {
                                innerSubscriberArr = innerSubscriberArr2;
                                i3 = length;
                            } else {
                                innerSubscriberArr = innerSubscriberArr2;
                                i3 = length;
                                long j10 = j6;
                                while (jAddAndGet != j6) {
                                    try {
                                        objPoll2 = simpleQueue.poll();
                                        if (objPoll2 == null) {
                                            break;
                                        }
                                        subscriber.onNext(objPoll2);
                                        if (m149653b()) {
                                            return;
                                        }
                                        jAddAndGet--;
                                        j10++;
                                    } catch (Throwable th) {
                                        Exceptions.m149474b(th);
                                        innerSubscriber.dispose();
                                        this.f171473j.m150436a(th);
                                        if (!this.f171468d) {
                                            this.f171477n.cancel();
                                        }
                                        if (m149653b()) {
                                            return;
                                        }
                                        m149661m(innerSubscriber);
                                        i8++;
                                        length = i3;
                                        z5 = true;
                                    }
                                }
                                if (j10 != j6) {
                                    jAddAndGet = !z3 ? this.f171476m.addAndGet(-j10) : Long.MAX_VALUE;
                                    innerSubscriber.m149651a(j10);
                                    j5 = 0;
                                } else {
                                    j5 = j6;
                                }
                                if (jAddAndGet != j5 && objPoll2 != null) {
                                    innerSubscriberArr2 = innerSubscriberArr;
                                    length = i3;
                                    j6 = 0;
                                }
                            }
                            boolean z6 = innerSubscriber.f171460g;
                            SimpleQueue simpleQueue2 = innerSubscriber.f171461h;
                            if (z6 && (simpleQueue2 == null || simpleQueue2.isEmpty())) {
                                m149661m(innerSubscriber);
                                if (m149653b()) {
                                    return;
                                }
                                j7++;
                                z5 = true;
                            }
                            if (jAddAndGet == 0) {
                                z2 = z5;
                                break;
                            }
                            i7++;
                            length = i3;
                            if (i7 == length) {
                                i7 = 0;
                            }
                            i8++;
                            innerSubscriberArr2 = innerSubscriberArr;
                            j6 = 0;
                        }
                        return;
                    }
                    this.f171480q = i7;
                    this.f171479p = innerSubscriberArr[i7].f171456b;
                    j4 = j7;
                    j3 = 0;
                } else {
                    j3 = 0;
                    j4 = j7;
                    z2 = false;
                }
                if (j4 != j3 && !this.f171474k) {
                    this.f171477n.request(j4);
                }
                if (z2) {
                    iAddAndGet = i4;
                } else {
                    iAddAndGet = addAndGet(-i4);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: i */
        SimpleQueue m149658i(InnerSubscriber innerSubscriber) {
            SimpleQueue simpleQueue = innerSubscriber.f171461h;
            if (simpleQueue != null) {
                return simpleQueue;
            }
            SpscArrayQueue spscArrayQueue = new SpscArrayQueue(this.f171470g);
            innerSubscriber.f171461h = spscArrayQueue;
            return spscArrayQueue;
        }

        /* JADX INFO: renamed from: j */
        SimpleQueue m149659j() {
            SimplePlainQueue spscLinkedArrayQueue = this.f171471h;
            if (spscLinkedArrayQueue == null) {
                spscLinkedArrayQueue = this.f171469f == Integer.MAX_VALUE ? new SpscLinkedArrayQueue(this.f171470g) : new SpscArrayQueue(this.f171469f);
                this.f171471h = spscLinkedArrayQueue;
            }
            return spscLinkedArrayQueue;
        }

        /* JADX INFO: renamed from: k */
        void m149660k(InnerSubscriber innerSubscriber, Throwable th) {
            if (!this.f171473j.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            innerSubscriber.f171460g = true;
            if (!this.f171468d) {
                this.f171477n.cancel();
                for (InnerSubscriber innerSubscriber2 : (InnerSubscriber[]) this.f171475l.getAndSet(f171465u)) {
                    innerSubscriber2.dispose();
                }
            }
            m149656f();
        }

        /* JADX INFO: renamed from: m */
        void m149661m(InnerSubscriber innerSubscriber) {
            InnerSubscriber[] innerSubscriberArr;
            InnerSubscriber[] innerSubscriberArr2;
            do {
                innerSubscriberArr = (InnerSubscriber[]) this.f171475l.get();
                int length = innerSubscriberArr.length;
                if (length == 0) {
                    return;
                }
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        i3 = -1;
                        break;
                    } else if (innerSubscriberArr[i3] == innerSubscriber) {
                        break;
                    } else {
                        i3++;
                    }
                }
                if (i3 < 0) {
                    return;
                }
                if (length == 1) {
                    innerSubscriberArr2 = f171464t;
                } else {
                    InnerSubscriber[] innerSubscriberArr3 = new InnerSubscriber[length - 1];
                    System.arraycopy(innerSubscriberArr, 0, innerSubscriberArr3, 0, i3);
                    System.arraycopy(innerSubscriberArr, i3 + 1, innerSubscriberArr3, i3, (length - i3) - 1);
                    innerSubscriberArr2 = innerSubscriberArr3;
                }
            } while (!AbstractC0565k.m3758a(this.f171475l, innerSubscriberArr, innerSubscriberArr2));
        }

        /* JADX INFO: renamed from: o */
        void m149662o(Object obj, InnerSubscriber innerSubscriber) {
            if (get() == 0 && compareAndSet(0, 1)) {
                long j3 = this.f171476m.get();
                SimpleQueue simpleQueueM149658i = innerSubscriber.f171461h;
                if (j3 == 0 || !(simpleQueueM149658i == null || simpleQueueM149658i.isEmpty())) {
                    if (simpleQueueM149658i == null) {
                        simpleQueueM149658i = m149658i(innerSubscriber);
                    }
                    if (!simpleQueueM149658i.offer(obj)) {
                        onError(new MissingBackpressureException("Inner queue full?!"));
                        return;
                    }
                } else {
                    this.f171466b.onNext(obj);
                    if (j3 != Long.MAX_VALUE) {
                        this.f171476m.decrementAndGet();
                    }
                    innerSubscriber.m149651a(1L);
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                SimpleQueue spscArrayQueue = innerSubscriber.f171461h;
                if (spscArrayQueue == null) {
                    spscArrayQueue = new SpscArrayQueue(this.f171470g);
                    innerSubscriber.f171461h = spscArrayQueue;
                }
                if (!spscArrayQueue.offer(obj)) {
                    onError(new MissingBackpressureException("Inner queue full?!"));
                    return;
                } else if (getAndIncrement() != 0) {
                    return;
                }
            }
            m149657g();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f171472i) {
                return;
            }
            this.f171472i = true;
            m149656f();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f171472i) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (!this.f171473j.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f171472i = true;
            if (!this.f171468d) {
                for (InnerSubscriber innerSubscriber : (InnerSubscriber[]) this.f171475l.getAndSet(f171465u)) {
                    innerSubscriber.dispose();
                }
            }
            m149656f();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f171472i) {
                return;
            }
            try {
                Publisher publisher = (Publisher) ObjectHelper.m149532d(this.f171467c.apply(obj), "The mapper returned a null Publisher");
                if (!(publisher instanceof Callable)) {
                    long j3 = this.f171478o;
                    this.f171478o = 1 + j3;
                    InnerSubscriber innerSubscriber = new InnerSubscriber(this, j3);
                    if (m149652a(innerSubscriber)) {
                        publisher.mo149366f(innerSubscriber);
                        return;
                    }
                    return;
                }
                try {
                    Object objCall = ((Callable) publisher).call();
                    if (objCall != null) {
                        m149663p(objCall);
                        return;
                    }
                    if (this.f171469f == Integer.MAX_VALUE || this.f171474k) {
                        return;
                    }
                    int i3 = this.f171481r + 1;
                    this.f171481r = i3;
                    int i4 = this.f171482s;
                    if (i3 == i4) {
                        this.f171481r = 0;
                        this.f171477n.request(i4);
                    }
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    this.f171473j.m150436a(th);
                    m149656f();
                }
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                this.f171477n.cancel();
                onError(th2);
            }
        }

        /* JADX INFO: renamed from: p */
        void m149663p(Object obj) {
            if (get() == 0 && compareAndSet(0, 1)) {
                long j3 = this.f171476m.get();
                SimpleQueue simpleQueueM149659j = this.f171471h;
                if (j3 == 0 || !(simpleQueueM149659j == null || simpleQueueM149659j.isEmpty())) {
                    if (simpleQueueM149659j == null) {
                        simpleQueueM149659j = m149659j();
                    }
                    if (!simpleQueueM149659j.offer(obj)) {
                        onError(new IllegalStateException("Scalar queue full?!"));
                        return;
                    }
                } else {
                    this.f171466b.onNext(obj);
                    if (j3 != Long.MAX_VALUE) {
                        this.f171476m.decrementAndGet();
                    }
                    if (this.f171469f != Integer.MAX_VALUE && !this.f171474k) {
                        int i3 = this.f171481r + 1;
                        this.f171481r = i3;
                        int i4 = this.f171482s;
                        if (i3 == i4) {
                            this.f171481r = 0;
                            this.f171477n.request(i4);
                        }
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else if (!m149659j().offer(obj)) {
                onError(new IllegalStateException("Scalar queue full?!"));
                return;
            } else if (getAndIncrement() != 0) {
                return;
            }
            m149657g();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this.f171476m, j3);
                m149656f();
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public static FlowableSubscriber m149650z(Subscriber subscriber, Function function, boolean z2, int i3, int i4) {
        return new MergeSubscriber(subscriber, function, z2, i3, i4);
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        if (FlowableScalarXMap.m149827a(this.f171006c, subscriber, this.f171452d)) {
            return;
        }
        this.f171006c.m149379v(m149650z(subscriber, this.f171452d, this.f171453f, this.f171454g, this.f171455h));
    }
}
