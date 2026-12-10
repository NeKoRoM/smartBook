package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableCombineLatest<T, R> extends Flowable<R> {

    /* JADX INFO: renamed from: c */
    final Publisher[] f171203c;

    /* JADX INFO: renamed from: d */
    final Iterable f171204d;

    /* JADX INFO: renamed from: f */
    final Function f171205f;

    /* JADX INFO: renamed from: g */
    final int f171206g;

    /* JADX INFO: renamed from: h */
    final boolean f171207h;

    /* JADX INFO: loaded from: classes6.dex */
    static final class CombineLatestCoordinator<T, R> extends BasicIntQueueSubscription<R> {

        /* JADX INFO: renamed from: b */
        final Subscriber f171208b;

        /* JADX INFO: renamed from: c */
        final Function f171209c;

        /* JADX INFO: renamed from: d */
        final CombineLatestInnerSubscriber[] f171210d;

        /* JADX INFO: renamed from: f */
        final SpscLinkedArrayQueue f171211f;

        /* JADX INFO: renamed from: g */
        final Object[] f171212g;

        /* JADX INFO: renamed from: h */
        final boolean f171213h;

        /* JADX INFO: renamed from: i */
        boolean f171214i;

        /* JADX INFO: renamed from: j */
        int f171215j;

        /* JADX INFO: renamed from: k */
        int f171216k;

        /* JADX INFO: renamed from: l */
        volatile boolean f171217l;

        /* JADX INFO: renamed from: m */
        final AtomicLong f171218m;

        /* JADX INFO: renamed from: n */
        volatile boolean f171219n;

        /* JADX INFO: renamed from: o */
        final AtomicReference f171220o;

        CombineLatestCoordinator(Subscriber subscriber, Function function, int i3, int i4, boolean z2) {
            this.f171208b = subscriber;
            this.f171209c = function;
            CombineLatestInnerSubscriber[] combineLatestInnerSubscriberArr = new CombineLatestInnerSubscriber[i3];
            for (int i5 = 0; i5 < i3; i5++) {
                combineLatestInnerSubscriberArr[i5] = new CombineLatestInnerSubscriber(this, i5, i4);
            }
            this.f171210d = combineLatestInnerSubscriberArr;
            this.f171212g = new Object[i3];
            this.f171211f = new SpscLinkedArrayQueue(i4);
            this.f171218m = new AtomicLong();
            this.f171220o = new AtomicReference();
            this.f171213h = z2;
        }

        /* JADX INFO: renamed from: c */
        void m149610c() {
            if (getAndIncrement() != 0) {
                return;
            }
            if (this.f171214i) {
                m149614p();
            } else {
                m149613o();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f171217l = true;
            m149611d();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.f171211f.clear();
        }

        /* JADX INFO: renamed from: d */
        void m149611d() {
            for (CombineLatestInnerSubscriber combineLatestInnerSubscriber : this.f171210d) {
                combineLatestInnerSubscriber.m149619a();
            }
        }

        /* JADX INFO: renamed from: i */
        boolean m149612i(boolean z2, boolean z3, Subscriber subscriber, SpscLinkedArrayQueue spscLinkedArrayQueue) {
            if (this.f171217l) {
                m149611d();
                spscLinkedArrayQueue.clear();
                return true;
            }
            if (!z2) {
                return false;
            }
            if (this.f171213h) {
                if (!z3) {
                    return false;
                }
                m149611d();
                Throwable thM150456b = ExceptionHelper.m150456b(this.f171220o);
                if (thM150456b == null || thM150456b == ExceptionHelper.f175049a) {
                    subscriber.onComplete();
                } else {
                    subscriber.onError(thM150456b);
                }
                return true;
            }
            Throwable thM150456b2 = ExceptionHelper.m150456b(this.f171220o);
            if (thM150456b2 != null && thM150456b2 != ExceptionHelper.f175049a) {
                m149611d();
                spscLinkedArrayQueue.clear();
                subscriber.onError(thM150456b2);
                return true;
            }
            if (!z3) {
                return false;
            }
            m149611d();
            subscriber.onComplete();
            return true;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.f171211f.isEmpty();
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* JADX INFO: renamed from: j */
        public int mo149502j(int i3) {
            if ((i3 & 4) != 0) {
                return 0;
            }
            int i4 = i3 & 2;
            this.f171214i = i4 != 0;
            return i4;
        }

        /* JADX INFO: renamed from: o */
        void m149613o() {
            Subscriber subscriber = this.f171208b;
            SpscLinkedArrayQueue spscLinkedArrayQueue = this.f171211f;
            int iAddAndGet = 1;
            do {
                long j3 = this.f171218m.get();
                long j4 = 0;
                while (j4 != j3) {
                    boolean z2 = this.f171219n;
                    Object objPoll = spscLinkedArrayQueue.poll();
                    boolean z3 = objPoll == null;
                    if (m149612i(z2, z3, subscriber, spscLinkedArrayQueue)) {
                        return;
                    }
                    if (z3) {
                        break;
                    }
                    try {
                        subscriber.onNext(ObjectHelper.m149532d(this.f171209c.apply((Object[]) spscLinkedArrayQueue.poll()), "The combiner returned a null value"));
                        ((CombineLatestInnerSubscriber) objPoll).m149620b();
                        j4++;
                    } catch (Throwable th) {
                        Exceptions.m149474b(th);
                        m149611d();
                        ExceptionHelper.m150455a(this.f171220o, th);
                        subscriber.onError(ExceptionHelper.m150456b(this.f171220o));
                        return;
                    }
                }
                if (j4 == j3 && m149612i(this.f171219n, spscLinkedArrayQueue.isEmpty(), subscriber, spscLinkedArrayQueue)) {
                    return;
                }
                if (j4 != 0 && j3 != Long.MAX_VALUE) {
                    this.f171218m.addAndGet(-j4);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        /* JADX INFO: renamed from: p */
        void m149614p() {
            Subscriber subscriber = this.f171208b;
            SpscLinkedArrayQueue spscLinkedArrayQueue = this.f171211f;
            int iAddAndGet = 1;
            while (!this.f171217l) {
                Throwable th = (Throwable) this.f171220o.get();
                if (th != null) {
                    spscLinkedArrayQueue.clear();
                    subscriber.onError(th);
                    return;
                }
                boolean z2 = this.f171219n;
                boolean zIsEmpty = spscLinkedArrayQueue.isEmpty();
                if (!zIsEmpty) {
                    subscriber.onNext(null);
                }
                if (z2 && zIsEmpty) {
                    subscriber.onComplete();
                    return;
                } else {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            spscLinkedArrayQueue.clear();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
            Object objPoll = this.f171211f.poll();
            if (objPoll == null) {
                return null;
            }
            Object objM149532d = ObjectHelper.m149532d(this.f171209c.apply((Object[]) this.f171211f.poll()), "The combiner returned a null value");
            ((CombineLatestInnerSubscriber) objPoll).m149620b();
            return objM149532d;
        }

        /* JADX INFO: renamed from: q */
        void m149615q(int i3) {
            int i4;
            synchronized (this) {
                try {
                    Object[] objArr = this.f171212g;
                    if (objArr[i3] != null && (i4 = this.f171216k + 1) != objArr.length) {
                        this.f171216k = i4;
                    } else {
                        this.f171219n = true;
                        m149610c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: r */
        void m149616r(int i3, Throwable th) {
            if (!ExceptionHelper.m150455a(this.f171220o, th)) {
                RxJavaPlugins.m150538s(th);
            } else {
                if (this.f171213h) {
                    m149615q(i3);
                    return;
                }
                m149611d();
                this.f171219n = true;
                m149610c();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this.f171218m, j3);
                m149610c();
            }
        }

        /* JADX INFO: renamed from: s */
        void m149617s(int i3, Object obj) {
            boolean z2;
            synchronized (this) {
                try {
                    Object[] objArr = this.f171212g;
                    int i4 = this.f171215j;
                    if (objArr[i3] == null) {
                        i4++;
                        this.f171215j = i4;
                    }
                    objArr[i3] = obj;
                    if (objArr.length == i4) {
                        this.f171211f.m150343p(this.f171210d[i3], objArr.clone());
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z2) {
                this.f171210d[i3].m149620b();
            } else {
                m149610c();
            }
        }

        /* JADX INFO: renamed from: t */
        void m149618t(Publisher[] publisherArr, int i3) {
            CombineLatestInnerSubscriber[] combineLatestInnerSubscriberArr = this.f171210d;
            for (int i4 = 0; i4 < i3 && !this.f171219n && !this.f171217l; i4++) {
                publisherArr[i4].mo149366f(combineLatestInnerSubscriberArr[i4]);
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static final class CombineLatestInnerSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T> {

        /* JADX INFO: renamed from: b */
        final CombineLatestCoordinator f171221b;

        /* JADX INFO: renamed from: c */
        final int f171222c;

        /* JADX INFO: renamed from: d */
        final int f171223d;

        /* JADX INFO: renamed from: f */
        final int f171224f;

        /* JADX INFO: renamed from: g */
        int f171225g;

        CombineLatestInnerSubscriber(CombineLatestCoordinator combineLatestCoordinator, int i3, int i4) {
            this.f171221b = combineLatestCoordinator;
            this.f171222c = i3;
            this.f171223d = i4;
            this.f171224f = i4 - (i4 >> 2);
        }

        /* JADX INFO: renamed from: a */
        public void m149619a() {
            SubscriptionHelper.m150419a(this);
        }

        /* JADX INFO: renamed from: b */
        public void m149620b() {
            int i3 = this.f171225g + 1;
            if (i3 != this.f171224f) {
                this.f171225g = i3;
            } else {
                this.f171225g = 0;
                get().request(i3);
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            SubscriptionHelper.m150425i(this, subscription, this.f171223d);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f171221b.m149615q(this.f171222c);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f171221b.m149616r(this.f171222c, th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f171221b.m149617s(this.f171222c, obj);
        }
    }

    final class SingletonArrayFunc implements Function<T, R> {
        SingletonArrayFunc() {
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // io.reactivex.functions.Function
        public Object apply(Object obj) {
            return FlowableCombineLatest.this.f171205f.apply(new Object[]{obj});
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    public void mo149380w(Subscriber subscriber) {
        int length;
        Publisher[] publisherArr = this.f171203c;
        if (publisherArr == null) {
            publisherArr = new Publisher[8];
            try {
                Iterator it = (Iterator) ObjectHelper.m149532d(this.f171204d.iterator(), "The iterator returned is null");
                length = 0;
                while (it.hasNext()) {
                    try {
                        try {
                            Publisher publisher = (Publisher) ObjectHelper.m149532d(it.next(), "The publisher returned by the iterator is null");
                            if (length == publisherArr.length) {
                                Publisher[] publisherArr2 = new Publisher[(length >> 2) + length];
                                System.arraycopy(publisherArr, 0, publisherArr2, 0, length);
                                publisherArr = publisherArr2;
                            }
                            publisherArr[length] = publisher;
                            length++;
                        } catch (Throwable th) {
                            Exceptions.m149474b(th);
                            EmptySubscription.m150412b(th, subscriber);
                            return;
                        }
                    } catch (Throwable th2) {
                        Exceptions.m149474b(th2);
                        EmptySubscription.m150412b(th2, subscriber);
                        return;
                    }
                }
            } catch (Throwable th3) {
                Exceptions.m149474b(th3);
                EmptySubscription.m150412b(th3, subscriber);
                return;
            }
        } else {
            length = publisherArr.length;
        }
        int i3 = length;
        if (i3 == 0) {
            EmptySubscription.m150411a(subscriber);
        } else {
            if (i3 == 1) {
                publisherArr[0].mo149366f(new FlowableMap.MapSubscriber(subscriber, new SingletonArrayFunc()));
                return;
            }
            CombineLatestCoordinator combineLatestCoordinator = new CombineLatestCoordinator(subscriber, this.f171205f, i3, this.f171206g, this.f171207h);
            subscriber.mo149384e(combineLatestCoordinator);
            combineLatestCoordinator.m149618t(publisherArr, i3);
        }
    }
}
