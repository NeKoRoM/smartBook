package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes14.dex */
public final class ObservableAny<T> extends AbstractObservableWithUpstream<T, Boolean> {

    /* JADX INFO: renamed from: c */
    final Predicate f173146c;

    /* JADX INFO: loaded from: classes2.dex */
    static final class AnyObserver<T> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173147b;

        /* JADX INFO: renamed from: c */
        final Predicate f173148c;

        /* JADX INFO: renamed from: d */
        Disposable f173149d;

        /* JADX INFO: renamed from: f */
        boolean f173150f;

        AnyObserver(Observer observer, Predicate predicate) {
            this.f173147b = observer;
            this.f173148c = predicate;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173149d, disposable)) {
                this.f173149d = disposable;
                this.f173147b.mo104236a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173149d.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173149d.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f173150f) {
                return;
            }
            this.f173150f = true;
            this.f173147b.onNext(Boolean.FALSE);
            this.f173147b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f173150f) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f173150f = true;
                this.f173147b.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f173150f) {
                return;
            }
            try {
                if (this.f173148c.test(obj)) {
                    this.f173150f = true;
                    this.f173149d.dispose();
                    this.f173147b.onNext(Boolean.TRUE);
                    this.f173147b.onComplete();
                }
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f173149d.dispose();
                onError(th);
            }
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new AnyObserver(observer, this.f173146c));
    }
}
