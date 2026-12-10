package io.reactivex.internal.operators.observable;

import io.reactivex.Emitter;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes14.dex */
public final class ObservableGenerate<T, S> extends Observable<T> {

    /* JADX INFO: renamed from: b */
    final Callable f173584b;

    /* JADX INFO: renamed from: c */
    final BiFunction f173585c;

    /* JADX INFO: renamed from: d */
    final Consumer f173586d;

    /* JADX INFO: loaded from: classes3.dex */
    static final class GeneratorDisposable<T, S> implements Emitter<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173587b;

        /* JADX INFO: renamed from: c */
        final BiFunction f173588c;

        /* JADX INFO: renamed from: d */
        final Consumer f173589d;

        /* JADX INFO: renamed from: f */
        Object f173590f;

        /* JADX INFO: renamed from: g */
        volatile boolean f173591g;

        /* JADX INFO: renamed from: h */
        boolean f173592h;

        /* JADX INFO: renamed from: i */
        boolean f173593i;

        GeneratorDisposable(Observer observer, BiFunction biFunction, Consumer consumer, Object obj) {
            this.f173587b = observer;
            this.f173588c = biFunction;
            this.f173589d = consumer;
            this.f173590f = obj;
        }

        /* JADX INFO: renamed from: a */
        private void m150073a(Object obj) {
            try {
                this.f173589d.accept(obj);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                RxJavaPlugins.m150538s(th);
            }
        }

        /* JADX INFO: renamed from: b */
        public void m150074b(Throwable th) {
            if (this.f173592h) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            this.f173592h = true;
            this.f173587b.onError(th);
        }

        /* JADX INFO: renamed from: c */
        public void m150075c() {
            Object objApply = this.f173590f;
            if (this.f173591g) {
                this.f173590f = null;
                m150073a(objApply);
                return;
            }
            BiFunction biFunction = this.f173588c;
            while (!this.f173591g) {
                this.f173593i = false;
                try {
                    objApply = biFunction.apply(objApply, this);
                    if (this.f173592h) {
                        this.f173591g = true;
                        this.f173590f = null;
                        m150073a(objApply);
                        return;
                    }
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    this.f173590f = null;
                    this.f173591g = true;
                    m150074b(th);
                    m150073a(objApply);
                    return;
                }
            }
            this.f173590f = null;
            m150073a(objApply);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173591g;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173591g = true;
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        try {
            GeneratorDisposable generatorDisposable = new GeneratorDisposable(observer, this.f173585c, this.f173586d, this.f173584b.call());
            observer.mo104236a(generatorDisposable);
            generatorDisposable.m150075c();
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            EmptyDisposable.m149500n(th, observer);
        }
    }
}
