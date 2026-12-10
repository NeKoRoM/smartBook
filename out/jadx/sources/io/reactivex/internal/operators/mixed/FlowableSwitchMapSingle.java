package io.reactivex.internal.operators.mixed;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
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

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableSwitchMapSingle<T, R> extends Flowable<R> {

    /* JADX INFO: renamed from: c */
    final Flowable f172979c;

    /* JADX INFO: renamed from: d */
    final Function f172980d;

    /* JADX INFO: renamed from: f */
    final boolean f172981f;

    /* JADX INFO: loaded from: classes2.dex */
    static final class SwitchMapSingleSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: m */
        static final SwitchMapSingleObserver f172982m = new SwitchMapSingleObserver(null);

        /* JADX INFO: renamed from: b */
        final Subscriber f172983b;

        /* JADX INFO: renamed from: c */
        final Function f172984c;

        /* JADX INFO: renamed from: d */
        final boolean f172985d;

        /* JADX INFO: renamed from: f */
        final AtomicThrowable f172986f = new AtomicThrowable();

        /* JADX INFO: renamed from: g */
        final AtomicLong f172987g = new AtomicLong();

        /* JADX INFO: renamed from: h */
        final AtomicReference f172988h = new AtomicReference();

        /* JADX INFO: renamed from: i */
        Subscription f172989i;

        /* JADX INFO: renamed from: j */
        volatile boolean f172990j;

        /* JADX INFO: renamed from: k */
        volatile boolean f172991k;

        /* JADX INFO: renamed from: l */
        long f172992l;

        /* JADX INFO: loaded from: classes11.dex */
        static final class SwitchMapSingleObserver<R> extends AtomicReference<Disposable> implements SingleObserver<R> {

            /* JADX INFO: renamed from: b */
            final SwitchMapSingleSubscriber f172993b;

            /* JADX INFO: renamed from: c */
            volatile Object f172994c;

            SwitchMapSingleObserver(SwitchMapSingleSubscriber switchMapSingleSubscriber) {
                this.f172993b = switchMapSingleSubscriber;
            }

            @Override // io.reactivex.SingleObserver
            /* JADX INFO: renamed from: a */
            public void mo149442a(Disposable disposable) {
                DisposableHelper.m149492i(this, disposable);
            }

            /* JADX INFO: renamed from: b */
            void m149961b() {
                DisposableHelper.m149487a(this);
            }

            @Override // io.reactivex.SingleObserver
            public void onError(Throwable th) {
                this.f172993b.m149960c(this, th);
            }

            @Override // io.reactivex.SingleObserver
            public void onSuccess(Object obj) {
                this.f172994c = obj;
                this.f172993b.m149959b();
            }
        }

        SwitchMapSingleSubscriber(Subscriber subscriber, Function function, boolean z2) {
            this.f172983b = subscriber;
            this.f172984c = function;
            this.f172985d = z2;
        }

        /* JADX INFO: renamed from: a */
        void m149958a() {
            AtomicReference atomicReference = this.f172988h;
            SwitchMapSingleObserver switchMapSingleObserver = f172982m;
            SwitchMapSingleObserver switchMapSingleObserver2 = (SwitchMapSingleObserver) atomicReference.getAndSet(switchMapSingleObserver);
            if (switchMapSingleObserver2 == null || switchMapSingleObserver2 == switchMapSingleObserver) {
                return;
            }
            switchMapSingleObserver2.m149961b();
        }

        /* JADX INFO: renamed from: b */
        void m149959b() {
            if (getAndIncrement() != 0) {
                return;
            }
            Subscriber subscriber = this.f172983b;
            AtomicThrowable atomicThrowable = this.f172986f;
            AtomicReference atomicReference = this.f172988h;
            AtomicLong atomicLong = this.f172987g;
            long j3 = this.f172992l;
            int iAddAndGet = 1;
            while (!this.f172991k) {
                if (atomicThrowable.get() != null && !this.f172985d) {
                    subscriber.onError(atomicThrowable.m150437b());
                    return;
                }
                boolean z2 = this.f172990j;
                SwitchMapSingleObserver switchMapSingleObserver = (SwitchMapSingleObserver) atomicReference.get();
                boolean z3 = switchMapSingleObserver == null;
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
                if (z3 || switchMapSingleObserver.f172994c == null || j3 == atomicLong.get()) {
                    this.f172992l = j3;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    AbstractC0565k.m3758a(atomicReference, switchMapSingleObserver, null);
                    subscriber.onNext(switchMapSingleObserver.f172994c);
                    j3++;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        void m149960c(SwitchMapSingleObserver switchMapSingleObserver, Throwable th) {
            if (!AbstractC0565k.m3758a(this.f172988h, switchMapSingleObserver, null) || !this.f172986f.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (!this.f172985d) {
                this.f172989i.cancel();
                m149958a();
            }
            m149959b();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f172991k = true;
            this.f172989i.cancel();
            m149958a();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f172989i, subscription)) {
                this.f172989i = subscription;
                this.f172983b.mo149384e(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f172990j = true;
            m149959b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (!this.f172986f.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (!this.f172985d) {
                m149958a();
            }
            this.f172990j = true;
            m149959b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            SwitchMapSingleObserver switchMapSingleObserver;
            SwitchMapSingleObserver switchMapSingleObserver2 = (SwitchMapSingleObserver) this.f172988h.get();
            if (switchMapSingleObserver2 != null) {
                switchMapSingleObserver2.m149961b();
            }
            try {
                SingleSource singleSource = (SingleSource) ObjectHelper.m149532d(this.f172984c.apply(obj), "The mapper returned a null SingleSource");
                SwitchMapSingleObserver switchMapSingleObserver3 = new SwitchMapSingleObserver(this);
                do {
                    switchMapSingleObserver = (SwitchMapSingleObserver) this.f172988h.get();
                    if (switchMapSingleObserver == f172982m) {
                        return;
                    }
                } while (!AbstractC0565k.m3758a(this.f172988h, switchMapSingleObserver, switchMapSingleObserver3));
                singleSource.mo149440b(switchMapSingleObserver3);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f172989i.cancel();
                this.f172988h.getAndSet(f172982m);
                onError(th);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            BackpressureHelper.m150438a(this.f172987g, j3);
            m149959b();
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f172979c.m149379v(new SwitchMapSingleSubscriber(subscriber, this.f172980d, this.f172981f));
    }
}
