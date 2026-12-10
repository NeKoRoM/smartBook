package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes10.dex */
public final class FlowableFlattenIterable<T, R> extends AbstractFlowableWithUpstream<T, R> {

    /* JADX INFO: renamed from: d */
    final Function f171543d;

    /* JADX INFO: renamed from: f */
    final int f171544f;

    /* JADX INFO: loaded from: classes7.dex */
    static final class FlattenIterableSubscriber<T, R> extends BasicIntQueueSubscription<R> implements FlowableSubscriber<T> {

        /* JADX INFO: renamed from: b */
        final Subscriber f171545b;

        /* JADX INFO: renamed from: c */
        final Function f171546c;

        /* JADX INFO: renamed from: d */
        final int f171547d;

        /* JADX INFO: renamed from: f */
        final int f171548f;

        /* JADX INFO: renamed from: h */
        Subscription f171550h;

        /* JADX INFO: renamed from: i */
        SimpleQueue f171551i;

        /* JADX INFO: renamed from: j */
        volatile boolean f171552j;

        /* JADX INFO: renamed from: k */
        volatile boolean f171553k;

        /* JADX INFO: renamed from: m */
        Iterator f171555m;

        /* JADX INFO: renamed from: n */
        int f171556n;

        /* JADX INFO: renamed from: o */
        int f171557o;

        /* JADX INFO: renamed from: l */
        final AtomicReference f171554l = new AtomicReference();

        /* JADX INFO: renamed from: g */
        final AtomicLong f171549g = new AtomicLong();

        FlattenIterableSubscriber(Subscriber subscriber, Function function, int i3) {
            this.f171545b = subscriber;
            this.f171546c = function;
            this.f171547d = i3;
            this.f171548f = i3 - (i3 >> 2);
        }

        /* JADX WARN: Code duplicated, block: B:70:0x0126 A[PHI: r6
          0x0126: PHI (r6v4 java.util.Iterator<T>) = (r6v3 java.util.Iterator<T>), (r6v6 java.util.Iterator<T>) binds: [B:31:0x0080, B:68:0x0121] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:89:0x012d A[SYNTHETIC] */
        /* JADX INFO: renamed from: c */
        void m149681c() {
            if (getAndIncrement() != 0) {
                return;
            }
            Subscriber subscriber = this.f171545b;
            SimpleQueue simpleQueue = this.f171551i;
            boolean z2 = this.f171557o != 1;
            Iterator<T> it = this.f171555m;
            int iAddAndGet = 1;
            while (true) {
                if (it == null) {
                    boolean z3 = this.f171552j;
                    try {
                        Object objPoll = simpleQueue.poll();
                        if (m149682d(z3, objPoll == null, subscriber, simpleQueue)) {
                            return;
                        }
                        if (objPoll != null) {
                            try {
                                it = ((Iterable) this.f171546c.apply(objPoll)).iterator();
                                if (it.hasNext()) {
                                    this.f171555m = it;
                                } else {
                                    m149683i(z2);
                                    it = null;
                                }
                            } catch (Throwable th) {
                                Exceptions.m149474b(th);
                                this.f171550h.cancel();
                                ExceptionHelper.m150455a(this.f171554l, th);
                                subscriber.onError(ExceptionHelper.m150456b(this.f171554l));
                                return;
                            }
                        }
                    } catch (Throwable th2) {
                        Exceptions.m149474b(th2);
                        this.f171550h.cancel();
                        ExceptionHelper.m150455a(this.f171554l, th2);
                        Throwable thM150456b = ExceptionHelper.m150456b(this.f171554l);
                        this.f171555m = null;
                        simpleQueue.clear();
                        subscriber.onError(thM150456b);
                        return;
                    }
                }
                if (it != null) {
                    long j3 = this.f171549g.get();
                    long j4 = 0;
                    while (j4 != j3) {
                        if (m149682d(this.f171552j, false, subscriber, simpleQueue)) {
                            return;
                        }
                        try {
                            subscriber.onNext(ObjectHelper.m149532d(it.next(), "The iterator returned a null value"));
                            if (m149682d(this.f171552j, false, subscriber, simpleQueue)) {
                                return;
                            }
                            j4++;
                            try {
                                if (!it.hasNext()) {
                                    m149683i(z2);
                                    this.f171555m = null;
                                    it = null;
                                    break;
                                }
                            } catch (Throwable th3) {
                                Exceptions.m149474b(th3);
                                this.f171555m = null;
                                this.f171550h.cancel();
                                ExceptionHelper.m150455a(this.f171554l, th3);
                                subscriber.onError(ExceptionHelper.m150456b(this.f171554l));
                                return;
                            }
                        } catch (Throwable th4) {
                            Exceptions.m149474b(th4);
                            this.f171555m = null;
                            this.f171550h.cancel();
                            ExceptionHelper.m150455a(this.f171554l, th4);
                            subscriber.onError(ExceptionHelper.m150456b(this.f171554l));
                            return;
                        }
                    }
                    if (j4 == j3) {
                        if (m149682d(this.f171552j, simpleQueue.isEmpty() && it == null, subscriber, simpleQueue)) {
                            return;
                        }
                    }
                    if (j4 != 0 && j3 != Long.MAX_VALUE) {
                        this.f171549g.addAndGet(-j4);
                    }
                    if (it != null) {
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    }
                } else {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f171553k) {
                return;
            }
            this.f171553k = true;
            this.f171550h.cancel();
            if (getAndIncrement() == 0) {
                this.f171551i.clear();
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.f171555m = null;
            this.f171551i.clear();
        }

        /* JADX INFO: renamed from: d */
        boolean m149682d(boolean z2, boolean z3, Subscriber subscriber, SimpleQueue simpleQueue) {
            if (this.f171553k) {
                this.f171555m = null;
                simpleQueue.clear();
                return true;
            }
            if (!z2) {
                return false;
            }
            if (((Throwable) this.f171554l.get()) == null) {
                if (!z3) {
                    return false;
                }
                subscriber.onComplete();
                return true;
            }
            Throwable thM150456b = ExceptionHelper.m150456b(this.f171554l);
            this.f171555m = null;
            simpleQueue.clear();
            subscriber.onError(thM150456b);
            return true;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171550h, subscription)) {
                this.f171550h = subscription;
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int iMo149502j = queueSubscription.mo149502j(3);
                    if (iMo149502j == 1) {
                        this.f171557o = iMo149502j;
                        this.f171551i = queueSubscription;
                        this.f171552j = true;
                        this.f171545b.mo149384e(this);
                        return;
                    }
                    if (iMo149502j == 2) {
                        this.f171557o = iMo149502j;
                        this.f171551i = queueSubscription;
                        this.f171545b.mo149384e(this);
                        subscription.request(this.f171547d);
                        return;
                    }
                }
                this.f171551i = new SpscArrayQueue(this.f171547d);
                this.f171545b.mo149384e(this);
                subscription.request(this.f171547d);
            }
        }

