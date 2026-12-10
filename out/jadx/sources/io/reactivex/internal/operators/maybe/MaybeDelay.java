package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class MaybeDelay<T> extends AbstractMaybeWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final long f172610c;

    /* JADX INFO: renamed from: d */
    final TimeUnit f172611d;

    /* JADX INFO: renamed from: f */
    final Scheduler f172612f;

    /* JADX INFO: loaded from: classes9.dex */
    static final class DelayMaybeObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable, Runnable {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f172613b;

        /* JADX INFO: renamed from: c */
        final long f172614c;

        /* JADX INFO: renamed from: d */
        final TimeUnit f172615d;

        /* JADX INFO: renamed from: f */
        final Scheduler f172616f;

        /* JADX INFO: renamed from: g */
        Object f172617g;

        /* JADX INFO: renamed from: h */
        Throwable f172618h;

        DelayMaybeObserver(MaybeObserver maybeObserver, long j3, TimeUnit timeUnit, Scheduler scheduler) {
            this.f172613b = maybeObserver;
            this.f172614c = j3;
            this.f172615d = timeUnit;
            this.f172616f = scheduler;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            if (DisposableHelper.m149492i(this, disposable)) {
                this.f172613b.mo149387a(this);
            }
        }

        /* JADX INFO: renamed from: b */
        void m149900b() {
            DisposableHelper.m149489c(this, this.f172616f.mo149433g(this, this.f172614c, this.f172615d));
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return DisposableHelper.m149488b(get());
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.m149487a(this);
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            m149900b();
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            this.f172618h = th;
            m149900b();
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            this.f172617g = obj;
            m149900b();
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.f172618h;
            if (th != null) {
                this.f172613b.onError(th);
                return;
            }
            Object obj = this.f172617g;
            if (obj != null) {
                this.f172613b.onSuccess(obj);
            } else {
                this.f172613b.onComplete();
            }
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        this.f172558b.mo149385b(new DelayMaybeObserver(maybeObserver, this.f172610c, this.f172611d, this.f172612f));
    }
}
