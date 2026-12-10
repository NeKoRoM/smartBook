package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;

/* JADX INFO: loaded from: classes12.dex */
public final class ObservableZipIterable<T, U, V> extends Observable<V> {

    /* JADX INFO: renamed from: b */
    final Observable f174389b;

    /* JADX INFO: renamed from: c */
    final Iterable f174390c;

    /* JADX INFO: renamed from: d */
    final BiFunction f174391d;

    /* JADX INFO: loaded from: classes5.dex */
    static final class ZipIterableObserver<T, U, V> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f174392b;

        /* JADX INFO: renamed from: c */
        final Iterator f174393c;

        /* JADX INFO: renamed from: d */
        final BiFunction f174394d;

        /* JADX INFO: renamed from: f */
        Disposable f174395f;

        /* JADX INFO: renamed from: g */
        boolean f174396g;

        ZipIterableObserver(Observer observer, Iterator it, BiFunction biFunction) {
            this.f174392b = observer;
            this.f174393c = it;
            this.f174394d = biFunction;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f174395f, disposable)) {
                this.f174395f = disposable;
                this.f174392b.mo104236a(this);
            }
        }

        /* JADX INFO: renamed from: b */
        void m150251b(Throwable th) {
            this.f174396g = true;
            this.f174395f.dispose();
            this.f174392b.onError(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f174395f.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f174395f.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f174396g) {
                return;
            }
            this.f174396g = true;
            this.f174392b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f174396g) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f174396g = true;
                this.f174392b.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f174396g) {
                return;
            }
            try {
                try {
                    this.f174392b.onNext(ObjectHelper.m149532d(this.f174394d.apply(obj, ObjectHelper.m149532d(this.f174393c.next(), "The iterator returned a null value")), "The zipper function returned a null value"));
                    try {
                        if (this.f174393c.hasNext()) {
                            return;
                        }
                        this.f174396g = true;
                        this.f174395f.dispose();
                        this.f174392b.onComplete();
                    } catch (Throwable th) {
                        Exceptions.m149474b(th);
                        m150251b(th);
                    }
                } catch (Throwable th2) {
                    Exceptions.m149474b(th2);
                    m150251b(th2);
                }
            } catch (Throwable th3) {
                Exceptions.m149474b(th3);
                m150251b(th3);
            }
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        try {
            Iterator it = (Iterator) ObjectHelper.m149532d(this.f174390c.iterator(), "The iterator returned by other is null");
            try {
                if (it.hasNext()) {
                    this.f174389b.mo149407b(new ZipIterableObserver(observer, it, this.f174391d));
                } else {
                    EmptyDisposable.m149497c(observer);
                }
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                EmptyDisposable.m149500n(th, observer);
            }
        } catch (Throwable th2) {
            Exceptions.m149474b(th2);
            EmptyDisposable.m149500n(th2, observer);
        }
    }
}
