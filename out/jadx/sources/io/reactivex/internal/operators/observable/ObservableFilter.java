package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.observers.BasicFuseableObserver;

/* JADX INFO: loaded from: classes7.dex */
public final class ObservableFilter<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final Predicate f173485c;

    /* JADX INFO: loaded from: classes11.dex */
    static final class FilterObserver<T> extends BasicFuseableObserver<T, T> {

        /* JADX INFO: renamed from: h */
        final Predicate f173486h;

        FilterObserver(Observer observer, Predicate predicate) {
            super(observer);
            this.f173486h = predicate;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* JADX INFO: renamed from: j */
        public int mo149502j(int i3) {
            return m149538f(i3);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f170765g != 0) {
                this.f170761b.onNext(null);
                return;
            }
            try {
                if (this.f173486h.test(obj)) {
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
            } while (!this.f173486h.test(objPoll));
            return objPoll;
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new FilterObserver(observer, this.f173485c));
    }
}
