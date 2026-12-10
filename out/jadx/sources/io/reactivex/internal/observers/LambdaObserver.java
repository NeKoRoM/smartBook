package io.reactivex.internal.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.LambdaConsumerIntrospection;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class LambdaObserver<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable, LambdaConsumerIntrospection {

    /* JADX INFO: renamed from: b */
    final Consumer f170803b;

    /* JADX INFO: renamed from: c */
    final Consumer f170804c;

    /* JADX INFO: renamed from: d */
    final Action f170805d;

    /* JADX INFO: renamed from: f */
    final Consumer f170806f;

    @Override // io.reactivex.Observer
    /* JADX INFO: renamed from: a */
    public void mo104236a(Disposable disposable) {
        if (DisposableHelper.m149492i(this, disposable)) {
            try {
                this.f170806f.accept(this);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                disposable.dispose();
                onError(th);
            }
        }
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

    @Override // io.reactivex.Observer
    public void onComplete() {
        if (mo149435d()) {
            return;
        }
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.f170805d.run();
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            RxJavaPlugins.m150538s(th);
        }
    }

    @Override // io.reactivex.Observer
    public void onError(Throwable th) {
        if (mo149435d()) {
            RxJavaPlugins.m150538s(th);
            return;
        }
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.f170804c.accept(th);
        } catch (Throwable th2) {
            Exceptions.m149474b(th2);
            RxJavaPlugins.m150538s(new CompositeException(th, th2));
        }
    }

    @Override // io.reactivex.Observer
    public void onNext(Object obj) {
        if (mo149435d()) {
            return;
        }
        try {
            this.f170803b.accept(obj);
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            get().dispose();
            onError(th);
        }
    }
}
