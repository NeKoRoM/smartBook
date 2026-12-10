package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes14.dex */
public final class CompletableConcatArray extends Completable {

    /* JADX INFO: renamed from: b */
    final CompletableSource[] f170851b;

    /* JADX INFO: loaded from: classes3.dex */
    static final class ConcatInnerObserver extends AtomicInteger implements CompletableObserver {

        /* JADX INFO: renamed from: b */
        final CompletableObserver f170852b;

        /* JADX INFO: renamed from: c */
        final CompletableSource[] f170853c;

        /* JADX INFO: renamed from: d */
        int f170854d;

        /* JADX INFO: renamed from: f */
        final SequentialDisposable f170855f = new SequentialDisposable();

        ConcatInnerObserver(CompletableObserver completableObserver, CompletableSource[] completableSourceArr) {
            this.f170852b = completableObserver;
            this.f170853c = completableSourceArr;
        }

        @Override // io.reactivex.CompletableObserver
        /* JADX INFO: renamed from: a */
        public void mo149358a(Disposable disposable) {
            this.f170855f.m149505a(disposable);
        }

        /* JADX INFO: renamed from: b */
        void m149567b() {
            if (!this.f170855f.mo149435d() && getAndIncrement() == 0) {
                CompletableSource[] completableSourceArr = this.f170853c;
                while (!this.f170855f.mo149435d()) {
                    int i3 = this.f170854d;
                    this.f170854d = i3 + 1;
                    if (i3 == completableSourceArr.length) {
                        this.f170852b.onComplete();
                        return;
                    } else {
                        completableSourceArr[i3].mo149356b(this);
                        if (decrementAndGet() == 0) {
                            return;
                        }
                    }
                }
            }
        }

        @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
        public void onComplete() {
            m149567b();
        }

        @Override // io.reactivex.CompletableObserver
        public void onError(Throwable th) {
            this.f170852b.onError(th);
        }
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    public void mo149357c(CompletableObserver completableObserver) {
        ConcatInnerObserver concatInnerObserver = new ConcatInnerObserver(completableObserver, this.f170851b);
        completableObserver.mo149358a(concatInnerObserver.f170855f);
        concatInnerObserver.m149567b();
    }
}
