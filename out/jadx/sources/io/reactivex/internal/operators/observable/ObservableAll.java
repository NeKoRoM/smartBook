package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableAll<T> extends AbstractObservableWithUpstream<T, Boolean> {

    /* JADX INFO: renamed from: c */
    final Predicate f173126c;

    /* JADX INFO: loaded from: classes8.dex */
    static final class AllObserver<T> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173127b;

        /* JADX INFO: renamed from: c */
        final Predicate f173128c;

        /* JADX INFO: renamed from: d */
        Disposable f173129d;

        /* JADX INFO: renamed from: f */
        boolean f173130f;

        AllObserver(Observer observer, Predicate predicate) {
            this.f173127b = observer;
            this.f173128c = predicate;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173129d, disposable)) {
                this.f173129d = disposable;
                this.f173127b.mo104236a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173129d.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173129d.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f173130f) {
                return;
            }
            this.f173130f = true;
            this.f173127b.onNext(Boolean.TRUE);
            this.f173127b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f173130f) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f173130f = true;
                this.f173127b.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f173130f) {
                return;
            }
            try {
                if (this.f173128c.test(obj)) {
                    return;
                }
                this.f173130f = true;
                this.f173129d.dispose();
                this.f173127b.onNext(Boolean.FALSE);
                this.f173127b.onComplete();
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f173129d.dispose();
                onError(th);
            }
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new AllObserver(observer, this.f173126c));
    }
}
