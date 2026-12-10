package io.reactivex.disposables;

import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;

/* JADX INFO: loaded from: classes7.dex */
public final class Disposables {
    /* JADX INFO: renamed from: a */
    public static Disposable m149462a() {
        return EmptyDisposable.INSTANCE;
    }

    /* JADX INFO: renamed from: b */
    public static Disposable m149463b() {
        return m149464c(Functions.f170716b);
    }

    /* JADX INFO: renamed from: c */
    public static Disposable m149464c(Runnable runnable) {
        ObjectHelper.m149532d(runnable, "run is null");
        return new RunnableDisposable(runnable);
    }
}
