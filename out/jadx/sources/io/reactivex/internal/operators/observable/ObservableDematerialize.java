package io.reactivex.internal.operators.observable;

import io.reactivex.Notification;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableDematerialize<T, R> extends AbstractObservableWithUpstream<T, R> {

    /* JADX INFO: renamed from: c */
    final Function f173419c;

    /* JADX INFO: loaded from: classes14.dex */
    static final class DematerializeObserver<T, R> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173420b;

        /* JADX INFO: renamed from: c */
        final Function f173421c;

        /* JADX INFO: renamed from: d */
        boolean f173422d;

        /* JADX INFO: renamed from: f */
        Disposable f173423f;

        DematerializeObserver(Observer observer, Function function) {
            this.f173420b = observer;
            this.f173421c = function;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173423f, disposable)) {
                this.f173423f = disposable;
                this.f173420b.mo104236a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173423f.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173423f.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f173422d) {
                return;
            }
            this.f173422d = true;
            this.f173420b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f173422d) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f173422d = true;
                this.f173420b.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f173422d) {
                if (obj instanceof Notification) {
                    Notification notification = (Notification) obj;
                    if (notification.m149396g()) {
                        RxJavaPlugins.m150538s(notification.m149393d());
                        return;
                    }
                    return;
                }
                return;
            }
            try {
                Notification notification2 = (Notification) ObjectHelper.m149532d(this.f173421c.apply(obj), "The selector returned a null Notification");
                if (notification2.m149396g()) {
                    this.f173423f.dispose();
                    onError(notification2.m149393d());
                } else if (!notification2.m149395f()) {
                    this.f173420b.onNext(notification2.m149394e());
                } else {
                    this.f173423f.dispose();
                    onComplete();
                }
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f173423f.dispose();
                onError(th);
            }
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new DematerializeObserver(observer, this.f173419c));
    }
}
