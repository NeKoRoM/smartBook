package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;

/* JADX INFO: loaded from: classes6.dex */
public final class MaybeDoOnTerminate<T> extends Maybe<T> {

    /* JADX INFO: renamed from: b */
    final MaybeSource f172651b;

    /* JADX INFO: renamed from: c */
    final Action f172652c;

    /* JADX INFO: loaded from: classes10.dex */
    final class DoOnTerminate implements MaybeObserver<T> {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f172653b;

        DoOnTerminate(MaybeObserver maybeObserver) {
            this.f172653b = maybeObserver;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            this.f172653b.mo149387a(disposable);
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            try {
                MaybeDoOnTerminate.this.f172652c.run();
                this.f172653b.onComplete();
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f172653b.onError(th);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            try {
                MaybeDoOnTerminate.this.f172652c.run();
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                th = new CompositeException(th, th2);
            }
            this.f172653b.onError(th);
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            try {
                MaybeDoOnTerminate.this.f172652c.run();
                this.f172653b.onSuccess(obj);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f172653b.onError(th);
            }
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        this.f172651b.mo149385b(new DoOnTerminate(maybeObserver));
    }
}
