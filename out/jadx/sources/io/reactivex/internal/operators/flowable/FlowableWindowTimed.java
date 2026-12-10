package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscribers.QueueDrainSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.processors.UnicastProcessor;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableWindowTimed<T> extends AbstractFlowableWithUpstream<T, Flowable<T>> {

    /* JADX INFO: renamed from: d */
    final long f172464d;

    /* JADX INFO: renamed from: f */
    final long f172465f;

    /* JADX INFO: renamed from: g */
    final TimeUnit f172466g;

    /* JADX INFO: renamed from: h */
    final Scheduler f172467h;

    /* JADX INFO: renamed from: i */
    final long f172468i;

    /* JADX INFO: renamed from: j */
    final int f172469j;

    /* JADX INFO: renamed from: k */
    final boolean f172470k;

    /* JADX INFO: loaded from: classes13.dex */
    static final class WindowExactBoundedSubscriber<T> extends QueueDrainSubscriber<T, Object, Flowable<T>> implements Subscription {

        /* JADX INFO: renamed from: j */
        final long f172471j;

        /* JADX INFO: renamed from: k */
        final TimeUnit f172472k;

        /* JADX INFO: renamed from: l */
        final Scheduler f172473l;

        /* JADX INFO: renamed from: m */
        final int f172474m;

        /* JADX INFO: renamed from: n */
        final boolean f172475n;

        /* JADX INFO: renamed from: o */
        final long f172476o;

        /* JADX INFO: renamed from: p */
        final Scheduler.Worker f172477p;

        /* JADX INFO: renamed from: q */
        long f172478q;

        /* JADX INFO: renamed from: r */
        long f172479r;

        /* JADX INFO: renamed from: s */
        Subscription f172480s;

        /* JADX INFO: renamed from: t */
        UnicastProcessor f172481t;

        /* JADX INFO: renamed from: u */
        volatile boolean f172482u;

        /* JADX INFO: renamed from: v */
        final SequentialDisposable f172483v;

        /* JADX INFO: loaded from: classes6.dex */
        static final class ConsumerIndexHolder implements Runnable {

            /* JADX INFO: renamed from: b */
            final long f172484b;

            /* JADX INFO: renamed from: c */
            final WindowExactBoundedSubscriber f172485c;

            ConsumerIndexHolder(long j3, WindowExactBoundedSubscriber windowExactBoundedSubscriber) {
                this.f172484b = j3;
                this.f172485c = windowExactBoundedSubscriber;
            }

            @Override // java.lang.Runnable
            public void run() {
                WindowExactBoundedSubscriber windowExactBoundedSubscriber = this.f172485c;
                if (((QueueDrainSubscriber) windowExactBoundedSubscriber).f175000g) {
                    windowExactBoundedSubscriber.f172482u = true;
                } else {
                    ((QueueDrainSubscriber) windowExactBoundedSubscriber).f174999f.offer(this);
                }
                if (windowExactBoundedSubscriber.m150401i()) {
                    windowExactBoundedSubscriber.m149876r();
                }
            }
        }

        WindowExactBoundedSubscriber(Subscriber subscriber, long j3, TimeUnit timeUnit, Scheduler scheduler, int i3, long j4, boolean z2) {
            super(subscriber, new MpscLinkedQueue());
            this.f172483v = new SequentialDisposable();
            this.f172471j = j3;
            this.f172472k = timeUnit;
            this.f172473l = scheduler;
            this.f172474m = i3;
            this.f172476o = j4;
            this.f172475n = z2;
            if (z2) {
                this.f172477p = scheduler.mo149430c();
            } else {
                this.f172477p = null;
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f175000g = true;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            Disposable disposableMo149434h;
            if (SubscriptionHelper.m150427k(this.f172480s, subscription)) {
                this.f172480s = subscription;
                Subscriber subscriber = this.f174998d;
                subscriber.mo149384e(this);
                if (this.f175000g) {
                    return;
                }
                UnicastProcessor unicastProcessorM150581C = UnicastProcessor.m150581C(this.f172474m);
                this.f172481t = unicastProcessorM150581C;
                long jMo150400g = mo150400g();
                if (jMo150400g == 0) {
                    this.f175000g = true;
                    subscription.cancel();
                    subscriber.onError(new MissingBackpressureException("Could not deliver initial window due to lack of requests."));
                    return;
                }
                subscriber.onNext(unicastProcessorM150581C);
                if (jMo150400g != Long.MAX_VALUE) {
                    mo150396a(1L);
                }
                ConsumerIndexHolder consumerIndexHolder = new ConsumerIndexHolder(this.f172479r, this);
                if (this.f172475n) {
                    Scheduler.Worker worker = this.f172477p;
                    long j3 = this.f172471j;
                    disposableMo149434h = worker.mo149439e(consumerIndexHolder, j3, j3, this.f172472k);
                } else {
                    Scheduler scheduler = this.f172473l;
                    long j4 = this.f172471j;
                    disposableMo149434h = scheduler.mo149434h(consumerIndexHolder, j4, j4, this.f172472k);
                }
                if (this.f172483v.m149505a(disposableMo149434h)) {
                    subscription.request(Long.MAX_VALUE);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f175001h = true;
            if (m150401i()) {
                m149876r();
            }
            this.f174998d.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f175002i = th;
            this.f175001h = true;
            if (m150401i()) {
                m149876r();
            }
            this.f174998d.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f172482u) {
                return;
            }
            if (m150402j()) {
                UnicastProcessor unicastProcessor = this.f172481t;
                unicastProcessor.onNext(obj);
                long j3 = this.f172478q + 1;
                if (j3 >= this.f172476o) {
                    this.f172479r++;
                    this.f172478q = 0L;
                    unicastProcessor.onComplete();
                    long jMo150400g = mo150400g();
                    if (jMo150400g == 0) {
                        this.f172481t = null;
                        this.f172480s.cancel();
                        this.f174998d.onError(new MissingBackpressureException("Could not deliver window due to lack of requests"));
                        m149875q();
                        return;
                    }
                    UnicastProcessor unicastProcessorM150581C = UnicastProcessor.m150581C(this.f172474m);
                    this.f172481t = unicastProcessorM150581C;
                    this.f174998d.onNext(unicastProcessorM150581C);
                    if (jMo150400g != Long.MAX_VALUE) {
                        mo150396a(1L);
                    }
                    if (this.f172475n) {
                        this.f172483v.get().dispose();
                        Scheduler.Worker worker = this.f172477p;
                        ConsumerIndexHolder consumerIndexHolder = new ConsumerIndexHolder(this.f172479r, this);
                        long j4 = this.f172471j;
                        this.f172483v.m149505a(worker.mo149439e(consumerIndexHolder, j4, j4, this.f172472k));
                    }
                } else {
                    this.f172478q = j3;
                }
                if (mo150397b(-1) == 0) {
                    return;
                }
            } else {
                this.f174999f.offer(NotificationLite.m150481p(obj));
                if (!m150401i()) {
                    return;
                }
            }
            m149876r();
        }

        /* JADX INFO: renamed from: q */
        public void m149875q() {
            this.f172483v.dispose();
            Scheduler.Worker worker = this.f172477p;
            if (worker != null) {
                worker.dispose();
            }
        }

        /* JADX INFO: renamed from: r */
        void m149876r() {
            SimplePlainQueue simplePlainQueue = this.f174999f;
            Subscriber subscriber = this.f174998d;
            UnicastProcessor unicastProcessorM150581C = this.f172481t;
            int iMo150397b = 1;
            while (!this.f172482u) {
                boolean z2 = this.f175001h;
                Object objPoll = simplePlainQueue.poll();
                boolean z3 = objPoll == null;
                boolean z4 = objPoll instanceof ConsumerIndexHolder;
                if (z2 && (z3 || z4)) {
                    this.f172481t = null;
                    simplePlainQueue.clear();
                    Throwable th = this.f175002i;
                    if (th != null) {
                        unicastProcessorM150581C.onError(th);
                    } else {
                        unicastProcessorM150581C.onComplete();
                    }
                    m149875q();
                    return;
                }
                if (z3) {
                    iMo150397b = mo150397b(-iMo150397b);
                    if (iMo150397b == 0) {
                        return;
                    }
                } else {
                    int i3 = iMo150397b;
                    if (z4) {
                        ConsumerIndexHolder consumerIndexHolder = (ConsumerIndexHolder) objPoll;
                        if (!this.f172475n || this.f172479r == consumerIndexHolder.f172484b) {
                            unicastProcessorM150581C.onComplete();
                            this.f172478q = 0L;
                            unicastProcessorM150581C = UnicastProcessor.m150581C(this.f172474m);
                            this.f172481t = unicastProcessorM150581C;
                            long jMo150400g = mo150400g();
                            if (jMo150400g == 0) {
                                this.f172481t = null;
                                this.f174999f.clear();
                                this.f172480s.cancel();
                                subscriber.onError(new MissingBackpressureException("Could not deliver first window due to lack of requests."));
                                m149875q();
                                return;
                            }
                            subscriber.onNext(unicastProcessorM150581C);
                            if (jMo150400g != Long.MAX_VALUE) {
                                mo150396a(1L);
                            }
                        }
                    } else {
                        unicastProcessorM150581C.onNext(NotificationLite.m150478k(objPoll));
                        long j3 = this.f172478q + 1;
                        if (j3 >= this.f172476o) {
                            this.f172479r++;
                            this.f172478q = 0L;
                            unicastProcessorM150581C.onComplete();
                            long jMo150400g2 = mo150400g();
                            if (jMo150400g2 == 0) {
                                this.f172481t = null;
                                this.f172480s.cancel();
                                this.f174998d.onError(new MissingBackpressureException("Could not deliver window due to lack of requests"));
                                m149875q();
                                return;
                            }
                            unicastProcessorM150581C = UnicastProcessor.m150581C(this.f172474m);
                            this.f172481t = unicastProcessorM150581C;
                            this.f174998d.onNext(unicastProcessorM150581C);
                            if (jMo150400g2 != Long.MAX_VALUE) {
                                mo150396a(1L);
                            }
                            if (this.f172475n) {
                                this.f172483v.get().dispose();
                                Scheduler.Worker worker = this.f172477p;
                                ConsumerIndexHolder consumerIndexHolder2 = new ConsumerIndexHolder(this.f172479r, this);
                                long j4 = this.f172471j;
                                this.f172483v.m149505a(worker.mo149439e(consumerIndexHolder2, j4, j4, this.f172472k));
                            }
                        } else {
                            this.f172478q = j3;
                        }
                    }
                    iMo150397b = i3;
                }
            }
            this.f172480s.cancel();
            simplePlainQueue.clear();
            m149875q();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            m150405m(j3);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static final class WindowExactUnboundedSubscriber<T> extends QueueDrainSubscriber<T, Object, Flowable<T>> implements FlowableSubscriber<T>, Subscription, Runnable {

        /* JADX INFO: renamed from: r */
        static final Object f172486r = new Object();

        /* JADX INFO: renamed from: j */
        final long f172487j;

        /* JADX INFO: renamed from: k */
        final TimeUnit f172488k;

        /* JADX INFO: renamed from: l */
        final Scheduler f172489l;

        /* JADX INFO: renamed from: m */
        final int f172490m;

        /* JADX INFO: renamed from: n */
        Subscription f172491n;

        /* JADX INFO: renamed from: o */
        UnicastProcessor f172492o;

        /* JADX INFO: renamed from: p */
        final SequentialDisposable f172493p;

        /* JADX INFO: renamed from: q */
        volatile boolean f172494q;

        WindowExactUnboundedSubscriber(Subscriber subscriber, long j3, TimeUnit timeUnit, Scheduler scheduler, int i3) {
            super(subscriber, new MpscLinkedQueue());
            this.f172493p = new SequentialDisposable();
            this.f172487j = j3;
            this.f172488k = timeUnit;
            this.f172489l = scheduler;
            this.f172490m = i3;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f175000g = true;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f172491n, subscription)) {
                this.f172491n = subscription;
                this.f172492o = UnicastProcessor.m150581C(this.f172490m);
                Subscriber subscriber = this.f174998d;
                subscriber.mo149384e(this);
                long jMo150400g = mo150400g();
                if (jMo150400g == 0) {
                    this.f175000g = true;
                    subscription.cancel();
                    subscriber.onError(new MissingBackpressureException("Could not deliver first window due to lack of requests."));
                    return;
                }
                subscriber.onNext(this.f172492o);
                if (jMo150400g != Long.MAX_VALUE) {
                    mo150396a(1L);
                }
                if (this.f175000g) {
                    return;
                }
                SequentialDisposable sequentialDisposable = this.f172493p;
                Scheduler scheduler = this.f172489l;
                long j3 = this.f172487j;
                if (sequentialDisposable.m149505a(scheduler.mo149434h(this, j3, j3, this.f172488k))) {
                    subscription.request(Long.MAX_VALUE);
                }
            }
        }

        /* JADX INFO: renamed from: o */
        void m149877o() {
            SimplePlainQueue simplePlainQueue = this.f174999f;
            Subscriber subscriber = this.f174998d;
            UnicastProcessor unicastProcessorM150581C = this.f172492o;
            int iMo150397b = 1;
            while (true) {
                boolean z2 = this.f172494q;
                boolean z3 = this.f175001h;
                Object objPoll = simplePlainQueue.poll();
                if (z3 && (objPoll == null || objPoll == f172486r)) {
                    break;
                }
                if (objPoll == null) {
                    iMo150397b = mo150397b(-iMo150397b);
                    if (iMo150397b == 0) {
                        return;
                    }
                } else if (objPoll == f172486r) {
                    unicastProcessorM150581C.onComplete();
                    if (z2) {
                        this.f172491n.cancel();
                    } else {
                        unicastProcessorM150581C = UnicastProcessor.m150581C(this.f172490m);
                        this.f172492o = unicastProcessorM150581C;
                        long jMo150400g = mo150400g();
                        if (jMo150400g == 0) {
                            this.f172492o = null;
                            this.f174999f.clear();
                            this.f172491n.cancel();
                            subscriber.onError(new MissingBackpressureException("Could not deliver first window due to lack of requests."));
                            this.f172493p.dispose();
                            return;
                        }
                        subscriber.onNext(unicastProcessorM150581C);
                        if (jMo150400g != Long.MAX_VALUE) {
                            mo150396a(1L);
                        }
                    }
                } else {
                    unicastProcessorM150581C.onNext(NotificationLite.m150478k(objPoll));
                }
            }
            this.f172492o = null;
            simplePlainQueue.clear();
            Throwable th = this.f175002i;
            if (th != null) {
                unicastProcessorM150581C.onError(th);
            } else {
                unicastProcessorM150581C.onComplete();
            }
            this.f172493p.dispose();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f175001h = true;
            if (m150401i()) {
                m149877o();
            }
            this.f174998d.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f175002i = th;
            this.f175001h = true;
            if (m150401i()) {
                m149877o();
            }
            this.f174998d.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f172494q) {
                return;
            }
            if (m150402j()) {
                this.f172492o.onNext(obj);
                if (mo150397b(-1) == 0) {
                    return;
                }
            } else {
                this.f174999f.offer(NotificationLite.m150481p(obj));
                if (!m150401i()) {
                    return;
                }
            }
            m149877o();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            m150405m(j3);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f175000g) {
                this.f172494q = true;
            }
            this.f174999f.offer(f172486r);
            if (m150401i()) {
                m149877o();
            }
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class WindowSkipSubscriber<T> extends QueueDrainSubscriber<T, Object, Flowable<T>> implements Subscription, Runnable {

        /* JADX INFO: renamed from: j */
        final long f172495j;

        /* JADX INFO: renamed from: k */
        final long f172496k;

        /* JADX INFO: renamed from: l */
        final TimeUnit f172497l;

        /* JADX INFO: renamed from: m */
        final Scheduler.Worker f172498m;

        /* JADX INFO: renamed from: n */
        final int f172499n;

        /* JADX INFO: renamed from: o */
        final List f172500o;

        /* JADX INFO: renamed from: p */
        Subscription f172501p;

        /* JADX INFO: renamed from: q */
        volatile boolean f172502q;

        /* JADX INFO: loaded from: classes4.dex */
        final class Completion implements Runnable {

            /* JADX INFO: renamed from: b */
            private final UnicastProcessor f172503b;

            Completion(UnicastProcessor unicastProcessor) {
                this.f172503b = unicastProcessor;
            }

            @Override // java.lang.Runnable
            public void run() {
                WindowSkipSubscriber.this.m149878o(this.f172503b);
            }
        }

        /* JADX INFO: loaded from: classes10.dex */
        static final class SubjectWork<T> {

            /* JADX INFO: renamed from: a */
            final UnicastProcessor f172505a;

            /* JADX INFO: renamed from: b */
            final boolean f172506b;

            SubjectWork(UnicastProcessor unicastProcessor, boolean z2) {
                this.f172505a = unicastProcessor;
                this.f172506b = z2;
            }
        }

        WindowSkipSubscriber(Subscriber subscriber, long j3, long j4, TimeUnit timeUnit, Scheduler.Worker worker, int i3) {
            super(subscriber, new MpscLinkedQueue());
            this.f172495j = j3;
            this.f172496k = j4;
            this.f172497l = timeUnit;
            this.f172498m = worker;
            this.f172499n = i3;
            this.f172500o = new LinkedList();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f175000g = true;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f172501p, subscription)) {
                this.f172501p = subscription;
                this.f174998d.mo149384e(this);
                if (this.f175000g) {
                    return;
                }
                long jMo150400g = mo150400g();
                if (jMo150400g == 0) {
                    subscription.cancel();
                    this.f174998d.onError(new MissingBackpressureException("Could not emit the first window due to lack of requests"));
                    return;
                }
                UnicastProcessor unicastProcessorM150581C = UnicastProcessor.m150581C(this.f172499n);
                this.f172500o.add(unicastProcessorM150581C);
                this.f174998d.onNext(unicastProcessorM150581C);
                if (jMo150400g != Long.MAX_VALUE) {
                    mo150396a(1L);
                }
                this.f172498m.mo149438c(new Completion(unicastProcessorM150581C), this.f172495j, this.f172497l);
                Scheduler.Worker worker = this.f172498m;
                long j3 = this.f172496k;
                worker.mo149439e(this, j3, j3, this.f172497l);
                subscription.request(Long.MAX_VALUE);
            }
        }

        /* JADX INFO: renamed from: o */
        void m149878o(UnicastProcessor unicastProcessor) {
            this.f174999f.offer(new SubjectWork(unicastProcessor, false));
            if (m150401i()) {
                m149879p();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f175001h = true;
            if (m150401i()) {
                m149879p();
            }
            this.f174998d.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f175002i = th;
            this.f175001h = true;
            if (m150401i()) {
                m149879p();
            }
            this.f174998d.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (m150402j()) {
                Iterator it = this.f172500o.iterator();
                while (it.hasNext()) {
                    ((UnicastProcessor) it.next()).onNext(obj);
                }
                if (mo150397b(-1) == 0) {
                    return;
                }
            } else {
                this.f174999f.offer(obj);
                if (!m150401i()) {
                    return;
                }
            }
            m149879p();
        }

        /* JADX INFO: renamed from: p */
        void m149879p() {
            SimplePlainQueue simplePlainQueue = this.f174999f;
            Subscriber subscriber = this.f174998d;
            List list = this.f172500o;
            int iMo150397b = 1;
            while (!this.f172502q) {
                boolean z2 = this.f175001h;
                Object objPoll = simplePlainQueue.poll();
                boolean z3 = objPoll == null;
                boolean z4 = objPoll instanceof SubjectWork;
                if (z2 && (z3 || z4)) {
                    simplePlainQueue.clear();
                    Throwable th = this.f175002i;
                    if (th != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((UnicastProcessor) it.next()).onError(th);
                        }
                    } else {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            ((UnicastProcessor) it2.next()).onComplete();
                        }
                    }
                    list.clear();
                    this.f172498m.dispose();
                    return;
                }
                if (z3) {
                    iMo150397b = mo150397b(-iMo150397b);
                    if (iMo150397b == 0) {
                        return;
                    }
                } else if (z4) {
                    SubjectWork subjectWork = (SubjectWork) objPoll;
                    if (!subjectWork.f172506b) {
                        list.remove(subjectWork.f172505a);
                        subjectWork.f172505a.onComplete();
                        if (list.isEmpty() && this.f175000g) {
                            this.f172502q = true;
                        }
                    } else if (!this.f175000g) {
                        long jMo150400g = mo150400g();
                        if (jMo150400g != 0) {
                            UnicastProcessor unicastProcessorM150581C = UnicastProcessor.m150581C(this.f172499n);
                            list.add(unicastProcessorM150581C);
                            subscriber.onNext(unicastProcessorM150581C);
                            if (jMo150400g != Long.MAX_VALUE) {
                                mo150396a(1L);
                            }
                            this.f172498m.mo149438c(new Completion(unicastProcessorM150581C), this.f172495j, this.f172497l);
                        } else {
                            subscriber.onError(new MissingBackpressureException("Can't emit window due to lack of requests"));
                        }
                    }
                } else {
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        ((UnicastProcessor) it3.next()).onNext(objPoll);
                    }
                }
            }
            this.f172501p.cancel();
            simplePlainQueue.clear();
            list.clear();
            this.f172498m.dispose();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            m150405m(j3);
        }

        @Override // java.lang.Runnable
        public void run() {
            SubjectWork subjectWork = new SubjectWork(UnicastProcessor.m150581C(this.f172499n), true);
            if (!this.f175000g) {
                this.f174999f.offer(subjectWork);
            }
            if (m150401i()) {
                m149879p();
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        SerializedSubscriber serializedSubscriber = new SerializedSubscriber(subscriber);
        long j3 = this.f172464d;
        long j4 = this.f172465f;
        if (j3 != j4) {
            this.f171006c.m149379v(new WindowSkipSubscriber(serializedSubscriber, j3, j4, this.f172466g, this.f172467h.mo149430c(), this.f172469j));
            return;
        }
        long j5 = this.f172468i;
        if (j5 == Long.MAX_VALUE) {
            this.f171006c.m149379v(new WindowExactUnboundedSubscriber(serializedSubscriber, this.f172464d, this.f172466g, this.f172467h, this.f172469j));
        } else {
            this.f171006c.m149379v(new WindowExactBoundedSubscriber(serializedSubscriber, j3, this.f172466g, this.f172467h, this.f172469j, j5, this.f172470k));
        }
    }
}
