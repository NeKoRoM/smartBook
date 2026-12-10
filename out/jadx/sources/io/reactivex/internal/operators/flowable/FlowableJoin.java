package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.disposables.CompositeDisposable;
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
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes14.dex */
public final class FlowableJoin<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AbstractFlowableWithUpstream<TLeft, R> {

    /* JADX INFO: renamed from: d */
    final Publisher f171703d;

    /* JADX INFO: renamed from: f */
    final Function f171704f;

    /* JADX INFO: renamed from: g */
    final Function f171705g;

    /* JADX INFO: renamed from: h */
    final BiFunction f171706h;

    /* JADX INFO: loaded from: classes6.dex */
    static final class JoinSubscription<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements Subscription, FlowableGroupJoin.JoinSupport {

        /* JADX INFO: renamed from: q */
        static final Integer f171707q = 1;

        /* JADX INFO: renamed from: r */
        static final Integer f171708r = 2;

        /* JADX INFO: renamed from: s */
        static final Integer f171709s = 3;

        /* JADX INFO: renamed from: t */
        static final Integer f171710t = 4;

        /* JADX INFO: renamed from: b */
        final Subscriber f171711b;

        /* JADX INFO: renamed from: j */
        final Function f171718j;

        /* JADX INFO: renamed from: k */
        final Function f171719k;

        /* JADX INFO: renamed from: l */
        final BiFunction f171720l;

        /* JADX INFO: renamed from: n */
        int f171722n;

        /* JADX INFO: renamed from: o */
        int f171723o;

        /* JADX INFO: renamed from: p */
        volatile boolean f171724p;

        /* JADX INFO: renamed from: c */
        final AtomicLong f171712c = new AtomicLong();

        /* JADX INFO: renamed from: f */
        final CompositeDisposable f171714f = new CompositeDisposable();

        /* JADX INFO: renamed from: d */
        final SpscLinkedArrayQueue f171713d = new SpscLinkedArrayQueue(Flowable.m149361a());

        /* JADX INFO: renamed from: g */
        final Map f171715g = new LinkedHashMap();

        /* JADX INFO: renamed from: h */
        final Map f171716h = new LinkedHashMap();

        /* JADX INFO: renamed from: i */
        final AtomicReference f171717i = new AtomicReference();

        /* JADX INFO: renamed from: m */
        final AtomicInteger f171721m = new AtomicInteger(2);

