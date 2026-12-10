package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class MaybeTakeUntilMaybe<T, U> extends AbstractMaybeWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final MaybeSource f172821c;

    /* JADX INFO: loaded from: classes10.dex */
    static final class TakeUntilMainMaybeObserver<T, U> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f172822b;

        /* JADX INFO: renamed from: c */
        final TakeUntilOtherMaybeObserver f172823c = new TakeUntilOtherMaybeObserver(this);

        /* JADX INFO: loaded from: classes8.dex */
        static final class TakeUntilOtherMaybeObserver<U> extends AtomicReference<Disposable> implements MaybeObserver<U> {

            /* JADX INFO: renamed from: b */
            final TakeUntilMainMaybeObserver f172824b;

            TakeUntilOtherMaybeObserver(TakeUntilMainMaybeObserver takeUntilMainMaybeObserver) {
                this.f172824b = takeUntilMainMaybeObserver;
            }

            @Override // io.reactivex.MaybeObserver
            /* JADX INFO: renamed from: a */
            public void mo149387a(Disposable disposable) {
                DisposableHelper.m149492i(this, disposable);
            }

            @Override // io.reactivex.MaybeObserver
            public void onComplete() {
                this.f172824b.m149919b();
            }

            @Override // io.reactivex.MaybeObserver
            public void onError(Throwable th) {
                this.f172824b.m149920c(th);
            }

            @Override // io.reactivex.MaybeObserver
            public void onSuccess(Object obj) {
                this.f172824b.m149919b();
            }
        }

        TakeUntilMainMaybeObserver(MaybeObserver maybeObserver) {
            this.f172822b = maybeObserver;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            DisposableHelper.m149492i(this, disposable);
        }

        /* JADX INFO: renamed from: b */
        void m149919b() {
            if (DisposableHelper.m149487a(this)) {
                this.f172822b.onComplete();
            }
        }

        /* JADX INFO: renamed from: c */
        void m149920c(Throwable th) {
            if (DisposableHelper.m149487a(this)) {
                this.f172822b.onError(th);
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
            DisposableHelper.m149487a(this.f172823c);
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            DisposableHelper.m149487a(this.f172823c);
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (getAndSet(disposableHelper) != disposableHelper) {
                this.f172822b.onComplete();
            }
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            DisposableHelper.m149487a(this.f172823c);
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (getAndSet(disposableHelper) != disposableHelper) {
                this.f172822b.onError(th);
            } else {
                RxJavaPlugins.m150538s(th);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            DisposableHelper.m149487a(this.f172823c);
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (getAndSet(disposableHelper) != disposableHelper) {
                this.f172822b.onSuccess(obj);
            }
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        TakeUntilMainMaybeObserver takeUntilMainMaybeObserver = new TakeUntilMainMaybeObserver(maybeObserver);
        maybeObserver.mo149387a(takeUntilMainMaybeObserver);
        this.f172821c.mo149385b(takeUntilMainMaybeObserver.f172823c);
        this.f172558b.mo149385b(takeUntilMainMaybeObserver);
    }
}
