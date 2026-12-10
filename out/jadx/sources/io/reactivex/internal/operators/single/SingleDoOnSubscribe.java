package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes10.dex */
public final class SingleDoOnSubscribe<T> extends Single<T> {

    /* JADX INFO: renamed from: b */
    final SingleSource f174657b;

    /* JADX INFO: renamed from: c */
    final Consumer f174658c;

    /* JADX INFO: loaded from: classes7.dex */
    static final class DoOnSubscribeSingleObserver<T> implements SingleObserver<T> {

        /* JADX INFO: renamed from: b */
        final SingleObserver f174659b;

        /* JADX INFO: renamed from: c */
        final Consumer f174660c;

        /* JADX INFO: renamed from: d */
        boolean f174661d;

        DoOnSubscribeSingleObserver(SingleObserver singleObserver, Consumer consumer) {
            this.f174659b = singleObserver;
            this.f174660c = consumer;
        }

        @Override // io.reactivex.SingleObserver
        /* JADX INFO: renamed from: a */
        public void mo149442a(Disposable disposable) {
            try {
                this.f174660c.accept(disposable);
                this.f174659b.mo149442a(disposable);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f174661d = true;
                disposable.dispose();
                EmptyDisposable.m149501p(th, this.f174659b);
            }
        }

        @Override // io.reactivex.SingleObserver
        public void onError(Throwable th) {
            if (this.f174661d) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f174659b.onError(th);
            }
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(Object obj) {
            if (this.f174661d) {
                return;
            }
            this.f174659b.onSuccess(obj);
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        this.f174657b.mo149440b(new DoOnSubscribeSingleObserver(singleObserver, this.f174658c));
    }
}
