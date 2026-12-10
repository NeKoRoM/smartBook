package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.SerializedObserver;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableDebounceTimed<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final long f173381c;

    /* JADX INFO: renamed from: d */
    final TimeUnit f173382d;

    /* JADX INFO: renamed from: f */
    final Scheduler f173383f;

    /* JADX INFO: loaded from: classes4.dex */
    static final class DebounceEmitter<T> extends AtomicReference<Disposable> implements Runnable, Disposable {

        /* JADX INFO: renamed from: b */
        final Object f173384b;

        /* JADX INFO: renamed from: c */
        final long f173385c;

        /* JADX INFO: renamed from: d */
        final DebounceTimedObserver f173386d;

        /* JADX INFO: renamed from: f */
        final AtomicBoolean f173387f = new AtomicBoolean();

        DebounceEmitter(Object obj, long j3, DebounceTimedObserver debounceTimedObserver) {
            this.f173384b = obj;
            this.f173385c = j3;
            this.f173386d = debounceTimedObserver;
        }

        /* JADX INFO: renamed from: a */
        public void m150040a(Disposable disposable) {
            DisposableHelper.m149489c(this, disposable);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return get() == DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.m149487a(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f173387f.compareAndSet(false, true)) {
                this.f173386d.m150041b(this.f173385c, this.f173384b, this);
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class DebounceTimedObserver<T> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173388b;

        /* JADX INFO: renamed from: c */
        final long f173389c;

        /* JADX INFO: renamed from: d */
        final TimeUnit f173390d;

        /* JADX INFO: renamed from: f */
        final Scheduler.Worker f173391f;

        /* JADX INFO: renamed from: g */
        Disposable f173392g;

        /* JADX INFO: renamed from: h */
        Disposable f173393h;

        /* JADX INFO: renamed from: i */
        volatile long f173394i;

        /* JADX INFO: renamed from: j */
        boolean f173395j;

        DebounceTimedObserver(Observer observer, long j3, TimeUnit timeUnit, Scheduler.Worker worker) {
            this.f173388b = observer;
            this.f173389c = j3;
            this.f173390d = timeUnit;
            this.f173391f = worker;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173392g, disposable)) {
                this.f173392g = disposable;
                this.f173388b.mo104236a(this);
            }
        }

        /* JADX INFO: renamed from: b */
        void m150041b(long j3, Object obj, DebounceEmitter debounceEmitter) {
            if (j3 == this.f173394i) {
                this.f173388b.onNext(obj);
                debounceEmitter.dispose();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173391f.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173392g.dispose();
            this.f173391f.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f173395j) {
                return;
            }
            this.f173395j = true;
            Disposable disposable = this.f173393h;
            if (disposable != null) {
                disposable.dispose();
            }
            DebounceEmitter debounceEmitter = (DebounceEmitter) disposable;
            if (debounceEmitter != null) {
                debounceEmitter.run();
            }
            this.f173388b.onComplete();
            this.f173391f.dispose();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f173395j) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            Disposable disposable = this.f173393h;
            if (disposable != null) {
                disposable.dispose();
            }
            this.f173395j = true;
            this.f173388b.onError(th);
            this.f173391f.dispose();
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f173395j) {
                return;
            }
            long j3 = this.f173394i + 1;
            this.f173394i = j3;
            Disposable disposable = this.f173393h;
            if (disposable != null) {
                disposable.dispose();
            }
            DebounceEmitter debounceEmitter = new DebounceEmitter(obj, j3, this);
            this.f173393h = debounceEmitter;
            debounceEmitter.m150040a(this.f173391f.mo149438c(debounceEmitter, this.f173389c, this.f173390d));
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new DebounceTimedObserver(new SerializedObserver(observer), this.f173381c, this.f173382d, this.f173383f.mo149430c()));
    }
}
