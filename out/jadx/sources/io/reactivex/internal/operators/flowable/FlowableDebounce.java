package io.reactivex.internal.operators.flowable;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subscribers.DisposableSubscriber;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableDebounce<T, U> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final Function f171317d;

    /* JADX INFO: loaded from: classes7.dex */
    static final class DebounceSubscriber<T, U> extends AtomicLong implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f171318b;

        /* JADX INFO: renamed from: c */
        final Function f171319c;

        /* JADX INFO: renamed from: d */
        Subscription f171320d;

        /* JADX INFO: renamed from: f */
        final AtomicReference f171321f = new AtomicReference();

        /* JADX INFO: renamed from: g */
        volatile long f171322g;

        /* JADX INFO: renamed from: h */
        boolean f171323h;

        /* JADX INFO: loaded from: classes13.dex */
        static final class DebounceInnerSubscriber<T, U> extends DisposableSubscriber<U> {

            /* JADX INFO: renamed from: c */
            final DebounceSubscriber f171324c;

            /* JADX INFO: renamed from: d */
            final long f171325d;

            /* JADX INFO: renamed from: f */
            final Object f171326f;

            /* JADX INFO: renamed from: g */
            boolean f171327g;

            /* JADX INFO: renamed from: h */
            final AtomicBoolean f171328h = new AtomicBoolean();

            DebounceInnerSubscriber(DebounceSubscriber debounceSubscriber, long j3, Object obj) {
                this.f171324c = debounceSubscriber;
                this.f171325d = j3;
                this.f171326f = obj;
            }

            /* JADX INFO: renamed from: c */
            void m149643c() {
                if (this.f171328h.compareAndSet(false, true)) {
                    this.f171324c.m149642a(this.f171325d, this.f171326f);
                }
            }

            @Override // org.reactivestreams.Subscriber
            public void onComplete() {
                if (this.f171327g) {
                    return;
                }
                this.f171327g = true;
                m149643c();
            }

            @Override // org.reactivestreams.Subscriber
            public void onError(Throwable th) {
                if (this.f171327g) {
                    RxJavaPlugins.m150538s(th);
                } else {
                    this.f171327g = true;
                    this.f171324c.onError(th);
                }
            }

            @Override // org.reactivestreams.Subscriber
            public void onNext(Object obj) {
                if (this.f171327g) {
                    return;
                }
                this.f171327g = true;
                m150642a();
                m149643c();
            }
        }

        DebounceSubscriber(Subscriber subscriber, Function function) {
            this.f171318b = subscriber;
            this.f171319c = function;
        }

        /* JADX INFO: renamed from: a */
        void m149642a(long j3, Object obj) {
            if (j3 == this.f171322g) {
                if (get() != 0) {
                    this.f171318b.onNext(obj);
                    BackpressureHelper.m150442e(this, 1L);
                } else {
                    cancel();
                    this.f171318b.onError(new MissingBackpressureException("Could not deliver value due to lack of requests"));
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f171320d.cancel();
            DisposableHelper.m149487a(this.f171321f);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171320d, subscription)) {
                this.f171320d = subscription;
                this.f171318b.mo149384e(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f171323h) {
                return;
            }
            this.f171323h = true;
            Disposable disposable = (Disposable) this.f171321f.get();
            if (DisposableHelper.m149488b(disposable)) {
                return;
            }
            DebounceInnerSubscriber debounceInnerSubscriber = (DebounceInnerSubscriber) disposable;
            if (debounceInnerSubscriber != null) {
                debounceInnerSubscriber.m149643c();
            }
            DisposableHelper.m149487a(this.f171321f);
            this.f171318b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            DisposableHelper.m149487a(this.f171321f);
            this.f171318b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f171323h) {
                return;
            }
            long j3 = this.f171322g + 1;
            this.f171322g = j3;
            Disposable disposable = (Disposable) this.f171321f.get();
            if (disposable != null) {
                disposable.dispose();
            }
            try {
                Publisher publisher = (Publisher) ObjectHelper.m149532d(this.f171319c.apply(obj), "The publisher supplied is null");
                DebounceInnerSubscriber debounceInnerSubscriber = new DebounceInnerSubscriber(this, j3, obj);
                if (AbstractC0565k.m3758a(this.f171321f, disposable, debounceInnerSubscriber)) {
                    publisher.mo149366f(debounceInnerSubscriber);
                }
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                cancel();
                this.f171318b.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            if (SubscriptionHelper.m150426j(j3)) {
                BackpressureHelper.m150438a(this, j3);
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171006c.m149379v(new DebounceSubscriber(new SerializedSubscriber(subscriber), this.f171317d));
    }
}
