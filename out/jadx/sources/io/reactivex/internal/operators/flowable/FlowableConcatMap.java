package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes14.dex */
public final class FlowableConcatMap<T, R> extends AbstractFlowableWithUpstream<T, R> {

    /* JADX INFO: renamed from: d */
    final Function f171236d;

    /* JADX INFO: renamed from: f */
    final int f171237f;

    /* JADX INFO: renamed from: g */
    final ErrorMode f171238g;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.flowable.FlowableConcatMap$1 */
    static /* synthetic */ class C247641 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f171239a;

        static {
            int[] iArr = new int[ErrorMode.values().length];
            f171239a = iArr;
            try {
                iArr[ErrorMode.BOUNDARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f171239a[ErrorMode.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static abstract class BaseConcatMapSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, ConcatMapSupport<R>, Subscription {

        /* JADX INFO: renamed from: c */
        final Function f171241c;

        /* JADX INFO: renamed from: d */
        final int f171242d;

        /* JADX INFO: renamed from: f */
        final int f171243f;

        /* JADX INFO: renamed from: g */
        Subscription f171244g;

        /* JADX INFO: renamed from: h */
        int f171245h;

        /* JADX INFO: renamed from: i */
        SimpleQueue f171246i;

        /* JADX INFO: renamed from: j */
        volatile boolean f171247j;

        /* JADX INFO: renamed from: k */
        volatile boolean f171248k;

        /* JADX INFO: renamed from: m */
        volatile boolean f171250m;

        /* JADX INFO: renamed from: n */
        int f171251n;

        /* JADX INFO: renamed from: b */
        final ConcatMapInner f171240b = new ConcatMapInner(this);

        /* JADX INFO: renamed from: l */
        final AtomicThrowable f171249l = new AtomicThrowable();

        BaseConcatMapSubscriber(Function function, int i3) {
            this.f171241c = function;
            this.f171242d = i3;
            this.f171243f = i3 - (i3 >> 2);
        }

        /* JADX INFO: renamed from: a */
        abstract void mo149622a();

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.ConcatMapSupport
        /* JADX INFO: renamed from: c */
        public final void mo149623c() {
            this.f171250m = false;
            mo149622a();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public final void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171244g, subscription)) {
                this.f171244g = subscription;
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int iMo149502j = queueSubscription.mo149502j(7);
                    if (iMo149502j == 1) {
                        this.f171251n = iMo149502j;
                        this.f171246i = queueSubscription;
                        this.f171247j = true;
                        mo149624f();
                        mo149622a();
                        return;
                    }
                    if (iMo149502j == 2) {
                        this.f171251n = iMo149502j;
                        this.f171246i = queueSubscription;
                        mo149624f();
                        subscription.request(this.f171242d);
                        return;
                    }
                }
                this.f171246i = new SpscArrayQueue(this.f171242d);
                mo149624f();
                subscription.request(this.f171242d);
            }
        }

        /* JADX INFO: renamed from: f */
        abstract void mo149624f();

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.f171247j = true;
            mo149622a();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(Object obj) {
            if (this.f171251n == 2 || this.f171246i.offer(obj)) {
                mo149622a();
            } else {
                this.f171244g.cancel();
                onError(new IllegalStateException("Queue full?!"));
            }
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static final class ConcatMapDelayed<T, R> extends BaseConcatMapSubscriber<T, R> {

        /* JADX INFO: renamed from: o */
        final Subscriber f171252o;

        /* JADX INFO: renamed from: p */
        final boolean f171253p;

        ConcatMapDelayed(Subscriber subscriber, Function function, int i3, boolean z2) {
            super(function, i3);
            this.f171252o = subscriber;
            this.f171253p = z2;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.BaseConcatMapSubscriber
        /* JADX INFO: renamed from: a */
        void mo149622a() {
            Object objCall;
            if (getAndIncrement() == 0) {
                while (!this.f171248k) {
                    if (!this.f171250m) {
                        boolean z2 = this.f171247j;
                        if (z2 && !this.f171253p && this.f171249l.get() != null) {
                            this.f171252o.onError(this.f171249l.m150437b());
                            return;
                        }
                        try {
                            Object objPoll = this.f171246i.poll();
                            boolean z3 = objPoll == null;
                            if (z2 && z3) {
                                Throwable thM150437b = this.f171249l.m150437b();
                                if (thM150437b != null) {
                                    this.f171252o.onError(thM150437b);
                                    return;
                                } else {
                                    this.f171252o.onComplete();
                                    return;
                                }
                            }
                            if (!z3) {
                                try {
                                    Publisher publisher = (Publisher) ObjectHelper.m149532d(this.f171241c.apply(objPoll), "The mapper returned a null Publisher");
                                    if (this.f171251n != 1) {
                                        int i3 = this.f171245h + 1;
                                        if (i3 == this.f171243f) {
                                            this.f171245h = 0;
                                            this.f171244g.request(i3);
                                        } else {
                                            this.f171245h = i3;
                                        }
                                    }
                                    if (publisher instanceof Callable) {
                                        try {
                                            objCall = ((Callable) publisher).call();
                                        } catch (Throwable th) {
                                            Exceptions.m149474b(th);
                                            this.f171249l.m150436a(th);
                                            if (!this.f171253p) {
                                                this.f171244g.cancel();
                                                this.f171252o.onError(this.f171249l.m150437b());
                                                return;
                                            }
                                            objCall = null;
                                        }
                                        if (objCall == null) {
                                            continue;
                                        } else if (this.f171240b.m150416g()) {
                                            this.f171252o.onNext(objCall);
                                        } else {
                                            this.f171250m = true;
                                            this.f171240b.m150418j(new SimpleScalarSubscription(objCall, this.f171240b));
                                        }
                                    } else {
                                        this.f171250m = true;
                                        publisher.mo149366f(this.f171240b);
                                    }
                                } catch (Throwable th2) {
                                    Exceptions.m149474b(th2);
                                    this.f171244g.cancel();
                                    this.f171249l.m150436a(th2);
                                    this.f171252o.onError(this.f171249l.m150437b());
                                    return;
                                }
                            }
                        } catch (Throwable th3) {
                            Exceptions.m149474b(th3);
                            this.f171244g.cancel();
                            this.f171249l.m150436a(th3);
                            this.f171252o.onError(this.f171249l.m150437b());
                            return;
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.ConcatMapSupport
        /* JADX INFO: renamed from: b */
        public void mo149625b(Throwable th) {
            if (!this.f171249l.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (!this.f171253p) {
                this.f171244g.cancel();
                this.f171247j = true;
            }
            this.f171250m = false;
            mo149622a();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f171248k) {
                return;
            }
            this.f171248k = true;
            this.f171240b.cancel();
            this.f171244g.cancel();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.ConcatMapSupport
        /* JADX INFO: renamed from: d */
        public void mo149626d(Object obj) {
            this.f171252o.onNext(obj);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.BaseConcatMapSubscriber
        /* JADX INFO: renamed from: f */
        void mo149624f() {
            this.f171252o.mo149384e(this);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (!this.f171249l.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f171247j = true;
                mo149622a();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            this.f171240b.request(j3);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class ConcatMapImmediate<T, R> extends BaseConcatMapSubscriber<T, R> {

        /* JADX INFO: renamed from: o */
        final Subscriber f171254o;

        /* JADX INFO: renamed from: p */
        final AtomicInteger f171255p;

        ConcatMapImmediate(Subscriber subscriber, Function function, int i3) {
            super(function, i3);
            this.f171254o = subscriber;
            this.f171255p = new AtomicInteger();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.BaseConcatMapSubscriber
        /* JADX INFO: renamed from: a */
        void mo149622a() {
            if (this.f171255p.getAndIncrement() == 0) {
                while (!this.f171248k) {
                    if (!this.f171250m) {
                        boolean z2 = this.f171247j;
                        try {
                            Object objPoll = this.f171246i.poll();
                            boolean z3 = objPoll == null;
                            if (z2 && z3) {
                                this.f171254o.onComplete();
                                return;
                            }
                            if (!z3) {
                                try {
                                    Publisher publisher = (Publisher) ObjectHelper.m149532d(this.f171241c.apply(objPoll), "The mapper returned a null Publisher");
                                    if (this.f171251n != 1) {
                                        int i3 = this.f171245h + 1;
                                        if (i3 == this.f171243f) {
                                            this.f171245h = 0;
                                            this.f171244g.request(i3);
                                        } else {
                                            this.f171245h = i3;
                                        }
                                    }
                                    if (publisher instanceof Callable) {
                                        try {
                                            Object objCall = ((Callable) publisher).call();
                                            if (objCall == null) {
                                                continue;
                                            } else if (!this.f171240b.m150416g()) {
                                                this.f171250m = true;
                                                this.f171240b.m150418j(new SimpleScalarSubscription(objCall, this.f171240b));
                                            } else if (get() == 0 && compareAndSet(0, 1)) {
                                                this.f171254o.onNext(objCall);
                                                if (!compareAndSet(1, 0)) {
                                                    this.f171254o.onError(this.f171249l.m150437b());
                                                    return;
                                                }
                                            }
                                        } catch (Throwable th) {
                                            Exceptions.m149474b(th);
                                            this.f171244g.cancel();
                                            this.f171249l.m150436a(th);
                                            this.f171254o.onError(this.f171249l.m150437b());
                                            return;
                                        }
                                    } else {
                                        this.f171250m = true;
                                        publisher.mo149366f(this.f171240b);
                                    }
                                } catch (Throwable th2) {
                                    Exceptions.m149474b(th2);
                                    this.f171244g.cancel();
                                    this.f171249l.m150436a(th2);
                                    this.f171254o.onError(this.f171249l.m150437b());
                                    return;
                                }
                            }
                        } catch (Throwable th3) {
                            Exceptions.m149474b(th3);
                            this.f171244g.cancel();
                            this.f171249l.m150436a(th3);
                            this.f171254o.onError(this.f171249l.m150437b());
                            return;
                        }
                    }
                    if (this.f171255p.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.ConcatMapSupport
        /* JADX INFO: renamed from: b */
        public void mo149625b(Throwable th) {
            if (!this.f171249l.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f171244g.cancel();
            if (getAndIncrement() == 0) {
                this.f171254o.onError(this.f171249l.m150437b());
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.f171248k) {
                return;
            }
            this.f171248k = true;
            this.f171240b.cancel();
            this.f171244g.cancel();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.ConcatMapSupport
        /* JADX INFO: renamed from: d */
        public void mo149626d(Object obj) {
            if (get() == 0 && compareAndSet(0, 1)) {
                this.f171254o.onNext(obj);
                if (compareAndSet(1, 0)) {
                    return;
                }
                this.f171254o.onError(this.f171249l.m150437b());
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.BaseConcatMapSubscriber
        /* JADX INFO: renamed from: f */
        void mo149624f() {
            this.f171254o.mo149384e(this);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (!this.f171249l.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f171240b.cancel();
            if (getAndIncrement() == 0) {
                this.f171254o.onError(this.f171249l.m150437b());
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            this.f171240b.request(j3);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class ConcatMapInner<R> extends SubscriptionArbiter implements FlowableSubscriber<R> {

        /* JADX INFO: renamed from: k */
        final ConcatMapSupport f171256k;

        /* JADX INFO: renamed from: l */
        long f171257l;

        ConcatMapInner(ConcatMapSupport concatMapSupport) {
            super(false);
            this.f171256k = concatMapSupport;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            m150418j(subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            long j3 = this.f171257l;
            if (j3 != 0) {
                this.f171257l = 0L;
                m150417i(j3);
            }
            this.f171256k.mo149623c();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            long j3 = this.f171257l;
            if (j3 != 0) {
                this.f171257l = 0L;
                m150417i(j3);
            }
            this.f171256k.mo149625b(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f171257l++;
            this.f171256k.mo149626d(obj);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    interface ConcatMapSupport<T> {
        /* JADX INFO: renamed from: b */
        void mo149625b(Throwable th);

        /* JADX INFO: renamed from: c */
        void mo149623c();

        /* JADX INFO: renamed from: d */
        void mo149626d(Object obj);
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class SimpleScalarSubscription<T> extends AtomicBoolean implements Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f171258b;

        /* JADX INFO: renamed from: c */
        final Object f171259c;

        SimpleScalarSubscription(Object obj, Subscriber subscriber) {
            this.f171259c = obj;
            this.f171258b = subscriber;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (j3 <= 0 || !compareAndSet(false, true)) {
                return;
            }
            Subscriber subscriber = this.f171258b;
            subscriber.onNext(this.f171259c);
            subscriber.onComplete();
        }
    }

    /* JADX INFO: renamed from: z */
    public static Subscriber m149621z(Subscriber subscriber, Function function, int i3, ErrorMode errorMode) {
        int i4 = C247641.f171239a[errorMode.ordinal()];
        if (i4 != 1) {
            return i4 != 2 ? new ConcatMapImmediate(subscriber, function, i3) : new ConcatMapDelayed(subscriber, function, i3, true);
        }
        return new ConcatMapDelayed(subscriber, function, i3, false);
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        if (FlowableScalarXMap.m149827a(this.f171006c, subscriber, this.f171236d)) {
            return;
        }
        this.f171006c.mo149366f(m149621z(subscriber, this.f171236d, this.f171237f, this.f171238g));
    }
}
