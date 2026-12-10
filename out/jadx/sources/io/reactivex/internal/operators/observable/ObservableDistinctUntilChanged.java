package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.functions.BiPredicate;
import io.reactivex.functions.Function;
import io.reactivex.internal.observers.BasicFuseableObserver;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableDistinctUntilChanged<T, K> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final Function f173430c;

    /* JADX INFO: renamed from: d */
    final BiPredicate f173431d;

    /* JADX INFO: loaded from: classes11.dex */
    static final class DistinctUntilChangedObserver<T, K> extends BasicFuseableObserver<T, T> {

        /* JADX INFO: renamed from: h */
        final Function f173432h;

        /* JADX INFO: renamed from: i */
        final BiPredicate f173433i;

        /* JADX INFO: renamed from: j */
        Object f173434j;

        /* JADX INFO: renamed from: k */
        boolean f173435k;

        DistinctUntilChangedObserver(Observer observer, Function function, BiPredicate biPredicate) {
            super(observer);
            this.f173432h = function;
            this.f173433i = biPredicate;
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
                this.f170761b.onNext(obj);
                return;
            }
            try {
                Object objApply = this.f173432h.apply(obj);
                if (this.f173435k) {
                    boolean zMo149476a = this.f173433i.mo149476a(this.f173434j, objApply);
                    this.f173434j = objApply;
                    if (zMo149476a) {
                        return;
                    }
                } else {
                    this.f173435k = true;
                    this.f173434j = objApply;
                }
                this.f170761b.onNext(obj);
            } catch (Throwable th) {
                m149537e(th);
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
            while (true) {
                Object objPoll = this.f170763d.poll();
                if (objPoll == null) {
                    return null;
                }
                Object objApply = this.f173432h.apply(objPoll);
                if (!this.f173435k) {
                    this.f173435k = true;
                    this.f173434j = objApply;
                    return objPoll;
                }
                if (!this.f173433i.mo149476a(this.f173434j, objApply)) {
                    this.f173434j = objApply;
                    return objPoll;
                }
                this.f173434j = objApply;
            }
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new DistinctUntilChangedObserver(observer, this.f173430c, this.f173431d));
    }
}
