package io.reactivex.internal.operators.mixed;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableSwitchMapCompletable<T> extends Completable {

    /* JADX INFO: renamed from: b */
    final Observable f173055b;

    /* JADX INFO: renamed from: c */
    final Function f173056c;

    /* JADX INFO: renamed from: d */
    final boolean f173057d;

    /* JADX INFO: loaded from: classes6.dex */
    static final class SwitchMapCompletableObserver<T> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: j */
        static final SwitchMapInnerObserver f173058j = new SwitchMapInnerObserver(null);

        /* JADX INFO: renamed from: b */
        final CompletableObserver f173059b;

        /* JADX INFO: renamed from: c */
        final Function f173060c;

        /* JADX INFO: renamed from: d */
        final boolean f173061d;

        /* JADX INFO: renamed from: f */
        final AtomicThrowable f173062f = new AtomicThrowable();

        /* JADX INFO: renamed from: g */
        final AtomicReference f173063g = new AtomicReference();

        /* JADX INFO: renamed from: h */
        volatile boolean f173064h;

        /* JADX INFO: renamed from: i */
        Disposable f173065i;

        /* JADX INFO: loaded from: classes5.dex */
        static final class SwitchMapInnerObserver extends AtomicReference<Disposable> implements CompletableObserver {

            /* JADX INFO: renamed from: b */
            final SwitchMapCompletableObserver f173066b;

            SwitchMapInnerObserver(SwitchMapCompletableObserver switchMapCompletableObserver) {
                this.f173066b = switchMapCompletableObserver;
            }

            @Override // io.reactivex.CompletableObserver
            /* JADX INFO: renamed from: a */
            public void mo149358a(Disposable disposable) {
                DisposableHelper.m149492i(this, disposable);
            }

            /* JADX INFO: renamed from: b */
            void m149978b() {
                DisposableHelper.m149487a(this);
            }

            @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
            public void onComplete() {
                this.f173066b.m149976c(this);
            }

            @Override // io.reactivex.CompletableObserver
            public void onError(Throwable th) {
                this.f173066b.m149977e(this, th);
            }
        }

        SwitchMapCompletableObserver(CompletableObserver completableObserver, Function function, boolean z2) {
            this.f173059b = completableObserver;
            this.f173060c = function;
            this.f173061d = z2;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173065i, disposable)) {
                this.f173065i = disposable;
                this.f173059b.mo149358a(this);
            }
        }

        /* JADX INFO: renamed from: b */
        void m149975b() {
            AtomicReference atomicReference = this.f173063g;
            SwitchMapInnerObserver switchMapInnerObserver = f173058j;
            SwitchMapInnerObserver switchMapInnerObserver2 = (SwitchMapInnerObserver) atomicReference.getAndSet(switchMapInnerObserver);
            if (switchMapInnerObserver2 == null || switchMapInnerObserver2 == switchMapInnerObserver) {
                return;
            }
            switchMapInnerObserver2.m149978b();
        }

        /* JADX INFO: renamed from: c */
        void m149976c(SwitchMapInnerObserver switchMapInnerObserver) {
            if (AbstractC0565k.m3758a(this.f173063g, switchMapInnerObserver, null) && this.f173064h) {
                Throwable thM150437b = this.f173062f.m150437b();
                if (thM150437b == null) {
                    this.f173059b.onComplete();
                } else {
                    this.f173059b.onError(thM150437b);
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173063g.get() == f173058j;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173065i.dispose();
            m149975b();
        }

        /* JADX INFO: renamed from: e */
        void m149977e(SwitchMapInnerObserver switchMapInnerObserver, Throwable th) {
            if (!AbstractC0565k.m3758a(this.f173063g, switchMapInnerObserver, null) || !this.f173062f.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (this.f173061d) {
                if (this.f173064h) {
                    this.f173059b.onError(this.f173062f.m150437b());
                    return;
                }
                return;
            }
            dispose();
            Throwable thM150437b = this.f173062f.m150437b();
            if (thM150437b != ExceptionHelper.f175049a) {
                this.f173059b.onError(thM150437b);
            }
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f173064h = true;
            if (this.f173063g.get() == null) {
                Throwable thM150437b = this.f173062f.m150437b();
                if (thM150437b == null) {
                    this.f173059b.onComplete();
                } else {
                    this.f173059b.onError(thM150437b);
                }
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (!this.f173062f.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (this.f173061d) {
                onComplete();
                return;
            }
            m149975b();
            Throwable thM150437b = this.f173062f.m150437b();
            if (thM150437b != ExceptionHelper.f175049a) {
                this.f173059b.onError(thM150437b);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            SwitchMapInnerObserver switchMapInnerObserver;
            try {
                CompletableSource completableSource = (CompletableSource) ObjectHelper.m149532d(this.f173060c.apply(obj), "The mapper returned a null CompletableSource");
                SwitchMapInnerObserver switchMapInnerObserver2 = new SwitchMapInnerObserver(this);
                do {
                    switchMapInnerObserver = (SwitchMapInnerObserver) this.f173063g.get();
                    if (switchMapInnerObserver == f173058j) {
                        return;
                    }
                } while (!AbstractC0565k.m3758a(this.f173063g, switchMapInnerObserver, switchMapInnerObserver2));
                if (switchMapInnerObserver != null) {
                    switchMapInnerObserver.m149978b();
                }
                completableSource.mo149356b(switchMapInnerObserver2);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f173065i.dispose();
                onError(th);
            }
        }
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    protected void mo149357c(CompletableObserver completableObserver) {
        if (ScalarXMapZHelper.m149988a(this.f173055b, this.f173056c, completableObserver)) {
            return;
        }
        this.f173055b.mo149407b(new SwitchMapCompletableObserver(completableObserver, this.f173056c, this.f173057d));
    }
}
