package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class MaybeTimeoutMaybe<T, U> extends AbstractMaybeWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final MaybeSource f172829c;

    /* JADX INFO: renamed from: d */
    final MaybeSource f172830d;

    /* JADX INFO: loaded from: classes9.dex */
    static final class TimeoutFallbackMaybeObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T> {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f172831b;

        TimeoutFallbackMaybeObserver(MaybeObserver maybeObserver) {
            this.f172831b = maybeObserver;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            DisposableHelper.m149492i(this, disposable);
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            this.f172831b.onComplete();
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            this.f172831b.onError(th);
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            this.f172831b.onSuccess(obj);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static final class TimeoutMainMaybeObserver<T, U> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f172832b;

        /* JADX INFO: renamed from: c */
        final TimeoutOtherMaybeObserver f172833c = new TimeoutOtherMaybeObserver(this);

        /* JADX INFO: renamed from: d */
        final MaybeSource f172834d;

        /* JADX INFO: renamed from: f */
        final TimeoutFallbackMaybeObserver f172835f;

        TimeoutMainMaybeObserver(MaybeObserver maybeObserver, MaybeSource maybeSource) {
            this.f172832b = maybeObserver;
            this.f172834d = maybeSource;
            this.f172835f = maybeSource != null ? new TimeoutFallbackMaybeObserver(maybeObserver) : null;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            DisposableHelper.m149492i(this, disposable);
        }

        /* JADX INFO: renamed from: b */
        public void m149923b() {
            if (DisposableHelper.m149487a(this)) {
                MaybeSource maybeSource = this.f172834d;
                if (maybeSource == null) {
                    this.f172832b.onError(new TimeoutException());
                } else {
                    maybeSource.mo149385b(this.f172835f);
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public void m149924c(Throwable th) {
            if (DisposableHelper.m149487a(this)) {
                this.f172832b.onError(th);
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
            DisposableHelper.m149487a(this.f172833c);
            TimeoutFallbackMaybeObserver timeoutFallbackMaybeObserver = this.f172835f;
            if (timeoutFallbackMaybeObserver != null) {
                DisposableHelper.m149487a(timeoutFallbackMaybeObserver);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            DisposableHelper.m149487a(this.f172833c);
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (getAndSet(disposableHelper) != disposableHelper) {
                this.f172832b.onComplete();
            }
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            DisposableHelper.m149487a(this.f172833c);
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (getAndSet(disposableHelper) != disposableHelper) {
                this.f172832b.onError(th);
            } else {
                RxJavaPlugins.m150538s(th);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            DisposableHelper.m149487a(this.f172833c);
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (getAndSet(disposableHelper) != disposableHelper) {
                this.f172832b.onSuccess(obj);
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static final class TimeoutOtherMaybeObserver<T, U> extends AtomicReference<Disposable> implements MaybeObserver<Object> {

        /* JADX INFO: renamed from: b */
        final TimeoutMainMaybeObserver f172836b;

        TimeoutOtherMaybeObserver(TimeoutMainMaybeObserver timeoutMainMaybeObserver) {
            this.f172836b = timeoutMainMaybeObserver;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            DisposableHelper.m149492i(this, disposable);
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            this.f172836b.m149923b();
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            this.f172836b.m149924c(th);
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            this.f172836b.m149923b();
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        TimeoutMainMaybeObserver timeoutMainMaybeObserver = new TimeoutMainMaybeObserver(maybeObserver, this.f172830d);
        maybeObserver.mo149387a(timeoutMainMaybeObserver);
        this.f172829c.mo149385b(timeoutMainMaybeObserver.f172833c);
        this.f172558b.mo149385b(timeoutMainMaybeObserver);
    }
}
