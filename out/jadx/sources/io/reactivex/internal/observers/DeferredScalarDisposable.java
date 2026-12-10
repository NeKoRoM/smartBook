package io.reactivex.internal.observers;

import io.reactivex.Observer;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes2.dex */
public class DeferredScalarDisposable<T> extends BasicIntQueueDisposable<T> {

    /* JADX INFO: renamed from: b */
    protected final Observer f170781b;

    /* JADX INFO: renamed from: c */
    protected Object f170782c;

    public DeferredScalarDisposable(Observer observer) {
        this.f170781b = observer;
    }

    /* JADX INFO: renamed from: b */
    public final void m149540b() {
        if ((get() & 54) != 0) {
            return;
        }
        lazySet(2);
        this.f170781b.onComplete();
    }

    /* JADX INFO: renamed from: c */
    public final void m149541c(Object obj) {
        int i3 = get();
        if ((i3 & 54) != 0) {
            return;
        }
        Observer observer = this.f170781b;
        if (i3 == 8) {
            this.f170782c = obj;
            lazySet(16);
            observer.onNext(null);
        } else {
            lazySet(2);
            observer.onNext(obj);
        }
        if (get() != 4) {
            observer.onComplete();
        }
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public final void clear() {
        lazySet(32);
        this.f170782c = null;
    }

    @Override // io.reactivex.disposables.Disposable
    /* JADX INFO: renamed from: d */
    public final boolean mo149435d() {
        return get() == 4;
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        set(4);
        this.f170782c = null;
    }

    /* JADX INFO: renamed from: e */
    public final void m149542e(Throwable th) {
        if ((get() & 54) != 0) {
            RxJavaPlugins.m150538s(th);
        } else {
            lazySet(2);
            this.f170781b.onError(th);
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m149543f() {
        return getAndSet(4) != 4;
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public final boolean isEmpty() {
        return get() != 16;
    }

    @Override // io.reactivex.internal.fuseable.QueueFuseable
    /* JADX INFO: renamed from: j */
    public final int mo149502j(int i3) {
        if ((i3 & 2) == 0) {
            return 0;
        }
        lazySet(8);
        return 2;
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public final Object poll() {
        if (get() != 16) {
            return null;
        }
        Object obj = this.f170782c;
        this.f170782c = null;
        lazySet(32);
        return obj;
    }
}
