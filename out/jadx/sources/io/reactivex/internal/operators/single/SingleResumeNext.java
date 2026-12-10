package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.ResumeSingleObserver;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes10.dex */
public final class SingleResumeNext<T> extends Single<T> {

    /* JADX INFO: renamed from: b */
    final SingleSource f174756b;

    /* JADX INFO: renamed from: c */
    final Function f174757c;

    /* JADX INFO: loaded from: classes2.dex */
    static final class ResumeMainSingleObserver<T> extends AtomicReference<Disposable> implements SingleObserver<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f174758b;

        /* JADX INFO: renamed from: c */
        final Function f174759c;

        ResumeMainSingleObserver(SingleObserver singleObserver, Function function) {
            this.f174758b = singleObserver;
            this.f174759c = function;
        }

        @Override // io.reactivex.SingleObserver
        /* JADX INFO: renamed from: a */
        public void mo149442a(Disposable disposable) {
            if (DisposableHelper.m149492i(this, disposable)) {
                this.f174758b.mo149442a(this);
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
            try {
                ((SingleSource) ObjectHelper.m149532d(this.f174759c.apply(th), "The nextFunction returned a null SingleSource.")).mo149440b(new ResumeSingleObserver(this, this.f174758b));
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                this.f174758b.onError(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(Object obj) {
            this.f174758b.onSuccess(obj);
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        this.f174756b.mo149440b(new ResumeMainSingleObserver(singleObserver, this.f174757c));
    }
}
