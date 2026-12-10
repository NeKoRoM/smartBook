package io.reactivex.internal.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.QueueDisposable;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.util.QueueDrainHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes12.dex */
public final class InnerQueuedObserver<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable {

    /* JADX INFO: renamed from: b */
    final InnerQueuedObserverSupport f170798b;

    /* JADX INFO: renamed from: c */
    final int f170799c;

    /* JADX INFO: renamed from: d */
    SimpleQueue f170800d;

    /* JADX INFO: renamed from: f */
    volatile boolean f170801f;

    /* JADX INFO: renamed from: g */
    int f170802g;

    public InnerQueuedObserver(InnerQueuedObserverSupport innerQueuedObserverSupport, int i3) {
        this.f170798b = innerQueuedObserverSupport;
        this.f170799c = i3;
    }

    @Override // io.reactivex.Observer
    /* JADX INFO: renamed from: a */
    public void mo104236a(Disposable disposable) {
        if (DisposableHelper.m149492i(this, disposable)) {
            if (disposable instanceof QueueDisposable) {
                QueueDisposable queueDisposable = (QueueDisposable) disposable;
                int iMo149502j = queueDisposable.mo149502j(3);
                if (iMo149502j == 1) {
                    this.f170802g = iMo149502j;
                    this.f170800d = queueDisposable;
                    this.f170801f = true;
                    this.f170798b.mo149549f(this);
                    return;
                }
                if (iMo149502j == 2) {
                    this.f170802g = iMo149502j;
                    this.f170800d = queueDisposable;
                    return;
                }
            }
            this.f170800d = QueueDrainHelper.m150493c(-this.f170799c);
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m149544b() {
        return this.f170801f;
    }

    /* JADX INFO: renamed from: c */
    public SimpleQueue m149545c() {
        return this.f170800d;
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

    /* JADX INFO: renamed from: e */
    public void m149546e() {
        this.f170801f = true;
    }

    @Override // io.reactivex.Observer
    public void onComplete() {
        this.f170798b.mo149549f(this);
    }

    @Override // io.reactivex.Observer
    public void onError(Throwable th) {
        this.f170798b.mo149548e(this, th);
    }

    @Override // io.reactivex.Observer
    public void onNext(Object obj) {
        if (this.f170802g == 0) {
            this.f170798b.mo149550g(this, obj);
        } else {
            this.f170798b.mo149547c();
        }
    }
}
