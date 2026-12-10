package io.reactivex.internal.observers;

import io.reactivex.CompletableObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.LambdaConsumerIntrospection;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class CallbackCompletableObserver extends AtomicReference<Disposable> implements CompletableObserver, Disposable, Consumer<Throwable>, LambdaConsumerIntrospection {

    /* JADX INFO: renamed from: b */
    final Consumer f170777b;

    /* JADX INFO: renamed from: c */
    final Action f170778c;

    @Override // io.reactivex.CompletableObserver
    /* JADX INFO: renamed from: a */
    public void mo149358a(Disposable disposable) {
        DisposableHelper.m149492i(this, disposable);
    }

    @Override // io.reactivex.functions.Consumer
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void accept(Throwable th) {
        RxJavaPlugins.m150538s(new OnErrorNotImplementedException(th));
    }

    @Override // io.reactivex.disposables.Disposable
    /* JADX INFO: renamed from: d */
    public boolean mo149435d() {
        return get() == DisposableHelper.DISPOSED;
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        DisposableHelper.m149487a(this);
    }

    @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
    public void onComplete() {
        try {
            this.f170778c.run();
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            RxJavaPlugins.m150538s(th);
        }
        lazySet(DisposableHelper.DISPOSED);
    }

    @Override // io.reactivex.CompletableObserver
    public void onError(Throwable th) {
        try {
            this.f170777b.accept(th);
        } catch (Throwable th2) {
            Exceptions.m149474b(th2);
            RxJavaPlugins.m150538s(th2);
        }
        lazySet(DisposableHelper.DISPOSED);
    }
}
