package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes11.dex */
public final class CompletableMergeIterable extends Completable {

    /* JADX INFO: renamed from: b */
    final Iterable f170932b;

    /* JADX INFO: loaded from: classes9.dex */
    static final class MergeCompletableObserver extends AtomicBoolean implements CompletableObserver {

        /* JADX INFO: renamed from: b */
        final CompositeDisposable f170933b;

        /* JADX INFO: renamed from: c */
        final CompletableObserver f170934c;

        /* JADX INFO: renamed from: d */
        final AtomicInteger f170935d;

        MergeCompletableObserver(CompletableObserver completableObserver, CompositeDisposable compositeDisposable, AtomicInteger atomicInteger) {
            this.f170934c = completableObserver;
            this.f170933b = compositeDisposable;
            this.f170935d = atomicInteger;
        }

        @Override // io.reactivex.CompletableObserver
        /* JADX INFO: renamed from: a */
        public void mo149358a(Disposable disposable) {
            this.f170933b.mo149458c(disposable);
        }

        @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
        public void onComplete() {
            if (this.f170935d.decrementAndGet() == 0 && compareAndSet(false, true)) {
                this.f170934c.onComplete();
            }
        }

        @Override // io.reactivex.CompletableObserver
        public void onError(Throwable th) {
            this.f170933b.dispose();
            if (compareAndSet(false, true)) {
                this.f170934c.onError(th);
            } else {
                RxJavaPlugins.m150538s(th);
            }
        }
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    public void mo149357c(CompletableObserver completableObserver) {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        completableObserver.mo149358a(compositeDisposable);
        try {
            Iterator it = (Iterator) ObjectHelper.m149532d(this.f170932b.iterator(), "The source iterator returned is null");
            AtomicInteger atomicInteger = new AtomicInteger(1);
            MergeCompletableObserver mergeCompletableObserver = new MergeCompletableObserver(completableObserver, compositeDisposable, atomicInteger);
            while (!compositeDisposable.mo149435d()) {
                try {
                    if (!it.hasNext()) {
                        mergeCompletableObserver.onComplete();
                        return;
                    }
                    if (compositeDisposable.mo149435d()) {
                        return;
                    }
                    try {
                        CompletableSource completableSource = (CompletableSource) ObjectHelper.m149532d(it.next(), "The iterator returned a null CompletableSource");
                        if (compositeDisposable.mo149435d()) {
                            return;
                        }
                        atomicInteger.getAndIncrement();
                        completableSource.mo149356b(mergeCompletableObserver);
                    } catch (Throwable th) {
                        Exceptions.m149474b(th);
                        compositeDisposable.dispose();
                        mergeCompletableObserver.onError(th);
                        return;
                    }
                } catch (Throwable th2) {
                    Exceptions.m149474b(th2);
                    compositeDisposable.dispose();
                    mergeCompletableObserver.onError(th2);
                    return;
                }
            }
        } catch (Throwable th3) {
            Exceptions.m149474b(th3);
            completableObserver.onError(th3);
        }
    }
}
