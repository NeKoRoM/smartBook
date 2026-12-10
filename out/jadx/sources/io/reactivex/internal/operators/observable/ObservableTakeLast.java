package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes2.dex */
public final class ObservableTakeLast<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final int f174101c;

    /* JADX INFO: loaded from: classes12.dex */
    static final class TakeLastObserver<T> extends ArrayDeque<T> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f174102b;

        /* JADX INFO: renamed from: c */
        final int f174103c;

        /* JADX INFO: renamed from: d */
        Disposable f174104d;

        /* JADX INFO: renamed from: f */
        volatile boolean f174105f;

        TakeLastObserver(Observer observer, int i3) {
            this.f174102b = observer;
            this.f174103c = i3;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f174104d, disposable)) {
                this.f174104d = disposable;
                this.f174102b.mo104236a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f174105f;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (this.f174105f) {
                return;
            }
            this.f174105f = true;
            this.f174104d.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            Observer observer = this.f174102b;
            while (!this.f174105f) {
                T tPoll = poll();
                if (tPoll == null) {
                    if (this.f174105f) {
                        return;
                    }
                    observer.onComplete();
                    return;
                }
                observer.onNext(tPoll);
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f174102b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f174103c == size()) {
                poll();
            }
            offer(obj);
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new TakeLastObserver(observer, this.f174101c));
    }
}
