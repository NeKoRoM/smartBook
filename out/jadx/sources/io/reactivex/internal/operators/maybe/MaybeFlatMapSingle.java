package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
public final class MaybeFlatMapSingle<T, R> extends Single<R> {

    /* JADX INFO: renamed from: b */
    final MaybeSource f172713b;

    /* JADX INFO: renamed from: c */
    final Function f172714c;

    /* JADX INFO: loaded from: classes2.dex */
    static final class FlatMapMaybeObserver<T, R> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f172715b;

        /* JADX INFO: renamed from: c */
        final Function f172716c;

        FlatMapMaybeObserver(SingleObserver singleObserver, Function function) {
            this.f172715b = singleObserver;
            this.f172716c = function;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            if (DisposableHelper.m149492i(this, disposable)) {
                this.f172715b.mo149442a(this);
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

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            this.f172715b.onError(new NoSuchElementException());
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            this.f172715b.onError(th);
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            try {
                SingleSource singleSource = (SingleSource) ObjectHelper.m149532d(this.f172716c.apply(obj), "The mapper returned a null SingleSource");
                if (mo149435d()) {
                    return;
                }
                singleSource.mo149440b(new FlatMapSingleObserver(this, this.f172715b));
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                onError(th);
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class FlatMapSingleObserver<R> implements SingleObserver<R> {

        /* JADX INFO: renamed from: b */
        final AtomicReference f172717b;

        /* JADX INFO: renamed from: c */
        final SingleObserver f172718c;

        FlatMapSingleObserver(AtomicReference atomicReference, SingleObserver singleObserver) {
            this.f172717b = atomicReference;
            this.f172718c = singleObserver;
        }

        @Override // io.reactivex.SingleObserver
        /* JADX INFO: renamed from: a */
        public void mo149442a(Disposable disposable) {
            DisposableHelper.m149489c(this.f172717b, disposable);
        }

        @Override // io.reactivex.SingleObserver
        public void onError(Throwable th) {
            this.f172718c.onError(th);
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(Object obj) {
            this.f172718c.onSuccess(obj);
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        this.f172713b.mo149385b(new FlatMapMaybeObserver(singleObserver, this.f172714c));
    }
}
