package io.reactivex.subjects;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
public final class CompletableSubject extends Completable implements CompletableObserver {

    /* JADX INFO: renamed from: f */
    static final CompletableDisposable[] f175282f = new CompletableDisposable[0];

    /* JADX INFO: renamed from: g */
    static final CompletableDisposable[] f175283g = new CompletableDisposable[0];

    /* JADX INFO: renamed from: b */
    final AtomicReference f175284b;

    /* JADX INFO: renamed from: c */
    final AtomicBoolean f175285c;

    /* JADX INFO: renamed from: d */
    Throwable f175286d;

    static final class CompletableDisposable extends AtomicReference<CompletableSubject> implements Disposable {

        /* JADX INFO: renamed from: b */
        final CompletableObserver f175287b;

        CompletableDisposable(CompletableObserver completableObserver, CompletableSubject completableSubject) {
            this.f175287b = completableObserver;
            lazySet(completableSubject);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return get() == null;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            CompletableSubject andSet = getAndSet(null);
            if (andSet != null) {
                andSet.m150607f(this);
            }
        }
    }

    @Override // io.reactivex.CompletableObserver
    /* JADX INFO: renamed from: a */
    public void mo149358a(Disposable disposable) {
        if (this.f175284b.get() == f175283g) {
            disposable.dispose();
        }
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    protected void mo149357c(CompletableObserver completableObserver) {
        CompletableDisposable completableDisposable = new CompletableDisposable(completableObserver, this);
        completableObserver.mo149358a(completableDisposable);
        if (m150606e(completableDisposable)) {
            if (completableDisposable.mo149435d()) {
                m150607f(completableDisposable);
            }
        } else {
            Throwable th = this.f175286d;
            if (th != null) {
                completableObserver.onError(th);
            } else {
                completableObserver.onComplete();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    boolean m150606e(CompletableDisposable completableDisposable) {
        CompletableDisposable[] completableDisposableArr;
        CompletableDisposable[] completableDisposableArr2;
        do {
            completableDisposableArr = (CompletableDisposable[]) this.f175284b.get();
            if (completableDisposableArr == f175283g) {
                return false;
            }
            int length = completableDisposableArr.length;
            completableDisposableArr2 = new CompletableDisposable[length + 1];
            System.arraycopy(completableDisposableArr, 0, completableDisposableArr2, 0, length);
            completableDisposableArr2[length] = completableDisposable;
        } while (!AbstractC0565k.m3758a(this.f175284b, completableDisposableArr, completableDisposableArr2));
        return true;
    }

    /* JADX INFO: renamed from: f */
    void m150607f(CompletableDisposable completableDisposable) {
        CompletableDisposable[] completableDisposableArr;
        CompletableDisposable[] completableDisposableArr2;
        do {
            completableDisposableArr = (CompletableDisposable[]) this.f175284b.get();
            int length = completableDisposableArr.length;
            if (length == 0) {
                return;
            }
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    i3 = -1;
                    break;
                } else if (completableDisposableArr[i3] == completableDisposable) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 < 0) {
                return;
            }
            if (length == 1) {
                completableDisposableArr2 = f175282f;
            } else {
                CompletableDisposable[] completableDisposableArr3 = new CompletableDisposable[length - 1];
                System.arraycopy(completableDisposableArr, 0, completableDisposableArr3, 0, i3);
                System.arraycopy(completableDisposableArr, i3 + 1, completableDisposableArr3, i3, (length - i3) - 1);
                completableDisposableArr2 = completableDisposableArr3;
            }
        } while (!AbstractC0565k.m3758a(this.f175284b, completableDisposableArr, completableDisposableArr2));
    }

    @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
    public void onComplete() {
        if (this.f175285c.compareAndSet(false, true)) {
            for (CompletableDisposable completableDisposable : (CompletableDisposable[]) this.f175284b.getAndSet(f175283g)) {
                completableDisposable.f175287b.onComplete();
            }
        }
    }

    @Override // io.reactivex.CompletableObserver
    public void onError(Throwable th) {
        ObjectHelper.m149532d(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f175285c.compareAndSet(false, true)) {
            RxJavaPlugins.m150538s(th);
            return;
        }
        this.f175286d = th;
        for (CompletableDisposable completableDisposable : (CompletableDisposable[]) this.f175284b.getAndSet(f175283g)) {
            completableDisposable.f175287b.onError(th);
        }
    }
}
