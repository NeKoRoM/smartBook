package io.reactivex.internal.operators.mixed;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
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

/* JADX INFO: loaded from: classes6.dex */
public final class FlowableConcatMapMaybe<T, R> extends Flowable<R> {

    /* JADX INFO: renamed from: c */
    final Flowable f172911c;

    /* JADX INFO: renamed from: d */
    final Function f172912d;

    /* JADX INFO: renamed from: f */
    final ErrorMode f172913f;

    /* JADX INFO: renamed from: g */
    final int f172914g;

    /* JADX INFO: loaded from: classes13.dex */
    static final class ConcatMapMaybeSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f172915b;

        /* JADX INFO: renamed from: c */
        final Function f172916c;

        /* JADX INFO: renamed from: d */
        final int f172917d;

        /* JADX INFO: renamed from: f */
        final AtomicLong f172918f = new AtomicLong();

        /* JADX INFO: renamed from: g */
        final AtomicThrowable f172919g = new AtomicThrowable();

        /* JADX INFO: renamed from: h */
        final ConcatMapMaybeObserver f172920h = new ConcatMapMaybeObserver(this);

        /* JADX INFO: renamed from: i */
        final SimplePlainQueue f172921i;

        /* JADX INFO: renamed from: j */
        final ErrorMode f172922j;

        /* JADX INFO: renamed from: k */
        Subscription f172923k;

        /* JADX INFO: renamed from: l */
        volatile boolean f172924l;

        /* JADX INFO: renamed from: m */
        volatile boolean f172925m;

        /* JADX INFO: renamed from: n */
        long f172926n;

        /* JADX INFO: renamed from: o */
        int f172927o;

        /* JADX INFO: renamed from: p */
        Object f172928p;

        /* JADX INFO: renamed from: q */
        volatile int f172929q;

        /* JADX INFO: loaded from: classes12.dex */
        static final class ConcatMapMaybeObserver<R> extends AtomicReference<Disposable> implements MaybeObserver<R> {

            /* JADX INFO: renamed from: b */
            final ConcatMapMaybeSubscriber f172930b;

            ConcatMapMaybeObserver(ConcatMapMaybeSubscriber concatMapMaybeSubscriber) {
                this.f172930b = concatMapMaybeSubscriber;
            }

            @Override // io.reactivex.MaybeObserver
            /* JADX INFO: renamed from: a */
            public void mo149387a(Disposable disposable) {
                DisposableHelper.m149489c(this, disposable);
            }

            /* JADX INFO: renamed from: b */
            void m149944b() {
                DisposableHelper.m149487a(this);
            }

            @Override // io.reactivex.MaybeObserver
            public void onComplete() {
                this.f172930b.m149941b();
            }

            @Override // io.reactivex.MaybeObserver
            public void onError(Throwable th) {
                this.f172930b.m149942c(th);
            }

            @Override // io.reactivex.MaybeObserver
            public void onSuccess(Object obj) {
                this.f172930b.m149943d(obj);
            }
        }

        ConcatMapMaybeSubscriber(Subscriber subscriber, Function function, int i3, ErrorMode errorMode) {
            this.f172915b = subscriber;
            this.f172916c = function;
            this.f172917d = i3;
            this.f172922j = errorMode;
            this.f172921i = new SpscArrayQueue(i3);
        }

        /* JADX INFO: renamed from: a */
        void m149940a() {
            if (getAndIncrement() != 0) {
                return;
            }
            Subscriber subscriber = this.f172915b;
            ErrorMode errorMode = this.f172922j;
            SimplePlainQueue simplePlainQueue = this.f172921i;
            AtomicThrowable atomicThrowable = this.f172919g;
            AtomicLong atomicLong = this.f172918f;
            int i3 = this.f172917d;
            int i4 = i3 - (i3 >> 1);
            int iAddAndGet = 1;
            while (true) {
                if (!this.f172925m) {
                    int i5 = this.f172929q;
                    if (atomicThrowable.get() != null && (errorMode == ErrorMode.IMMEDIATE || (errorMode == ErrorMode.BOUNDARY && i5 == 0))) {
                        break;
                    }
                    if (i5 == 0) {
                        boolean z2 = this.f172924l;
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
                            int i6 = this.f172927o + 1;
                            if (i6 == i4) {
                                this.f172927o = 0;
                                this.f172923k.request(i4);
                            } else {
                                this.f172927o = i6;
                            }
                            try {
                                MaybeSource maybeSource = (MaybeSource) ObjectHelper.m149532d(this.f172916c.apply(objPoll), "The mapper returned a null MaybeSource");
                                this.f172929q = 1;
                                maybeSource.mo149385b(this.f172920h);
                            } catch (Throwable th) {
                                Exceptions.m149474b(th);
                                this.f172923k.cancel();
                                simplePlainQueue.clear();
                                atomicThrowable.m150436a(th);
                                subscriber.onError(atomicThrowable.m150437b());
                                return;
                            }
                        }
                    } else if (i5 == 2) {
                        long j3 = this.f172926n;
                        if (j3 != atomicLong.get()) {
                            Object obj = this.f172928p;
                            this.f172928p = null;
                            subscriber.onNext(obj);
                            this.f172926n = j3 + 1;
                            this.f172929q = 0;
                        }
                    }
                } else {
                    simplePlainQueue.clear();
                    this.f172928p = null;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            simplePlainQueue.clear();
            this.f172928p = null;
            subscriber.onError(atomicThrowable.m150437b());
        }

        /* JADX INFO: renamed from: b */
        void m149941b() {
            this.f172929q = 0;
            m149940a();
        }

        /* JADX INFO: renamed from: c */
        void m149942c(Throwable th) {
            if (!this.f172919g.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (this.f172922j != ErrorMode.END) {
                this.f172923k.cancel();
            }
            this.f172929q = 0;
            m149940a();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f172925m = true;
            this.f172923k.cancel();
            this.f172920h.m149944b();
            if (getAndIncrement() == 0) {
                this.f172921i.clear();
                this.f172928p = null;
            }
        }

        /* JADX INFO: renamed from: d */
        void m149943d(Object obj) {
            this.f172928p = obj;
            this.f172929q = 2;
            m149940a();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f172923k, subscription)) {
                this.f172923k = subscription;
                this.f172915b.mo149384e(this);
                subscription.request(this.f172917d);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f172924l = true;
            m149940a();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (!this.f172919g.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (this.f172922j == ErrorMode.IMMEDIATE) {
                this.f172920h.m149944b();
            }
            this.f172924l = true;
            m149940a();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f172921i.offer(obj)) {
                m149940a();
            } else {
                this.f172923k.cancel();
                onError(new MissingBackpressureException("queue full?!"));
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            BackpressureHelper.m150438a(this.f172918f, j3);
            m149940a();
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f172911c.m149379v(new ConcatMapMaybeSubscriber(subscriber, this.f172912d, this.f172914g, this.f172913f));
    }
}
