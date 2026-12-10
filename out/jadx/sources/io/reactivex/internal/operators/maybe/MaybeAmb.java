package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class MaybeAmb<T> extends Maybe<T> {

    /* JADX INFO: renamed from: b */
    private final MaybeSource[] f172559b;

    /* JADX INFO: renamed from: c */
    private final Iterable f172560c;

    /* JADX INFO: loaded from: classes14.dex */
    static final class AmbMaybeObserver<T> implements MaybeObserver<T> {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f172561b;

        /* JADX INFO: renamed from: c */
        final AtomicBoolean f172562c;

        /* JADX INFO: renamed from: d */
        final CompositeDisposable f172563d;

        /* JADX INFO: renamed from: f */
        Disposable f172564f;

        AmbMaybeObserver(MaybeObserver maybeObserver, CompositeDisposable compositeDisposable, AtomicBoolean atomicBoolean) {
            this.f172561b = maybeObserver;
            this.f172563d = compositeDisposable;
            this.f172562c = atomicBoolean;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            this.f172564f = disposable;
            this.f172563d.mo149458c(disposable);
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            if (this.f172562c.compareAndSet(false, true)) {
                this.f172563d.mo149457b(this.f172564f);
                this.f172563d.dispose();
                this.f172561b.onComplete();
            }
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            if (!this.f172562c.compareAndSet(false, true)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f172563d.mo149457b(this.f172564f);
            this.f172563d.dispose();
            this.f172561b.onError(th);
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            if (this.f172562c.compareAndSet(false, true)) {
                this.f172563d.mo149457b(this.f172564f);
                this.f172563d.dispose();
                this.f172561b.onSuccess(obj);
            }
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        int length;
        MaybeSource[] maybeSourceArr = this.f172559b;
        if (maybeSourceArr == null) {
            maybeSourceArr = new MaybeSource[8];
            try {
                length = 0;
                for (MaybeSource maybeSource : this.f172560c) {
                    if (maybeSource == null) {
                        EmptyDisposable.m149499i(new NullPointerException("One of the sources is null"), maybeObserver);
                        return;
                    }
                    if (length == maybeSourceArr.length) {
                        MaybeSource[] maybeSourceArr2 = new MaybeSource[(length >> 2) + length];
                        System.arraycopy(maybeSourceArr, 0, maybeSourceArr2, 0, length);
                        maybeSourceArr = maybeSourceArr2;
                    }
                    int i3 = length + 1;
                    maybeSourceArr[length] = maybeSource;
                    length = i3;
                }
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                EmptyDisposable.m149499i(th, maybeObserver);
                return;
            }
        } else {
            length = maybeSourceArr.length;
        }
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        maybeObserver.mo149387a(compositeDisposable);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        for (int i4 = 0; i4 < length; i4++) {
            MaybeSource maybeSource2 = maybeSourceArr[i4];
            if (compositeDisposable.mo149435d()) {
                return;
            }
            if (maybeSource2 == null) {
                compositeDisposable.dispose();
                Throwable nullPointerException = new NullPointerException("One of the MaybeSources is null");
                if (atomicBoolean.compareAndSet(false, true)) {
                    maybeObserver.onError(nullPointerException);
                    return;
                } else {
                    RxJavaPlugins.m150538s(nullPointerException);
                    return;
                }
            }
            maybeSource2.mo149385b(new AmbMaybeObserver(maybeObserver, compositeDisposable, atomicBoolean));
        }
        if (length == 0) {
            maybeObserver.onComplete();
        }
    }
}
