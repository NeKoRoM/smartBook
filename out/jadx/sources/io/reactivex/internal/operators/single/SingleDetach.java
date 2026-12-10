package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: loaded from: classes10.dex */
public final class SingleDetach<T> extends Single<T> {

    /* JADX INFO: renamed from: b */
    final SingleSource f174627b;

    /* JADX INFO: loaded from: classes11.dex */
    static final class DetachSingleObserver<T> implements SingleObserver<T>, Disposable {

        /* JADX INFO: renamed from: b */
        SingleObserver f174628b;

        /* JADX INFO: renamed from: c */
        Disposable f174629c;

        DetachSingleObserver(SingleObserver singleObserver) {
            this.f174628b = singleObserver;
        }

        @Override // io.reactivex.SingleObserver
        /* JADX INFO: renamed from: a */
        public void mo149442a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f174629c, disposable)) {
                this.f174629c = disposable;
                this.f174628b.mo149442a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f174629c.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f174628b = null;
            this.f174629c.dispose();
            this.f174629c = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.SingleObserver
        public void onError(Throwable th) {
            this.f174629c = DisposableHelper.DISPOSED;
            SingleObserver singleObserver = this.f174628b;
            if (singleObserver != null) {
                this.f174628b = null;
                singleObserver.onError(th);
            }
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(Object obj) {
            this.f174629c = DisposableHelper.DISPOSED;
            SingleObserver singleObserver = this.f174628b;
            if (singleObserver != null) {
                this.f174628b = null;
                singleObserver.onSuccess(obj);
            }
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        this.f174627b.mo149440b(new DetachSingleObserver(singleObserver));
    }
}
