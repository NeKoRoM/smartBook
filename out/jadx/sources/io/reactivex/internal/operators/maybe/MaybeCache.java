package io.reactivex.internal.operators.maybe;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes12.dex */
public final class MaybeCache<T> extends Maybe<T> implements MaybeObserver<T> {

    /* JADX INFO: renamed from: g */
    static final CacheDisposable[] f172565g = new CacheDisposable[0];

    /* JADX INFO: renamed from: h */
    static final CacheDisposable[] f172566h = new CacheDisposable[0];

    /* JADX INFO: renamed from: b */
    final AtomicReference f172567b;

    /* JADX INFO: renamed from: c */
    final AtomicReference f172568c;

    /* JADX INFO: renamed from: d */
    Object f172569d;

    /* JADX INFO: renamed from: f */
    Throwable f172570f;

    static final class CacheDisposable<T> extends AtomicReference<MaybeCache<T>> implements Disposable {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f172571b;

        CacheDisposable(MaybeObserver maybeObserver, MaybeCache maybeCache) {
            super(maybeCache);
            this.f172571b = maybeObserver;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return get() == null;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            MaybeCache<T> andSet = getAndSet(null);
            if (andSet != null) {
                andSet.m149894e(this);
            }
        }
    }

    @Override // io.reactivex.MaybeObserver
    /* JADX INFO: renamed from: a */
    public void mo149387a(Disposable disposable) {
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        CacheDisposable cacheDisposable = new CacheDisposable(maybeObserver, this);
        maybeObserver.mo149387a(cacheDisposable);
        if (m149893d(cacheDisposable)) {
            if (cacheDisposable.mo149435d()) {
                m149894e(cacheDisposable);
                return;
            }
            MaybeSource maybeSource = (MaybeSource) this.f172567b.getAndSet(null);
            if (maybeSource != null) {
                maybeSource.mo149385b(this);
                return;
            }
            return;
        }
        if (cacheDisposable.mo149435d()) {
            return;
        }
        Throwable th = this.f172570f;
        if (th != null) {
            maybeObserver.onError(th);
            return;
        }
        Object obj = this.f172569d;
        if (obj != null) {
            maybeObserver.onSuccess(obj);
        } else {
            maybeObserver.onComplete();
        }
    }

    /* JADX INFO: renamed from: d */
    boolean m149893d(CacheDisposable cacheDisposable) {
        CacheDisposable[] cacheDisposableArr;
        CacheDisposable[] cacheDisposableArr2;
        do {
            cacheDisposableArr = (CacheDisposable[]) this.f172568c.get();
            if (cacheDisposableArr == f172566h) {
                return false;
            }
            int length = cacheDisposableArr.length;
            cacheDisposableArr2 = new CacheDisposable[length + 1];
            System.arraycopy(cacheDisposableArr, 0, cacheDisposableArr2, 0, length);
            cacheDisposableArr2[length] = cacheDisposable;
        } while (!AbstractC0565k.m3758a(this.f172568c, cacheDisposableArr, cacheDisposableArr2));
        return true;
    }

    /* JADX INFO: renamed from: e */
    void m149894e(CacheDisposable cacheDisposable) {
        CacheDisposable[] cacheDisposableArr;
        CacheDisposable[] cacheDisposableArr2;
        do {
            cacheDisposableArr = (CacheDisposable[]) this.f172568c.get();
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
                cacheDisposableArr2 = f172565g;
            } else {
                CacheDisposable[] cacheDisposableArr3 = new CacheDisposable[length - 1];
                System.arraycopy(cacheDisposableArr, 0, cacheDisposableArr3, 0, i3);
                System.arraycopy(cacheDisposableArr, i3 + 1, cacheDisposableArr3, i3, (length - i3) - 1);
                cacheDisposableArr2 = cacheDisposableArr3;
            }
        } while (!AbstractC0565k.m3758a(this.f172568c, cacheDisposableArr, cacheDisposableArr2));
    }

    @Override // io.reactivex.MaybeObserver
    public void onComplete() {
        for (CacheDisposable cacheDisposable : (CacheDisposable[]) this.f172568c.getAndSet(f172566h)) {
            if (!cacheDisposable.mo149435d()) {
                cacheDisposable.f172571b.onComplete();
            }
        }
    }

    @Override // io.reactivex.MaybeObserver
    public void onError(Throwable th) {
        this.f172570f = th;
        for (CacheDisposable cacheDisposable : (CacheDisposable[]) this.f172568c.getAndSet(f172566h)) {
            if (!cacheDisposable.mo149435d()) {
                cacheDisposable.f172571b.onError(th);
            }
        }
    }

    @Override // io.reactivex.MaybeObserver
    public void onSuccess(Object obj) {
        this.f172569d = obj;
        for (CacheDisposable cacheDisposable : (CacheDisposable[]) this.f172568c.getAndSet(f172566h)) {
            if (!cacheDisposable.mo149435d()) {
                cacheDisposable.f172571b.onSuccess(obj);
            }
        }
    }
}
