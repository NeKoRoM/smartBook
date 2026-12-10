package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class ObservableAmb<T> extends Observable<T> {

    /* JADX INFO: renamed from: b */
    final ObservableSource[] f173137b;

    /* JADX INFO: renamed from: c */
    final Iterable f173138c;

    /* JADX INFO: loaded from: classes6.dex */
    static final class AmbCoordinator<T> implements Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173139b;

        /* JADX INFO: renamed from: c */
        final AmbInnerObserver[] f173140c;

        /* JADX INFO: renamed from: d */
        final AtomicInteger f173141d = new AtomicInteger();

        AmbCoordinator(Observer observer, int i3) {
            this.f173139b = observer;
            this.f173140c = new AmbInnerObserver[i3];
        }

        /* JADX INFO: renamed from: a */
        public void m149998a(ObservableSource[] observableSourceArr) {
            AmbInnerObserver[] ambInnerObserverArr = this.f173140c;
            int length = ambInnerObserverArr.length;
            int i3 = 0;
            while (i3 < length) {
                int i4 = i3 + 1;
                ambInnerObserverArr[i3] = new AmbInnerObserver(this, i4, this.f173139b);
                i3 = i4;
            }
            this.f173141d.lazySet(0);
            this.f173139b.mo104236a(this);
            for (int i5 = 0; i5 < length && this.f173141d.get() == 0; i5++) {
                observableSourceArr[i5].mo149407b(ambInnerObserverArr[i5]);
            }
        }

        /* JADX INFO: renamed from: b */
        public boolean m149999b(int i3) {
            int i4 = this.f173141d.get();
            int i5 = 0;
            if (i4 != 0) {
                return i4 == i3;
            }
            if (!this.f173141d.compareAndSet(0, i3)) {
                return false;
            }
            AmbInnerObserver[] ambInnerObserverArr = this.f173140c;
            int length = ambInnerObserverArr.length;
            while (i5 < length) {
                int i6 = i5 + 1;
                if (i6 != i3) {
                    ambInnerObserverArr[i5].m150000b();
                }
                i5 = i6;
            }
            return true;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173141d.get() == -1;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (this.f173141d.get() != -1) {
                this.f173141d.lazySet(-1);
                for (AmbInnerObserver ambInnerObserver : this.f173140c) {
                    ambInnerObserver.m150000b();
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static final class AmbInnerObserver<T> extends AtomicReference<Disposable> implements Observer<T> {

        /* JADX INFO: renamed from: b */
        final AmbCoordinator f173142b;

        /* JADX INFO: renamed from: c */
        final int f173143c;

        /* JADX INFO: renamed from: d */
        final Observer f173144d;

        /* JADX INFO: renamed from: f */
        boolean f173145f;

        AmbInnerObserver(AmbCoordinator ambCoordinator, int i3, Observer observer) {
            this.f173142b = ambCoordinator;
            this.f173143c = i3;
            this.f173144d = observer;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            DisposableHelper.m149492i(this, disposable);
        }

        /* JADX INFO: renamed from: b */
        public void m150000b() {
            DisposableHelper.m149487a(this);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f173145f) {
                this.f173144d.onComplete();
            } else if (this.f173142b.m149999b(this.f173143c)) {
                this.f173145f = true;
                this.f173144d.onComplete();
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f173145f) {
                this.f173144d.onError(th);
            } else if (!this.f173142b.m149999b(this.f173143c)) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f173145f = true;
                this.f173144d.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f173145f) {
                this.f173144d.onNext(obj);
            } else if (!this.f173142b.m149999b(this.f173143c)) {
                get().dispose();
            } else {
                this.f173145f = true;
                this.f173144d.onNext(obj);
            }
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        int length;
        ObservableSource[] observableSourceArr = this.f173137b;
        if (observableSourceArr == null) {
            observableSourceArr = new ObservableSource[8];
            try {
                length = 0;
                for (ObservableSource observableSource : this.f173138c) {
                    if (observableSource == null) {
                        EmptyDisposable.m149500n(new NullPointerException("One of the sources is null"), observer);
                        return;
                    }
                    if (length == observableSourceArr.length) {
                        ObservableSource[] observableSourceArr2 = new ObservableSource[(length >> 2) + length];
                        System.arraycopy(observableSourceArr, 0, observableSourceArr2, 0, length);
                        observableSourceArr = observableSourceArr2;
                    }
                    int i3 = length + 1;
                    observableSourceArr[length] = observableSource;
                    length = i3;
                }
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                EmptyDisposable.m149500n(th, observer);
                return;
            }
        } else {
            length = observableSourceArr.length;
        }
        if (length == 0) {
            EmptyDisposable.m149497c(observer);
        } else if (length == 1) {
            observableSourceArr[0].mo149407b(observer);
        } else {
            new AmbCoordinator(observer, length).m149998a(observableSourceArr);
        }
    }
}
