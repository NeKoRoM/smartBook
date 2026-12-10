package io.reactivex.internal.operators.observable;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.observers.DisposableObserver;
import io.reactivex.observers.SerializedObserver;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class ObservableDebounce<T, U> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final Function f173369c;

    /* JADX INFO: loaded from: classes6.dex */
    static final class DebounceObserver<T, U> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173370b;

        /* JADX INFO: renamed from: c */
        final Function f173371c;

        /* JADX INFO: renamed from: d */
        Disposable f173372d;

        /* JADX INFO: renamed from: f */
        final AtomicReference f173373f = new AtomicReference();

        /* JADX INFO: renamed from: g */
        volatile long f173374g;

        /* JADX INFO: renamed from: h */
        boolean f173375h;

        /* JADX INFO: loaded from: classes8.dex */
        static final class DebounceInnerObserver<T, U> extends DisposableObserver<U> {

            /* JADX INFO: renamed from: c */
            final DebounceObserver f173376c;

            /* JADX INFO: renamed from: d */
            final long f173377d;

            /* JADX INFO: renamed from: f */
            final Object f173378f;

            /* JADX INFO: renamed from: g */
            boolean f173379g;

            /* JADX INFO: renamed from: h */
            final AtomicBoolean f173380h = new AtomicBoolean();

            DebounceInnerObserver(DebounceObserver debounceObserver, long j3, Object obj) {
                this.f173376c = debounceObserver;
                this.f173377d = j3;
                this.f173378f = obj;
            }

            /* JADX INFO: renamed from: c */
            void m150039c() {
                if (this.f173380h.compareAndSet(false, true)) {
                    this.f173376c.m150038b(this.f173377d, this.f173378f);
                }
            }

            @Override // io.reactivex.Observer
            public void onComplete() {
                if (this.f173379g) {
                    return;
                }
                this.f173379g = true;
                m150039c();
            }

            @Override // io.reactivex.Observer
            public void onError(Throwable th) {
                if (this.f173379g) {
                    RxJavaPlugins.m150538s(th);
                } else {
                    this.f173379g = true;
                    this.f173376c.onError(th);
                }
            }

            @Override // io.reactivex.Observer
            public void onNext(Object obj) {
                if (this.f173379g) {
                    return;
                }
                this.f173379g = true;
                dispose();
                m150039c();
            }
        }

        DebounceObserver(Observer observer, Function function) {
            this.f173370b = observer;
            this.f173371c = function;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173372d, disposable)) {
                this.f173372d = disposable;
                this.f173370b.mo104236a(this);
            }
        }

        /* JADX INFO: renamed from: b */
        void m150038b(long j3, Object obj) {
            if (j3 == this.f173374g) {
                this.f173370b.onNext(obj);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173372d.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173372d.dispose();
            DisposableHelper.m149487a(this.f173373f);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f173375h) {
                return;
            }
            this.f173375h = true;
            Disposable disposable = (Disposable) this.f173373f.get();
            if (disposable != DisposableHelper.DISPOSED) {
                DebounceInnerObserver debounceInnerObserver = (DebounceInnerObserver) disposable;
                if (debounceInnerObserver != null) {
                    debounceInnerObserver.m150039c();
                }
                DisposableHelper.m149487a(this.f173373f);
                this.f173370b.onComplete();
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            DisposableHelper.m149487a(this.f173373f);
            this.f173370b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f173375h) {
                return;
            }
            long j3 = this.f173374g + 1;
            this.f173374g = j3;
            Disposable disposable = (Disposable) this.f173373f.get();
            if (disposable != null) {
                disposable.dispose();
            }
            try {
                ObservableSource observableSource = (ObservableSource) ObjectHelper.m149532d(this.f173371c.apply(obj), "The ObservableSource supplied is null");
                DebounceInnerObserver debounceInnerObserver = new DebounceInnerObserver(this, j3, obj);
                if (AbstractC0565k.m3758a(this.f173373f, disposable, debounceInnerObserver)) {
                    observableSource.mo149407b(debounceInnerObserver);
                }
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                dispose();
                this.f173370b.onError(th);
            }
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new DebounceObserver(new SerializedObserver(observer), this.f173369c));
    }
}
