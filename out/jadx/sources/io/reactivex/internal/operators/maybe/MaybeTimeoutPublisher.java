package io.reactivex.internal.operators.maybe;

import io.reactivex.FlowableSubscriber;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes6.dex */
public final class MaybeTimeoutPublisher<T, U> extends AbstractMaybeWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final Publisher f172837c;

    /* JADX INFO: renamed from: d */
    final MaybeSource f172838d;

    /* JADX INFO: loaded from: classes14.dex */
    static final class TimeoutFallbackMaybeObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T> {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f172839b;

        TimeoutFallbackMaybeObserver(MaybeObserver maybeObserver) {
            this.f172839b = maybeObserver;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            DisposableHelper.m149492i(this, disposable);
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            this.f172839b.onComplete();
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            this.f172839b.onError(th);
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            this.f172839b.onSuccess(obj);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static final class TimeoutMainMaybeObserver<T, U> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f172840b;

        /* JADX INFO: renamed from: c */
        final TimeoutOtherMaybeObserver f172841c = new TimeoutOtherMaybeObserver(this);

        /* JADX INFO: renamed from: d */
        final MaybeSource f172842d;

        /* JADX INFO: renamed from: f */
        final TimeoutFallbackMaybeObserver f172843f;

        TimeoutMainMaybeObserver(MaybeObserver maybeObserver, MaybeSource maybeSource) {
            this.f172840b = maybeObserver;
            this.f172842d = maybeSource;
            this.f172843f = maybeSource != null ? new TimeoutFallbackMaybeObserver(maybeObserver) : null;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            DisposableHelper.m149492i(this, disposable);
        }

        /* JADX INFO: renamed from: b */
        public void m149925b() {
            if (DisposableHelper.m149487a(this)) {
                MaybeSource maybeSource = this.f172842d;
                if (maybeSource == null) {
                    this.f172840b.onError(new TimeoutException());
                } else {
                    maybeSource.mo149385b(this.f172843f);
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public void m149926c(Throwable th) {
            if (DisposableHelper.m149487a(this)) {
                this.f172840b.onError(th);
            } else {
                RxJavaPlugins.m150538s(th);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return DisposableHelper.m149488b(get());
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.m149487a(this);
            SubscriptionHelper.m150419a(this.f172841c);
            TimeoutFallbackMaybeObserver timeoutFallbackMaybeObserver = this.f172843f;
            if (timeoutFallbackMaybeObserver != null) {
                DisposableHelper.m149487a(timeoutFallbackMaybeObserver);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            SubscriptionHelper.m150419a(this.f172841c);
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (getAndSet(disposableHelper) != disposableHelper) {
                this.f172840b.onComplete();
            }
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            SubscriptionHelper.m150419a(this.f172841c);
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (getAndSet(disposableHelper) != disposableHelper) {
                this.f172840b.onError(th);
            } else {
                RxJavaPlugins.m150538s(th);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            SubscriptionHelper.m150419a(this.f172841c);
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (getAndSet(disposableHelper) != disposableHelper) {
                this.f172840b.onSuccess(obj);
            }
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static final class TimeoutOtherMaybeObserver<T, U> extends AtomicReference<Subscription> implements FlowableSubscriber<Object> {

        /* JADX INFO: renamed from: b */
        final TimeoutMainMaybeObserver f172844b;

        TimeoutOtherMaybeObserver(TimeoutMainMaybeObserver timeoutMainMaybeObserver) {
            this.f172844b = timeoutMainMaybeObserver;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            SubscriptionHelper.m150425i(this, subscription, Long.MAX_VALUE);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f172844b.m149925b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f172844b.m149926c(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            get().cancel();
            this.f172844b.m149925b();
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        TimeoutMainMaybeObserver timeoutMainMaybeObserver = new TimeoutMainMaybeObserver(maybeObserver, this.f172838d);
        maybeObserver.mo149387a(timeoutMainMaybeObserver);
        this.f172837c.mo149366f(timeoutMainMaybeObserver.f172841c);
        this.f172558b.mo149385b(timeoutMainMaybeObserver);
    }
}
