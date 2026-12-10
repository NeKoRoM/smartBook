package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;

/* JADX INFO: loaded from: classes.dex */
public final class MaybeOnErrorReturn<T> extends AbstractMaybeWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final Function f172792c;

    /* JADX INFO: loaded from: classes11.dex */
    static final class OnErrorReturnMaybeObserver<T> implements MaybeObserver<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f172793b;

        /* JADX INFO: renamed from: c */
        final Function f172794c;

        /* JADX INFO: renamed from: d */
        Disposable f172795d;

        OnErrorReturnMaybeObserver(MaybeObserver maybeObserver, Function function) {
            this.f172793b = maybeObserver;
            this.f172794c = function;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f172795d, disposable)) {
                this.f172795d = disposable;
                this.f172793b.mo149387a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f172795d.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f172795d.dispose();
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            this.f172793b.onComplete();
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            try {
                this.f172793b.onSuccess(ObjectHelper.m149532d(this.f172794c.apply(th), "The valueSupplier returned a null value"));
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                this.f172793b.onError(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            this.f172793b.onSuccess(obj);
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        this.f172558b.mo149385b(new OnErrorReturnMaybeObserver(maybeObserver, this.f172792c));
    }
}
