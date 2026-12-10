package io.reactivex.internal.operators.maybe;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class MaybeDelayWithCompletable<T> extends Maybe<T> {

    /* JADX INFO: renamed from: b */
    final MaybeSource f172631b;

    /* JADX INFO: renamed from: c */
    final CompletableSource f172632c;

    /* JADX INFO: loaded from: classes12.dex */
    static final class DelayWithMainObserver<T> implements MaybeObserver<T> {

        /* JADX INFO: renamed from: b */
        final AtomicReference f172633b;

        /* JADX INFO: renamed from: c */
        final MaybeObserver f172634c;

        DelayWithMainObserver(AtomicReference atomicReference, MaybeObserver maybeObserver) {
            this.f172633b = atomicReference;
            this.f172634c = maybeObserver;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            DisposableHelper.m149489c(this.f172633b, disposable);
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            this.f172634c.onComplete();
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            this.f172634c.onError(th);
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            this.f172634c.onSuccess(obj);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class OtherObserver<T> extends AtomicReference<Disposable> implements CompletableObserver, Disposable {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f172635b;

        /* JADX INFO: renamed from: c */
        final MaybeSource f172636c;

        OtherObserver(MaybeObserver maybeObserver, MaybeSource maybeSource) {
            this.f172635b = maybeObserver;
            this.f172636c = maybeSource;
        }

        @Override // io.reactivex.CompletableObserver
        /* JADX INFO: renamed from: a */
        public void mo149358a(Disposable disposable) {
            if (DisposableHelper.m149492i(this, disposable)) {
                this.f172635b.mo149387a(this);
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

        @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
        public void onComplete() {
            this.f172636c.mo149385b(new DelayWithMainObserver(this, this.f172635b));
        }

        @Override // io.reactivex.CompletableObserver
        public void onError(Throwable th) {
            this.f172635b.onError(th);
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        this.f172632c.mo149356b(new OtherObserver(maybeObserver, this.f172631b));
    }
}
