package io.reactivex.internal.operators.single;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.ResumeSingleObserver;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes10.dex */
public final class SingleDelayWithCompletable<T> extends Single<T> {

    /* JADX INFO: renamed from: b */
    final SingleSource f174603b;

    /* JADX INFO: renamed from: c */
    final CompletableSource f174604c;

    /* JADX INFO: loaded from: classes4.dex */
    static final class OtherObserver<T> extends AtomicReference<Disposable> implements CompletableObserver, Disposable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f174605b;

        /* JADX INFO: renamed from: c */
        final SingleSource f174606c;

        OtherObserver(SingleObserver singleObserver, SingleSource singleSource) {
            this.f174605b = singleObserver;
            this.f174606c = singleSource;
        }

        @Override // io.reactivex.CompletableObserver
        /* JADX INFO: renamed from: a */
        public void mo149358a(Disposable disposable) {
            if (DisposableHelper.m149492i(this, disposable)) {
                this.f174605b.mo149442a(this);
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
            this.f174606c.mo149440b(new ResumeSingleObserver(this, this.f174605b));
        }

        @Override // io.reactivex.CompletableObserver
        public void onError(Throwable th) {
            this.f174605b.onError(th);
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        this.f174604c.mo149356b(new OtherObserver(singleObserver, this.f174603b));
    }
}
