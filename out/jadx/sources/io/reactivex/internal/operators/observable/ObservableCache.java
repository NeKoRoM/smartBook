package io.reactivex.internal.operators.observable;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
public final class ObservableCache<T> extends AbstractObservableWithUpstream<T, T> implements Observer<T> {

    /* JADX INFO: renamed from: m */
    static final CacheDisposable[] f173248m = new CacheDisposable[0];

    /* JADX INFO: renamed from: n */
    static final CacheDisposable[] f173249n = new CacheDisposable[0];

    /* JADX INFO: renamed from: c */
    final AtomicBoolean f173250c;

    /* JADX INFO: renamed from: d */
    final int f173251d;

    /* JADX INFO: renamed from: f */
    final AtomicReference f173252f;

    /* JADX INFO: renamed from: g */
    volatile long f173253g;

    /* JADX INFO: renamed from: h */
    final Node f173254h;

    /* JADX INFO: renamed from: i */
    Node f173255i;

    /* JADX INFO: renamed from: j */
    int f173256j;

    /* JADX INFO: renamed from: k */
    Throwable f173257k;

    /* JADX INFO: renamed from: l */
    volatile boolean f173258l;

    /* JADX INFO: loaded from: classes10.dex */
    static final class CacheDisposable<T> extends AtomicInteger implements Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173259b;

        /* JADX INFO: renamed from: c */
        final ObservableCache f173260c;

        /* JADX INFO: renamed from: d */
        Node f173261d;

        /* JADX INFO: renamed from: f */
        int f173262f;

        /* JADX INFO: renamed from: g */
        long f173263g;

        /* JADX INFO: renamed from: h */
        volatile boolean f173264h;

        CacheDisposable(Observer observer, ObservableCache observableCache) {
            this.f173259b = observer;
            this.f173260c = observableCache;
            this.f173261d = observableCache.f173254h;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173264h;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (this.f173264h) {
                return;
            }
            this.f173264h = true;
            this.f173260c.m150019G(this);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static final class Node<T> {

        /* JADX INFO: renamed from: a */
        final Object[] f173265a;

        /* JADX INFO: renamed from: b */
        volatile Node f173266b;

        Node(int i3) {
            this.f173265a = new Object[i3];
        }
    }

    /* JADX INFO: renamed from: F */
    void m150018F(CacheDisposable cacheDisposable) {
        CacheDisposable[] cacheDisposableArr;
        CacheDisposable[] cacheDisposableArr2;
        do {
            cacheDisposableArr = (CacheDisposable[]) this.f173252f.get();
            if (cacheDisposableArr == f173249n) {
                return;
            }
            int length = cacheDisposableArr.length;
            cacheDisposableArr2 = new CacheDisposable[length + 1];
            System.arraycopy(cacheDisposableArr, 0, cacheDisposableArr2, 0, length);
            cacheDisposableArr2[length] = cacheDisposable;
        } while (!AbstractC0565k.m3758a(this.f173252f, cacheDisposableArr, cacheDisposableArr2));
    }

    /* JADX INFO: renamed from: G */
    void m150019G(CacheDisposable cacheDisposable) {
        CacheDisposable[] cacheDisposableArr;
        CacheDisposable[] cacheDisposableArr2;
        do {
            cacheDisposableArr = (CacheDisposable[]) this.f173252f.get();
            int length = cacheDisposableArr.length;
            if (length == 0) {
                return;
            }
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    i3 = -1;
                    break;
                } else if (cacheDisposableArr[i3] == cacheDisposable) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 < 0) {
                return;
            }
            if (length == 1) {
                cacheDisposableArr2 = f173248m;
            } else {
                CacheDisposable[] cacheDisposableArr3 = new CacheDisposable[length - 1];
                System.arraycopy(cacheDisposableArr, 0, cacheDisposableArr3, 0, i3);
                System.arraycopy(cacheDisposableArr, i3 + 1, cacheDisposableArr3, i3, (length - i3) - 1);
                cacheDisposableArr2 = cacheDisposableArr3;
            }
        } while (!AbstractC0565k.m3758a(this.f173252f, cacheDisposableArr, cacheDisposableArr2));
    }

    /* JADX INFO: renamed from: H */
    void m150020H(CacheDisposable cacheDisposable) {
        if (cacheDisposable.getAndIncrement() != 0) {
            return;
        }
        long j3 = cacheDisposable.f173263g;
        int i3 = cacheDisposable.f173262f;
        Node node = cacheDisposable.f173261d;
        Observer observer = cacheDisposable.f173259b;
        int i4 = this.f173251d;
        int iAddAndGet = 1;
        while (!cacheDisposable.f173264h) {
            boolean z2 = this.f173258l;
            boolean z3 = this.f173253g == j3;
            if (z2 && z3) {
                cacheDisposable.f173261d = null;
                Throwable th = this.f173257k;
                if (th != null) {
                    observer.onError(th);
                    return;
                } else {
                    observer.onComplete();
                    return;
                }
            }
            if (z3) {
                cacheDisposable.f173263g = j3;
                cacheDisposable.f173262f = i3;
                cacheDisposable.f173261d = node;
                iAddAndGet = cacheDisposable.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                if (i3 == i4) {
                    node = node.f173266b;
                    i3 = 0;
                }
                observer.onNext(node.f173265a[i3]);
                i3++;
                j3++;
            }
        }
        cacheDisposable.f173261d = null;
    }

    @Override // io.reactivex.Observer
    /* JADX INFO: renamed from: a */
    public void mo104236a(Disposable disposable) {
    }

    @Override // io.reactivex.Observer
    public void onComplete() {
        this.f173258l = true;
        for (CacheDisposable cacheDisposable : (CacheDisposable[]) this.f173252f.getAndSet(f173249n)) {
            m150020H(cacheDisposable);
        }
    }

    @Override // io.reactivex.Observer
    public void onError(Throwable th) {
        this.f173257k = th;
        this.f173258l = true;
        for (CacheDisposable cacheDisposable : (CacheDisposable[]) this.f173252f.getAndSet(f173249n)) {
            m150020H(cacheDisposable);
        }
    }

    @Override // io.reactivex.Observer
    public void onNext(Object obj) {
        int i3 = this.f173256j;
        if (i3 == this.f173251d) {
            Node node = new Node(i3);
            node.f173265a[0] = obj;
            this.f173256j = 1;
            this.f173255i.f173266b = node;
            this.f173255i = node;
        } else {
            this.f173255i.f173265a[i3] = obj;
            this.f173256j = i3 + 1;
        }
        this.f173253g++;
        for (CacheDisposable cacheDisposable : (CacheDisposable[]) this.f173252f.get()) {
            m150020H(cacheDisposable);
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        CacheDisposable cacheDisposable = new CacheDisposable(observer, this);
        observer.mo104236a(cacheDisposable);
        m150018F(cacheDisposable);
        if (this.f173250c.get() || !this.f173250c.compareAndSet(false, true)) {
            m150020H(cacheDisposable);
        } else {
            this.f173099b.mo149407b(this);
        }
    }
}
