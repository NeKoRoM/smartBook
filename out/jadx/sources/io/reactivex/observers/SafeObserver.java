package io.reactivex.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes3.dex */
public final class SafeObserver<T> implements Observer<T>, Disposable {

    /* JADX INFO: renamed from: b */
    final Observer f175099b;

    /* JADX INFO: renamed from: c */
    Disposable f175100c;

    /* JADX INFO: renamed from: d */
    boolean f175101d;

    @Override // io.reactivex.Observer
    /* JADX INFO: renamed from: a */
    public void mo104236a(Disposable disposable) {
        if (DisposableHelper.m149494k(this.f175100c, disposable)) {
            this.f175100c = disposable;
            try {
                this.f175099b.mo104236a(this);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f175101d = true;
                try {
                    disposable.dispose();
                    RxJavaPlugins.m150538s(th);
                } catch (Throwable th2) {
                    Exceptions.m149474b(th2);
                    RxJavaPlugins.m150538s(new CompositeException(th, th2));
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    void m150513b() {
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.f175099b.mo104236a(EmptyDisposable.INSTANCE);
            try {
                this.f175099b.onError(nullPointerException);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                RxJavaPlugins.m150538s(new CompositeException(nullPointerException, th));
            }
        } catch (Throwable th2) {
            Exceptions.m149474b(th2);
            RxJavaPlugins.m150538s(new CompositeException(nullPointerException, th2));
        }
    }

    /* JADX INFO: renamed from: c */
    void m150514c() {
        this.f175101d = true;
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.f175099b.mo104236a(EmptyDisposable.INSTANCE);
            try {
                this.f175099b.onError(nullPointerException);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                RxJavaPlugins.m150538s(new CompositeException(nullPointerException, th));
            }
        } catch (Throwable th2) {
            Exceptions.m149474b(th2);
            RxJavaPlugins.m150538s(new CompositeException(nullPointerException, th2));
        }
    }

    @Override // io.reactivex.disposables.Disposable
    /* JADX INFO: renamed from: d */
    public boolean mo149435d() {
        return this.f175100c.mo149435d();
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        this.f175100c.dispose();
    }

    @Override // io.reactivex.Observer
    public void onComplete() {
        if (this.f175101d) {
            return;
        }
        this.f175101d = true;
        if (this.f175100c == null) {
            m150513b();
            return;
        }
        try {
            this.f175099b.onComplete();
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            RxJavaPlugins.m150538s(th);
        }
    }

    @Override // io.reactivex.Observer
    public void onError(Throwable th) {
        if (this.f175101d) {
            RxJavaPlugins.m150538s(th);
            return;
        }
        this.f175101d = true;
        if (this.f175100c != null) {
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            try {
                this.f175099b.onError(th);
                return;
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                RxJavaPlugins.m150538s(new CompositeException(th, th2));
                return;
            }
        }
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.f175099b.mo104236a(EmptyDisposable.INSTANCE);
            try {
                this.f175099b.onError(new CompositeException(th, nullPointerException));
            } catch (Throwable th3) {
                Exceptions.m149474b(th3);
                RxJavaPlugins.m150538s(new CompositeException(th, nullPointerException, th3));
            }
        } catch (Throwable th4) {
            Exceptions.m149474b(th4);
            RxJavaPlugins.m150538s(new CompositeException(th, nullPointerException, th4));
        }
    }

    @Override // io.reactivex.Observer
    public void onNext(Object obj) {
        if (this.f175101d) {
            return;
        }
        if (this.f175100c == null) {
            m150514c();
            return;
        }
        if (obj == null) {
            NullPointerException nullPointerException = new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
            try {
                this.f175100c.dispose();
                onError(nullPointerException);
                return;
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                onError(new CompositeException(nullPointerException, th));
                return;
            }
        }
        try {
            this.f175099b.onNext(obj);
        } catch (Throwable th2) {
            Exceptions.m149474b(th2);
            try {
                this.f175100c.dispose();
                onError(th2);
            } catch (Throwable th3) {
                Exceptions.m149474b(th3);
                onError(new CompositeException(th2, th3));
            }
        }
    }
}
