package io.reactivex.internal.operators.maybe;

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

/* JADX INFO: loaded from: classes3.dex */
public final class MaybeFlatMapSingleElement<T, R> extends Maybe<R> {

    /* JADX INFO: renamed from: b */
    final MaybeSource f172719b;

    /* JADX INFO: renamed from: c */
    final Function f172720c;

    /* JADX INFO: loaded from: classes9.dex */
    static final class FlatMapMaybeObserver<T, R> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f172721b;

        /* JADX INFO: renamed from: c */
        final Function f172722c;

        FlatMapMaybeObserver(MaybeObserver maybeObserver, Function function) {
            this.f172721b = maybeObserver;
            this.f172722c = function;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            if (DisposableHelper.m149492i(this, disposable)) {
                this.f172721b.mo149387a(this);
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
            this.f172721b.onComplete();
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            this.f172721b.onError(th);
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            try {
                ((SingleSource) ObjectHelper.m149532d(this.f172722c.apply(obj), "The mapper returned a null SingleSource")).mo149440b(new FlatMapSingleObserver(this, this.f172721b));
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                onError(th);
            }
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static final class FlatMapSingleObserver<R> implements SingleObserver<R> {

        /* JADX INFO: renamed from: b */
        final AtomicReference f172723b;

        /* JADX INFO: renamed from: c */
        final MaybeObserver f172724c;

        FlatMapSingleObserver(AtomicReference atomicReference, MaybeObserver maybeObserver) {
            this.f172723b = atomicReference;
            this.f172724c = maybeObserver;
        }

        @Override // io.reactivex.SingleObserver
        /* JADX INFO: renamed from: a */
        public void mo149442a(Disposable disposable) {
            DisposableHelper.m149489c(this.f172723b, disposable);
        }

        @Override // io.reactivex.SingleObserver
        public void onError(Throwable th) {
            this.f172724c.onError(th);
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(Object obj) {
            this.f172724c.onSuccess(obj);
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        this.f172719b.mo149385b(new FlatMapMaybeObserver(maybeObserver, this.f172720c));
    }
}
