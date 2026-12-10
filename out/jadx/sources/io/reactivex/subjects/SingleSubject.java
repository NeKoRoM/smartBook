package io.reactivex.subjects;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes7.dex */
public final class SingleSubject<T> extends Single<T> implements SingleObserver<T> {

    /* JADX INFO: renamed from: g */
    static final SingleDisposable[] f175334g = new SingleDisposable[0];

    /* JADX INFO: renamed from: h */
    static final SingleDisposable[] f175335h = new SingleDisposable[0];

    /* JADX INFO: renamed from: b */
    final AtomicReference f175336b;

    /* JADX INFO: renamed from: c */
    final AtomicBoolean f175337c;

    /* JADX INFO: renamed from: d */
    Object f175338d;

    /* JADX INFO: renamed from: f */
    Throwable f175339f;

    /* JADX INFO: loaded from: classes13.dex */
    static final class SingleDisposable<T> extends AtomicReference<SingleSubject<T>> implements Disposable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f175340b;

        SingleDisposable(SingleObserver singleObserver, SingleSubject singleSubject) {
            this.f175340b = singleObserver;
            lazySet(singleSubject);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return get() == null;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            SingleSubject<T> andSet = getAndSet(null);
            if (andSet != null) {
                andSet.m150629e(this);
            }
        }
    }

    @Override // io.reactivex.SingleObserver
    /* JADX INFO: renamed from: a */
    public void mo149442a(Disposable disposable) {
        if (this.f175336b.get() == f175335h) {
            disposable.dispose();
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        SingleDisposable singleDisposable = new SingleDisposable(singleObserver, this);
        singleObserver.mo149442a(singleDisposable);
        if (m150628d(singleDisposable)) {
            if (singleDisposable.mo149435d()) {
                m150629e(singleDisposable);
            }
        } else {
            Throwable th = this.f175339f;
            if (th != null) {
                singleObserver.onError(th);
            } else {
                singleObserver.onSuccess(this.f175338d);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    boolean m150628d(SingleDisposable singleDisposable) {
        SingleDisposable[] singleDisposableArr;
        SingleDisposable[] singleDisposableArr2;
        do {
            singleDisposableArr = (SingleDisposable[]) this.f175336b.get();
            if (singleDisposableArr == f175335h) {
                return false;
            }
            int length = singleDisposableArr.length;
            singleDisposableArr2 = new SingleDisposable[length + 1];
            System.arraycopy(singleDisposableArr, 0, singleDisposableArr2, 0, length);
            singleDisposableArr2[length] = singleDisposable;
        } while (!AbstractC0565k.m3758a(this.f175336b, singleDisposableArr, singleDisposableArr2));
        return true;
    }

    /* JADX INFO: renamed from: e */
    void m150629e(SingleDisposable singleDisposable) {
        SingleDisposable[] singleDisposableArr;
        SingleDisposable[] singleDisposableArr2;
        do {
            singleDisposableArr = (SingleDisposable[]) this.f175336b.get();
            int length = singleDisposableArr.length;
            if (length == 0) {
                return;
            }
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    i3 = -1;
                    break;
                } else if (singleDisposableArr[i3] == singleDisposable) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 < 0) {
                return;
            }
            if (length == 1) {
                singleDisposableArr2 = f175334g;
            } else {
                SingleDisposable[] singleDisposableArr3 = new SingleDisposable[length - 1];
                System.arraycopy(singleDisposableArr, 0, singleDisposableArr3, 0, i3);
                System.arraycopy(singleDisposableArr, i3 + 1, singleDisposableArr3, i3, (length - i3) - 1);
                singleDisposableArr2 = singleDisposableArr3;
            }
        } while (!AbstractC0565k.m3758a(this.f175336b, singleDisposableArr, singleDisposableArr2));
    }

    @Override // io.reactivex.SingleObserver
    public void onError(Throwable th) {
        ObjectHelper.m149532d(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f175337c.compareAndSet(false, true)) {
            RxJavaPlugins.m150538s(th);
            return;
        }
        this.f175339f = th;
        for (SingleDisposable singleDisposable : (SingleDisposable[]) this.f175336b.getAndSet(f175335h)) {
            singleDisposable.f175340b.onError(th);
        }
    }

    @Override // io.reactivex.SingleObserver
    public void onSuccess(Object obj) {
        ObjectHelper.m149532d(obj, "onSuccess called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f175337c.compareAndSet(false, true)) {
            this.f175338d = obj;
            for (SingleDisposable singleDisposable : (SingleDisposable[]) this.f175336b.getAndSet(f175335h)) {
                singleDisposable.f175340b.onSuccess(obj);
            }
        }
    }
}
