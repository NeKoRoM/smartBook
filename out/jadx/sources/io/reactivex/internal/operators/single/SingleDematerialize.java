package io.reactivex.internal.operators.single;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.Notification;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.annotations.Experimental;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;

/* JADX INFO: loaded from: classes11.dex */
@Experimental
public final class SingleDematerialize<T, R> extends Maybe<R> {

    /* JADX INFO: renamed from: b */
    final Single f174622b;

    /* JADX INFO: renamed from: c */
    final Function f174623c;

    /* JADX INFO: loaded from: classes14.dex */
    static final class DematerializeObserver<T, R> implements SingleObserver<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f174624b;

        /* JADX INFO: renamed from: c */
        final Function f174625c;

        /* JADX INFO: renamed from: d */
        Disposable f174626d;

        DematerializeObserver(MaybeObserver maybeObserver, Function function) {
            this.f174624b = maybeObserver;
            this.f174625c = function;
        }

        @Override // io.reactivex.SingleObserver
        /* JADX INFO: renamed from: a */
        public void mo149442a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f174626d, disposable)) {
                this.f174626d = disposable;
                this.f174624b.mo149387a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f174626d.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f174626d.dispose();
        }

        @Override // io.reactivex.SingleObserver
        public void onError(Throwable th) {
            this.f174624b.onError(th);
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(Object obj) {
            try {
                Notification notification = (Notification) ObjectHelper.m149532d(this.f174625c.apply(obj), "The selector returned a null Notification");
                if (notification.m149397h()) {
                    this.f174624b.onSuccess(notification.m149394e());
                } else if (notification.m149395f()) {
                    this.f174624b.onComplete();
                } else {
                    this.f174624b.onError(notification.m149393d());
                }
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f174624b.onError(th);
            }
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        this.f174622b.mo149440b(new DematerializeObserver(maybeObserver, this.f174623c));
    }
}
