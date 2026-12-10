package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableDoOnEach<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final Consumer f173444c;

    /* JADX INFO: renamed from: d */
    final Consumer f173445d;

    /* JADX INFO: renamed from: f */
    final Action f173446f;

    /* JADX INFO: renamed from: g */
    final Action f173447g;

    /* JADX INFO: loaded from: classes6.dex */
    static final class DoOnEachObserver<T> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173448b;

        /* JADX INFO: renamed from: c */
        final Consumer f173449c;

        /* JADX INFO: renamed from: d */
        final Consumer f173450d;

        /* JADX INFO: renamed from: f */
        final Action f173451f;

        /* JADX INFO: renamed from: g */
        final Action f173452g;

        /* JADX INFO: renamed from: h */
        Disposable f173453h;

        /* JADX INFO: renamed from: i */
        boolean f173454i;

        DoOnEachObserver(Observer observer, Consumer consumer, Consumer consumer2, Action action, Action action2) {
            this.f173448b = observer;
            this.f173449c = consumer;
            this.f173450d = consumer2;
            this.f173451f = action;
            this.f173452g = action2;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173453h, disposable)) {
                this.f173453h = disposable;
                this.f173448b.mo104236a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173453h.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173453h.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f173454i) {
                return;
            }
            try {
                this.f173451f.run();
                this.f173454i = true;
                this.f173448b.onComplete();
                try {
                    this.f173452g.run();
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    RxJavaPlugins.m150538s(th);
                }
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                onError(th2);
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f173454i) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f173454i = true;
            try {
                this.f173450d.accept(th);
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                th = new CompositeException(th, th2);
            }
            this.f173448b.onError(th);
            try {
                this.f173452g.run();
            } catch (Throwable th3) {
                Exceptions.m149474b(th3);
                RxJavaPlugins.m150538s(th3);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f173454i) {
                return;
            }
            try {
                this.f173449c.accept(obj);
                this.f173448b.onNext(obj);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f173453h.dispose();
                onError(th);
            }
        }
    }

    public ObservableDoOnEach(ObservableSource observableSource, Consumer consumer, Consumer consumer2, Action action, Action action2) {
        super(observableSource);
        this.f173444c = consumer;
        this.f173445d = consumer2;
        this.f173446f = action;
        this.f173447g = action2;
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new DoOnEachObserver(observer, this.f173444c, this.f173445d, this.f173446f, this.f173447g));
    }
}
