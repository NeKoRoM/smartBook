package io.reactivex.internal.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes14.dex */
public final class ForEachWhileObserver<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable {

    /* JADX INFO: renamed from: b */
    final Predicate f170788b;

    /* JADX INFO: renamed from: c */
    final Consumer f170789c;

    /* JADX INFO: renamed from: d */
    final Action f170790d;

    /* JADX INFO: renamed from: f */
    boolean f170791f;

    @Override // io.reactivex.Observer
    /* JADX INFO: renamed from: a */
    public void mo104236a(Disposable disposable) {
        DisposableHelper.m149492i(this, disposable);
    }

    @Override // io.reactivex.disposables.Disposable
    /* JADX INFO: renamed from: d */
    public boolean mo149435d() {
        return DisposableHelper.m149488b(get());
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        DisposableHelper.m149487a(this);
    }

    @Override // io.reactivex.Observer
    public void onComplete() {
        if (this.f170791f) {
            return;
        }
        this.f170791f = true;
        try {
            this.f170790d.run();
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            RxJavaPlugins.m150538s(th);
        }
    }

    @Override // io.reactivex.Observer
    public void onError(Throwable th) {
        if (this.f170791f) {
            RxJavaPlugins.m150538s(th);
            return;
        }
        this.f170791f = true;
        try {
            this.f170789c.accept(th);
        } catch (Throwable th2) {
            Exceptions.m149474b(th2);
            RxJavaPlugins.m150538s(new CompositeException(th, th2));
        }
    }

    @Override // io.reactivex.Observer
    public void onNext(Object obj) {
        if (this.f170791f) {
            return;
        }
        try {
            if (this.f170788b.test(obj)) {
                return;
            }
            dispose();
            onComplete();
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            dispose();
            onError(th);
        }
    }
}
