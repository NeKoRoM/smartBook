package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes13.dex */
public final class CompletableAmb extends Completable {

    /* JADX INFO: renamed from: b */
    private final CompletableSource[] f170817b;

    /* JADX INFO: renamed from: c */
    private final Iterable f170818c;

    /* JADX INFO: loaded from: classes14.dex */
    static final class Amb implements CompletableObserver {

        /* JADX INFO: renamed from: b */
        final AtomicBoolean f170819b;

        /* JADX INFO: renamed from: c */
        final CompositeDisposable f170820c;

        /* JADX INFO: renamed from: d */
        final CompletableObserver f170821d;

        /* JADX INFO: renamed from: f */
        Disposable f170822f;

        Amb(AtomicBoolean atomicBoolean, CompositeDisposable compositeDisposable, CompletableObserver completableObserver) {
            this.f170819b = atomicBoolean;
            this.f170820c = compositeDisposable;
            this.f170821d = completableObserver;
        }

        @Override // io.reactivex.CompletableObserver
        /* JADX INFO: renamed from: a */
        public void mo149358a(Disposable disposable) {
            this.f170822f = disposable;
            this.f170820c.mo149458c(disposable);
        }

        @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
        public void onComplete() {
            if (this.f170819b.compareAndSet(false, true)) {
                this.f170820c.mo149457b(this.f170822f);
                this.f170820c.dispose();
                this.f170821d.onComplete();
            }
        }

        @Override // io.reactivex.CompletableObserver
        public void onError(Throwable th) {
            if (!this.f170819b.compareAndSet(false, true)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f170820c.mo149457b(this.f170822f);
            this.f170820c.dispose();
            this.f170821d.onError(th);
        }
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    public void mo149357c(CompletableObserver completableObserver) {
        int length;
        CompletableSource[] completableSourceArr = this.f170817b;
        if (completableSourceArr == null) {
            completableSourceArr = new CompletableSource[8];
            try {
                length = 0;
                for (CompletableSource completableSource : this.f170818c) {
                    if (completableSource == null) {
                        EmptyDisposable.m149498e(new NullPointerException("One of the sources is null"), completableObserver);
                        return;
                    }
                    if (length == completableSourceArr.length) {
                        CompletableSource[] completableSourceArr2 = new CompletableSource[(length >> 2) + length];
                        System.arraycopy(completableSourceArr, 0, completableSourceArr2, 0, length);
                        completableSourceArr = completableSourceArr2;
                    }
                    int i3 = length + 1;
                    completableSourceArr[length] = completableSource;
                    length = i3;
                }
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                EmptyDisposable.m149498e(th, completableObserver);
                return;
            }
        } else {
            length = completableSourceArr.length;
        }
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        completableObserver.mo149358a(compositeDisposable);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        for (int i4 = 0; i4 < length; i4++) {
            CompletableSource completableSource2 = completableSourceArr[i4];
            if (compositeDisposable.mo149435d()) {
                return;
            }
            if (completableSource2 == null) {
                Throwable nullPointerException = new NullPointerException("One of the sources is null");
                if (!atomicBoolean.compareAndSet(false, true)) {
                    RxJavaPlugins.m150538s(nullPointerException);
                    return;
                } else {
                    compositeDisposable.dispose();
                    completableObserver.onError(nullPointerException);
                    return;
                }
            }
            completableSource2.mo149356b(new Amb(atomicBoolean, compositeDisposable, completableObserver));
        }
        if (length == 0) {
            completableObserver.onComplete();
        }
    }
}
