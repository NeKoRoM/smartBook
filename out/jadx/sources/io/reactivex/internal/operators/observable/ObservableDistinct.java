package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.BasicFuseableObserver;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
public final class ObservableDistinct<T, K> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final Function f173426c;

    /* JADX INFO: renamed from: d */
    final Callable f173427d;

    /* JADX INFO: loaded from: classes8.dex */
    static final class DistinctObserver<T, K> extends BasicFuseableObserver<T, T> {

        /* JADX INFO: renamed from: h */
        final Collection f173428h;

        /* JADX INFO: renamed from: i */
        final Function f173429i;

        DistinctObserver(Observer observer, Function function, Collection collection) {
            super(observer);
            this.f173429i = function;
            this.f173428h = collection;
        }

        @Override // io.reactivex.internal.observers.BasicFuseableObserver, io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.f173428h.clear();
            super.clear();
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* JADX INFO: renamed from: j */
        public int mo149502j(int i3) {
            return m149538f(i3);
        }

        @Override // io.reactivex.internal.observers.BasicFuseableObserver, io.reactivex.Observer
        public void onComplete() {
            if (this.f170764f) {
                return;
            }
            this.f170764f = true;
            this.f173428h.clear();
            this.f170761b.onComplete();
        }

        @Override // io.reactivex.internal.observers.BasicFuseableObserver, io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f170764f) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f170764f = true;
            this.f173428h.clear();
            this.f170761b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f170764f) {
                return;
            }
            if (this.f170765g != 0) {
                this.f170761b.onNext(null);
                return;
            }
            try {
                if (this.f173428h.add(ObjectHelper.m149532d(this.f173429i.apply(obj), "The keySelector returned a null key"))) {
                    this.f170761b.onNext(obj);
                }
            } catch (Throwable th) {
                m149537e(th);
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
            Object objPoll;
            do {
                objPoll = this.f170763d.poll();
                if (objPoll == null) {
                    break;
                }
            } while (!this.f173428h.add(ObjectHelper.m149532d(this.f173429i.apply(objPoll), "The keySelector returned a null key")));
            return objPoll;
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        try {
            this.f173099b.mo149407b(new DistinctObserver(observer, this.f173426c, (Collection) ObjectHelper.m149532d(this.f173427d.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            EmptyDisposable.m149500n(th, observer);
        }
    }
}
