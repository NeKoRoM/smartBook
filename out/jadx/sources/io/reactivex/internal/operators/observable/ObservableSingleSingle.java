package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public final class ObservableSingleSingle<T> extends Single<T> {

    /* JADX INFO: renamed from: b */
    final ObservableSource f174021b;

    /* JADX INFO: renamed from: c */
    final Object f174022c;

    /* JADX INFO: loaded from: classes14.dex */
    static final class SingleElementObserver<T> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f174023b;

        /* JADX INFO: renamed from: c */
        final Object f174024c;

        /* JADX INFO: renamed from: d */
        Disposable f174025d;

        /* JADX INFO: renamed from: f */
        Object f174026f;

        /* JADX INFO: renamed from: g */
        boolean f174027g;

        SingleElementObserver(SingleObserver singleObserver, Object obj) {
            this.f174023b = singleObserver;
            this.f174024c = obj;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f174025d, disposable)) {
                this.f174025d = disposable;
                this.f174023b.mo149442a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f174025d.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f174025d.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f174027g) {
                return;
            }
            this.f174027g = true;
            Object obj = this.f174026f;
            this.f174026f = null;
            if (obj == null) {
                obj = this.f174024c;
            }
            if (obj != null) {
                this.f174023b.onSuccess(obj);
            } else {
                this.f174023b.onError(new NoSuchElementException());
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f174027g) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f174027g = true;
                this.f174023b.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f174027g) {
                return;
            }
            if (this.f174026f == null) {
                this.f174026f = obj;
                return;
            }
            this.f174027g = true;
            this.f174025d.dispose();
            this.f174023b.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }
    }

    public ObservableSingleSingle(ObservableSource observableSource, Object obj) {
        this.f174021b = observableSource;
        this.f174022c = obj;
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    public void mo149441c(SingleObserver singleObserver) {
        this.f174021b.mo149407b(new SingleElementObserver(singleObserver, this.f174022c));
    }
}
