package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.HalfSerializer;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableTakeUntil<T, U> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final ObservableSource f174125c;

    /* JADX INFO: loaded from: classes3.dex */
    static final class TakeUntilMainObserver<T, U> extends AtomicInteger implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f174126b;

        /* JADX INFO: renamed from: c */
        final AtomicReference f174127c = new AtomicReference();

        /* JADX INFO: renamed from: d */
        final OtherObserver f174128d = new OtherObserver();

        /* JADX INFO: renamed from: f */
        final AtomicThrowable f174129f = new AtomicThrowable();

        /* JADX INFO: loaded from: classes4.dex */
        final class OtherObserver extends AtomicReference<Disposable> implements Observer<U> {
            OtherObserver() {
            }

            @Override // io.reactivex.Observer
            /* JADX INFO: renamed from: a */
            public void mo104236a(Disposable disposable) {
                DisposableHelper.m149492i(this, disposable);
            }

            @Override // io.reactivex.Observer
            public void onComplete() {
                TakeUntilMainObserver.this.m150204b();
            }

            @Override // io.reactivex.Observer
            public void onError(Throwable th) {
                TakeUntilMainObserver.this.m150205c(th);
            }

            @Override // io.reactivex.Observer
            public void onNext(Object obj) {
                DisposableHelper.m149487a(this);
                TakeUntilMainObserver.this.m150204b();
            }
        }

        TakeUntilMainObserver(Observer observer) {
            this.f174126b = observer;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            DisposableHelper.m149492i(this.f174127c, disposable);
        }

        /* JADX INFO: renamed from: b */
        void m150204b() {
            DisposableHelper.m149487a(this.f174127c);
            HalfSerializer.m150460a(this.f174126b, this, this.f174129f);
        }

        /* JADX INFO: renamed from: c */
        void m150205c(Throwable th) {
            DisposableHelper.m149487a(this.f174127c);
            HalfSerializer.m150462c(this.f174126b, th, this, this.f174129f);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return DisposableHelper.m149488b((Disposable) this.f174127c.get());
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.m149487a(this.f174127c);
            DisposableHelper.m149487a(this.f174128d);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            DisposableHelper.m149487a(this.f174128d);
            HalfSerializer.m150460a(this.f174126b, this, this.f174129f);
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            DisposableHelper.m149487a(this.f174128d);
            HalfSerializer.m150462c(this.f174126b, th, this, this.f174129f);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            HalfSerializer.m150464e(this.f174126b, obj, this, this.f174129f);
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        TakeUntilMainObserver takeUntilMainObserver = new TakeUntilMainObserver(observer);
        observer.mo104236a(takeUntilMainObserver);
        this.f174125c.mo149407b(takeUntilMainObserver.f174128d);
        this.f173099b.mo149407b(takeUntilMainObserver);
    }
}