        /* JADX INFO: renamed from: i */
        void m149683i(boolean z2) {
            if (z2) {
                int i3 = this.f171556n + 1;
                if (i3 != this.f171548f) {
                    this.f171556n = i3;
                } else {
                    this.f171556n = 0;
                    this.f171550h.request(i3);
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.f171555m == null && this.f171551i.isEmpty();
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* JADX INFO: renamed from: j */
        public int mo149502j(int i3) {
            return ((i3 & 1) == 0 || this.f171557o != 1) ? 0 : 1;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f171552j) {
                return;
            }
            this.f171552j = true;
            m149681c();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f171552j || !ExceptionHelper.m150455a(this.f171554l, th)) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f171552j = true;
                m149681c();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f171552j) {
                return;
            }
            if (this.f171557o != 0 || this.f171551i.offer(obj)) {
                m149681c();
            } else {
                onError(new MissingBackpressureException("Queue is full?!"));
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
            Iterator<T> it = this.f171555m;
            while (it == null) {
                Object objPoll = this.f171551i.poll();
                if (objPoll != null) {
                    it = ((Iterable) this.f171546c.apply(objPoll)).iterator();
                    if (it.hasNext()) {
                        this.f171555m = it;
                        break;
                    }
                    it = null;
                } else {
                    return null;
                }
            }
            Object objM149532d = ObjectHelper.m149532d(it.next(), "The iterator returned a null value");
            if (!it.hasNext()) {
                this.f171555m = null;
            }
            return objM149532d;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this.f171549g, j3);
                m149681c();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    public void mo149380w(Subscriber subscriber) {
        Flowable flowable = this.f171006c;
        if (!(flowable instanceof Callable)) {
            flowable.m149379v(new FlattenIterableSubscriber(subscriber, this.f171543d, this.f171544f));
            return;
        }
        try {
            Object objCall = ((Callable) flowable).call();
            if (objCall == null) {
                EmptySubscription.m150411a(subscriber);
                return;
            }
            try {
                FlowableFromIterable.m149686z(subscriber, ((Iterable) this.f171543d.apply(objCall)).iterator());
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                EmptySubscription.m150412b(th, subscriber);
            }
        } catch (Throwable th2) {
            Exceptions.m149474b(th2);
            EmptySubscription.m150412b(th2, subscriber);
        }
    }
}
