package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: loaded from: classes.dex */
public final class MaybeOnErrorComplete<T> extends AbstractMaybeWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final Predicate f172781c;

    /* JADX INFO: loaded from: classes3.dex */
    static final class OnErrorCompleteMaybeObserver<T> implements MaybeObserver<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f172782b;

        /* JADX INFO: renamed from: c */
        final Predicate f172783c;

        /* JADX INFO: renamed from: d */
        Disposable f172784d;

        OnErrorCompleteMaybeObserver(MaybeObserver maybeObserver, Predicate predicate) {
            this.f172782b = maybeObserver;
            this.f172783c = predicate;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f172784d, disposable)) {
                this.f172784d = disposable;
                this.f172782b.mo149387a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f172784d.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f172784d.dispose();
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            this.f172782b.onComplete();
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            try {
                if (this.f172783c.test(th)) {
                    this.f172782b.onComplete();
                } else {
                    this.f172782b.onError(th);
                }
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                this.f172782b.onError(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            this.f172782b.onSuccess(obj);
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        this.f172558b.mo149385b(new OnErrorCompleteMaybeObserver(maybeObserver, this.f172781c));
    }
}
