package io.reactivex.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AppendOnlyLinkedArrayList;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes14.dex */
public final class SerializedObserver<T> implements Observer<T>, Disposable {

    /* JADX INFO: renamed from: b */
    final Observer f175102b;

    /* JADX INFO: renamed from: c */
    final boolean f175103c;

    /* JADX INFO: renamed from: d */
    Disposable f175104d;

    /* JADX INFO: renamed from: f */
    boolean f175105f;

    /* JADX INFO: renamed from: g */
    AppendOnlyLinkedArrayList f175106g;

    /* JADX INFO: renamed from: h */
    volatile boolean f175107h;

    public SerializedObserver(Observer observer) {
        this(observer, false);
    }

    public SerializedObserver(Observer observer, boolean z2) {
        this.f175102b = observer;
        this.f175103c = z2;
    }

    @Override // io.reactivex.Observer
    /* JADX INFO: renamed from: a */
    public void mo104236a(Disposable disposable) {
        if (DisposableHelper.m149494k(this.f175104d, disposable)) {
            this.f175104d = disposable;
            this.f175102b.mo104236a(this);
        }
    }

    /* JADX INFO: renamed from: b */
    void m150515b() {
        AppendOnlyLinkedArrayList appendOnlyLinkedArrayList;
        do {
            synchronized (this) {
                try {
                    appendOnlyLinkedArrayList = this.f175106g;
                    if (appendOnlyLinkedArrayList == null) {
                        this.f175105f = false;
                        return;
                    }
                    this.f175106g = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (!appendOnlyLinkedArrayList.m150428a(this.f175102b));
    }

    @Override // io.reactivex.disposables.Disposable
    /* JADX INFO: renamed from: d */
    public boolean mo149435d() {
        return this.f175104d.mo149435d();
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        this.f175104d.dispose();
    }

    @Override // io.reactivex.Observer
    public void onComplete() {
        if (this.f175107h) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f175107h) {
                    return;
                }
                if (!this.f175105f) {
                    this.f175107h = true;
                    this.f175105f = true;
                    this.f175102b.onComplete();
                } else {
                    AppendOnlyLinkedArrayList appendOnlyLinkedArrayList = this.f175106g;
                    if (appendOnlyLinkedArrayList == null) {
                        appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList(4);
                        this.f175106g = appendOnlyLinkedArrayList;
                    }
                    appendOnlyLinkedArrayList.m150430c(NotificationLite.m150474e());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.reactivex.Observer
    public void onError(Throwable th) {
        if (this.f175107h) {
            RxJavaPlugins.m150538s(th);
            return;
        }
        synchronized (this) {
            try {
                boolean z2 = true;
                if (!this.f175107h) {
                    if (this.f175105f) {
                        this.f175107h = true;
                        AppendOnlyLinkedArrayList appendOnlyLinkedArrayList = this.f175106g;
                        if (appendOnlyLinkedArrayList == null) {
                            appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList(4);
                            this.f175106g = appendOnlyLinkedArrayList;
                        }
                        Object objM150476i = NotificationLite.m150476i(th);
                        if (this.f175103c) {
                            appendOnlyLinkedArrayList.m150430c(objM150476i);
                        } else {
                            appendOnlyLinkedArrayList.m150432e(objM150476i);
                        }
                        return;
                    }
                    this.f175107h = true;
                    this.f175105f = true;
                    z2 = false;
                }
                if (z2) {
                    RxJavaPlugins.m150538s(th);
                } else {
                    this.f175102b.onError(th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.reactivex.Observer
    public void onNext(Object obj) {
        if (this.f175107h) {
            return;
        }
        if (obj == null) {
            this.f175104d.dispose();
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return;
        }
        synchronized (this) {
            try {
                if (this.f175107h) {
                    return;
                }
                if (!this.f175105f) {
                    this.f175105f = true;
                    this.f175102b.onNext(obj);
                    m150515b();
                } else {
                    AppendOnlyLinkedArrayList appendOnlyLinkedArrayList = this.f175106g;
                    if (appendOnlyLinkedArrayList == null) {
                        appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList(4);
                        this.f175106g = appendOnlyLinkedArrayList;
                    }
                    appendOnlyLinkedArrayList.m150430c(NotificationLite.m150481p(obj));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
