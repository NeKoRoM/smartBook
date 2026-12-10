package io.reactivex.subjects;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes12.dex */
public final class MaybeSubject<T> extends Maybe<T> implements MaybeObserver<T> {

    /* JADX INFO: renamed from: g */
    static final MaybeDisposable[] f175288g = new MaybeDisposable[0];

    /* JADX INFO: renamed from: h */
    static final MaybeDisposable[] f175289h = new MaybeDisposable[0];

    /* JADX INFO: renamed from: b */
    final AtomicReference f175290b;

    /* JADX INFO: renamed from: c */
    final AtomicBoolean f175291c;

    /* JADX INFO: renamed from: d */
    Object f175292d;

    /* JADX INFO: renamed from: f */
    Throwable f175293f;

    static final class MaybeDisposable<T> extends AtomicReference<MaybeSubject<T>> implements Disposable {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f175294b;

        MaybeDisposable(MaybeObserver maybeObserver, MaybeSubject maybeSubject) {
            this.f175294b = maybeObserver;
            lazySet(maybeSubject);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return get() == null;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            MaybeSubject<T> andSet = getAndSet(null);
            if (andSet != null) {
                andSet.m150609e(this);
            }
        }
    }

    @Override // io.reactivex.MaybeObserver
    /* JADX INFO: renamed from: a */
    public void mo149387a(Disposable disposable) {
        if (this.f175290b.get() == f175289h) {
            disposable.dispose();
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        MaybeDisposable maybeDisposable = new MaybeDisposable(maybeObserver, this);
        maybeObserver.mo149387a(maybeDisposable);
        if (m150608d(maybeDisposable)) {
            if (maybeDisposable.mo149435d()) {
                m150609e(maybeDisposable);
                return;
            }
            return;
        }
        Throwable th = this.f175293f;
        if (th != null) {
            maybeObserver.onError(th);
            return;
        }
        Object obj = this.f175292d;
        if (obj == null) {
            maybeObserver.onComplete();
        } else {
            maybeObserver.onSuccess(obj);
        }
    }

    /* JADX INFO: renamed from: d */
    boolean m150608d(MaybeDisposable maybeDisposable) {
        MaybeDisposable[] maybeDisposableArr;
        MaybeDisposable[] maybeDisposableArr2;
        do {
            maybeDisposableArr = (MaybeDisposable[]) this.f175290b.get();
            if (maybeDisposableArr == f175289h) {
                return false;
            }
            int length = maybeDisposableArr.length;
            maybeDisposableArr2 = new MaybeDisposable[length + 1];
            System.arraycopy(maybeDisposableArr, 0, maybeDisposableArr2, 0, length);
            maybeDisposableArr2[length] = maybeDisposable;
        } while (!AbstractC0565k.m3758a(this.f175290b, maybeDisposableArr, maybeDisposableArr2));
        return true;
    }

    /* JADX INFO: renamed from: e */
    void m150609e(MaybeDisposable maybeDisposable) {
        MaybeDisposable[] maybeDisposableArr;
        MaybeDisposable[] maybeDisposableArr2;
        do {
            maybeDisposableArr = (MaybeDisposable[]) this.f175290b.get();
            int length = maybeDisposableArr.length;
            if (length == 0) {
                return;
            }
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    i3 = -1;
                    break;
                } else if (maybeDisposableArr[i3] == maybeDisposable) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 < 0) {
                return;
            }
            if (length == 1) {
                maybeDisposableArr2 = f175288g;
            } else {
                MaybeDisposable[] maybeDisposableArr3 = new MaybeDisposable[length - 1];
                System.arraycopy(maybeDisposableArr, 0, maybeDisposableArr3, 0, i3);
                System.arraycopy(maybeDisposableArr, i3 + 1, maybeDisposableArr3, i3, (length - i3) - 1);
                maybeDisposableArr2 = maybeDisposableArr3;
            }
        } while (!AbstractC0565k.m3758a(this.f175290b, maybeDisposableArr, maybeDisposableArr2));
    }

    @Override // io.reactivex.MaybeObserver
    public void onComplete() {
        if (this.f175291c.compareAndSet(false, true)) {
            for (MaybeDisposable maybeDisposable : (MaybeDisposable[]) this.f175290b.getAndSet(f175289h)) {
                maybeDisposable.f175294b.onComplete();
            }
        }
    }

    @Override // io.reactivex.MaybeObserver
    public void onError(Throwable th) {
        ObjectHelper.m149532d(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f175291c.compareAndSet(false, true)) {
            RxJavaPlugins.m150538s(th);
            return;
        }
        this.f175293f = th;
        for (MaybeDisposable maybeDisposable : (MaybeDisposable[]) this.f175290b.getAndSet(f175289h)) {
            maybeDisposable.f175294b.onError(th);
        }
    }

    @Override // io.reactivex.MaybeObserver
    public void onSuccess(Object obj) {
        ObjectHelper.m149532d(obj, "onSuccess called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f175291c.compareAndSet(false, true)) {
            this.f175292d = obj;
            for (MaybeDisposable maybeDisposable : (MaybeDisposable[]) this.f175290b.getAndSet(f175289h)) {
                maybeDisposable.f175294b.onSuccess(obj);
            }
        }
    }
}
