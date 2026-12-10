package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: loaded from: classes6.dex */
public final class MaybeFilterSingle<T> extends Maybe<T> {

    /* JADX INFO: renamed from: b */
    final SingleSource f172671b;

    /* JADX INFO: renamed from: c */
    final Predicate f172672c;

    /* JADX INFO: loaded from: classes7.dex */
    static final class FilterMaybeObserver<T> implements SingleObserver<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f172673b;

        /* JADX INFO: renamed from: c */
        final Predicate f172674c;

        /* JADX INFO: renamed from: d */
        Disposable f172675d;

        FilterMaybeObserver(MaybeObserver maybeObserver, Predicate predicate) {
            this.f172673b = maybeObserver;
            this.f172674c = predicate;
        }

        @Override // io.reactivex.SingleObserver
        /* JADX INFO: renamed from: a */
        public void mo149442a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f172675d, disposable)) {
                this.f172675d = disposable;
                this.f172673b.mo149387a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f172675d.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            Disposable disposable = this.f172675d;
            this.f172675d = DisposableHelper.DISPOSED;
            disposable.dispose();
        }

        @Override // io.reactivex.SingleObserver
        public void onError(Throwable th) {
            this.f172673b.onError(th);
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(Object obj) {
            try {
                if (this.f172674c.test(obj)) {
                    this.f172673b.onSuccess(obj);
                } else {
                    this.f172673b.onComplete();
                }
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f172673b.onError(th);
            }
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        this.f172671b.mo149440b(new FilterMaybeObserver(maybeObserver, this.f172672c));
    }
}
