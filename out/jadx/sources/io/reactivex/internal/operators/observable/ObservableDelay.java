package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.SerializedObserver;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableDelay<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final long f173397c;

    /* JADX INFO: renamed from: d */
    final TimeUnit f173398d;

    /* JADX INFO: renamed from: f */
    final Scheduler f173399f;

    /* JADX INFO: renamed from: g */
    final boolean f173400g;

    /* JADX INFO: loaded from: classes2.dex */
    static final class DelayObserver<T> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173401b;

        /* JADX INFO: renamed from: c */
        final long f173402c;

        /* JADX INFO: renamed from: d */
        final TimeUnit f173403d;

        /* JADX INFO: renamed from: f */
        final Scheduler.Worker f173404f;

        /* JADX INFO: renamed from: g */
        final boolean f173405g;

        /* JADX INFO: renamed from: h */
        Disposable f173406h;

        final class OnComplete implements Runnable {
            OnComplete() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    DelayObserver.this.f173401b.onComplete();
                } finally {
                    DelayObserver.this.f173404f.dispose();
                }
            }
        }

        /* JADX INFO: loaded from: classes7.dex */
        final class OnError implements Runnable {

            /* JADX INFO: renamed from: b */
            private final Throwable f173408b;

            OnError(Throwable th) {
                this.f173408b = th;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    DelayObserver.this.f173401b.onError(this.f173408b);
                } finally {
                    DelayObserver.this.f173404f.dispose();
                }
            }
        }

        /* JADX INFO: loaded from: classes9.dex */
        final class OnNext implements Runnable {

            /* JADX INFO: renamed from: b */
            private final Object f173410b;

            OnNext(Object obj) {
                this.f173410b = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                DelayObserver.this.f173401b.onNext(this.f173410b);
            }
        }

        DelayObserver(Observer observer, long j3, TimeUnit timeUnit, Scheduler.Worker worker, boolean z2) {
            this.f173401b = observer;
            this.f173402c = j3;
            this.f173403d = timeUnit;
            this.f173404f = worker;
            this.f173405g = z2;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173406h, disposable)) {
                this.f173406h = disposable;
                this.f173401b.mo104236a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173404f.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173406h.dispose();
            this.f173404f.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f173404f.mo149438c(new OnComplete(), this.f173402c, this.f173403d);
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f173404f.mo149438c(new OnError(th), this.f173405g ? this.f173402c : 0L, this.f173403d);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f173404f.mo149438c(new OnNext(obj), this.f173402c, this.f173403d);
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new DelayObserver(this.f173400g ? observer : new SerializedObserver(observer), this.f173397c, this.f173398d, this.f173399f.mo149430c(), this.f173400g));
    }
}
