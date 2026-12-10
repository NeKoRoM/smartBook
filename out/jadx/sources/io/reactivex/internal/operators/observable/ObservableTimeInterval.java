package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.schedulers.Timed;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableTimeInterval<T> extends AbstractObservableWithUpstream<T, Timed<T>> {

    /* JADX INFO: renamed from: c */
    final Scheduler f174167c;

    /* JADX INFO: renamed from: d */
    final TimeUnit f174168d;

    /* JADX INFO: loaded from: classes5.dex */
    static final class TimeIntervalObserver<T> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f174169b;

        /* JADX INFO: renamed from: c */
        final TimeUnit f174170c;

        /* JADX INFO: renamed from: d */
        final Scheduler f174171d;

        /* JADX INFO: renamed from: f */
        long f174172f;

        /* JADX INFO: renamed from: g */
        Disposable f174173g;

        TimeIntervalObserver(Observer observer, TimeUnit timeUnit, Scheduler scheduler) {
            this.f174169b = observer;
            this.f174171d = scheduler;
            this.f174170c = timeUnit;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f174173g, disposable)) {
                this.f174173g = disposable;
                this.f174172f = this.f174171d.mo149431e(this.f174170c);
                this.f174169b.mo104236a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f174173g.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f174173g.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f174169b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f174169b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            long jMo149431e = this.f174171d.mo149431e(this.f174170c);
            long j3 = this.f174172f;
            this.f174172f = jMo149431e;
            this.f174169b.onNext(new Timed(obj, jMo149431e - j3, this.f174170c));
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new TimeIntervalObserver(observer, this.f174168d, this.f174167c));
    }
}
