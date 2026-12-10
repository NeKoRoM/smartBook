package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.BiPredicate;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes14.dex */
public final class FlowableSequenceEqual<T> extends Flowable<Boolean> {

    /* JADX INFO: renamed from: c */
    final Publisher f172100c;

    /* JADX INFO: renamed from: d */
    final Publisher f172101d;

    /* JADX INFO: renamed from: f */
    final BiPredicate f172102f;

    /* JADX INFO: renamed from: g */
    final int f172103g;

    /* JADX INFO: loaded from: classes3.dex */
    static final class EqualCoordinator<T> extends DeferredScalarSubscription<Boolean> implements EqualCoordinatorHelper {

        /* JADX INFO: renamed from: d */
        final BiPredicate f172104d;

        /* JADX INFO: renamed from: f */
        final EqualSubscriber f172105f;

        /* JADX INFO: renamed from: g */
        final EqualSubscriber f172106g;

        /* JADX INFO: renamed from: h */
        final AtomicThrowable f172107h;

        /* JADX INFO: renamed from: i */
        final AtomicInteger f172108i;

        /* JADX INFO: renamed from: j */
        Object f172109j;

        /* JADX INFO: renamed from: k */
        Object f172110k;

        EqualCoordinator(Subscriber subscriber, int i3, BiPredicate biPredicate) {
            super(subscriber);
            this.f172104d = biPredicate;
            this.f172108i = new AtomicInteger();
            this.f172105f = new EqualSubscriber(this, i3);
            this.f172106g = new EqualSubscriber(this, i3);
            this.f172107h = new AtomicThrowable();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSequenceEqual.EqualCoordinatorHelper
        /* JADX INFO: renamed from: b */
        public void mo149829b(Throwable th) {
            if (this.f172107h.m150436a(th)) {
                mo149830c();
            } else {
                RxJavaPlugins.m150538s(th);
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSequenceEqual.EqualCoordinatorHelper
        /* JADX INFO: renamed from: c */
        public void mo149830c() {
            if (this.f172108i.getAndIncrement() != 0) {
                return;
            }
            int iAddAndGet = 1;
            do {
                SimpleQueue simpleQueue = this.f172105f.f172115g;
                SimpleQueue simpleQueue2 = this.f172106g.f172115g;
                if (simpleQueue != null && simpleQueue2 != null) {
                    while (true) {
                        if (m150409i()) {
                            this.f172105f.m149834b();
                            this.f172106g.m149834b();
                            return;
                        }
                        if (this.f172107h.get() != null) {
                            m149831p();
                            this.f175019b.onError(this.f172107h.m150437b());
                            return;
                        }
                        boolean z2 = this.f172105f.f172116h;
                        Object objPoll = this.f172109j;
                        if (objPoll == null) {
                            try {
                                objPoll = simpleQueue.poll();
                                this.f172109j = objPoll;
                            } catch (Throwable th) {
                                Exceptions.m149474b(th);
                                m149831p();
                                this.f172107h.m150436a(th);
                                this.f175019b.onError(this.f172107h.m150437b());
                                return;
                            }
                        }
                        boolean z3 = objPoll == null;
                        boolean z4 = this.f172106g.f172116h;
                        Object objPoll2 = this.f172110k;
                        if (objPoll2 == null) {
                            try {
                                objPoll2 = simpleQueue2.poll();
                                this.f172110k = objPoll2;
                            } catch (Throwable th2) {
                                Exceptions.m149474b(th2);
                                m149831p();
                                this.f172107h.m150436a(th2);
                                this.f175019b.onError(this.f172107h.m150437b());
                                return;
                            }
                        }
                        boolean z5 = objPoll2 == null;
                        if (z2 && z4 && z3 && z5) {
                            m150408d(Boolean.TRUE);
                            return;
                        }
                        if (z2 && z4 && z3 != z5) {
                            m149831p();
                            m150408d(Boolean.FALSE);
                            return;
                        }
                        if (z3 || z5) {
                            break;
                        }
                        try {
                            if (!this.f172104d.mo149476a(objPoll, objPoll2)) {
                                m149831p();
                                m150408d(Boolean.FALSE);
                                return;
                            } else {
                                this.f172109j = null;
                                this.f172110k = null;
                                this.f172105f.m149835c();
                                this.f172106g.m149835c();
                            }
                        } catch (Throwable th3) {
                            Exceptions.m149474b(th3);
                            m149831p();
                            this.f172107h.m150436a(th3);
                            this.f175019b.onError(this.f172107h.m150437b());
                            return;
                        }
                    }
                } else if (m150409i()) {
                    this.f172105f.m149834b();
                    this.f172106g.m149834b();
                    return;
                } else if (this.f172107h.get() != null) {
                    m149831p();
                    this.f175019b.onError(this.f172107h.m150437b());
                    return;
                }
                iAddAndGet = this.f172108i.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
        public void cancel() {
            super.cancel();
            this.f172105f.m149833a();
            this.f172106g.m149833a();
            if (this.f172108i.getAndIncrement() == 0) {
                this.f172105f.m149834b();
                this.f172106g.m149834b();
            }
        }

        /* JADX INFO: renamed from: p */
        void m149831p() {
            this.f172105f.m149833a();
            this.f172105f.m149834b();
            this.f172106g.m149833a();
            this.f172106g.m149834b();
        }

        /* JADX INFO: renamed from: q */
        void m149832q(Publisher publisher, Publisher publisher2) {
            publisher.mo149366f(this.f172105f);
            publisher2.mo149366f(this.f172106g);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    interface EqualCoordinatorHelper {
        /* JADX INFO: renamed from: b */
        void mo149829b(Throwable th);

        /* JADX INFO: renamed from: c */
        void mo149830c();
    }

    /* JADX INFO: loaded from: classes7.dex */
    static final class EqualSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T> {

        /* JADX INFO: renamed from: b */
        final EqualCoordinatorHelper f172111b;

        /* JADX INFO: renamed from: c */
        final int f172112c;

        /* JADX INFO: renamed from: d */
        final int f172113d;

        /* JADX INFO: renamed from: f */
        long f172114f;

        /* JADX INFO: renamed from: g */
        volatile SimpleQueue f172115g;

        /* JADX INFO: renamed from: h */
        volatile boolean f172116h;

        /* JADX INFO: renamed from: i */
        int f172117i;

        EqualSubscriber(EqualCoordinatorHelper equalCoordinatorHelper, int i3) {
            this.f172111b = equalCoordinatorHelper;
            this.f172113d = i3 - (i3 >> 2);
            this.f172112c = i3;
        }

        /* JADX INFO: renamed from: a */
        public void m149833a() {
            SubscriptionHelper.m150419a(this);
        }

        /* JADX INFO: renamed from: b */
        void m149834b() {
            SimpleQueue simpleQueue = this.f172115g;
            if (simpleQueue != null) {
                simpleQueue.clear();
            }
        }

        /* JADX INFO: renamed from: c */
        public void m149835c() {
            if (this.f172117i != 1) {
                long j3 = this.f172114f + 1;
                if (j3 < this.f172113d) {
                    this.f172114f = j3;
                } else {
                    this.f172114f = 0L;
                    get().request(j3);
                }
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150424g(this, subscription)) {
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int iMo149502j = queueSubscription.mo149502j(3);
                    if (iMo149502j == 1) {
                        this.f172117i = iMo149502j;
                        this.f172115g = queueSubscription;
                        this.f172116h = true;
                        this.f172111b.mo149830c();
                        return;
                    }
                    if (iMo149502j == 2) {
                        this.f172117i = iMo149502j;
                        this.f172115g = queueSubscription;
                        subscription.request(this.f172112c);
                        return;
                    }
                }
                this.f172115g = new SpscArrayQueue(this.f172112c);
                subscription.request(this.f172112c);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f172116h = true;
            this.f172111b.mo149830c();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f172111b.mo149829b(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f172117i != 0 || this.f172115g.offer(obj)) {
                this.f172111b.mo149830c();
            } else {
                onError(new MissingBackpressureException());
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    public void mo149380w(Subscriber subscriber) {
        EqualCoordinator equalCoordinator = new EqualCoordinator(subscriber, this.f172103g, this.f172102f);
        subscriber.mo149384e(equalCoordinator);
        equalCoordinator.m149832q(this.f172100c, this.f172101d);
    }
}
