package io.reactivex.subjects;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.DeferredScalarDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes9.dex */
public final class AsyncSubject<T> extends Subject<T> {

    /* JADX INFO: renamed from: f */
    static final AsyncDisposable[] f175259f = new AsyncDisposable[0];

    /* JADX INFO: renamed from: g */
    static final AsyncDisposable[] f175260g = new AsyncDisposable[0];

    /* JADX INFO: renamed from: b */
    final AtomicReference f175261b;

    /* JADX INFO: renamed from: c */
    Throwable f175262c;

    /* JADX INFO: renamed from: d */
    Object f175263d;

    /* JADX INFO: loaded from: classes2.dex */
    static final class AsyncDisposable<T> extends DeferredScalarDisposable<T> {

        /* JADX INFO: renamed from: d */
        final AsyncSubject f175264d;

        AsyncDisposable(Observer observer, AsyncSubject asyncSubject) {
            super(observer);
            this.f175264d = asyncSubject;
        }

        @Override // io.reactivex.internal.observers.DeferredScalarDisposable, io.reactivex.disposables.Disposable
        public void dispose() {
            if (super.m149543f()) {
                this.f175264d.m150598H(this);
            }
        }

        void onComplete() {
            if (mo149435d()) {
                return;
            }
            this.f170781b.onComplete();
        }

        void onError(Throwable th) {
            if (mo149435d()) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f170781b.onError(th);
            }
        }
    }

    /* JADX INFO: renamed from: G */
    boolean m150597G(AsyncDisposable asyncDisposable) {
        AsyncDisposable[] asyncDisposableArr;
        AsyncDisposable[] asyncDisposableArr2;
        do {
            asyncDisposableArr = (AsyncDisposable[]) this.f175261b.get();
            if (asyncDisposableArr == f175260g) {
                return false;
            }
            int length = asyncDisposableArr.length;
            asyncDisposableArr2 = new AsyncDisposable[length + 1];
            System.arraycopy(asyncDisposableArr, 0, asyncDisposableArr2, 0, length);
            asyncDisposableArr2[length] = asyncDisposable;
        } while (!AbstractC0565k.m3758a(this.f175261b, asyncDisposableArr, asyncDisposableArr2));
        return true;
    }

    /* JADX INFO: renamed from: H */
    void m150598H(AsyncDisposable asyncDisposable) {
        AsyncDisposable[] asyncDisposableArr;
        AsyncDisposable[] asyncDisposableArr2;
        do {
            asyncDisposableArr = (AsyncDisposable[]) this.f175261b.get();
            int length = asyncDisposableArr.length;
            if (length == 0) {
                return;
            }
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    i3 = -1;
                    break;
                } else if (asyncDisposableArr[i3] == asyncDisposable) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 < 0) {
                return;
            }
            if (length == 1) {
                asyncDisposableArr2 = f175259f;
            } else {
                AsyncDisposable[] asyncDisposableArr3 = new AsyncDisposable[length - 1];
                System.arraycopy(asyncDisposableArr, 0, asyncDisposableArr3, 0, i3);
                System.arraycopy(asyncDisposableArr, i3 + 1, asyncDisposableArr3, i3, (length - i3) - 1);
                asyncDisposableArr2 = asyncDisposableArr3;
            }
        } while (!AbstractC0565k.m3758a(this.f175261b, asyncDisposableArr, asyncDisposableArr2));
    }

    @Override // io.reactivex.Observer
    /* JADX INFO: renamed from: a */
    public void mo104236a(Disposable disposable) {
        if (this.f175261b.get() == f175260g) {
            disposable.dispose();
        }
    }

    @Override // io.reactivex.Observer
    public void onComplete() {
        Object obj = this.f175261b.get();
        Object obj2 = f175260g;
        if (obj == obj2) {
            return;
        }
        Object obj3 = this.f175263d;
        AsyncDisposable[] asyncDisposableArr = (AsyncDisposable[]) this.f175261b.getAndSet(obj2);
        int i3 = 0;
        if (obj3 == null) {
            int length = asyncDisposableArr.length;
            while (i3 < length) {
                asyncDisposableArr[i3].onComplete();
                i3++;
            }
            return;
        }
        int length2 = asyncDisposableArr.length;
        while (i3 < length2) {
            asyncDisposableArr[i3].m149541c(obj3);
            i3++;
        }
    }

    @Override // io.reactivex.Observer
    public void onError(Throwable th) {
        ObjectHelper.m149532d(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        Object obj = this.f175261b.get();
        Object obj2 = f175260g;
        if (obj == obj2) {
            RxJavaPlugins.m150538s(th);
            return;
        }
        this.f175263d = null;
        this.f175262c = th;
        for (AsyncDisposable asyncDisposable : (AsyncDisposable[]) this.f175261b.getAndSet(obj2)) {
            asyncDisposable.onError(th);
        }
    }

    @Override // io.reactivex.Observer
    public void onNext(Object obj) {
        ObjectHelper.m149532d(obj, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f175261b.get() == f175260g) {
            return;
        }
        this.f175263d = obj;
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        AsyncDisposable asyncDisposable = new AsyncDisposable(observer, this);
        observer.mo104236a(asyncDisposable);
        if (m150597G(asyncDisposable)) {
            if (asyncDisposable.mo149435d()) {
                m150598H(asyncDisposable);
                return;
            }
            return;
        }
        Throwable th = this.f175262c;
        if (th != null) {
            observer.onError(th);
            return;
        }
        Object obj = this.f175263d;
        if (obj != null) {
            asyncDisposable.m149541c(obj);
        } else {
            asyncDisposable.onComplete();
        }
    }
}
