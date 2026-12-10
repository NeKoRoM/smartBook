package io.reactivex.internal.operators.single;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class SingleCache<T> extends Single<T> implements SingleObserver<T> {

    /* JADX INFO: renamed from: h */
    static final CacheDisposable[] f174574h = new CacheDisposable[0];

    /* JADX INFO: renamed from: i */
    static final CacheDisposable[] f174575i = new CacheDisposable[0];

    /* JADX INFO: renamed from: b */
    final SingleSource f174576b;

    /* JADX INFO: renamed from: c */
    final AtomicInteger f174577c;

    /* JADX INFO: renamed from: d */
    final AtomicReference f174578d;

    /* JADX INFO: renamed from: f */
    Object f174579f;

    /* JADX INFO: renamed from: g */
    Throwable f174580g;

    /* JADX INFO: loaded from: classes3.dex */
    static final class CacheDisposable<T> extends AtomicBoolean implements Disposable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f174581b;

        /* JADX INFO: renamed from: c */
        final SingleCache f174582c;

        CacheDisposable(SingleObserver singleObserver, SingleCache singleCache) {
            this.f174581b = singleObserver;
            this.f174582c = singleCache;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return get();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (compareAndSet(false, true)) {
                this.f174582c.m150290e(this);
            }
        }
    }

    @Override // io.reactivex.SingleObserver
    /* JADX INFO: renamed from: a */
    public void mo149442a(Disposable disposable) {
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        CacheDisposable cacheDisposable = new CacheDisposable(singleObserver, this);
        singleObserver.mo149442a(cacheDisposable);
        if (m150289d(cacheDisposable)) {
            if (cacheDisposable.mo149435d()) {
                m150290e(cacheDisposable);
            }
            if (this.f174577c.getAndIncrement() == 0) {
                this.f174576b.mo149440b(this);
                return;
            }
            return;
        }
        Throwable th = this.f174580g;
        if (th != null) {
            singleObserver.onError(th);
        } else {
            singleObserver.onSuccess(this.f174579f);
        }
    }

    /* JADX INFO: renamed from: d */
    boolean m150289d(CacheDisposable cacheDisposable) {
        CacheDisposable[] cacheDisposableArr;
        CacheDisposable[] cacheDisposableArr2;
        do {
            cacheDisposableArr = (CacheDisposable[]) this.f174578d.get();
            if (cacheDisposableArr == f174575i) {
                return false;
            }
            int length = cacheDisposableArr.length;
            cacheDisposableArr2 = new CacheDisposable[length + 1];
            System.arraycopy(cacheDisposableArr, 0, cacheDisposableArr2, 0, length);
            cacheDisposableArr2[length] = cacheDisposable;
        } while (!AbstractC0565k.m3758a(this.f174578d, cacheDisposableArr, cacheDisposableArr2));
        return true;
    }

    /* JADX INFO: renamed from: e */
    void m150290e(CacheDisposable cacheDisposable) {
        CacheDisposable[] cacheDisposableArr;
        CacheDisposable[] cacheDisposableArr2;
        do {
            cacheDisposableArr = (CacheDisposable[]) this.f174578d.get();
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
                cacheDisposableArr2 = f174574h;
            } else {
                CacheDisposable[] cacheDisposableArr3 = new CacheDisposable[length - 1];
                System.arraycopy(cacheDisposableArr, 0, cacheDisposableArr3, 0, i3);
                System.arraycopy(cacheDisposableArr, i3 + 1, cacheDisposableArr3, i3, (length - i3) - 1);
                cacheDisposableArr2 = cacheDisposableArr3;
            }
        } while (!AbstractC0565k.m3758a(this.f174578d, cacheDisposableArr, cacheDisposableArr2));
    }

    @Override // io.reactivex.SingleObserver
    public void onError(Throwable th) {
        this.f174580g = th;
        for (CacheDisposable cacheDisposable : (CacheDisposable[]) this.f174578d.getAndSet(f174575i)) {
            if (!cacheDisposable.mo149435d()) {
                cacheDisposable.f174581b.onError(th);
            }
        }
    }

    @Override // io.reactivex.SingleObserver
    public void onSuccess(Object obj) {
        this.f174579f = obj;
        for (CacheDisposable cacheDisposable : (CacheDisposable[]) this.f174578d.getAndSet(f174575i)) {
            if (!cacheDisposable.mo149435d()) {
                cacheDisposable.f174581b.onSuccess(obj);
            }
        }
    }
}
