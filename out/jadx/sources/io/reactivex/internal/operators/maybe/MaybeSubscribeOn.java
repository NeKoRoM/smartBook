package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class MaybeSubscribeOn<T> extends AbstractMaybeWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final Scheduler f172805c;

    /* JADX INFO: loaded from: classes12.dex */
    static final class SubscribeOnMaybeObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final SequentialDisposable f172806b = new SequentialDisposable();

        /* JADX INFO: renamed from: c */
        final MaybeObserver f172807c;

        SubscribeOnMaybeObserver(MaybeObserver maybeObserver) {
            this.f172807c = maybeObserver;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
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
            this.f172806b.dispose();
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            this.f172807c.onComplete();
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            this.f172807c.onError(th);
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            this.f172807c.onSuccess(obj);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static final class SubscribeTask<T> implements Runnable {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f172808b;

        /* JADX INFO: renamed from: c */
        final MaybeSource f172809c;

        SubscribeTask(MaybeObserver maybeObserver, MaybeSource maybeSource) {
            this.f172808b = maybeObserver;
            this.f172809c = maybeSource;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f172809c.mo149385b(this.f172808b);
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        SubscribeOnMaybeObserver subscribeOnMaybeObserver = new SubscribeOnMaybeObserver(maybeObserver);
        maybeObserver.mo149387a(subscribeOnMaybeObserver);
        subscribeOnMaybeObserver.f172806b.m149505a(this.f172805c.mo149432f(new SubscribeTask(subscribeOnMaybeObserver, this.f172558b)));
    }
}
