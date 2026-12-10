package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes14.dex */
public final class MaybeObserveOn<T> extends AbstractMaybeWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final Scheduler f172776c;

    /* JADX INFO: loaded from: classes10.dex */
    static final class ObserveOnMaybeObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable, Runnable {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f172777b;

        /* JADX INFO: renamed from: c */
        final Scheduler f172778c;

        /* JADX INFO: renamed from: d */
        Object f172779d;

        /* JADX INFO: renamed from: f */
        Throwable f172780f;

        ObserveOnMaybeObserver(MaybeObserver maybeObserver, Scheduler scheduler) {
            this.f172777b = maybeObserver;
            this.f172778c = scheduler;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            if (DisposableHelper.m149492i(this, disposable)) {
                this.f172777b.mo149387a(this);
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
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            DisposableHelper.m149489c(this, this.f172778c.mo149432f(this));
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            this.f172780f = th;
            DisposableHelper.m149489c(this, this.f172778c.mo149432f(this));
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            this.f172779d = obj;
            DisposableHelper.m149489c(this, this.f172778c.mo149432f(this));
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.f172780f;
            if (th != null) {
                this.f172780f = null;
                this.f172777b.onError(th);
                return;
            }
            Object obj = this.f172779d;
            if (obj == null) {
                this.f172777b.onComplete();
            } else {
                this.f172779d = null;
                this.f172777b.onSuccess(obj);
            }
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        this.f172558b.mo149385b(new ObserveOnMaybeObserver(maybeObserver, this.f172776c));
    }
}
