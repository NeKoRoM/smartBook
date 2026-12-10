package io.reactivex;

import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Maybe<T> implements MaybeSource<T> {
    @Override // io.reactivex.MaybeSource
    /* JADX INFO: renamed from: b */
    public final void mo149385b(MaybeObserver maybeObserver) {
        ObjectHelper.m149532d(maybeObserver, "observer is null");
        MaybeObserver maybeObserverM150543x = RxJavaPlugins.m150543x(this, maybeObserver);
        ObjectHelper.m149532d(maybeObserverM150543x, "The RxJavaPlugins.onSubscribe hook returned a null MaybeObserver. Please check the handler provided to RxJavaPlugins.setOnMaybeSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            mo149386c(maybeObserverM150543x);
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
    protected abstract void mo149386c(MaybeObserver maybeObserver);
}
