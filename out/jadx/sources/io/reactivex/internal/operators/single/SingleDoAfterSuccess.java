package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes.dex */
public final class SingleDoAfterSuccess<T> extends Single<T> {

    /* JADX INFO: renamed from: b */
    final SingleSource f174630b;

    /* JADX INFO: renamed from: c */
    final Consumer f174631c;

    /* JADX INFO: loaded from: classes3.dex */
    static final class DoAfterObserver<T> implements SingleObserver<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f174632b;

        /* JADX INFO: renamed from: c */
        final Consumer f174633c;

        /* JADX INFO: renamed from: d */
        Disposable f174634d;

        DoAfterObserver(SingleObserver singleObserver, Consumer consumer) {
            this.f174632b = singleObserver;
            this.f174633c = consumer;
        }

        @Override // io.reactivex.SingleObserver
        /* JADX INFO: renamed from: a */
        public void mo149442a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f174634d, disposable)) {
                this.f174634d = disposable;
                this.f174632b.mo149442a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f174634d.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f174634d.dispose();
        }

        @Override // io.reactivex.SingleObserver
        public void onError(Throwable th) {
            this.f174632b.onError(th);
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(Object obj) {
            this.f174632b.onSuccess(obj);
            try {
                this.f174633c.accept(obj);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                RxJavaPlugins.m150538s(th);
            }
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        this.f174630b.mo149440b(new DoAfterObserver(singleObserver, this.f174631c));
    }
}
