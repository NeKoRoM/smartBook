package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiConsumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes14.dex */
public final class ObservableCollect<T, U> extends AbstractObservableWithUpstream<T, U> {

    /* JADX INFO: renamed from: c */
    final Callable f173267c;

    /* JADX INFO: renamed from: d */
    final BiConsumer f173268d;

    /* JADX INFO: loaded from: classes7.dex */
    static final class CollectObserver<T, U> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173269b;

        /* JADX INFO: renamed from: c */
        final BiConsumer f173270c;

        /* JADX INFO: renamed from: d */
        final Object f173271d;

        /* JADX INFO: renamed from: f */
        Disposable f173272f;

        /* JADX INFO: renamed from: g */
        boolean f173273g;

        CollectObserver(Observer observer, Object obj, BiConsumer biConsumer) {
            this.f173269b = observer;
            this.f173270c = biConsumer;
            this.f173271d = obj;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173272f, disposable)) {
                this.f173272f = disposable;
                this.f173269b.mo104236a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173272f.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173272f.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f173273g) {
                return;
            }
            this.f173273g = true;
            this.f173269b.onNext(this.f173271d);
            this.f173269b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f173273g) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f173273g = true;
                this.f173269b.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f173273g) {
                return;
            }
            try {
                this.f173270c.accept(this.f173271d, obj);
            } catch (Throwable th) {
                this.f173272f.dispose();
                onError(th);
            }
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        try {
            this.f173099b.mo149407b(new CollectObserver(observer, ObjectHelper.m149532d(this.f173267c.call(), "The initialSupplier returned a null value"), this.f173268d));
        } catch (Throwable th) {
            EmptyDisposable.m149500n(th, observer);
        }
    }
}
