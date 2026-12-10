package io.reactivex;

import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes.dex */
public abstract class Completable implements CompletableSource {
    /* JADX INFO: renamed from: d */
    private static NullPointerException m149355d(Throwable th) {
        NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
        nullPointerException.initCause(th);
        return nullPointerException;
    }

    @Override // io.reactivex.CompletableSource
    /* JADX INFO: renamed from: b */
    public final void mo149356b(CompletableObserver completableObserver) {
        ObjectHelper.m149532d(completableObserver, "observer is null");
        try {
            CompletableObserver completableObserverM150542w = RxJavaPlugins.m150542w(this, completableObserver);
            ObjectHelper.m149532d(completableObserverM150542w, "The RxJavaPlugins.onSubscribe hook returned a null CompletableObserver. Please check the handler provided to RxJavaPlugins.setOnCompletableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            mo149357c(completableObserverM150542w);
        } catch (NullPointerException e3) {
            throw e3;
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            RxJavaPlugins.m150538s(th);
            throw m149355d(th);
        }
    }

    /* JADX INFO: renamed from: c */
    protected abstract void mo149357c(CompletableObserver completableObserver);
}