        JoinSubscription(Subscriber subscriber, Function function, Function function2, BiFunction biFunction) {
            this.f171711b = subscriber;
            this.f171718j = function;
            this.f171719k = function2;
            this.f171720l = biFunction;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.JoinSupport
        /* JADX INFO: renamed from: a */
        public void mo149705a(Throwable th) {
            if (ExceptionHelper.m150455a(this.f171717i, th)) {
                m149730g();
            } else {
                RxJavaPlugins.m150538s(th);
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.JoinSupport
        /* JADX INFO: renamed from: b */
        public void mo149706b(Throwable th) {
            if (!ExceptionHelper.m150455a(this.f171717i, th)) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f171721m.decrementAndGet();
                m149730g();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.JoinSupport
        /* JADX INFO: renamed from: c */
        public void mo149707c(boolean z2, Object obj) {
            synchronized (this) {
                try {
                    this.f171713d.m150343p(z2 ? f171707q : f171708r, obj);
                } catch (Throwable th) {
                    throw th;
                }
            }
            m149730g();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f171724p) {
                return;
            }
            this.f171724p = true;
            m149729f();
            if (getAndIncrement() == 0) {
                this.f171713d.clear();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.JoinSupport
        /* JADX INFO: renamed from: d */
        public void mo149708d(boolean z2, FlowableGroupJoin.LeftRightEndSubscriber leftRightEndSubscriber) {
            synchronized (this) {
                try {
                    this.f171713d.m150343p(z2 ? f171709s : f171710t, leftRightEndSubscriber);
                } catch (Throwable th) {
                    throw th;
                }
            }
            m149730g();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.JoinSupport
        /* JADX INFO: renamed from: e */
        public void mo149709e(FlowableGroupJoin.LeftRightSubscriber leftRightSubscriber) {
            this.f171714f.mo149457b(leftRightSubscriber);
            this.f171721m.decrementAndGet();
            m149730g();
        }

        /* JADX INFO: renamed from: f */
        void m149729f() {
            this.f171714f.dispose();
        }

        /* JADX INFO: renamed from: g */
        void m149730g() {
            if (getAndIncrement() != 0) {
                return;
            }
            SpscLinkedArrayQueue spscLinkedArrayQueue = this.f171713d;
            Subscriber subscriber = this.f171711b;
            boolean z2 = true;
            int iAddAndGet = 1;
            while (!this.f171724p) {
                if (((Throwable) this.f171717i.get()) != null) {
                    spscLinkedArrayQueue.clear();
                    m149729f();
                    m149731i(subscriber);
                    return;
                }
                boolean z3 = this.f171721m.get() == 0;
                Integer num = (Integer) spscLinkedArrayQueue.poll();
                boolean z4 = num == null;
                if (z3 && z4) {
                    this.f171715g.clear();
                    this.f171716h.clear();
                    this.f171714f.dispose();
                    subscriber.onComplete();
                    return;
                }
                if (z4) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    Object objPoll = spscLinkedArrayQueue.poll();
                    if (num == f171707q) {
                        int i3 = this.f171722n;
                        this.f171722n = i3 + 1;
                        this.f171715g.put(Integer.valueOf(i3), objPoll);
                        try {
                            Publisher publisher = (Publisher) ObjectHelper.m149532d(this.f171718j.apply(objPoll), "The leftEnd returned a null Publisher");
                            FlowableGroupJoin.LeftRightEndSubscriber leftRightEndSubscriber = new FlowableGroupJoin.LeftRightEndSubscriber(this, z2, i3);
                            this.f171714f.mo149458c(leftRightEndSubscriber);
                            publisher.mo149366f(leftRightEndSubscriber);
                            if (((Throwable) this.f171717i.get()) != null) {
                                spscLinkedArrayQueue.clear();
                                m149729f();
                                m149731i(subscriber);
                                return;
                            }
                            long j3 = this.f171712c.get();
                            Iterator it = this.f171716h.values().iterator();
                            long j4 = 0;
                            while (it.hasNext()) {
                                try {
                                    Object objM149532d = ObjectHelper.m149532d(this.f171720l.apply(objPoll, it.next()), "The resultSelector returned a null value");
                                    if (j4 == j3) {
                                        ExceptionHelper.m150455a(this.f171717i, new MissingBackpressureException("Could not emit value due to lack of requests"));
                                        spscLinkedArrayQueue.clear();
                                        m149729f();
                                        m149731i(subscriber);
                                        return;
                                    }
                                    subscriber.onNext(objM149532d);
                                    j4++;
                                } catch (Throwable th) {
                                    m149732j(th, subscriber, spscLinkedArrayQueue);
                                    return;
                                }
                            }
                            if (j4 != 0) {
                                BackpressureHelper.m150442e(this.f171712c, j4);
                            }
                        } catch (Throwable th2) {
                            m149732j(th2, subscriber, spscLinkedArrayQueue);
                            return;
                        }
                    } else if (num == f171708r) {
                        int i4 = this.f171723o;
                        this.f171723o = i4 + 1;
                        this.f171716h.put(Integer.valueOf(i4), objPoll);
                        try {
                            Publisher publisher2 = (Publisher) ObjectHelper.m149532d(this.f171719k.apply(objPoll), "The rightEnd returned a null Publisher");
                            FlowableGroupJoin.LeftRightEndSubscriber leftRightEndSubscriber2 = new FlowableGroupJoin.LeftRightEndSubscriber(this, false, i4);
                            this.f171714f.mo149458c(leftRightEndSubscriber2);
                            publisher2.mo149366f(leftRightEndSubscriber2);
                            if (((Throwable) this.f171717i.get()) != null) {
                                spscLinkedArrayQueue.clear();
                                m149729f();
                                m149731i(subscriber);
                                return;
                            }
                            long j5 = this.f171712c.get();
                            Iterator it2 = this.f171715g.values().iterator();
                            long j6 = 0;
                            while (it2.hasNext()) {
                                try {
                                    Object objM149532d2 = ObjectHelper.m149532d(this.f171720l.apply(it2.next(), objPoll), "The resultSelector returned a null value");
                                    if (j6 == j5) {
                                        ExceptionHelper.m150455a(this.f171717i, new MissingBackpressureException("Could not emit value due to lack of requests"));
                                        spscLinkedArrayQueue.clear();
                                        m149729f();
                                        m149731i(subscriber);
                                        return;
                                    }
                                    subscriber.onNext(objM149532d2);
                                    j6++;
                                } catch (Throwable th3) {
                                    m149732j(th3, subscriber, spscLinkedArrayQueue);
                                    return;
                                }
                            }
                            if (j6 != 0) {
                                BackpressureHelper.m150442e(this.f171712c, j6);
                            }
                        } catch (Throwable th4) {
                            m149732j(th4, subscriber, spscLinkedArrayQueue);
                            return;
                        }
                    } else if (num == f171709s) {
                        FlowableGroupJoin.LeftRightEndSubscriber leftRightEndSubscriber3 = (FlowableGroupJoin.LeftRightEndSubscriber) objPoll;
                        this.f171715g.remove(Integer.valueOf(leftRightEndSubscriber3.f171648d));
                        this.f171714f.mo149456a(leftRightEndSubscriber3);
                    } else if (num == f171710t) {
                        FlowableGroupJoin.LeftRightEndSubscriber leftRightEndSubscriber4 = (FlowableGroupJoin.LeftRightEndSubscriber) objPoll;
                        this.f171716h.remove(Integer.valueOf(leftRightEndSubscriber4.f171648d));
                        this.f171714f.mo149456a(leftRightEndSubscriber4);
                    }
                    z2 = true;
                }
            }
            spscLinkedArrayQueue.clear();
        }

        /* JADX INFO: renamed from: i */
        void m149731i(Subscriber subscriber) {
            Throwable thM150456b = ExceptionHelper.m150456b(this.f171717i);
            this.f171715g.clear();
            this.f171716h.clear();
            subscriber.onError(thM150456b);
        }

        /* JADX INFO: renamed from: j */
        void m149732j(Throwable th, Subscriber subscriber, SimpleQueue simpleQueue) {
            Exceptions.m149474b(th);
            ExceptionHelper.m150455a(this.f171717i, th);
            simpleQueue.clear();
            m149729f();
            m149731i(subscriber);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this.f171712c, j3);
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        JoinSubscription joinSubscription = new JoinSubscription(subscriber, this.f171704f, this.f171705g, this.f171706h);
        subscriber.mo149384e(joinSubscription);
        FlowableGroupJoin.LeftRightSubscriber leftRightSubscriber = new FlowableGroupJoin.LeftRightSubscriber(joinSubscription, true);
        joinSubscription.f171714f.mo149458c(leftRightSubscriber);
        FlowableGroupJoin.LeftRightSubscriber leftRightSubscriber2 = new FlowableGroupJoin.LeftRightSubscriber(joinSubscription, false);
        joinSubscription.f171714f.mo149458c(leftRightSubscriber2);
        this.f171006c.m149379v(leftRightSubscriber);
        this.f171703d.mo149366f(leftRightSubscriber2);
    }
}
