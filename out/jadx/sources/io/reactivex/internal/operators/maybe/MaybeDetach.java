package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: loaded from: classes6.dex */
public final class MaybeDetach<T> extends AbstractMaybeWithUpstream<T, T> {

    /* JADX INFO: loaded from: classes7.dex */
    static final class DetachMaybeObserver<T> implements MaybeObserver<T>, Disposable {

        /* JADX INFO: renamed from: b */
        MaybeObserver f172637b;

        /* JADX INFO: renamed from: c */
        Disposable f172638c;

        DetachMaybeObserver(MaybeObserver maybeObserver) {
            this.f172637b = maybeObserver;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f172638c, disposable)) {
                this.f172638c = disposable;
                this.f172637b.mo149387a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f172638c.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f172637b = null;
            this.f172638c.dispose();
            this.f172638c = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            this.f172638c = DisposableHelper.DISPOSED;
            MaybeObserver maybeObserver = this.f172637b;
            if (maybeObserver != null) {
                this.f172637b = null;
                maybeObserver.onComplete();
            }
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            this.f172638c = DisposableHelper.DISPOSED;
            MaybeObserver maybeObserver = this.f172637b;
            if (maybeObserver != null) {
                this.f172637b = null;
                maybeObserver.onError(th);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            this.f172638c = DisposableHelper.DISPOSED;
            MaybeObserver maybeObserver = this.f172637b;
            if (maybeObserver != null) {
                this.f172637b = null;
                maybeObserver.onSuccess(obj);
            }
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        this.f172558b.mo149385b(new DetachMaybeObserver(maybeObserver));
    }
}
