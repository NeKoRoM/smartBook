package io.reactivex.internal.operators.mixed;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes10.dex */
public final class FlowableConcatMapSingle<T, R> extends Flowable<R> {

    /* JADX INFO: renamed from: c */
    final Flowable f172931c;

    /* JADX INFO: renamed from: d */
    final Function f172932d;

    /* JADX INFO: renamed from: f */
    final ErrorMode f172933f;

    /* JADX INFO: renamed from: g */
    final int f172934g;

    /* JADX INFO: loaded from: classes5.dex */
    static final class ConcatMapSingleSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f172935b;

        /* JADX INFO: renamed from: c */
        final Function f172936c;

        /* JADX INFO: renamed from: d */
        final int f172937d;

        /* JADX INFO: renamed from: f */
        final AtomicLong f172938f = new AtomicLong();

        /* JADX INFO: renamed from: g */
        final AtomicThrowable f172939g = new AtomicThrowable();

        /* JADX INFO: renamed from: h */
        final ConcatMapSingleObserver f172940h = new ConcatMapSingleObserver(this);

        /* JADX INFO: renamed from: i */
        final SimplePlainQueue f172941i;

        /* JADX INFO: renamed from: j */
        final ErrorMode f172942j;

        /* JADX INFO: renamed from: k */
        Subscription f172943k;

        /* JADX INFO: renamed from: l */
        volatile boolean f172944l;

        /* JADX INFO: renamed from: m */
        volatile boolean f172945m;

        /* JADX INFO: renamed from: n */
        long f172946n;

        /* JADX INFO: renamed from: o */
        int f172947o;

        /* JADX INFO: renamed from: p */
        Object f172948p;

        /* JADX INFO: renamed from: q */
        volatile int f172949q;

        /* JADX INFO: loaded from: classes2.dex */
        static final class ConcatMapSingleObserver<R> extends AtomicReference<Disposable> implements SingleObserver<R> {

            /* JADX INFO: renamed from: b */
            final ConcatMapSingleSubscriber f172950b;

            ConcatMapSingleObserver(ConcatMapSingleSubscriber concatMapSingleSubscriber) {
                this.f172950b = concatMapSingleSubscriber;
            }

            @Override // io.reactivex.SingleObserver
            /* JADX INFO: renamed from: a */
            public void mo149442a(Disposable disposable) {
                DisposableHelper.m149489c(this, disposable);
            }

            /* JADX INFO: renamed from: b */
            void m149948b() {
                DisposableHelper.m149487a(this);
            }

            @Override // io.reactivex.SingleObserver
            public void onError(Throwable th) {
                this.f172950b.m149946b(th);
            }

            @Override // io.reactivex.SingleObserver
            public void onSuccess(Object obj) {
                this.f172950b.m149947c(obj);
            }
        }

        ConcatMapSingleSubscriber(Subscriber subscriber, Function function, int i3, ErrorMode errorMode) {
            this.f172935b = subscriber;
            this.f172936c = function;
            this.f172937d = i3;
            this.f172942j = errorMode;
            this.f172941i = new SpscArrayQueue(i3);
        }

        /* JADX INFO: renamed from: a */
        void m149945a() {
            if (getAndIncrement() != 0) {
                return;
            }
            Subscriber subscriber = this.f172935b;
            ErrorMode errorMode = this.f172942j;
            SimplePlainQueue simplePlainQueue = this.f172941i;
            AtomicThrowable atomicThrowable = this.f172939g;
            AtomicLong atomicLong = this.f172938f;
            int i3 = this.f172937d;
            int i4 = i3 - (i3 >> 1);
            int iAddAndGet = 1;
            while (true) {
                if (!this.f172945m) {
                    int i5 = this.f172949q;
                    if (atomicThrowable.get() != null && (errorMode == ErrorMode.IMMEDIATE || (errorMode == ErrorMode.BOUNDARY && i5 == 0))) {
                        break;
                    }
                    if (i5 == 0) {
                        boolean z2 = this.f172944l;
                        Object objPoll = simplePlainQueue.poll();
                        boolean z3 = objPoll == null;
                        if (z2 && z3) {
                            Throwable thM150437b = atomicThrowable.m150437b();
                            if (thM150437b == null) {
                                subscriber.onComplete();
                                return;
                            } else {
                                subscriber.onError(thM150437b);
                                return;
                            }
                        }
                        if (!z3) {
                            int i6 = this.f172947o + 1;
                            if (i6 == i4) {
                                this.f172947o = 0;
                                this.f172943k.request(i4);
                            } else {
                                this.f172947o = i6;
                            }
                            try {
                                SingleSource singleSource = (SingleSource) ObjectHelper.m149532d(this.f172936c.apply(objPoll), "The mapper returned a null SingleSource");
                                this.f172949q = 1;
                                singleSource.mo149440b(this.f172940h);
                            } catch (Throwable th) {
                                Exceptions.m149474b(th);
                                this.f172943k.cancel();
                                simplePlainQueue.clear();
                                atomicThrowable.m150436a(th);
                                subscriber.onError(atomicThrowable.m150437b());
                                return;
                            }
                        }
                    } else if (i5 == 2) {
                        long j3 = this.f172946n;
                        if (j3 != atomicLong.get()) {
                            Object obj = this.f172948p;
                            this.f172948p = null;
                            subscriber.onNext(obj);
                            this.f172946n = j3 + 1;
                            this.f172949q = 0;
                        }
                    }
                } else {
                    simplePlainQueue.clear();
                    this.f172948p = null;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            simplePlainQueue.clear();
            this.f172948p = null;
            subscriber.onError(atomicThrowable.m150437b());
        }

        /* JADX INFO: renamed from: b */
        void m149946b(Throwable th) {
            if (!this.f172939g.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (this.f172942j != ErrorMode.END) {
                this.f172943k.cancel();
            }
            this.f172949q = 0;
            m149945a();
        }

        /* JADX INFO: renamed from: c */
        void m149947c(Object obj) {
            this.f172948p = obj;
            this.f172949q = 2;
            m149945a();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f172945m = true;
            this.f172943k.cancel();
            this.f172940h.m149948b();
            if (getAndIncrement() == 0) {
                this.f172941i.clear();
                this.f172948p = null;
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f172943k, subscription)) {
                this.f172943k = subscription;
                this.f172935b.mo149384e(this);
                subscription.request(this.f172937d);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f172944l = true;
            m149945a();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (!this.f172939g.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (this.f172942j == ErrorMode.IMMEDIATE) {
                this.f172940h.m149948b();
            }
            this.f172944l = true;
            m149945a();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f172941i.offer(obj)) {
                m149945a();
            } else {
                this.f172943k.cancel();
                onError(new MissingBackpressureException("queue full?!"));
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            BackpressureHelper.m150438a(this.f172938f, j3);
            m149945a();
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f172931c.m149379v(new ConcatMapSingleSubscriber(subscriber, this.f172932d, this.f172934g, this.f172933f));
    }
}
