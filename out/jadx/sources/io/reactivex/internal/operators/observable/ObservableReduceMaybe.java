package io.reactivex.internal.operators.observable;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes14.dex */
public final class ObservableReduceMaybe<T> extends Maybe<T> {

    /* JADX INFO: renamed from: b */
    final ObservableSource f173832b;

    /* JADX INFO: renamed from: c */
    final BiFunction f173833c;

    /* JADX INFO: loaded from: classes5.dex */
    static final class ReduceObserver<T> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f173834b;

        /* JADX INFO: renamed from: c */
        final BiFunction f173835c;

        /* JADX INFO: renamed from: d */
        boolean f173836d;

        /* JADX INFO: renamed from: f */
        Object f173837f;

        /* JADX INFO: renamed from: g */
        Disposable f173838g;

        ReduceObserver(MaybeObserver maybeObserver, BiFunction biFunction) {
            this.f173834b = maybeObserver;
            this.f173835c = biFunction;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173838g, disposable)) {
                this.f173838g = disposable;
                this.f173834b.mo149387a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173838g.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173838g.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f173836d) {
                return;
            }
            this.f173836d = true;
            Object obj = this.f173837f;
            this.f173837f = null;
            if (obj != null) {
                this.f173834b.onSuccess(obj);
            } else {
                this.f173834b.onComplete();
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f173836d) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f173836d = true;
            this.f173837f = null;
            this.f173834b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f173836d) {
                return;
            }
            Object obj2 = this.f173837f;
            if (obj2 == null) {
                this.f173837f = obj;
                return;
            }
            try {
                this.f173837f = ObjectHelper.m149532d(this.f173835c.apply(obj2, obj), "The reducer returned a null value");
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f173838g.dispose();
                onError(th);
            }
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        this.f173832b.mo149407b(new ReduceObserver(maybeObserver, this.f173833c));
    }
}
