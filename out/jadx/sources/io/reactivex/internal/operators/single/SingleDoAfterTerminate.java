package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes6.dex */
public final class SingleDoAfterTerminate<T> extends Single<T> {

    /* JADX INFO: renamed from: b */
    final SingleSource f174635b;

    /* JADX INFO: renamed from: c */
    final Action f174636c;

    /* JADX INFO: loaded from: classes8.dex */
    static final class DoAfterTerminateObserver<T> implements SingleObserver<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f174637b;

        /* JADX INFO: renamed from: c */
        final Action f174638c;

        /* JADX INFO: renamed from: d */
        Disposable f174639d;

        DoAfterTerminateObserver(SingleObserver singleObserver, Action action) {
            this.f174637b = singleObserver;
            this.f174638c = action;
        }

        /* JADX INFO: renamed from: b */
        private void m150293b() {
            try {
                this.f174638c.run();
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                RxJavaPlugins.m150538s(th);
            }
        }

        @Override // io.reactivex.SingleObserver
        /* JADX INFO: renamed from: a */
        public void mo149442a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f174639d, disposable)) {
                this.f174639d = disposable;
                this.f174637b.mo149442a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f174639d.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f174639d.dispose();
        }

        @Override // io.reactivex.SingleObserver
        public void onError(Throwable th) {
            this.f174637b.onError(th);
            m150293b();
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(Object obj) {
            this.f174637b.onSuccess(obj);
            m150293b();
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        this.f174635b.mo149440b(new DoAfterTerminateObserver(singleObserver, this.f174636c));
    }
}
