package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableSkipLast<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final int f174032c;

    /* JADX INFO: loaded from: classes13.dex */
    static final class SkipLastObserver<T> extends ArrayDeque<T> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f174033b;

        /* JADX INFO: renamed from: c */
        final int f174034c;

        /* JADX INFO: renamed from: d */
        Disposable f174035d;

        SkipLastObserver(Observer observer, int i3) {
            super(i3);
            this.f174033b = observer;
            this.f174034c = i3;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f174035d, disposable)) {
                this.f174035d = disposable;
                this.f174033b.mo104236a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f174035d.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f174035d.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f174033b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f174033b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f174034c == size()) {
                this.f174033b.onNext(poll());
            }
            offer(obj);
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new SkipLastObserver(observer, this.f174032c));
    }
}
