package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.QueueDisposable;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes4.dex */
public final class ObservableDoFinally<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final Action f173438c;

    /* JADX INFO: loaded from: classes12.dex */
    static final class DoFinallyObserver<T> extends BasicIntQueueDisposable<T> implements Observer<T> {

        /* JADX INFO: renamed from: b */
        final Observer f173439b;

        /* JADX INFO: renamed from: c */
        final Action f173440c;

        /* JADX INFO: renamed from: d */
        Disposable f173441d;

        /* JADX INFO: renamed from: f */
        QueueDisposable f173442f;

        /* JADX INFO: renamed from: g */
        boolean f173443g;

        DoFinallyObserver(Observer observer, Action action) {
            this.f173439b = observer;
            this.f173440c = action;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173441d, disposable)) {
                this.f173441d = disposable;
                if (disposable instanceof QueueDisposable) {
                    this.f173442f = (QueueDisposable) disposable;
                }
                this.f173439b.mo104236a(this);
            }
        }

        /* JADX INFO: renamed from: b */
        void m150042b() {
            if (compareAndSet(0, 1)) {
                try {
                    this.f173440c.run();
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    RxJavaPlugins.m150538s(th);
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.f173442f.clear();
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173441d.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173441d.dispose();
            m150042b();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.f173442f.isEmpty();
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* JADX INFO: renamed from: j */
        public int mo149502j(int i3) {
            QueueDisposable queueDisposable = this.f173442f;
            if (queueDisposable == null || (i3 & 4) != 0) {
                return 0;
            }
            int iMo149502j = queueDisposable.mo149502j(i3);
            if (iMo149502j != 0) {
                this.f173443g = iMo149502j == 1;
            }
            return iMo149502j;
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f173439b.onComplete();
            m150042b();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f173439b.onError(th);
            m150042b();
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f173439b.onNext(obj);
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
            Object objPoll = this.f173442f.poll();
            if (objPoll == null && this.f173443g) {
                m150042b();
            }
            return objPoll;
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new DoFinallyObserver(observer, this.f173438c));
    }
}
