package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes7.dex */
public final class CompletableMergeDelayErrorArray extends Completable {

    /* JADX INFO: renamed from: b */
    final CompletableSource[] f170926b;

    /* JADX INFO: loaded from: classes10.dex */
    static final class MergeInnerCompletableObserver implements CompletableObserver {

        /* JADX INFO: renamed from: b */
        final CompletableObserver f170927b;

        /* JADX INFO: renamed from: c */
        final CompositeDisposable f170928c;

        /* JADX INFO: renamed from: d */
        final AtomicThrowable f170929d;

        /* JADX INFO: renamed from: f */
        final AtomicInteger f170930f;

        MergeInnerCompletableObserver(CompletableObserver completableObserver, CompositeDisposable compositeDisposable, AtomicThrowable atomicThrowable, AtomicInteger atomicInteger) {
            this.f170927b = completableObserver;
            this.f170928c = compositeDisposable;
            this.f170929d = atomicThrowable;
            this.f170930f = atomicInteger;
        }

        @Override // io.reactivex.CompletableObserver
        /* JADX INFO: renamed from: a */
        public void mo149358a(Disposable disposable) {
            this.f170928c.mo149458c(disposable);
        }

        /* JADX INFO: renamed from: b */
        void m149575b() {
            if (this.f170930f.decrementAndGet() == 0) {
                Throwable thM150437b = this.f170929d.m150437b();
                if (thM150437b == null) {
                    this.f170927b.onComplete();
                } else {
                    this.f170927b.onError(thM150437b);
                }
            }
        }

        @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
        public void onComplete() {
            m149575b();
        }

        @Override // io.reactivex.CompletableObserver
        public void onError(Throwable th) {
            if (this.f170929d.m150436a(th)) {
                m149575b();
            } else {
                RxJavaPlugins.m150538s(th);
            }
        }
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    public void mo149357c(CompletableObserver completableObserver) {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        AtomicInteger atomicInteger = new AtomicInteger(this.f170926b.length + 1);
        AtomicThrowable atomicThrowable = new AtomicThrowable();
        completableObserver.mo149358a(compositeDisposable);
        for (CompletableSource completableSource : this.f170926b) {
            if (compositeDisposable.mo149435d()) {
                return;
            }
            if (completableSource == null) {
                atomicThrowable.m150436a(new NullPointerException("A completable source is null"));
                atomicInteger.decrementAndGet();
            } else {
                completableSource.mo149356b(new MergeInnerCompletableObserver(completableObserver, compositeDisposable, atomicThrowable, atomicInteger));
            }
        }
        if (atomicInteger.decrementAndGet() == 0) {
            Throwable thM150437b = atomicThrowable.m150437b();
            if (thM150437b == null) {
                completableObserver.onComplete();
            } else {
                completableObserver.onError(thM150437b);
            }
        }
    }
}
