package io.reactivex;

import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes11.dex */
public abstract class Single<T> implements SingleSource<T> {
    @Override // io.reactivex.SingleSource
    /* JADX INFO: renamed from: b */
    public final void mo149440b(SingleObserver singleObserver) {
        ObjectHelper.m149532d(singleObserver, "observer is null");
        SingleObserver singleObserverM150545z = RxJavaPlugins.m150545z(this, singleObserver);
        ObjectHelper.m149532d(singleObserverM150545z, "The RxJavaPlugins.onSubscribe hook returned a null SingleObserver. Please check the handler provided to RxJavaPlugins.setOnSingleSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            mo149441c(singleObserverM150545z);
        } catch (NullPointerException e3) {
            throw e3;
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    /* JADX INFO: renamed from: c */
    protected abstract void mo149441c(SingleObserver singleObserver);
}
