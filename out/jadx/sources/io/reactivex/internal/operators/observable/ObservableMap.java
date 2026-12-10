package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.BasicFuseableObserver;

/* JADX INFO: loaded from: classes12.dex */
public final class ObservableMap<T, U> extends AbstractObservableWithUpstream<T, U> {

    /* JADX INFO: renamed from: c */
    final Function f173726c;

    /* JADX INFO: loaded from: classes5.dex */
    static final class MapObserver<T, U> extends BasicFuseableObserver<T, U> {

        /* JADX INFO: renamed from: h */
        final Function f173727h;

        MapObserver(Observer observer, Function function) {
            super(observer);
            this.f173727h = function;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* JADX INFO: renamed from: j */
        public int mo149502j(int i3) {
            return m149538f(i3);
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
                this.f170761b.onNext(ObjectHelper.m149532d(this.f173727h.apply(obj), "The mapper function returned a null value."));
            } catch (Throwable th) {
                m149537e(th);
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
            Object objPoll = this.f170763d.poll();
            if (objPoll != null) {
                return ObjectHelper.m149532d(this.f173727h.apply(objPoll), "The mapper function returned a null value.");
            }
            return null;
        }
    }

    public ObservableMap(ObservableSource observableSource, Function function) {
        super(observableSource);
        this.f173726c = function;
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new MapObserver(observer, this.f173726c));
    }
}
