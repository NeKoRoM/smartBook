package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes9.dex */
public final class CompletableDoOnEvent extends Completable {

    /* JADX INFO: renamed from: b */
    final CompletableSource f170888b;

    /* JADX INFO: renamed from: c */
    final Consumer f170889c;

    /* JADX INFO: loaded from: classes3.dex */
    final class DoOnEvent implements CompletableObserver {

        /* JADX INFO: renamed from: b */
        private final CompletableObserver f170890b;

        DoOnEvent(CompletableObserver completableObserver) {
            this.f170890b = completableObserver;
        }

        @Override // io.reactivex.CompletableObserver
        /* JADX INFO: renamed from: a */
        public void mo149358a(Disposable disposable) {
            this.f170890b.mo149358a(disposable);
        }

        @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
        public void onComplete() {
            try {
                CompletableDoOnEvent.this.f170889c.accept(null);
                this.f170890b.onComplete();
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f170890b.onError(th);
            }
        }

        @Override // io.reactivex.CompletableObserver
        public void onError(Throwable th) {
            try {
                CompletableDoOnEvent.this.f170889c.accept(th);
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                th = new CompositeException(th, th2);
            }
            this.f170890b.onError(th);
        }
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    protected void mo149357c(CompletableObserver completableObserver) {
        this.f170888b.mo149356b(new DoOnEvent(completableObserver));
    }
}
