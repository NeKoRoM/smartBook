package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class ObservableSubscribeOn<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final Scheduler f174067c;

    /* JADX INFO: loaded from: classes7.dex */
    static final class SubscribeOnObserver<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f174068b;

        /* JADX INFO: renamed from: c */
        final AtomicReference f174069c = new AtomicReference();

        SubscribeOnObserver(Observer observer) {
            this.f174068b = observer;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            DisposableHelper.m149492i(this.f174069c, disposable);
        }

        /* JADX INFO: renamed from: b */
        void m150197b(Disposable disposable) {
            DisposableHelper.m149492i(this, disposable);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return DisposableHelper.m149488b(get());
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.m149487a(this.f174069c);
            DisposableHelper.m149487a(this);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f174068b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f174068b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f174068b.onNext(obj);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    final class SubscribeTask implements Runnable {

        /* JADX INFO: renamed from: b */
        private final SubscribeOnObserver f174070b;

        SubscribeTask(SubscribeOnObserver subscribeOnObserver) {
            this.f174070b = subscribeOnObserver;
        }

        @Override // java.lang.Runnable
        public void run() {
            ObservableSubscribeOn.this.f173099b.mo149407b(this.f174070b);
        }
    }

    public ObservableSubscribeOn(ObservableSource observableSource, Scheduler scheduler) {
        super(observableSource);
        this.f174067c = scheduler;
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        SubscribeOnObserver subscribeOnObserver = new SubscribeOnObserver(observer);
        observer.mo104236a(subscribeOnObserver);
        subscribeOnObserver.m150197b(this.f174067c.mo149432f(new SubscribeTask(subscribeOnObserver)));
    }
}
