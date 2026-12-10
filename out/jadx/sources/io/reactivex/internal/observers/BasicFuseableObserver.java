package io.reactivex.internal.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.QueueDisposable;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes13.dex */
public abstract class BasicFuseableObserver<T, R> implements Observer<T>, QueueDisposable<R> {

    /* JADX INFO: renamed from: b */
    protected final Observer f170761b;

    /* JADX INFO: renamed from: c */
    protected Disposable f170762c;

    /* JADX INFO: renamed from: d */
    protected QueueDisposable f170763d;

    /* JADX INFO: renamed from: f */
    protected boolean f170764f;

    /* JADX INFO: renamed from: g */
    protected int f170765g;

    public BasicFuseableObserver(Observer observer) {
        this.f170761b = observer;
    }

    @Override // io.reactivex.Observer
    /* JADX INFO: renamed from: a */
    public final void mo104236a(Disposable disposable) {
        if (DisposableHelper.m149494k(this.f170762c, disposable)) {
            this.f170762c = disposable;
            if (disposable instanceof QueueDisposable) {
                this.f170763d = (QueueDisposable) disposable;
            }
            if (m149536c()) {
                this.f170761b.mo104236a(this);
                m149535b();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    protected void m149535b() {
    }

    /* JADX INFO: renamed from: c */
    protected boolean m149536c() {
        return true;
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public void clear() {
        this.f170763d.clear();
    }

    @Override // io.reactivex.disposables.Disposable
    /* JADX INFO: renamed from: d */
    public boolean mo149435d() {
        return this.f170762c.mo149435d();
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        this.f170762c.dispose();
    }

    /* JADX INFO: renamed from: e */
    protected final void m149537e(Throwable th) {
        Exceptions.m149474b(th);
        this.f170762c.dispose();
        onError(th);
    }

    /* JADX INFO: renamed from: f */
    protected final int m149538f(int i3) {
        QueueDisposable queueDisposable = this.f170763d;
        if (queueDisposable == null || (i3 & 4) != 0) {
            return 0;
        }
        int iMo149502j = queueDisposable.mo149502j(i3);
        if (iMo149502j != 0) {
            this.f170765g = iMo149502j;
        }
        return iMo149502j;
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean isEmpty() {
        return this.f170763d.isEmpty();
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // io.reactivex.Observer
    public void onComplete() {
        if (this.f170764f) {
            return;
        }
        this.f170764f = true;
        this.f170761b.onComplete();
    }

    @Override // io.reactivex.Observer
    public void onError(Throwable th) {
        if (this.f170764f) {
            RxJavaPlugins.m150538s(th);
        } else {
            this.f170764f = true;
            this.f170761b.onError(th);
        }
    }
}
