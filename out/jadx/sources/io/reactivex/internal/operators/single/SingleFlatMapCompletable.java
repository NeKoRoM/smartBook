package io.reactivex.internal.operators.single;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class SingleFlatMapCompletable<T> extends Completable {

    /* JADX INFO: renamed from: b */
    final SingleSource f174684b;

    /* JADX INFO: renamed from: c */
    final Function f174685c;

    /* JADX INFO: loaded from: classes10.dex */
    static final class FlatMapCompletableObserver<T> extends AtomicReference<Disposable> implements SingleObserver<T>, CompletableObserver, Disposable {

        /* JADX INFO: renamed from: b */
        final CompletableObserver f174686b;

        /* JADX INFO: renamed from: c */
        final Function f174687c;

        FlatMapCompletableObserver(CompletableObserver completableObserver, Function function) {
            this.f174686b = completableObserver;
            this.f174687c = function;
        }

        @Override // io.reactivex.SingleObserver
        /* JADX INFO: renamed from: a */
        public void mo149442a(Disposable disposable) {
            DisposableHelper.m149489c(this, disposable);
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
            this.f174686b.onComplete();
        }

        @Override // io.reactivex.SingleObserver
        public void onError(Throwable th) {
            this.f174686b.onError(th);
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(Object obj) {
            try {
                CompletableSource completableSource = (CompletableSource) ObjectHelper.m149532d(this.f174687c.apply(obj), "The mapper returned a null CompletableSource");
                if (mo149435d()) {
                    return;
                }
                completableSource.mo149356b(this);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                onError(th);
            }
        }
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    protected void mo149357c(CompletableObserver completableObserver) {
        FlatMapCompletableObserver flatMapCompletableObserver = new FlatMapCompletableObserver(completableObserver, this.f174685c);
        completableObserver.mo149358a(flatMapCompletableObserver);
        this.f174684b.mo149440b(flatMapCompletableObserver);
    }
}
