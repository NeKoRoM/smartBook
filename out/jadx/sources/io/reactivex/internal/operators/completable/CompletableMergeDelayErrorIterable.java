package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes7.dex */
public final class CompletableMergeDelayErrorIterable extends Completable {

    /* JADX INFO: renamed from: b */
    final Iterable f170931b;

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    public void mo149357c(CompletableObserver completableObserver) {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        completableObserver.mo149358a(compositeDisposable);
        try {
            Iterator it = (Iterator) ObjectHelper.m149532d(this.f170931b.iterator(), "The source iterator returned is null");
            AtomicInteger atomicInteger = new AtomicInteger(1);
            AtomicThrowable atomicThrowable = new AtomicThrowable();
            while (!compositeDisposable.mo149435d()) {
                try {
                    if (it.hasNext()) {
                        if (compositeDisposable.mo149435d()) {
                            return;
                        }
                        try {
                            CompletableSource completableSource = (CompletableSource) ObjectHelper.m149532d(it.next(), "The iterator returned a null CompletableSource");
                            if (compositeDisposable.mo149435d()) {
                                return;
                            }
                            atomicInteger.getAndIncrement();
                            completableSource.mo149356b(new CompletableMergeDelayErrorArray.MergeInnerCompletableObserver(completableObserver, compositeDisposable, atomicThrowable, atomicInteger));
                        } catch (Throwable th) {
                            Exceptions.m149474b(th);
                            atomicThrowable.m150436a(th);
                        }
                    }
                } catch (Throwable th2) {
                    Exceptions.m149474b(th2);
                    atomicThrowable.m150436a(th2);
                }
                if (atomicInteger.decrementAndGet() == 0) {
                    Throwable thM150437b = atomicThrowable.m150437b();
                    if (thM150437b == null) {
                        completableObserver.onComplete();
                        return;
                    } else {
                        completableObserver.onError(thM150437b);
                        return;
                    }
                }
                return;
            }
        } catch (Throwable th3) {
            Exceptions.m149474b(th3);
            completableObserver.onError(th3);
        }
    }
}
