package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.SerializedObserver;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableThrottleFirstTimed<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final long f174141c;

    /* JADX INFO: renamed from: d */
    final TimeUnit f174142d;

    /* JADX INFO: renamed from: f */
    final Scheduler f174143f;

    /* JADX INFO: loaded from: classes11.dex */
    static final class DebounceTimedObserver<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable, Runnable {

        /* JADX INFO: renamed from: b */
        final Observer f174144b;

        /* JADX INFO: renamed from: c */
        final long f174145c;

        /* JADX INFO: renamed from: d */
        final TimeUnit f174146d;

        /* JADX INFO: renamed from: f */
        final Scheduler.Worker f174147f;

        /* JADX INFO: renamed from: g */
        Disposable f174148g;

        /* JADX INFO: renamed from: h */
        volatile boolean f174149h;

        /* JADX INFO: renamed from: i */
        boolean f174150i;

        DebounceTimedObserver(Observer observer, long j3, TimeUnit timeUnit, Scheduler.Worker worker) {
            this.f174144b = observer;
            this.f174145c = j3;
            this.f174146d = timeUnit;
            this.f174147f = worker;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f174148g, disposable)) {
                this.f174148g = disposable;
                this.f174144b.mo104236a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f174147f.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f174148g.dispose();
            this.f174147f.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f174150i) {
                return;
            }
            this.f174150i = true;
            this.f174144b.onComplete();
            this.f174147f.dispose();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f174150i) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f174150i = true;
            this.f174144b.onError(th);
            this.f174147f.dispose();
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f174149h || this.f174150i) {
                return;
            }
            this.f174149h = true;
            this.f174144b.onNext(obj);
            Disposable disposable = get();
            if (disposable != null) {
                disposable.dispose();
            }
            DisposableHelper.m149489c(this, this.f174147f.mo149438c(this, this.f174145c, this.f174146d));
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f174149h = false;
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new DebounceTimedObserver(new SerializedObserver(observer), this.f174141c, this.f174142d, this.f174143f.mo149430c()));
    }
}
