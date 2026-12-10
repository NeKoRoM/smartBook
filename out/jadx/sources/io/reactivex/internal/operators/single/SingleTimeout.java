package io.reactivex.internal.operators.single;

import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
public final class SingleTimeout<T> extends Single<T> {

    /* JADX INFO: renamed from: b */
    final SingleSource f174770b;

    /* JADX INFO: renamed from: c */
    final long f174771c;

    /* JADX INFO: renamed from: d */
    final TimeUnit f174772d;

    /* JADX INFO: renamed from: f */
    final Scheduler f174773f;

    /* JADX INFO: renamed from: g */
    final SingleSource f174774g;

    /* JADX INFO: loaded from: classes7.dex */
    static final class TimeoutMainObserver<T> extends AtomicReference<Disposable> implements SingleObserver<T>, Runnable, Disposable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f174775b;

        /* JADX INFO: renamed from: c */
        final AtomicReference f174776c = new AtomicReference();

        /* JADX INFO: renamed from: d */
        final TimeoutFallbackObserver f174777d;

        /* JADX INFO: renamed from: f */
        SingleSource f174778f;

        /* JADX INFO: renamed from: g */
        final long f174779g;

        /* JADX INFO: renamed from: h */
        final TimeUnit f174780h;

        /* JADX INFO: loaded from: classes14.dex */
        static final class TimeoutFallbackObserver<T> extends AtomicReference<Disposable> implements SingleObserver<T> {

            /* JADX INFO: renamed from: b */
            final SingleObserver f174781b;

            TimeoutFallbackObserver(SingleObserver singleObserver) {
                this.f174781b = singleObserver;
            }

            @Override // io.reactivex.SingleObserver
            /* JADX INFO: renamed from: a */
            public void mo149442a(Disposable disposable) {
                DisposableHelper.m149492i(this, disposable);
            }

            @Override // io.reactivex.SingleObserver
            public void onError(Throwable th) {
                this.f174781b.onError(th);
            }

            @Override // io.reactivex.SingleObserver
            public void onSuccess(Object obj) {
                this.f174781b.onSuccess(obj);
            }
        }

        TimeoutMainObserver(SingleObserver singleObserver, SingleSource singleSource, long j3, TimeUnit timeUnit) {
            this.f174775b = singleObserver;
            this.f174778f = singleSource;
            this.f174779g = j3;
            this.f174780h = timeUnit;
            if (singleSource != null) {
                this.f174777d = new TimeoutFallbackObserver(singleObserver);
            } else {
                this.f174777d = null;
            }
        }

        @Override // io.reactivex.SingleObserver
        /* JADX INFO: renamed from: a */
        public void mo149442a(Disposable disposable) {
            DisposableHelper.m149492i(this, disposable);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return DisposableHelper.m149488b(get());
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.m149487a(this);
            DisposableHelper.m149487a(this.f174776c);
            TimeoutFallbackObserver timeoutFallbackObserver = this.f174777d;
            if (timeoutFallbackObserver != null) {
                DisposableHelper.m149487a(timeoutFallbackObserver);
            }
        }

        @Override // io.reactivex.SingleObserver
        public void onError(Throwable th) {
            Disposable disposable = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (disposable == disposableHelper || !compareAndSet(disposable, disposableHelper)) {
                RxJavaPlugins.m150538s(th);
            } else {
                DisposableHelper.m149487a(this.f174776c);
                this.f174775b.onError(th);
            }
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(Object obj) {
            Disposable disposable = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (disposable == disposableHelper || !compareAndSet(disposable, disposableHelper)) {
                return;
            }
            DisposableHelper.m149487a(this.f174776c);
            this.f174775b.onSuccess(obj);
        }

        @Override // java.lang.Runnable
        public void run() {
            Disposable disposable = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (disposable == disposableHelper || !compareAndSet(disposable, disposableHelper)) {
                return;
            }
            if (disposable != null) {
                disposable.dispose();
            }
            SingleSource singleSource = this.f174778f;
            if (singleSource == null) {
                this.f174775b.onError(new TimeoutException(ExceptionHelper.m150458d(this.f174779g, this.f174780h)));
            } else {
                this.f174778f = null;
                singleSource.mo149440b(this.f174777d);
            }
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        TimeoutMainObserver timeoutMainObserver = new TimeoutMainObserver(singleObserver, this.f174774g, this.f174771c, this.f174772d);
        singleObserver.mo149442a(timeoutMainObserver);
        DisposableHelper.m149489c(timeoutMainObserver.f174776c, this.f174773f.mo149433g(timeoutMainObserver, this.f174771c, this.f174772d));
        this.f174770b.mo149440b(timeoutMainObserver);
    }
}
