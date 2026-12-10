package io.reactivex.internal.disposables;

import io.reactivex.CompletableObserver;
import io.reactivex.MaybeObserver;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.internal.fuseable.QueueDisposable;

/* JADX INFO: loaded from: classes7.dex */
public enum EmptyDisposable implements QueueDisposable<Object> {
    INSTANCE,
    NEVER;

    /* JADX INFO: renamed from: a */
    public static void m149495a(CompletableObserver completableObserver) {
        completableObserver.mo149358a(INSTANCE);
        completableObserver.onComplete();
    }

    /* JADX INFO: renamed from: b */
    public static void m149496b(MaybeObserver maybeObserver) {
        maybeObserver.mo149387a(INSTANCE);
        maybeObserver.onComplete();
    }

    /* JADX INFO: renamed from: c */
    public static void m149497c(Observer observer) {
        observer.mo104236a(INSTANCE);
        observer.onComplete();
    }

    /* JADX INFO: renamed from: e */
    public static void m149498e(Throwable th, CompletableObserver completableObserver) {
        completableObserver.mo149358a(INSTANCE);
        completableObserver.onError(th);
    }

    /* JADX INFO: renamed from: i */
    public static void m149499i(Throwable th, MaybeObserver maybeObserver) {
        maybeObserver.mo149387a(INSTANCE);
        maybeObserver.onError(th);
    }

    /* JADX INFO: renamed from: n */
    public static void m149500n(Throwable th, Observer observer) {
        observer.mo104236a(INSTANCE);
        observer.onError(th);
    }

    /* JADX INFO: renamed from: p */
    public static void m149501p(Throwable th, SingleObserver singleObserver) {
        singleObserver.mo149442a(INSTANCE);
        singleObserver.onError(th);
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public void clear() {
    }

    @Override // io.reactivex.disposables.Disposable
    /* JADX INFO: renamed from: d */
    public boolean mo149435d() {
        return this == INSTANCE;
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean isEmpty() {
        return true;
    }

    @Override // io.reactivex.internal.fuseable.QueueFuseable
    /* JADX INFO: renamed from: j */
    public int mo149502j(int i3) {
        return i3 & 2;
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public Object poll() {
        return null;
    }
}
