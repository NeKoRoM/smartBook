package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class SingleFlatMap<T, R> extends Single<R> {

    /* JADX INFO: renamed from: b */
    final SingleSource f174678b;

    /* JADX INFO: renamed from: c */
    final Function f174679c;

    /* JADX INFO: loaded from: classes4.dex */
    static final class SingleFlatMapCallback<T, R> extends AtomicReference<Disposable> implements SingleObserver<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f174680b;

        /* JADX INFO: renamed from: c */
        final Function f174681c;

        /* JADX INFO: loaded from: classes2.dex */
        static final class FlatMapSingleObserver<R> implements SingleObserver<R> {

            /* JADX INFO: renamed from: b */
            final AtomicReference f174682b;

            /* JADX INFO: renamed from: c */
            final SingleObserver f174683c;

            FlatMapSingleObserver(AtomicReference atomicReference, SingleObserver singleObserver) {
                this.f174682b = atomicReference;
                this.f174683c = singleObserver;
            }

            @Override // io.reactivex.SingleObserver
            /* JADX INFO: renamed from: a */
            public void mo149442a(Disposable disposable) {
                DisposableHelper.m149489c(this.f174682b, disposable);
            }

            @Override // io.reactivex.SingleObserver
            public void onError(Throwable th) {
                this.f174683c.onError(th);
            }

            @Override // io.reactivex.SingleObserver
            public void onSuccess(Object obj) {
                this.f174683c.onSuccess(obj);
            }
        }

        SingleFlatMapCallback(SingleObserver singleObserver, Function function) {
            this.f174680b = singleObserver;
            this.f174681c = function;
        }

        @Override // io.reactivex.SingleObserver
        /* JADX INFO: renamed from: a */
        public void mo149442a(Disposable disposable) {
            if (DisposableHelper.m149492i(this, disposable)) {
                this.f174680b.mo149442a(this);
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

        @Override // io.reactivex.SingleObserver
        public void onError(Throwable th) {
            this.f174680b.onError(th);
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(Object obj) {
            try {
                SingleSource singleSource = (SingleSource) ObjectHelper.m149532d(this.f174681c.apply(obj), "The single returned by the mapper is null");
                if (mo149435d()) {
                    return;
                }
                singleSource.mo149440b(new FlatMapSingleObserver(this, this.f174680b));
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f174680b.onError(th);
            }
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        this.f174678b.mo149440b(new SingleFlatMapCallback(singleObserver, this.f174679c));
    }
}
