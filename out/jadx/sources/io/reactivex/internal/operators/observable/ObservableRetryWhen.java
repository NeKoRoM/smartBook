package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.HalfSerializer;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.subjects.Subject;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
public final class ObservableRetryWhen<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final Function f173933c;

    /* JADX INFO: loaded from: classes13.dex */
    static final class RepeatWhenObserver<T> extends AtomicInteger implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173934b;

        /* JADX INFO: renamed from: f */
        final Subject f173937f;

        /* JADX INFO: renamed from: i */
        final ObservableSource f173940i;

        /* JADX INFO: renamed from: j */
        volatile boolean f173941j;

        /* JADX INFO: renamed from: c */
        final AtomicInteger f173935c = new AtomicInteger();

        /* JADX INFO: renamed from: d */
        final AtomicThrowable f173936d = new AtomicThrowable();

        /* JADX INFO: renamed from: g */
        final InnerRepeatObserver f173938g = new InnerRepeatObserver();

        /* JADX INFO: renamed from: h */
        final AtomicReference f173939h = new AtomicReference();

        /* JADX INFO: loaded from: classes.dex */
        final class InnerRepeatObserver extends AtomicReference<Disposable> implements Observer<Object> {
            InnerRepeatObserver() {
            }

            @Override // io.reactivex.Observer
            /* JADX INFO: renamed from: a */
            public void mo104236a(Disposable disposable) {
                DisposableHelper.m149492i(this, disposable);
            }

            @Override // io.reactivex.Observer
            public void onComplete() {
                RepeatWhenObserver.this.m150174b();
            }

            @Override // io.reactivex.Observer
            public void onError(Throwable th) {
                RepeatWhenObserver.this.m150175c(th);
            }

            @Override // io.reactivex.Observer
            public void onNext(Object obj) {
                RepeatWhenObserver.this.m150176e();
            }
        }

        RepeatWhenObserver(Observer observer, Subject subject, ObservableSource observableSource) {
            this.f173934b = observer;
            this.f173937f = subject;
            this.f173940i = observableSource;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            DisposableHelper.m149489c(this.f173939h, disposable);
        }

        /* JADX INFO: renamed from: b */
        void m150174b() {
            DisposableHelper.m149487a(this.f173939h);
            HalfSerializer.m150460a(this.f173934b, this, this.f173936d);
        }

        /* JADX INFO: renamed from: c */
        void m150175c(Throwable th) {
            DisposableHelper.m149487a(this.f173939h);
            HalfSerializer.m150462c(this.f173934b, th, this, this.f173936d);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return DisposableHelper.m149488b((Disposable) this.f173939h.get());
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.m149487a(this.f173939h);
            DisposableHelper.m149487a(this.f173938g);
        }

        /* JADX INFO: renamed from: e */
        void m150176e() {
            m150177f();
        }

        /* JADX INFO: renamed from: f */
        void m150177f() {
            if (this.f173935c.getAndIncrement() == 0) {
                while (!mo149435d()) {
                    if (!this.f173941j) {
                        this.f173941j = true;
                        this.f173940i.mo149407b(this);
                    }
                    if (this.f173935c.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            DisposableHelper.m149487a(this.f173938g);
            HalfSerializer.m150460a(this.f173934b, this, this.f173936d);
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            DisposableHelper.m149489c(this.f173939h, null);
            this.f173941j = false;
            this.f173937f.onNext(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            HalfSerializer.m150464e(this.f173934b, obj, this, this.f173936d);
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        Subject subjectM150630F = PublishSubject.m150610H().m150630F();
        try {
            ObservableSource observableSource = (ObservableSource) ObjectHelper.m149532d(this.f173933c.apply(subjectM150630F), "The handler returned a null ObservableSource");
            RepeatWhenObserver repeatWhenObserver = new RepeatWhenObserver(observer, subjectM150630F, this.f173099b);
            observer.mo104236a(repeatWhenObserver);
            observableSource.mo149407b(repeatWhenObserver.f173938g);
            repeatWhenObserver.m150177f();
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            EmptyDisposable.m149500n(th, observer);
        }
    }
}
