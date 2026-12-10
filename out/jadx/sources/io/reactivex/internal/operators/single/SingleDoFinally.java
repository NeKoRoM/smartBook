package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes10.dex */
public final class SingleDoFinally<T> extends Single<T> {

    /* JADX INFO: renamed from: b */
    final SingleSource f174640b;

    /* JADX INFO: renamed from: c */
    final Action f174641c;

    /* JADX INFO: loaded from: classes13.dex */
    static final class DoFinallyObserver<T> extends AtomicInteger implements SingleObserver<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f174642b;

        /* JADX INFO: renamed from: c */
        final Action f174643c;

        /* JADX INFO: renamed from: d */
        Disposable f174644d;

        DoFinallyObserver(SingleObserver singleObserver, Action action) {
            this.f174642b = singleObserver;
            this.f174643c = action;
        }

        @Override // io.reactivex.SingleObserver
        /* JADX INFO: renamed from: a */
        public void mo149442a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f174644d, disposable)) {
                this.f174644d = disposable;
                this.f174642b.mo149442a(this);
            }
        }

        /* JADX INFO: renamed from: b */
        void m150294b() {
            if (compareAndSet(0, 1)) {
                try {
                    this.f174643c.run();
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    RxJavaPlugins.m150538s(th);
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f174644d.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f174644d.dispose();
            m150294b();
        }

        @Override // io.reactivex.SingleObserver
        public void onError(Throwable th) {
            this.f174642b.onError(th);
            m150294b();
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(Object obj) {
            this.f174642b.onSuccess(obj);
            m150294b();
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        this.f174640b.mo149440b(new DoFinallyObserver(singleObserver, this.f174641c));
    }
}
