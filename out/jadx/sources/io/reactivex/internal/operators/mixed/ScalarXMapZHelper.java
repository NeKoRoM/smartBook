package io.reactivex.internal.operators.mixed;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.MaybeSource;
import io.reactivex.Observer;
import io.reactivex.SingleSource;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.maybe.MaybeToObservable;
import io.reactivex.internal.operators.single.SingleToObservable;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
final class ScalarXMapZHelper {
    /* JADX INFO: renamed from: a */
    static boolean m149988a(Object obj, Function function, CompletableObserver completableObserver) {
        if (!(obj instanceof Callable)) {
            return false;
        }
        try {
            Object objCall = ((Callable) obj).call();
            CompletableSource completableSource = objCall != null ? (CompletableSource) ObjectHelper.m149532d(function.apply(objCall), "The mapper returned a null CompletableSource") : null;
            if (completableSource == null) {
                EmptyDisposable.m149495a(completableObserver);
            } else {
                completableSource.mo149356b(completableObserver);
            }
            return true;
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            EmptyDisposable.m149498e(th, completableObserver);
            return true;
        }
    }

    /* JADX INFO: renamed from: b */
    static boolean m149989b(Object obj, Function function, Observer observer) {
        if (!(obj instanceof Callable)) {
            return false;
        }
        try {
            Object objCall = ((Callable) obj).call();
            MaybeSource maybeSource = objCall != null ? (MaybeSource) ObjectHelper.m149532d(function.apply(objCall), "The mapper returned a null MaybeSource") : null;
            if (maybeSource == null) {
                EmptyDisposable.m149497c(observer);
            } else {
                maybeSource.mo149385b(MaybeToObservable.m149928F(observer));
            }
            return true;
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            EmptyDisposable.m149500n(th, observer);
            return true;
        }
    }

    /* JADX INFO: renamed from: c */
    static boolean m149990c(Object obj, Function function, Observer observer) {
        if (!(obj instanceof Callable)) {
            return false;
        }
        try {
            Object objCall = ((Callable) obj).call();
            SingleSource singleSource = objCall != null ? (SingleSource) ObjectHelper.m149532d(function.apply(objCall), "The mapper returned a null SingleSource") : null;
            if (singleSource == null) {
                EmptyDisposable.m149497c(observer);
            } else {
                singleSource.mo149440b(SingleToObservable.m150304F(observer));
            }
            return true;
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            EmptyDisposable.m149500n(th, observer);
            return true;
        }
    }
}
