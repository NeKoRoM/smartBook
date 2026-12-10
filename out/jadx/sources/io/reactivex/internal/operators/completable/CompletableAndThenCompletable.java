package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
public final class CompletableAndThenCompletable extends Completable {

    /* JADX INFO: renamed from: b */
    final CompletableSource f170823b;

    /* JADX INFO: renamed from: c */
    final CompletableSource f170824c;

    /* JADX INFO: loaded from: classes3.dex */
    static final class NextObserver implements CompletableObserver {

        /* JADX INFO: renamed from: b */
        final AtomicReference f170825b;

        /* JADX INFO: renamed from: c */
        final CompletableObserver f170826c;

        NextObserver(AtomicReference atomicReference, CompletableObserver completableObserver) {
            this.f170825b = atomicReference;
            this.f170826c = completableObserver;
        }

        @Override // io.reactivex.CompletableObserver
        /* JADX INFO: renamed from: a */
        public void mo149358a(Disposable disposable) {
            DisposableHelper.m149489c(this.f170825b, disposable);
        }

        @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
        public void onComplete() {
            this.f170826c.onComplete();
        }

        @Override // io.reactivex.CompletableObserver
        public void onError(Throwable th) {
            this.f170826c.onError(th);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class SourceObserver extends AtomicReference<Disposable> implements CompletableObserver, Disposable {

        /* JADX INFO: renamed from: b */
        final CompletableObserver f170827b;

        /* JADX INFO: renamed from: c */
        final CompletableSource f170828c;

        SourceObserver(CompletableObserver completableObserver, CompletableSource completableSource) {
            this.f170827b = completableObserver;
            this.f170828c = completableSource;
        }

        @Override // io.reactivex.CompletableObserver
        /* JADX INFO: renamed from: a */
        public void mo149358a(Disposable disposable) {
            if (DisposableHelper.m149492i(this, disposable)) {
                this.f170827b.mo149358a(this);
            }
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
            this.f170828c.mo149356b(new NextObserver(this, this.f170827b));
        }

        @Override // io.reactivex.CompletableObserver
        public void onError(Throwable th) {
            this.f170827b.onError(th);
        }
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    protected void mo149357c(CompletableObserver completableObserver) {
        this.f170823b.mo149356b(new SourceObserver(completableObserver, this.f170824c));
    }
}
