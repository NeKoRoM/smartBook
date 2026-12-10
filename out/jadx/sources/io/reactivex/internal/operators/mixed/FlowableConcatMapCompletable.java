package io.reactivex.internal.operators.mixed;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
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
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableConcatMapCompletable<T> extends Completable {

    /* JADX INFO: renamed from: b */
    final Flowable f172894b;

    /* JADX INFO: renamed from: c */
    final Function f172895c;

    /* JADX INFO: renamed from: d */
    final ErrorMode f172896d;

    /* JADX INFO: renamed from: f */
    final int f172897f;

    /* JADX INFO: loaded from: classes8.dex */
    static final class ConcatMapCompletableObserver<T> extends AtomicInteger implements FlowableSubscriber<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final CompletableObserver f172898b;

        /* JADX INFO: renamed from: c */
        final Function f172899c;

        /* JADX INFO: renamed from: d */
        final ErrorMode f172900d;

        /* JADX INFO: renamed from: f */
        final AtomicThrowable f172901f = new AtomicThrowable();

        /* JADX INFO: renamed from: g */
        final ConcatMapInnerObserver f172902g = new ConcatMapInnerObserver(this);

        /* JADX INFO: renamed from: h */
        final int f172903h;

        /* JADX INFO: renamed from: i */
        final SimplePlainQueue f172904i;

        /* JADX INFO: renamed from: j */
        Subscription f172905j;

        /* JADX INFO: renamed from: k */
        volatile boolean f172906k;

        /* JADX INFO: renamed from: l */
        volatile boolean f172907l;

        /* JADX INFO: renamed from: m */
        volatile boolean f172908m;

        /* JADX INFO: renamed from: n */
        int f172909n;

        /* JADX INFO: loaded from: classes14.dex */
        static final class ConcatMapInnerObserver extends AtomicReference<Disposable> implements CompletableObserver {

            /* JADX INFO: renamed from: b */
            final ConcatMapCompletableObserver f172910b;

            ConcatMapInnerObserver(ConcatMapCompletableObserver concatMapCompletableObserver) {
                this.f172910b = concatMapCompletableObserver;
            }

            @Override // io.reactivex.CompletableObserver
            /* JADX INFO: renamed from: a */
            public void mo149358a(Disposable disposable) {
                DisposableHelper.m149489c(this, disposable);
            }

            /* JADX INFO: renamed from: b */
            void m149939b() {
                DisposableHelper.m149487a(this);
            }

            @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
            public void onComplete() {
                this.f172910b.m149937b();
            }

            @Override // io.reactivex.CompletableObserver
            public void onError(Throwable th) {
                this.f172910b.m149938c(th);
            }
        }

        ConcatMapCompletableObserver(CompletableObserver completableObserver, Function function, ErrorMode errorMode, int i3) {
            this.f172898b = completableObserver;
            this.f172899c = function;
            this.f172900d = errorMode;
            this.f172903h = i3;
            this.f172904i = new SpscArrayQueue(i3);
        }

        /* JADX INFO: renamed from: a */
        void m149936a() {
            if (getAndIncrement() != 0) {
                return;
            }
            while (!this.f172908m) {
                if (!this.f172906k) {
                    if (this.f172900d == ErrorMode.BOUNDARY && this.f172901f.get() != null) {
                        this.f172904i.clear();
                        this.f172898b.onError(this.f172901f.m150437b());
                        return;
                    }
                    boolean z2 = this.f172907l;
                    Object objPoll = this.f172904i.poll();
                    boolean z3 = objPoll == null;
                    if (z2 && z3) {
                        Throwable thM150437b = this.f172901f.m150437b();
                        if (thM150437b != null) {
                            this.f172898b.onError(thM150437b);
                            return;
                        } else {
                            this.f172898b.onComplete();
                            return;
                        }
                    }
                    if (!z3) {
                        int i3 = this.f172903h;
                        int i4 = i3 - (i3 >> 1);
                        int i5 = this.f172909n + 1;
                        if (i5 == i4) {
                            this.f172909n = 0;
                            this.f172905j.request(i4);
                        } else {
                            this.f172909n = i5;
                        }
                        try {
                            CompletableSource completableSource = (CompletableSource) ObjectHelper.m149532d(this.f172899c.apply(objPoll), "The mapper returned a null CompletableSource");
                            this.f172906k = true;
                            completableSource.mo149356b(this.f172902g);
                        } catch (Throwable th) {
                            Exceptions.m149474b(th);
                            this.f172904i.clear();
                            this.f172905j.cancel();
                            this.f172901f.m150436a(th);
                            this.f172898b.onError(this.f172901f.m150437b());
                            return;
                        }
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            this.f172904i.clear();
        }

        /* JADX INFO: renamed from: b */
        void m149937b() {
            this.f172906k = false;
            m149936a();
        }

        /* JADX INFO: renamed from: c */
        void m149938c(Throwable th) {
            if (!this.f172901f.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (this.f172900d != ErrorMode.IMMEDIATE) {
                this.f172906k = false;
                m149936a();
                return;
            }
            this.f172905j.cancel();
            Throwable thM150437b = this.f172901f.m150437b();
            if (thM150437b != ExceptionHelper.f175049a) {
                this.f172898b.onError(thM150437b);
            }
            if (getAndIncrement() == 0) {
                this.f172904i.clear();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f172908m;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f172908m = true;
            this.f172905j.cancel();
            this.f172902g.m149939b();
            if (getAndIncrement() == 0) {
                this.f172904i.clear();
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f172905j, subscription)) {
                this.f172905j = subscription;
                this.f172898b.mo149358a(this);
                subscription.request(this.f172903h);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f172907l = true;
            m149936a();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (!this.f172901f.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (this.f172900d != ErrorMode.IMMEDIATE) {
                this.f172907l = true;
                m149936a();
                return;
            }
            this.f172902g.m149939b();
            Throwable thM150437b = this.f172901f.m150437b();
            if (thM150437b != ExceptionHelper.f175049a) {
                this.f172898b.onError(thM150437b);
            }
            if (getAndIncrement() == 0) {
                this.f172904i.clear();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f172904i.offer(obj)) {
                m149936a();
            } else {
                this.f172905j.cancel();
                onError(new MissingBackpressureException("Queue full?!"));
            }
        }
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    protected void mo149357c(CompletableObserver completableObserver) {
        this.f172894b.m149379v(new ConcatMapCompletableObserver(completableObserver, this.f172895c, this.f172896d, this.f172897f));
    }
}
