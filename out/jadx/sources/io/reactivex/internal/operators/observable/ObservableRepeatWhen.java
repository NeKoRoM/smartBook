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
public final class ObservableRepeatWhen<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final Function f173874c;

    /* JADX INFO: loaded from: classes3.dex */
    static final class RepeatWhenObserver<T> extends AtomicInteger implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173875b;

        /* JADX INFO: renamed from: f */
        final Subject f173878f;

        /* JADX INFO: renamed from: i */
        final ObservableSource f173881i;

        /* JADX INFO: renamed from: j */
        volatile boolean f173882j;

        /* JADX INFO: renamed from: c */
        final AtomicInteger f173876c = new AtomicInteger();

        /* JADX INFO: renamed from: d */
        final AtomicThrowable f173877d = new AtomicThrowable();

        /* JADX INFO: renamed from: g */
        final InnerRepeatObserver f173879g = new InnerRepeatObserver();

        /* JADX INFO: renamed from: h */
        final AtomicReference f173880h = new AtomicReference();

        /* JADX INFO: loaded from: classes4.dex */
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
                RepeatWhenObserver.this.m150144b();
            }

            @Override // io.reactivex.Observer
            public void onError(Throwable th) {
                RepeatWhenObserver.this.m150145c(th);
            }

            @Override // io.reactivex.Observer
            public void onNext(Object obj) {
                RepeatWhenObserver.this.m150146e();
            }
        }

        RepeatWhenObserver(Observer observer, Subject subject, ObservableSource observableSource) {
            this.f173875b = observer;
            this.f173878f = subject;
            this.f173881i = observableSource;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            DisposableHelper.m149492i(this.f173880h, disposable);
        }

        /* JADX INFO: renamed from: b */
        void m150144b() {
            DisposableHelper.m149487a(this.f173880h);
            HalfSerializer.m150460a(this.f173875b, this, this.f173877d);
        }

        /* JADX INFO: renamed from: c */
        void m150145c(Throwable th) {
            DisposableHelper.m149487a(this.f173880h);
            HalfSerializer.m150462c(this.f173875b, th, this, this.f173877d);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return DisposableHelper.m149488b((Disposable) this.f173880h.get());
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.m149487a(this.f173880h);
            DisposableHelper.m149487a(this.f173879g);
        }

        /* JADX INFO: renamed from: e */
        void m150146e() {
            m150147f();
        }

        /* JADX INFO: renamed from: f */
        void m150147f() {
            if (this.f173876c.getAndIncrement() == 0) {
                while (!mo149435d()) {
                    if (!this.f173882j) {
                        this.f173882j = true;
                        this.f173881i.mo149407b(this);
                    }
                    if (this.f173876c.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            DisposableHelper.m149489c(this.f173880h, null);
            this.f173882j = false;
            this.f173878f.onNext(0);
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            DisposableHelper.m149487a(this.f173879g);
            HalfSerializer.m150462c(this.f173875b, th, this, this.f173877d);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            HalfSerializer.m150464e(this.f173875b, obj, this, this.f173877d);
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        Subject subjectM150630F = PublishSubject.m150610H().m150630F();
        try {
            ObservableSource observableSource = (ObservableSource) ObjectHelper.m149532d(this.f173874c.apply(subjectM150630F), "The handler returned a null ObservableSource");
            RepeatWhenObserver repeatWhenObserver = new RepeatWhenObserver(observer, subjectM150630F, this.f173099b);
            observer.mo104236a(repeatWhenObserver);
            observableSource.mo149407b(repeatWhenObserver.f173879g);
            repeatWhenObserver.m150147f();
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            EmptyDisposable.m149500n(th, observer);
        }
    }
}
