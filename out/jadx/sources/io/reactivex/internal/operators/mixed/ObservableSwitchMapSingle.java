package io.reactivex.internal.operators.mixed;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableSwitchMapSingle<T, R> extends Observable<R> {

    /* JADX INFO: renamed from: b */
    final Observable f173081b;

    /* JADX INFO: renamed from: c */
    final Function f173082c;

    /* JADX INFO: renamed from: d */
    final boolean f173083d;

    /* JADX INFO: loaded from: classes2.dex */
    static final class SwitchMapSingleMainObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: k */
        static final SwitchMapSingleObserver f173084k = new SwitchMapSingleObserver(null);

        /* JADX INFO: renamed from: b */
        final Observer f173085b;

        /* JADX INFO: renamed from: c */
        final Function f173086c;

        /* JADX INFO: renamed from: d */
        final boolean f173087d;

        /* JADX INFO: renamed from: f */
        final AtomicThrowable f173088f = new AtomicThrowable();

        /* JADX INFO: renamed from: g */
        final AtomicReference f173089g = new AtomicReference();

        /* JADX INFO: renamed from: h */
        Disposable f173090h;

        /* JADX INFO: renamed from: i */
        volatile boolean f173091i;

        /* JADX INFO: renamed from: j */
        volatile boolean f173092j;

        /* JADX INFO: loaded from: classes4.dex */
        static final class SwitchMapSingleObserver<R> extends AtomicReference<Disposable> implements SingleObserver<R> {

            /* JADX INFO: renamed from: b */
            final SwitchMapSingleMainObserver f173093b;

            /* JADX INFO: renamed from: c */
            volatile Object f173094c;

            SwitchMapSingleObserver(SwitchMapSingleMainObserver switchMapSingleMainObserver) {
                this.f173093b = switchMapSingleMainObserver;
            }

            @Override // io.reactivex.SingleObserver
            /* JADX INFO: renamed from: a */
            public void mo149442a(Disposable disposable) {
                DisposableHelper.m149492i(this, disposable);
            }

            /* JADX INFO: renamed from: b */
            void m149987b() {
                DisposableHelper.m149487a(this);
            }

            @Override // io.reactivex.SingleObserver
            public void onError(Throwable th) {
                this.f173093b.m149986e(this, th);
            }

            @Override // io.reactivex.SingleObserver
            public void onSuccess(Object obj) {
                this.f173094c = obj;
                this.f173093b.m149985c();
            }
        }

        SwitchMapSingleMainObserver(Observer observer, Function function, boolean z2) {
            this.f173085b = observer;
            this.f173086c = function;
            this.f173087d = z2;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173090h, disposable)) {
                this.f173090h = disposable;
                this.f173085b.mo104236a(this);
            }
        }

        /* JADX INFO: renamed from: b */
        void m149984b() {
            AtomicReference atomicReference = this.f173089g;
            SwitchMapSingleObserver switchMapSingleObserver = f173084k;
            SwitchMapSingleObserver switchMapSingleObserver2 = (SwitchMapSingleObserver) atomicReference.getAndSet(switchMapSingleObserver);
            if (switchMapSingleObserver2 == null || switchMapSingleObserver2 == switchMapSingleObserver) {
                return;
            }
            switchMapSingleObserver2.m149987b();
        }

        /* JADX INFO: renamed from: c */
        void m149985c() {
            if (getAndIncrement() != 0) {
                return;
            }
            Observer observer = this.f173085b;
            AtomicThrowable atomicThrowable = this.f173088f;
            AtomicReference atomicReference = this.f173089g;
            int iAddAndGet = 1;
            while (!this.f173092j) {
                if (atomicThrowable.get() != null && !this.f173087d) {
                    observer.onError(atomicThrowable.m150437b());
                    return;
                }
                boolean z2 = this.f173091i;
                SwitchMapSingleObserver switchMapSingleObserver = (SwitchMapSingleObserver) atomicReference.get();
                boolean z3 = switchMapSingleObserver == null;
                if (z2 && z3) {
                    Throwable thM150437b = atomicThrowable.m150437b();
                    if (thM150437b != null) {
                        observer.onError(thM150437b);
                        return;
                    } else {
                        observer.onComplete();
                        return;
                    }
                }
                if (z3 || switchMapSingleObserver.f173094c == null) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    AbstractC0565k.m3758a(atomicReference, switchMapSingleObserver, null);
                    observer.onNext(switchMapSingleObserver.f173094c);
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173092j;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173092j = true;
            this.f173090h.dispose();
            m149984b();
        }

        /* JADX INFO: renamed from: e */
        void m149986e(SwitchMapSingleObserver switchMapSingleObserver, Throwable th) {
            if (!AbstractC0565k.m3758a(this.f173089g, switchMapSingleObserver, null) || !this.f173088f.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (!this.f173087d) {
                this.f173090h.dispose();
                m149984b();
            }
            m149985c();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f173091i = true;
            m149985c();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (!this.f173088f.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (!this.f173087d) {
                m149984b();
            }
            this.f173091i = true;
            m149985c();
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            SwitchMapSingleObserver switchMapSingleObserver;
            SwitchMapSingleObserver switchMapSingleObserver2 = (SwitchMapSingleObserver) this.f173089g.get();
            if (switchMapSingleObserver2 != null) {
                switchMapSingleObserver2.m149987b();
            }
            try {
                SingleSource singleSource = (SingleSource) ObjectHelper.m149532d(this.f173086c.apply(obj), "The mapper returned a null SingleSource");
                SwitchMapSingleObserver switchMapSingleObserver3 = new SwitchMapSingleObserver(this);
                do {
                    switchMapSingleObserver = (SwitchMapSingleObserver) this.f173089g.get();
                    if (switchMapSingleObserver == f173084k) {
                        return;
                    }
                } while (!AbstractC0565k.m3758a(this.f173089g, switchMapSingleObserver, switchMapSingleObserver3));
                singleSource.mo149440b(switchMapSingleObserver3);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f173090h.dispose();
                this.f173089g.getAndSet(f173084k);
                onError(th);
            }
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        if (ScalarXMapZHelper.m149990c(this.f173081b, this.f173082c, observer)) {
            return;
        }
        this.f173081b.mo149407b(new SwitchMapSingleMainObserver(observer, this.f173082c, this.f173083d));
    }
}
