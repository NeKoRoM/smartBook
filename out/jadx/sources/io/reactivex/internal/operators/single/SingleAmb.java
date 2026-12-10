package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes7.dex */
public final class SingleAmb<T> extends Single<T> {

    /* JADX INFO: renamed from: b */
    private final SingleSource[] f174568b;

    /* JADX INFO: renamed from: c */
    private final Iterable f174569c;

    /* JADX INFO: loaded from: classes13.dex */
    static final class AmbSingleObserver<T> implements SingleObserver<T> {

        /* JADX INFO: renamed from: b */
        final CompositeDisposable f174570b;

        /* JADX INFO: renamed from: c */
        final SingleObserver f174571c;

        /* JADX INFO: renamed from: d */
        final AtomicBoolean f174572d;

        /* JADX INFO: renamed from: f */
        Disposable f174573f;

        AmbSingleObserver(SingleObserver singleObserver, CompositeDisposable compositeDisposable, AtomicBoolean atomicBoolean) {
            this.f174571c = singleObserver;
            this.f174570b = compositeDisposable;
            this.f174572d = atomicBoolean;
        }

        @Override // io.reactivex.SingleObserver
        /* JADX INFO: renamed from: a */
        public void mo149442a(Disposable disposable) {
            this.f174573f = disposable;
            this.f174570b.mo149458c(disposable);
        }

        @Override // io.reactivex.SingleObserver
        public void onError(Throwable th) {
            if (!this.f174572d.compareAndSet(false, true)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f174570b.mo149457b(this.f174573f);
            this.f174570b.dispose();
            this.f174571c.onError(th);
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(Object obj) {
            if (this.f174572d.compareAndSet(false, true)) {
                this.f174570b.mo149457b(this.f174573f);
                this.f174570b.dispose();
                this.f174571c.onSuccess(obj);
            }
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        int length;
        SingleSource[] singleSourceArr = this.f174568b;
        if (singleSourceArr == null) {
            singleSourceArr = new SingleSource[8];
            try {
                length = 0;
                for (SingleSource singleSource : this.f174569c) {
                    if (singleSource == null) {
                        EmptyDisposable.m149501p(new NullPointerException("One of the sources is null"), singleObserver);
                        return;
                    }
                    if (length == singleSourceArr.length) {
                        SingleSource[] singleSourceArr2 = new SingleSource[(length >> 2) + length];
                        System.arraycopy(singleSourceArr, 0, singleSourceArr2, 0, length);
                        singleSourceArr = singleSourceArr2;
                    }
                    int i3 = length + 1;
                    singleSourceArr[length] = singleSource;
                    length = i3;
                }
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                EmptyDisposable.m149501p(th, singleObserver);
                return;
            }
        } else {
            length = singleSourceArr.length;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        singleObserver.mo149442a(compositeDisposable);
        for (int i4 = 0; i4 < length; i4++) {
            SingleSource singleSource2 = singleSourceArr[i4];
            if (compositeDisposable.mo149435d()) {
                return;
            }
            if (singleSource2 == null) {
                compositeDisposable.dispose();
                Throwable nullPointerException = new NullPointerException("One of the sources is null");
                if (atomicBoolean.compareAndSet(false, true)) {
                    singleObserver.onError(nullPointerException);
                    return;
                } else {
                    RxJavaPlugins.m150538s(nullPointerException);
                    return;
                }
            }
            singleSource2.mo149440b(new AmbSingleObserver(singleObserver, compositeDisposable, atomicBoolean));
        }
    }
}
