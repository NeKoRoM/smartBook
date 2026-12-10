package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class CompletableConcatIterable extends Completable {

    /* JADX INFO: renamed from: b */
    final Iterable f170856b;

    /* JADX INFO: loaded from: classes7.dex */
    static final class ConcatInnerObserver extends AtomicInteger implements CompletableObserver {

        /* JADX INFO: renamed from: b */
        final CompletableObserver f170857b;

        /* JADX INFO: renamed from: c */
        final Iterator f170858c;

        /* JADX INFO: renamed from: d */
        final SequentialDisposable f170859d = new SequentialDisposable();

        ConcatInnerObserver(CompletableObserver completableObserver, Iterator it) {
            this.f170857b = completableObserver;
            this.f170858c = it;
        }

        @Override // io.reactivex.CompletableObserver
        /* JADX INFO: renamed from: a */
        public void mo149358a(Disposable disposable) {
            this.f170859d.m149505a(disposable);
        }

        /* JADX INFO: renamed from: b */
        void m149568b() {
            if (!this.f170859d.mo149435d() && getAndIncrement() == 0) {
                Iterator it = this.f170858c;
                while (!this.f170859d.mo149435d()) {
                    try {
                        if (!it.hasNext()) {
                            this.f170857b.onComplete();
                            return;
                        }
                        try {
                            ((CompletableSource) ObjectHelper.m149532d(it.next(), "The CompletableSource returned is null")).mo149356b(this);
                            if (decrementAndGet() == 0) {
                                return;
                            }
                        } catch (Throwable th) {
                            Exceptions.m149474b(th);
                            this.f170857b.onError(th);
                            return;
                        }
                    } catch (Throwable th2) {
                        Exceptions.m149474b(th2);
                        this.f170857b.onError(th2);
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
        public void onComplete() {
            m149568b();
        }

        @Override // io.reactivex.CompletableObserver
        public void onError(Throwable th) {
            this.f170857b.onError(th);
        }
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    public void mo149357c(CompletableObserver completableObserver) {
        try {
            ConcatInnerObserver concatInnerObserver = new ConcatInnerObserver(completableObserver, (Iterator) ObjectHelper.m149532d(this.f170856b.iterator(), "The iterator returned is null"));
            completableObserver.mo149358a(concatInnerObserver.f170859d);
            concatInnerObserver.m149568b();
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            EmptyDisposable.m149498e(th, completableObserver);
        }
    }
}
