package io.reactivex.internal.operators.single;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class SingleFlatMapMaybe<T, R> extends Maybe<R> {

    /* JADX INFO: renamed from: b */
    final SingleSource f174705b;

    /* JADX INFO: renamed from: c */
    final Function f174706c;

    /* JADX INFO: loaded from: classes5.dex */
    static final class FlatMapMaybeObserver<R> implements MaybeObserver<R> {

        /* JADX INFO: renamed from: b */
        final AtomicReference f174707b;

        /* JADX INFO: renamed from: c */
        final MaybeObserver f174708c;

        FlatMapMaybeObserver(AtomicReference atomicReference, MaybeObserver maybeObserver) {
            this.f174707b = atomicReference;
            this.f174708c = maybeObserver;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            DisposableHelper.m149489c(this.f174707b, disposable);
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            this.f174708c.onComplete();
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            this.f174708c.onError(th);
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            this.f174708c.onSuccess(obj);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static final class FlatMapSingleObserver<T, R> extends AtomicReference<Disposable> implements SingleObserver<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f174709b;

        /* JADX INFO: renamed from: c */
        final Function f174710c;

        FlatMapSingleObserver(MaybeObserver maybeObserver, Function function) {
            this.f174709b = maybeObserver;
            this.f174710c = function;
        }

        @Override // io.reactivex.SingleObserver
        /* JADX INFO: renamed from: a */
        public void mo149442a(Disposable disposable) {
            if (DisposableHelper.m149492i(this, disposable)) {
                this.f174709b.mo149387a(this);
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
            this.f174709b.onError(th);
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(Object obj) {
            try {
                MaybeSource maybeSource = (MaybeSource) ObjectHelper.m149532d(this.f174710c.apply(obj), "The mapper returned a null MaybeSource");
                if (mo149435d()) {
                    return;
                }
                maybeSource.mo149385b(new FlatMapMaybeObserver(this, this.f174709b));
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                onError(th);
            }
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        this.f174705b.mo149440b(new FlatMapSingleObserver(maybeObserver, this.f174706c));
    }
}
