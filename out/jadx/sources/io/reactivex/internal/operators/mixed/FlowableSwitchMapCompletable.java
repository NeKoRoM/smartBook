package io.reactivex.internal.operators.mixed;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableSwitchMapCompletable<T> extends Completable {

    /* JADX INFO: renamed from: b */
    final Flowable f172951b;

    /* JADX INFO: renamed from: c */
    final Function f172952c;

    /* JADX INFO: renamed from: d */
    final boolean f172953d;

    /* JADX INFO: loaded from: classes6.dex */
    static final class SwitchMapCompletableObserver<T> implements FlowableSubscriber<T>, Disposable {

        /* JADX INFO: renamed from: j */
        static final SwitchMapInnerObserver f172954j = new SwitchMapInnerObserver(null);

        /* JADX INFO: renamed from: b */
        final CompletableObserver f172955b;

        /* JADX INFO: renamed from: c */
        final Function f172956c;

        /* JADX INFO: renamed from: d */
        final boolean f172957d;

        /* JADX INFO: renamed from: f */
        final AtomicThrowable f172958f = new AtomicThrowable();

        /* JADX INFO: renamed from: g */
        final AtomicReference f172959g = new AtomicReference();

        /* JADX INFO: renamed from: h */
        volatile boolean f172960h;

        /* JADX INFO: renamed from: i */
        Subscription f172961i;

        /* JADX INFO: loaded from: classes7.dex */
        static final class SwitchMapInnerObserver extends AtomicReference<Disposable> implements CompletableObserver {

            /* JADX INFO: renamed from: b */
            final SwitchMapCompletableObserver f172962b;

            SwitchMapInnerObserver(SwitchMapCompletableObserver switchMapCompletableObserver) {
                this.f172962b = switchMapCompletableObserver;
            }

            @Override // io.reactivex.CompletableObserver
            /* JADX INFO: renamed from: a */
            public void mo149358a(Disposable disposable) {
                DisposableHelper.m149492i(this, disposable);
            }

            /* JADX INFO: renamed from: b */
            void m149952b() {
                DisposableHelper.m149487a(this);
            }

            @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
            public void onComplete() {
                this.f172962b.m149950b(this);
            }

            @Override // io.reactivex.CompletableObserver
            public void onError(Throwable th) {
                this.f172962b.m149951c(this, th);
            }
        }

        SwitchMapCompletableObserver(CompletableObserver completableObserver, Function function, boolean z2) {
            this.f172955b = completableObserver;
            this.f172956c = function;
            this.f172957d = z2;
        }

        /* JADX INFO: renamed from: a */
        void m149949a() {
            AtomicReference atomicReference = this.f172959g;
            SwitchMapInnerObserver switchMapInnerObserver = f172954j;
            SwitchMapInnerObserver switchMapInnerObserver2 = (SwitchMapInnerObserver) atomicReference.getAndSet(switchMapInnerObserver);
            if (switchMapInnerObserver2 == null || switchMapInnerObserver2 == switchMapInnerObserver) {
                return;
            }
            switchMapInnerObserver2.m149952b();
        }

        /* JADX INFO: renamed from: b */
        void m149950b(SwitchMapInnerObserver switchMapInnerObserver) {
            if (AbstractC0565k.m3758a(this.f172959g, switchMapInnerObserver, null) && this.f172960h) {
                Throwable thM150437b = this.f172958f.m150437b();
                if (thM150437b == null) {
                    this.f172955b.onComplete();
                } else {
                    this.f172955b.onError(thM150437b);
                }
            }
        }

        /* JADX INFO: renamed from: c */
        void m149951c(SwitchMapInnerObserver switchMapInnerObserver, Throwable th) {
            if (!AbstractC0565k.m3758a(this.f172959g, switchMapInnerObserver, null) || !this.f172958f.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (this.f172957d) {
                if (this.f172960h) {
                    this.f172955b.onError(this.f172958f.m150437b());
                    return;
                }
                return;
            }
            dispose();
            Throwable thM150437b = this.f172958f.m150437b();
            if (thM150437b != ExceptionHelper.f175049a) {
                this.f172955b.onError(thM150437b);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f172959g.get() == f172954j;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f172961i.cancel();
            m149949a();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f172961i, subscription)) {
                this.f172961i = subscription;
                this.f172955b.mo149358a(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f172960h = true;
            if (this.f172959g.get() == null) {
                Throwable thM150437b = this.f172958f.m150437b();
                if (thM150437b == null) {
                    this.f172955b.onComplete();
                } else {
                    this.f172955b.onError(thM150437b);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (!this.f172958f.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (this.f172957d) {
                onComplete();
                return;
            }
            m149949a();
            Throwable thM150437b = this.f172958f.m150437b();
            if (thM150437b != ExceptionHelper.f175049a) {
                this.f172955b.onError(thM150437b);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            SwitchMapInnerObserver switchMapInnerObserver;
            try {
                CompletableSource completableSource = (CompletableSource) ObjectHelper.m149532d(this.f172956c.apply(obj), "The mapper returned a null CompletableSource");
                SwitchMapInnerObserver switchMapInnerObserver2 = new SwitchMapInnerObserver(this);
                do {
                    switchMapInnerObserver = (SwitchMapInnerObserver) this.f172959g.get();
                    if (switchMapInnerObserver == f172954j) {
                        return;
                    }
                } while (!AbstractC0565k.m3758a(this.f172959g, switchMapInnerObserver, switchMapInnerObserver2));
                if (switchMapInnerObserver != null) {
                    switchMapInnerObserver.m149952b();
                }
                completableSource.mo149356b(switchMapInnerObserver2);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f172961i.cancel();
                onError(th);
            }
        }
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    protected void mo149357c(CompletableObserver completableObserver) {
        this.f172951b.m149379v(new SwitchMapCompletableObserver(completableObserver, this.f172952c, this.f172953d));
    }
}
