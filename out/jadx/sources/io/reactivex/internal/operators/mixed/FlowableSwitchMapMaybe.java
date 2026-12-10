package io.reactivex.internal.operators.mixed;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableSwitchMapMaybe<T, R> extends Flowable<R> {

    /* JADX INFO: renamed from: c */
    final Flowable f172963c;

    /* JADX INFO: renamed from: d */
    final Function f172964d;

    /* JADX INFO: renamed from: f */
    final boolean f172965f;

    /* JADX INFO: loaded from: classes10.dex */
    static final class SwitchMapMaybeSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: m */
        static final SwitchMapMaybeObserver f172966m = new SwitchMapMaybeObserver(null);

        /* JADX INFO: renamed from: b */
        final Subscriber f172967b;

        /* JADX INFO: renamed from: c */
        final Function f172968c;

        /* JADX INFO: renamed from: d */
        final boolean f172969d;

        /* JADX INFO: renamed from: f */
        final AtomicThrowable f172970f = new AtomicThrowable();

        /* JADX INFO: renamed from: g */
        final AtomicLong f172971g = new AtomicLong();

        /* JADX INFO: renamed from: h */
        final AtomicReference f172972h = new AtomicReference();

        /* JADX INFO: renamed from: i */
        Subscription f172973i;

        /* JADX INFO: renamed from: j */
        volatile boolean f172974j;

        /* JADX INFO: renamed from: k */
        volatile boolean f172975k;

        /* JADX INFO: renamed from: l */
        long f172976l;

        /* JADX INFO: loaded from: classes9.dex */
        static final class SwitchMapMaybeObserver<R> extends AtomicReference<Disposable> implements MaybeObserver<R> {

            /* JADX INFO: renamed from: b */
            final SwitchMapMaybeSubscriber f172977b;

            /* JADX INFO: renamed from: c */
            volatile Object f172978c;

            SwitchMapMaybeObserver(SwitchMapMaybeSubscriber switchMapMaybeSubscriber) {
                this.f172977b = switchMapMaybeSubscriber;
            }

            @Override // io.reactivex.MaybeObserver
            /* JADX INFO: renamed from: a */
            public void mo149387a(Disposable disposable) {
                DisposableHelper.m149492i(this, disposable);
            }

            /* JADX INFO: renamed from: b */
            void m149957b() {
                DisposableHelper.m149487a(this);
            }

            @Override // io.reactivex.MaybeObserver
            public void onComplete() {
                this.f172977b.m149955c(this);
            }

            @Override // io.reactivex.MaybeObserver
            public void onError(Throwable th) {
                this.f172977b.m149956d(this, th);
            }

            @Override // io.reactivex.MaybeObserver
            public void onSuccess(Object obj) {
                this.f172978c = obj;
                this.f172977b.m149954b();
            }
        }

        SwitchMapMaybeSubscriber(Subscriber subscriber, Function function, boolean z2) {
            this.f172967b = subscriber;
            this.f172968c = function;
            this.f172969d = z2;
        }

        /* JADX INFO: renamed from: a */
        void m149953a() {
            AtomicReference atomicReference = this.f172972h;
            SwitchMapMaybeObserver switchMapMaybeObserver = f172966m;
            SwitchMapMaybeObserver switchMapMaybeObserver2 = (SwitchMapMaybeObserver) atomicReference.getAndSet(switchMapMaybeObserver);
            if (switchMapMaybeObserver2 == null || switchMapMaybeObserver2 == switchMapMaybeObserver) {
                return;
            }
            switchMapMaybeObserver2.m149957b();
        }

        /* JADX INFO: renamed from: b */
        void m149954b() {
            if (getAndIncrement() != 0) {
                return;
            }
            Subscriber subscriber = this.f172967b;
            AtomicThrowable atomicThrowable = this.f172970f;
            AtomicReference atomicReference = this.f172972h;
            AtomicLong atomicLong = this.f172971g;
            long j3 = this.f172976l;
            int iAddAndGet = 1;
            while (!this.f172975k) {
                if (atomicThrowable.get() != null && !this.f172969d) {
                    subscriber.onError(atomicThrowable.m150437b());
                    return;
                }
                boolean z2 = this.f172974j;
                SwitchMapMaybeObserver switchMapMaybeObserver = (SwitchMapMaybeObserver) atomicReference.get();
                boolean z3 = switchMapMaybeObserver == null;
                if (z2 && z3) {
                    Throwable thM150437b = atomicThrowable.m150437b();
                    if (thM150437b != null) {
                        subscriber.onError(thM150437b);
                        return;
                    } else {
                        subscriber.onComplete();
                        return;
                    }
                }
                if (z3 || switchMapMaybeObserver.f172978c == null || j3 == atomicLong.get()) {
                    this.f172976l = j3;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    AbstractC0565k.m3758a(atomicReference, switchMapMaybeObserver, null);
                    subscriber.onNext(switchMapMaybeObserver.f172978c);
                    j3++;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        void m149955c(SwitchMapMaybeObserver switchMapMaybeObserver) {
            if (AbstractC0565k.m3758a(this.f172972h, switchMapMaybeObserver, null)) {
                m149954b();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f172975k = true;
            this.f172973i.cancel();
            m149953a();
        }

        /* JADX INFO: renamed from: d */
        void m149956d(SwitchMapMaybeObserver switchMapMaybeObserver, Throwable th) {
            if (!AbstractC0565k.m3758a(this.f172972h, switchMapMaybeObserver, null) || !this.f172970f.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (!this.f172969d) {
                this.f172973i.cancel();
                m149953a();
            }
            m149954b();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f172973i, subscription)) {
                this.f172973i = subscription;
                this.f172967b.mo149384e(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f172974j = true;
            m149954b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (!this.f172970f.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (!this.f172969d) {
                m149953a();
            }
            this.f172974j = true;
            m149954b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            SwitchMapMaybeObserver switchMapMaybeObserver;
            SwitchMapMaybeObserver switchMapMaybeObserver2 = (SwitchMapMaybeObserver) this.f172972h.get();
            if (switchMapMaybeObserver2 != null) {
                switchMapMaybeObserver2.m149957b();
            }
            try {
                MaybeSource maybeSource = (MaybeSource) ObjectHelper.m149532d(this.f172968c.apply(obj), "The mapper returned a null MaybeSource");
                SwitchMapMaybeObserver switchMapMaybeObserver3 = new SwitchMapMaybeObserver(this);
                do {
                    switchMapMaybeObserver = (SwitchMapMaybeObserver) this.f172972h.get();
                    if (switchMapMaybeObserver == f172966m) {
                        return;
                    }
                } while (!AbstractC0565k.m3758a(this.f172972h, switchMapMaybeObserver, switchMapMaybeObserver3));
                maybeSource.mo149385b(switchMapMaybeObserver3);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f172973i.cancel();
                this.f172972h.getAndSet(f172966m);
                onError(th);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            BackpressureHelper.m150438a(this.f172971g, j3);
            m149954b();
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f172963c.m149379v(new SwitchMapMaybeSubscriber(subscriber, this.f172964d, this.f172965f));
    }
}
