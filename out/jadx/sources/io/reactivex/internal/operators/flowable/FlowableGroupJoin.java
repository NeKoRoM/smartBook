package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.processors.UnicastProcessor;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableGroupJoin<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AbstractFlowableWithUpstream<TLeft, R> {

    /* JADX INFO: renamed from: d */
    final Publisher f171624d;

    /* JADX INFO: renamed from: f */
    final Function f171625f;

    /* JADX INFO: renamed from: g */
    final Function f171626g;

    /* JADX INFO: renamed from: h */
    final BiFunction f171627h;

    /* JADX INFO: loaded from: classes13.dex */
    static final class GroupJoinSubscription<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements Subscription, JoinSupport {

        /* JADX INFO: renamed from: q */
        static final Integer f171628q = 1;

        /* JADX INFO: renamed from: r */
        static final Integer f171629r = 2;

        /* JADX INFO: renamed from: s */
        static final Integer f171630s = 3;

        /* JADX INFO: renamed from: t */
        static final Integer f171631t = 4;

        /* JADX INFO: renamed from: b */
        final Subscriber f171632b;

        /* JADX INFO: renamed from: j */
        final Function f171639j;

        /* JADX INFO: renamed from: k */
        final Function f171640k;

        /* JADX INFO: renamed from: l */
        final BiFunction f171641l;

        /* JADX INFO: renamed from: n */
        int f171643n;

        /* JADX INFO: renamed from: o */
        int f171644o;

        /* JADX INFO: renamed from: p */
        volatile boolean f171645p;

        /* JADX INFO: renamed from: c */
        final AtomicLong f171633c = new AtomicLong();

        /* JADX INFO: renamed from: f */
        final CompositeDisposable f171635f = new CompositeDisposable();

        /* JADX INFO: renamed from: d */
        final SpscLinkedArrayQueue f171634d = new SpscLinkedArrayQueue(Flowable.m149361a());

        /* JADX INFO: renamed from: g */
        final Map f171636g = new LinkedHashMap();

        /* JADX INFO: renamed from: h */
        final Map f171637h = new LinkedHashMap();

        /* JADX INFO: renamed from: i */
        final AtomicReference f171638i = new AtomicReference();

        /* JADX INFO: renamed from: m */
        final AtomicInteger f171642m = new AtomicInteger(2);

        GroupJoinSubscription(Subscriber subscriber, Function function, Function function2, BiFunction biFunction) {
            this.f171632b = subscriber;
            this.f171639j = function;
            this.f171640k = function2;
            this.f171641l = biFunction;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.JoinSupport
        /* JADX INFO: renamed from: a */
        public void mo149705a(Throwable th) {
            if (ExceptionHelper.m150455a(this.f171638i, th)) {
                m149711g();
            } else {
                RxJavaPlugins.m150538s(th);
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.JoinSupport
        /* JADX INFO: renamed from: b */
        public void mo149706b(Throwable th) {
            if (!ExceptionHelper.m150455a(this.f171638i, th)) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f171642m.decrementAndGet();
                m149711g();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.JoinSupport
        /* JADX INFO: renamed from: c */
        public void mo149707c(boolean z2, Object obj) {
            synchronized (this) {
                try {
                    this.f171634d.m150343p(z2 ? f171628q : f171629r, obj);
                } catch (Throwable th) {
                    throw th;
                }
            }
            m149711g();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f171645p) {
                return;
            }
            this.f171645p = true;
            m149710f();
            if (getAndIncrement() == 0) {
                this.f171634d.clear();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.JoinSupport
        /* JADX INFO: renamed from: d */
        public void mo149708d(boolean z2, LeftRightEndSubscriber leftRightEndSubscriber) {
            synchronized (this) {
                try {
                    this.f171634d.m150343p(z2 ? f171630s : f171631t, leftRightEndSubscriber);
                } catch (Throwable th) {
                    throw th;
                }
            }
            m149711g();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.JoinSupport
        /* JADX INFO: renamed from: e */
        public void mo149709e(LeftRightSubscriber leftRightSubscriber) {
            this.f171635f.mo149457b(leftRightSubscriber);
            this.f171642m.decrementAndGet();
            m149711g();
        }

        /* JADX INFO: renamed from: f */
        void m149710f() {
            this.f171635f.dispose();
        }

        /* JADX INFO: renamed from: g */
        void m149711g() {
            if (getAndIncrement() != 0) {
                return;
            }
            SpscLinkedArrayQueue spscLinkedArrayQueue = this.f171634d;
            Subscriber subscriber = this.f171632b;
            int iAddAndGet = 1;
            while (!this.f171645p) {
                if (((Throwable) this.f171638i.get()) != null) {
                    spscLinkedArrayQueue.clear();
                    m149710f();
                    m149712i(subscriber);
                    return;
                }
                boolean z2 = this.f171642m.get() == 0;
                Integer num = (Integer) spscLinkedArrayQueue.poll();
                boolean z3 = num == null;
                if (z2 && z3) {
                    Iterator it = this.f171636g.values().iterator();
                    while (it.hasNext()) {
                        ((UnicastProcessor) it.next()).onComplete();
                    }
                    this.f171636g.clear();
                    this.f171637h.clear();
                    this.f171635f.dispose();
                    subscriber.onComplete();
                    return;
                }
                if (z3) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    Object objPoll = spscLinkedArrayQueue.poll();
                    if (num == f171628q) {
                        UnicastProcessor unicastProcessorM150580B = UnicastProcessor.m150580B();
                        int i3 = this.f171643n;
                        this.f171643n = i3 + 1;
                        this.f171636g.put(Integer.valueOf(i3), unicastProcessorM150580B);
                        try {
                            Publisher publisher = (Publisher) ObjectHelper.m149532d(this.f171639j.apply(objPoll), "The leftEnd returned a null Publisher");
                            LeftRightEndSubscriber leftRightEndSubscriber = new LeftRightEndSubscriber(this, true, i3);
                            this.f171635f.mo149458c(leftRightEndSubscriber);
                            publisher.mo149366f(leftRightEndSubscriber);
                            if (((Throwable) this.f171638i.get()) != null) {
                                spscLinkedArrayQueue.clear();
                                m149710f();
                                m149712i(subscriber);
                                return;
                            }
                            try {
                                Object objM149532d = ObjectHelper.m149532d(this.f171641l.apply(objPoll, unicastProcessorM150580B), "The resultSelector returned a null value");
                                if (this.f171633c.get() == 0) {
                                    m149713j(new MissingBackpressureException("Could not emit value due to lack of requests"), subscriber, spscLinkedArrayQueue);
                                    return;
                                }
                                subscriber.onNext(objM149532d);
                                BackpressureHelper.m150442e(this.f171633c, 1L);
                                Iterator it2 = this.f171637h.values().iterator();
                                while (it2.hasNext()) {
                                    unicastProcessorM150580B.onNext(it2.next());
                                }
                            } catch (Throwable th) {
                                m149713j(th, subscriber, spscLinkedArrayQueue);
                                return;
                            }
                        } catch (Throwable th2) {
                            m149713j(th2, subscriber, spscLinkedArrayQueue);
                            return;
                        }
                    } else if (num == f171629r) {
                        int i4 = this.f171644o;
                        this.f171644o = i4 + 1;
                        this.f171637h.put(Integer.valueOf(i4), objPoll);
                        try {
                            Publisher publisher2 = (Publisher) ObjectHelper.m149532d(this.f171640k.apply(objPoll), "The rightEnd returned a null Publisher");
                            LeftRightEndSubscriber leftRightEndSubscriber2 = new LeftRightEndSubscriber(this, false, i4);
                            this.f171635f.mo149458c(leftRightEndSubscriber2);
                            publisher2.mo149366f(leftRightEndSubscriber2);
                            if (((Throwable) this.f171638i.get()) != null) {
                                spscLinkedArrayQueue.clear();
                                m149710f();
                                m149712i(subscriber);
                                return;
                            } else {
                                Iterator it3 = this.f171636g.values().iterator();
                                while (it3.hasNext()) {
                                    ((UnicastProcessor) it3.next()).onNext(objPoll);
                                }
                            }
                        } catch (Throwable th3) {
                            m149713j(th3, subscriber, spscLinkedArrayQueue);
                            return;
                        }
                    } else if (num == f171630s) {
                        LeftRightEndSubscriber leftRightEndSubscriber3 = (LeftRightEndSubscriber) objPoll;
                        UnicastProcessor unicastProcessor = (UnicastProcessor) this.f171636g.remove(Integer.valueOf(leftRightEndSubscriber3.f171648d));
                        this.f171635f.mo149456a(leftRightEndSubscriber3);
                        if (unicastProcessor != null) {
                            unicastProcessor.onComplete();
                        }
                    } else if (num == f171631t) {
                        LeftRightEndSubscriber leftRightEndSubscriber4 = (LeftRightEndSubscriber) objPoll;
                        this.f171637h.remove(Integer.valueOf(leftRightEndSubscriber4.f171648d));
                        this.f171635f.mo149456a(leftRightEndSubscriber4);
                    }
                }
            }
            spscLinkedArrayQueue.clear();
        }

        /* JADX INFO: renamed from: i */
        void m149712i(Subscriber subscriber) {
            Throwable thM150456b = ExceptionHelper.m150456b(this.f171638i);
            Iterator it = this.f171636g.values().iterator();
            while (it.hasNext()) {
                ((UnicastProcessor) it.next()).onError(thM150456b);
            }
            this.f171636g.clear();
            this.f171637h.clear();
            subscriber.onError(thM150456b);
        }

        /* JADX INFO: renamed from: j */
        void m149713j(Throwable th, Subscriber subscriber, SimpleQueue simpleQueue) {
            Exceptions.m149474b(th);
            ExceptionHelper.m150455a(this.f171638i, th);
            simpleQueue.clear();
            m149710f();
            m149712i(subscriber);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this.f171633c, j3);
            }
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    interface JoinSupport {
        /* JADX INFO: renamed from: a */
        void mo149705a(Throwable th);

        /* JADX INFO: renamed from: b */
        void mo149706b(Throwable th);

        /* JADX INFO: renamed from: c */
        void mo149707c(boolean z2, Object obj);

        /* JADX INFO: renamed from: d */
        void mo149708d(boolean z2, LeftRightEndSubscriber leftRightEndSubscriber);

        /* JADX INFO: renamed from: e */
        void mo149709e(LeftRightSubscriber leftRightSubscriber);
    }

    /* JADX INFO: loaded from: classes.dex */
    static final class LeftRightEndSubscriber extends AtomicReference<Subscription> implements FlowableSubscriber<Object>, Disposable {

        /* JADX INFO: renamed from: b */
        final JoinSupport f171646b;

        /* JADX INFO: renamed from: c */
        final boolean f171647c;

        /* JADX INFO: renamed from: d */
        final int f171648d;

        LeftRightEndSubscriber(JoinSupport joinSupport, boolean z2, int i3) {
            this.f171646b = joinSupport;
            this.f171647c = z2;
            this.f171648d = i3;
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
            this.f171646b.mo149708d(this.f171647c, this);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f171646b.mo149705a(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (SubscriptionHelper.m150419a(this)) {
                this.f171646b.mo149708d(this.f171647c, this);
            }
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class LeftRightSubscriber extends AtomicReference<Subscription> implements FlowableSubscriber<Object>, Disposable {

        /* JADX INFO: renamed from: b */
        final JoinSupport f171649b;

        /* JADX INFO: renamed from: c */
        final boolean f171650c;

        LeftRightSubscriber(JoinSupport joinSupport, boolean z2) {
            this.f171649b = joinSupport;
            this.f171650c = z2;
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
            this.f171649b.mo149709e(this);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f171649b.mo149706b(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f171649b.mo149707c(this.f171650c, obj);
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        GroupJoinSubscription groupJoinSubscription = new GroupJoinSubscription(subscriber, this.f171625f, this.f171626g, this.f171627h);
        subscriber.mo149384e(groupJoinSubscription);
        LeftRightSubscriber leftRightSubscriber = new LeftRightSubscriber(groupJoinSubscription, true);
        groupJoinSubscription.f171635f.mo149458c(leftRightSubscriber);
        LeftRightSubscriber leftRightSubscriber2 = new LeftRightSubscriber(groupJoinSubscription, false);
        groupJoinSubscription.f171635f.mo149458c(leftRightSubscriber2);
        this.f171006c.m149379v(leftRightSubscriber);
        this.f171624d.mo149366f(leftRightSubscriber2);
    }
}
