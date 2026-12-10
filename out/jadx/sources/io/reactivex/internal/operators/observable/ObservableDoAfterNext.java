package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.observers.BasicFuseableObserver;

/* JADX INFO: loaded from: classes9.dex */
public final class ObservableDoAfterNext<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final Consumer f173436c;

    /* JADX INFO: loaded from: classes5.dex */
    static final class DoAfterObserver<T> extends BasicFuseableObserver<T, T> {

        /* JADX INFO: renamed from: h */
        final Consumer f173437h;

        DoAfterObserver(Observer observer, Consumer consumer) {
            super(observer);
            this.f173437h = consumer;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* JADX INFO: renamed from: j */
        public int mo149502j(int i3) {
            return m149538f(i3);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f170761b.onNext(obj);
            if (this.f170765g == 0) {
                try {
                    this.f173437h.accept(obj);
                } catch (Throwable th) {
                    m149537e(th);
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
            Object objPoll = this.f170763d.poll();
            if (objPoll != null) {
                this.f173437h.accept(objPoll);
            }
            return objPoll;
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new DoAfterObserver(observer, this.f173436c));
    }
}
