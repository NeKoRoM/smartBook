package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes13.dex */
public final class CompletableResumeNext extends Completable {

    /* JADX INFO: renamed from: b */
    final CompletableSource f170956b;

    /* JADX INFO: renamed from: c */
    final Function f170957c;

    /* JADX INFO: loaded from: classes5.dex */
    static final class ResumeNextObserver extends AtomicReference<Disposable> implements CompletableObserver, Disposable {

        /* JADX INFO: renamed from: b */
        final CompletableObserver f170958b;

        /* JADX INFO: renamed from: c */
        final Function f170959c;

        /* JADX INFO: renamed from: d */
        boolean f170960d;

        ResumeNextObserver(CompletableObserver completableObserver, Function function) {
            this.f170958b = completableObserver;
            this.f170959c = function;
        }

        @Override // io.reactivex.CompletableObserver
        /* JADX INFO: renamed from: a */
        public void mo149358a(Disposable disposable) {
            DisposableHelper.m149489c(this, disposable);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return DisposableHelper.m149488b(get());
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.m149487a(this);
        }

        @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
        public void onComplete() {
            this.f170958b.onComplete();
        }

        @Override // io.reactivex.CompletableObserver
        public void onError(Throwable th) {
            if (this.f170960d) {
                this.f170958b.onError(th);
                return;
            }
            this.f170960d = true;
            try {
                ((CompletableSource) ObjectHelper.m149532d(this.f170959c.apply(th), "The errorMapper returned a null CompletableSource")).mo149356b(this);
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                this.f170958b.onError(new CompositeException(th, th2));
            }
        }
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    protected void mo149357c(CompletableObserver completableObserver) {
        ResumeNextObserver resumeNextObserver = new ResumeNextObserver(completableObserver, this.f170957c);
        completableObserver.mo149358a(resumeNextObserver);
        this.f170956b.mo149356b(resumeNextObserver);
    }
}
