package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: loaded from: classes6.dex */
public final class MaybeFilter<T> extends AbstractMaybeWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final Predicate f172667c;

    /* JADX INFO: loaded from: classes14.dex */
    static final class FilterMaybeObserver<T> implements MaybeObserver<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f172668b;

        /* JADX INFO: renamed from: c */
        final Predicate f172669c;

        /* JADX INFO: renamed from: d */
        Disposable f172670d;

        FilterMaybeObserver(MaybeObserver maybeObserver, Predicate predicate) {
            this.f172668b = maybeObserver;
            this.f172669c = predicate;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f172670d, disposable)) {
                this.f172670d = disposable;
                this.f172668b.mo149387a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f172670d.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            Disposable disposable = this.f172670d;
            this.f172670d = DisposableHelper.DISPOSED;
            disposable.dispose();
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            this.f172668b.onComplete();
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            this.f172668b.onError(th);
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            try {
                if (this.f172669c.test(obj)) {
                    this.f172668b.onSuccess(obj);
                } else {
                    this.f172668b.onComplete();
                }
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f172668b.onError(th);
            }
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        this.f172558b.mo149385b(new FilterMaybeObserver(maybeObserver, this.f172667c));
    }
}
