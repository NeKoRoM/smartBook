package io.reactivex.internal.operators.mixed;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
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
public final class ObservableSwitchMapMaybe<T, R> extends Observable<R> {

    /* JADX INFO: renamed from: b */
    final Observable f173067b;

    /* JADX INFO: renamed from: c */
    final Function f173068c;

    /* JADX INFO: renamed from: d */
    final boolean f173069d;

    /* JADX INFO: loaded from: classes3.dex */
    static final class SwitchMapMaybeMainObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: k */
        static final SwitchMapMaybeObserver f173070k = new SwitchMapMaybeObserver(null);

        /* JADX INFO: renamed from: b */
        final Observer f173071b;

        /* JADX INFO: renamed from: c */
        final Function f173072c;

        /* JADX INFO: renamed from: d */
        final boolean f173073d;

        /* JADX INFO: renamed from: f */
        final AtomicThrowable f173074f = new AtomicThrowable();

        /* JADX INFO: renamed from: g */
        final AtomicReference f173075g = new AtomicReference();

        /* JADX INFO: renamed from: h */
        Disposable f173076h;

        /* JADX INFO: renamed from: i */
        volatile boolean f173077i;

        /* JADX INFO: renamed from: j */
        volatile boolean f173078j;

        /* JADX INFO: loaded from: classes14.dex */
        static final class SwitchMapMaybeObserver<R> extends AtomicReference<Disposable> implements MaybeObserver<R> {

            /* JADX INFO: renamed from: b */
            final SwitchMapMaybeMainObserver f173079b;

            /* JADX INFO: renamed from: c */
            volatile Object f173080c;

            SwitchMapMaybeObserver(SwitchMapMaybeMainObserver switchMapMaybeMainObserver) {
                this.f173079b = switchMapMaybeMainObserver;
            }

            @Override // io.reactivex.MaybeObserver
            /* JADX INFO: renamed from: a */
            public void mo149387a(Disposable disposable) {
                DisposableHelper.m149492i(this, disposable);
            }

            /* JADX INFO: renamed from: b */
            void m149983b() {
                DisposableHelper.m149487a(this);
            }

            @Override // io.reactivex.MaybeObserver
            public void onComplete() {
                this.f173079b.m149981e(this);
            }

            @Override // io.reactivex.MaybeObserver
            public void onError(Throwable th) {
                this.f173079b.m149982f(this, th);
            }

            @Override // io.reactivex.MaybeObserver
            public void onSuccess(Object obj) {
                this.f173080c = obj;
                this.f173079b.m149980c();
            }
        }

        SwitchMapMaybeMainObserver(Observer observer, Function function, boolean z2) {
            this.f173071b = observer;
            this.f173072c = function;
            this.f173073d = z2;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173076h, disposable)) {
                this.f173076h = disposable;
                this.f173071b.mo104236a(this);
            }
        }

        /* JADX INFO: renamed from: b */
        void m149979b() {
            AtomicReference atomicReference = this.f173075g;
            SwitchMapMaybeObserver switchMapMaybeObserver = f173070k;
            SwitchMapMaybeObserver switchMapMaybeObserver2 = (SwitchMapMaybeObserver) atomicReference.getAndSet(switchMapMaybeObserver);
            if (switchMapMaybeObserver2 == null || switchMapMaybeObserver2 == switchMapMaybeObserver) {
                return;
            }
            switchMapMaybeObserver2.m149983b();
        }

        /* JADX INFO: renamed from: c */
        void m149980c() {
            if (getAndIncrement() != 0) {
                return;
            }
            Observer observer = this.f173071b;
            AtomicThrowable atomicThrowable = this.f173074f;
            AtomicReference atomicReference = this.f173075g;
            int iAddAndGet = 1;
            while (!this.f173078j) {
                if (atomicThrowable.get() != null && !this.f173073d) {
                    observer.onError(atomicThrowable.m150437b());
                    return;
                }
                boolean z2 = this.f173077i;
                SwitchMapMaybeObserver switchMapMaybeObserver = (SwitchMapMaybeObserver) atomicReference.get();
                boolean z3 = switchMapMaybeObserver == null;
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
                if (z3 || switchMapMaybeObserver.f173080c == null) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    AbstractC0565k.m3758a(atomicReference, switchMapMaybeObserver, null);
                    observer.onNext(switchMapMaybeObserver.f173080c);
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173078j;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173078j = true;
            this.f173076h.dispose();
            m149979b();
        }

        /* JADX INFO: renamed from: e */
        void m149981e(SwitchMapMaybeObserver switchMapMaybeObserver) {
            if (AbstractC0565k.m3758a(this.f173075g, switchMapMaybeObserver, null)) {
                m149980c();
            }
        }

        /* JADX INFO: renamed from: f */
        void m149982f(SwitchMapMaybeObserver switchMapMaybeObserver, Throwable th) {
            if (!AbstractC0565k.m3758a(this.f173075g, switchMapMaybeObserver, null) || !this.f173074f.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (!this.f173073d) {
                this.f173076h.dispose();
                m149979b();
            }
            m149980c();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f173077i = true;
            m149980c();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (!this.f173074f.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (!this.f173073d) {
                m149979b();
            }
            this.f173077i = true;
            m149980c();
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            SwitchMapMaybeObserver switchMapMaybeObserver;
            SwitchMapMaybeObserver switchMapMaybeObserver2 = (SwitchMapMaybeObserver) this.f173075g.get();
            if (switchMapMaybeObserver2 != null) {
                switchMapMaybeObserver2.m149983b();
            }
            try {
                MaybeSource maybeSource = (MaybeSource) ObjectHelper.m149532d(this.f173072c.apply(obj), "The mapper returned a null MaybeSource");
                SwitchMapMaybeObserver switchMapMaybeObserver3 = new SwitchMapMaybeObserver(this);
                do {
                    switchMapMaybeObserver = (SwitchMapMaybeObserver) this.f173075g.get();
                    if (switchMapMaybeObserver == f173070k) {
                        return;
                    }
                } while (!AbstractC0565k.m3758a(this.f173075g, switchMapMaybeObserver, switchMapMaybeObserver3));
                maybeSource.mo149385b(switchMapMaybeObserver3);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f173076h.dispose();
                this.f173075g.getAndSet(f173070k);
                onError(th);
            }
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        if (ScalarXMapZHelper.m149989b(this.f173067b, this.f173068c, observer)) {
            return;
        }
        this.f173067b.mo149407b(new SwitchMapMaybeMainObserver(observer, this.f173068c, this.f173069d));
    }
}
