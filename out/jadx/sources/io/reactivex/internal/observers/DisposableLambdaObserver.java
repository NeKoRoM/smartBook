package io.reactivex.internal.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes6.dex */
public final class DisposableLambdaObserver<T> implements Observer<T>, Disposable {

    /* JADX INFO: renamed from: b */
    final Observer f170784b;

    /* JADX INFO: renamed from: c */
    final Consumer f170785c;

    /* JADX INFO: renamed from: d */
    final Action f170786d;

    /* JADX INFO: renamed from: f */
    Disposable f170787f;

    public DisposableLambdaObserver(Observer observer, Consumer consumer, Action action) {
        this.f170784b = observer;
        this.f170785c = consumer;
        this.f170786d = action;
    }

    @Override // io.reactivex.Observer
    /* JADX INFO: renamed from: a */
    public void mo104236a(Disposable disposable) {
        try {
            this.f170785c.accept(disposable);
            if (DisposableHelper.m149494k(this.f170787f, disposable)) {
                this.f170787f = disposable;
                this.f170784b.mo104236a(this);
            }
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            disposable.dispose();
            this.f170787f = DisposableHelper.DISPOSED;
            EmptyDisposable.m149500n(th, this.f170784b);
        }
    }

    @Override // io.reactivex.disposables.Disposable
    /* JADX INFO: renamed from: d */
    public boolean mo149435d() {
        return this.f170787f.mo149435d();
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        Disposable disposable = this.f170787f;
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (disposable != disposableHelper) {
            this.f170787f = disposableHelper;
            try {
                this.f170786d.run();
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                RxJavaPlugins.m150538s(th);
            }
            disposable.dispose();
        }
    }

    @Override // io.reactivex.Observer
    public void onComplete() {
        Disposable disposable = this.f170787f;
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (disposable != disposableHelper) {
            this.f170787f = disposableHelper;
            this.f170784b.onComplete();
        }
    }

    @Override // io.reactivex.Observer
    public void onError(Throwable th) {
        Disposable disposable = this.f170787f;
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (disposable == disposableHelper) {
            RxJavaPlugins.m150538s(th);
        } else {
            this.f170787f = disposableHelper;
            this.f170784b.onError(th);
        }
    }

    @Override // io.reactivex.Observer
    public void onNext(Object obj) {
        this.f170784b.onNext(obj);
    }
}
