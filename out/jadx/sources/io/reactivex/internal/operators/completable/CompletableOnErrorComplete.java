package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;

/* JADX INFO: loaded from: classes8.dex */
public final class CompletableOnErrorComplete extends Completable {

    /* JADX INFO: renamed from: b */
    final CompletableSource f170942b;

    /* JADX INFO: renamed from: c */
    final Predicate f170943c;

    /* JADX INFO: loaded from: classes3.dex */
    final class OnError implements CompletableObserver {

        /* JADX INFO: renamed from: b */
        private final CompletableObserver f170944b;

        OnError(CompletableObserver completableObserver) {
            this.f170944b = completableObserver;
        }

        @Override // io.reactivex.CompletableObserver
        /* JADX INFO: renamed from: a */
        public void mo149358a(Disposable disposable) {
            this.f170944b.mo149358a(disposable);
        }

        @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
        public void onComplete() {
            this.f170944b.onComplete();
        }

        @Override // io.reactivex.CompletableObserver
        public void onError(Throwable th) {
            try {
                if (CompletableOnErrorComplete.this.f170943c.test(th)) {
                    this.f170944b.onComplete();
                } else {
                    this.f170944b.onError(th);
                }
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                this.f170944b.onError(new CompositeException(th, th2));
            }
        }
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    protected void mo149357c(CompletableObserver completableObserver) {
        this.f170942b.mo149356b(new OnError(completableObserver));
    }
}
