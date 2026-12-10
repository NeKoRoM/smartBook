package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class CompletableMergeArray extends Completable {

    /* JADX INFO: renamed from: b */
    final CompletableSource[] f170922b;

    /* JADX INFO: loaded from: classes6.dex */
    static final class InnerCompletableObserver extends AtomicInteger implements CompletableObserver {

        /* JADX INFO: renamed from: b */
        final CompletableObserver f170923b;

        /* JADX INFO: renamed from: c */
        final AtomicBoolean f170924c;

        /* JADX INFO: renamed from: d */
        final CompositeDisposable f170925d;

        InnerCompletableObserver(CompletableObserver completableObserver, AtomicBoolean atomicBoolean, CompositeDisposable compositeDisposable, int i3) {
            this.f170923b = completableObserver;
            this.f170924c = atomicBoolean;
            this.f170925d = compositeDisposable;
            lazySet(i3);
        }

        @Override // io.reactivex.CompletableObserver
        /* JADX INFO: renamed from: a */
        public void mo149358a(Disposable disposable) {
            this.f170925d.mo149458c(disposable);
        }

        @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
        public void onComplete() {
            if (decrementAndGet() == 0 && this.f170924c.compareAndSet(false, true)) {
                this.f170923b.onComplete();
            }
        }

        @Override // io.reactivex.CompletableObserver
        public void onError(Throwable th) {
            this.f170925d.dispose();
            if (this.f170924c.compareAndSet(false, true)) {
                this.f170923b.onError(th);
            } else {
                RxJavaPlugins.m150538s(th);
            }
        }
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    public void mo149357c(CompletableObserver completableObserver) {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        InnerCompletableObserver innerCompletableObserver = new InnerCompletableObserver(completableObserver, new AtomicBoolean(), compositeDisposable, this.f170922b.length + 1);
        completableObserver.mo149358a(compositeDisposable);
        for (CompletableSource completableSource : this.f170922b) {
            if (compositeDisposable.mo149435d()) {
                return;
            }
            if (completableSource == null) {
                compositeDisposable.dispose();
                innerCompletableObserver.onError(new NullPointerException("A completable source is null"));
                return;
            }
            completableSource.mo149356b(innerCompletableObserver);
        }
        innerCompletableObserver.onComplete();
    }
}
