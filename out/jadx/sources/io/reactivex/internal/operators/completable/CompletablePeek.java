package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes12.dex */
public final class CompletablePeek extends Completable {

    /* JADX INFO: renamed from: b */
    final CompletableSource f170946b;

    /* JADX INFO: renamed from: c */
    final Consumer f170947c;

    /* JADX INFO: renamed from: d */
    final Consumer f170948d;

    /* JADX INFO: renamed from: f */
    final Action f170949f;

    /* JADX INFO: renamed from: g */
    final Action f170950g;

    /* JADX INFO: renamed from: h */
    final Action f170951h;

    /* JADX INFO: renamed from: i */
    final Action f170952i;

    /* JADX INFO: loaded from: classes6.dex */
    final class CompletableObserverImplementation implements CompletableObserver, Disposable {

        /* JADX INFO: renamed from: b */
        final CompletableObserver f170953b;

        /* JADX INFO: renamed from: c */
        Disposable f170954c;

        CompletableObserverImplementation(CompletableObserver completableObserver) {
            this.f170953b = completableObserver;
        }

        @Override // io.reactivex.CompletableObserver
        /* JADX INFO: renamed from: a */
        public void mo149358a(Disposable disposable) {
            try {
                CompletablePeek.this.f170947c.accept(disposable);
                if (DisposableHelper.m149494k(this.f170954c, disposable)) {
                    this.f170954c = disposable;
                    this.f170953b.mo149358a(this);
                }
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                disposable.dispose();
                this.f170954c = DisposableHelper.DISPOSED;
                EmptyDisposable.m149498e(th, this.f170953b);
            }
        }

        /* JADX INFO: renamed from: b */
        void m149576b() {
            try {
                CompletablePeek.this.f170951h.run();
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                RxJavaPlugins.m150538s(th);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f170954c.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            try {
                CompletablePeek.this.f170952i.run();
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                RxJavaPlugins.m150538s(th);
            }
            this.f170954c.dispose();
        }

        @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
        public void onComplete() {
            if (this.f170954c == DisposableHelper.DISPOSED) {
                return;
            }
            try {
                CompletablePeek.this.f170949f.run();
                CompletablePeek.this.f170950g.run();
                this.f170953b.onComplete();
                m149576b();
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f170953b.onError(th);
            }
        }

        @Override // io.reactivex.CompletableObserver
        public void onError(Throwable th) {
            if (this.f170954c == DisposableHelper.DISPOSED) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            try {
                CompletablePeek.this.f170948d.accept(th);
                CompletablePeek.this.f170950g.run();
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                th = new CompositeException(th, th2);
            }
            this.f170953b.onError(th);
            m149576b();
        }
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    protected void mo149357c(CompletableObserver completableObserver) {
        this.f170946b.mo149356b(new CompletableObserverImplementation(completableObserver));
    }
}
