package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableMapNotification<T, R> extends AbstractObservableWithUpstream<T, ObservableSource<? extends R>> {

    /* JADX INFO: renamed from: c */
    final Function f173728c;

    /* JADX INFO: renamed from: d */
    final Function f173729d;

    /* JADX INFO: renamed from: f */
    final Callable f173730f;

    /* JADX INFO: loaded from: classes14.dex */
    static final class MapNotificationObserver<T, R> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173731b;

        /* JADX INFO: renamed from: c */
        final Function f173732c;

        /* JADX INFO: renamed from: d */
        final Function f173733d;

        /* JADX INFO: renamed from: f */
        final Callable f173734f;

        /* JADX INFO: renamed from: g */
        Disposable f173735g;

        MapNotificationObserver(Observer observer, Function function, Function function2, Callable callable) {
            this.f173731b = observer;
            this.f173732c = function;
            this.f173733d = function2;
            this.f173734f = callable;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173735g, disposable)) {
                this.f173735g = disposable;
                this.f173731b.mo104236a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173735g.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173735g.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            try {
                this.f173731b.onNext((ObservableSource) ObjectHelper.m149532d(this.f173734f.call(), "The onComplete ObservableSource returned is null"));
                this.f173731b.onComplete();
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f173731b.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            try {
                this.f173731b.onNext((ObservableSource) ObjectHelper.m149532d(this.f173733d.apply(th), "The onError ObservableSource returned is null"));
                this.f173731b.onComplete();
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                this.f173731b.onError(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            try {
                this.f173731b.onNext((ObservableSource) ObjectHelper.m149532d(this.f173732c.apply(obj), "The onNext ObservableSource returned is null"));
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f173731b.onError(th);
            }
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new MapNotificationObserver(observer, this.f173728c, this.f173729d, this.f173730f));
    }
}
