package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: loaded from: classes8.dex */
public final class MaybeHide<T> extends AbstractMaybeWithUpstream<T, T> {

    /* JADX INFO: loaded from: classes3.dex */
    static final class HideMaybeObserver<T> implements MaybeObserver<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f172742b;

        /* JADX INFO: renamed from: c */
        Disposable f172743c;

        HideMaybeObserver(MaybeObserver maybeObserver) {
            this.f172742b = maybeObserver;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f172743c, disposable)) {
                this.f172743c = disposable;
                this.f172742b.mo149387a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f172743c.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f172743c.dispose();
            this.f172743c = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            this.f172742b.onComplete();
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            this.f172742b.onError(th);
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            this.f172742b.onSuccess(obj);
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        this.f172558b.mo149385b(new HideMaybeObserver(maybeObserver));
    }
}
