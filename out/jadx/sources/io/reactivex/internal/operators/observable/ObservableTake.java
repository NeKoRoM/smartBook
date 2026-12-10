package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableTake<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final long f174096c;

    /* JADX INFO: loaded from: classes9.dex */
    static final class TakeObserver<T> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f174097b;

        /* JADX INFO: renamed from: c */
        boolean f174098c;

        /* JADX INFO: renamed from: d */
        Disposable f174099d;

        /* JADX INFO: renamed from: f */
        long f174100f;

        TakeObserver(Observer observer, long j3) {
            this.f174097b = observer;
            this.f174100f = j3;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f174099d, disposable)) {
                this.f174099d = disposable;
                if (this.f174100f != 0) {
                    this.f174097b.mo104236a(this);
                    return;
                }
                this.f174098c = true;
                disposable.dispose();
                EmptyDisposable.m149497c(this.f174097b);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f174099d.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f174099d.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f174098c) {
                return;
            }
            this.f174098c = true;
            this.f174099d.dispose();
            this.f174097b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f174098c) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f174098c = true;
            this.f174099d.dispose();
            this.f174097b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f174098c) {
                return;
            }
            long j3 = this.f174100f;
            long j4 = j3 - 1;
            this.f174100f = j4;
            if (j3 > 0) {
                boolean z2 = j4 == 0;
                this.f174097b.onNext(obj);
                if (z2) {
                    onComplete();
                }
            }
        }
    }

    public ObservableTake(ObservableSource observableSource, long j3) {
        super(observableSource);
        this.f174096c = j3;
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new TakeObserver(observer, this.f174096c));
    }
}
