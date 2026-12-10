package io.reactivex.internal.operators.completable;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
public final class CompletableCache extends Completable implements CompletableObserver {

    /* JADX INFO: renamed from: g */
    static final InnerCompletableCache[] f170829g = new InnerCompletableCache[0];

    /* JADX INFO: renamed from: h */
    static final InnerCompletableCache[] f170830h = new InnerCompletableCache[0];

    /* JADX INFO: renamed from: b */
    final CompletableSource f170831b;

    /* JADX INFO: renamed from: c */
    final AtomicReference f170832c;

    /* JADX INFO: renamed from: d */
    final AtomicBoolean f170833d;

    /* JADX INFO: renamed from: f */
    Throwable f170834f;

    /* JADX INFO: loaded from: classes6.dex */
    final class InnerCompletableCache extends AtomicBoolean implements Disposable {

        /* JADX INFO: renamed from: b */
        final CompletableObserver f170835b;

        InnerCompletableCache(CompletableObserver completableObserver) {
            this.f170835b = completableObserver;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return get();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (compareAndSet(false, true)) {
                CompletableCache.this.m149561f(this);
            }
        }
    }

    @Override // io.reactivex.CompletableObserver
    /* JADX INFO: renamed from: a */
    public void mo149358a(Disposable disposable) {
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    protected void mo149357c(CompletableObserver completableObserver) {
        InnerCompletableCache innerCompletableCache = new InnerCompletableCache(completableObserver);
        completableObserver.mo149358a(innerCompletableCache);
        if (m149560e(innerCompletableCache)) {
            if (innerCompletableCache.mo149435d()) {
                m149561f(innerCompletableCache);
            }
            if (this.f170833d.compareAndSet(false, true)) {
                this.f170831b.mo149356b(this);
                return;
            }
            return;
        }
        Throwable th = this.f170834f;
        if (th != null) {
            completableObserver.onError(th);
        } else {
            completableObserver.onComplete();
        }
    }

    /* JADX INFO: renamed from: e */
    boolean m149560e(InnerCompletableCache innerCompletableCache) {
        InnerCompletableCache[] innerCompletableCacheArr;
        InnerCompletableCache[] innerCompletableCacheArr2;
        do {
            innerCompletableCacheArr = (InnerCompletableCache[]) this.f170832c.get();
            if (innerCompletableCacheArr == f170830h) {
                return false;
            }
            int length = innerCompletableCacheArr.length;
            innerCompletableCacheArr2 = new InnerCompletableCache[length + 1];
            System.arraycopy(innerCompletableCacheArr, 0, innerCompletableCacheArr2, 0, length);
            innerCompletableCacheArr2[length] = innerCompletableCache;
        } while (!AbstractC0565k.m3758a(this.f170832c, innerCompletableCacheArr, innerCompletableCacheArr2));
        return true;
    }

    /* JADX INFO: renamed from: f */
    void m149561f(InnerCompletableCache innerCompletableCache) {
        InnerCompletableCache[] innerCompletableCacheArr;
        InnerCompletableCache[] innerCompletableCacheArr2;
        do {
            innerCompletableCacheArr = (InnerCompletableCache[]) this.f170832c.get();
            int length = innerCompletableCacheArr.length;
            if (length == 0) {
                return;
            }
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    i3 = -1;
                    break;
                } else if (innerCompletableCacheArr[i3] == innerCompletableCache) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 < 0) {
                return;
            }
            if (length == 1) {
                innerCompletableCacheArr2 = f170829g;
            } else {
                InnerCompletableCache[] innerCompletableCacheArr3 = new InnerCompletableCache[length - 1];
                System.arraycopy(innerCompletableCacheArr, 0, innerCompletableCacheArr3, 0, i3);
                System.arraycopy(innerCompletableCacheArr, i3 + 1, innerCompletableCacheArr3, i3, (length - i3) - 1);
                innerCompletableCacheArr2 = innerCompletableCacheArr3;
            }
        } while (!AbstractC0565k.m3758a(this.f170832c, innerCompletableCacheArr, innerCompletableCacheArr2));
    }

    @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
    public void onComplete() {
        for (InnerCompletableCache innerCompletableCache : (InnerCompletableCache[]) this.f170832c.getAndSet(f170830h)) {
            if (!innerCompletableCache.get()) {
                innerCompletableCache.f170835b.onComplete();
            }
        }
    }

    @Override // io.reactivex.CompletableObserver
    public void onError(Throwable th) {
        this.f170834f = th;
        for (InnerCompletableCache innerCompletableCache : (InnerCompletableCache[]) this.f170832c.getAndSet(f170830h)) {
            if (!innerCompletableCache.get()) {
                innerCompletableCache.f170835b.onError(th);
            }
        }
    }
}
