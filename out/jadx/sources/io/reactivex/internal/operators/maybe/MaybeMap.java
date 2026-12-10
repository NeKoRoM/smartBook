package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;

/* JADX INFO: loaded from: classes10.dex */
public final class MaybeMap<T, R> extends AbstractMaybeWithUpstream<T, R> {

    /* JADX INFO: renamed from: c */
    final Function f172756c;

    /* JADX INFO: loaded from: classes12.dex */
    static final class MapMaybeObserver<T, R> implements MaybeObserver<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f172757b;

        /* JADX INFO: renamed from: c */
        final Function f172758c;

        /* JADX INFO: renamed from: d */
        Disposable f172759d;

        MapMaybeObserver(MaybeObserver maybeObserver, Function function) {
            this.f172757b = maybeObserver;
            this.f172758c = function;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f172759d, disposable)) {
                this.f172759d = disposable;
                this.f172757b.mo149387a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f172759d.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            Disposable disposable = this.f172759d;
            this.f172759d = DisposableHelper.DISPOSED;
            disposable.dispose();
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            this.f172757b.onComplete();
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            this.f172757b.onError(th);
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            try {
                this.f172757b.onSuccess(ObjectHelper.m149532d(this.f172758c.apply(obj), "The mapper returned a null item"));
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f172757b.onError(th);
            }
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        this.f172558b.mo149385b(new MapMaybeObserver(maybeObserver, this.f172756c));
    }
}
