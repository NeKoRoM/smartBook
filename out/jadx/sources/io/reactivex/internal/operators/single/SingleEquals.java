package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class SingleEquals<T> extends Single<Boolean> {

    /* JADX INFO: renamed from: b */
    final SingleSource f174670b;

    /* JADX INFO: renamed from: c */
    final SingleSource f174671c;

    /* JADX INFO: loaded from: classes9.dex */
    static class InnerObserver<T> implements SingleObserver<T> {

        /* JADX INFO: renamed from: b */
        final int f174672b;

        /* JADX INFO: renamed from: c */
        final CompositeDisposable f174673c;

        /* JADX INFO: renamed from: d */
        final Object[] f174674d;

        /* JADX INFO: renamed from: f */
        final SingleObserver f174675f;

        /* JADX INFO: renamed from: g */
        final AtomicInteger f174676g;

        InnerObserver(int i3, CompositeDisposable compositeDisposable, Object[] objArr, SingleObserver singleObserver, AtomicInteger atomicInteger) {
            this.f174672b = i3;
            this.f174673c = compositeDisposable;
            this.f174674d = objArr;
            this.f174675f = singleObserver;
            this.f174676g = atomicInteger;
        }

        @Override // io.reactivex.SingleObserver
        /* JADX INFO: renamed from: a */
        public void mo149442a(Disposable disposable) {
            this.f174673c.mo149458c(disposable);
        }

        @Override // io.reactivex.SingleObserver
        public void onError(Throwable th) {
            int i3;
            do {
                i3 = this.f174676g.get();
                if (i3 >= 2) {
                    RxJavaPlugins.m150538s(th);
                    return;
                }
            } while (!this.f174676g.compareAndSet(i3, 2));
            this.f174673c.dispose();
            this.f174675f.onError(th);
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(Object obj) {
            this.f174674d[this.f174672b] = obj;
            if (this.f174676g.incrementAndGet() == 2) {
                SingleObserver singleObserver = this.f174675f;
                Object[] objArr = this.f174674d;
                singleObserver.onSuccess(Boolean.valueOf(ObjectHelper.m149531c(objArr[0], objArr[1])));
            }
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        AtomicInteger atomicInteger = new AtomicInteger();
        Object[] objArr = {null, null};
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        singleObserver.mo149442a(compositeDisposable);
        this.f174670b.mo149440b(new InnerObserver(0, compositeDisposable, objArr, singleObserver, atomicInteger));
        this.f174671c.mo149440b(new InnerObserver(1, compositeDisposable, objArr, singleObserver, atomicInteger));
    }
}
