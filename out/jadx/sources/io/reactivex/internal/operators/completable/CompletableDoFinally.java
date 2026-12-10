package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class CompletableDoFinally extends Completable {

    /* JADX INFO: renamed from: b */
    final CompletableSource f170883b;

    /* JADX INFO: renamed from: c */
    final Action f170884c;

    /* JADX INFO: loaded from: classes8.dex */
    static final class DoFinallyObserver extends AtomicInteger implements CompletableObserver, Disposable {

        /* JADX INFO: renamed from: b */
        final CompletableObserver f170885b;

        /* JADX INFO: renamed from: c */
        final Action f170886c;

        /* JADX INFO: renamed from: d */
        Disposable f170887d;

        DoFinallyObserver(CompletableObserver completableObserver, Action action) {
            this.f170885b = completableObserver;
            this.f170886c = action;
        }

        @Override // io.reactivex.CompletableObserver
        /* JADX INFO: renamed from: a */
        public void mo149358a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f170887d, disposable)) {
                this.f170887d = disposable;
                this.f170885b.mo149358a(this);
            }
        }

        /* JADX INFO: renamed from: b */
        void m149571b() {
            if (compareAndSet(0, 1)) {
                try {
                    this.f170886c.run();
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    RxJavaPlugins.m150538s(th);
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f170887d.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f170887d.dispose();
            m149571b();
        }

        @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
        public void onComplete() {
            this.f170885b.onComplete();
            m149571b();
        }

        @Override // io.reactivex.CompletableObserver
        public void onError(Throwable th) {
            this.f170885b.onError(th);
            m149571b();
        }
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    protected void mo149357c(CompletableObserver completableObserver) {
        this.f170883b.mo149356b(new DoFinallyObserver(completableObserver, this.f170884c));
    }
}
