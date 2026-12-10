package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
public final class ObservableElementAt<T> extends AbstractObservableWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final long f173457c;

    /* JADX INFO: renamed from: d */
    final Object f173458d;

    /* JADX INFO: renamed from: f */
    final boolean f173459f;

    /* JADX INFO: loaded from: classes10.dex */
    static final class ElementAtObserver<T> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173460b;

        /* JADX INFO: renamed from: c */
        final long f173461c;

        /* JADX INFO: renamed from: d */
        final Object f173462d;

        /* JADX INFO: renamed from: f */
        final boolean f173463f;

        /* JADX INFO: renamed from: g */
        Disposable f173464g;

        /* JADX INFO: renamed from: h */
        long f173465h;

        /* JADX INFO: renamed from: i */
        boolean f173466i;

        ElementAtObserver(Observer observer, long j3, Object obj, boolean z2) {
            this.f173460b = observer;
            this.f173461c = j3;
            this.f173462d = obj;
            this.f173463f = z2;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173464g, disposable)) {
                this.f173464g = disposable;
                this.f173460b.mo104236a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173464g.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173464g.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.f173466i) {
                return;
            }
            this.f173466i = true;
            Object obj = this.f173462d;
            if (obj == null && this.f173463f) {
                this.f173460b.onError(new NoSuchElementException());
                return;
            }
            if (obj != null) {
                this.f173460b.onNext(obj);
            }
            this.f173460b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.f173466i) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f173466i = true;
                this.f173460b.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            if (this.f173466i) {
                return;
            }
            long j3 = this.f173465h;
            if (j3 != this.f173461c) {
                this.f173465h = j3 + 1;
                return;
            }
            this.f173466i = true;
            this.f173464g.dispose();
            this.f173460b.onNext(obj);
            this.f173460b.onComplete();
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        this.f173099b.mo149407b(new ElementAtObserver(observer, this.f173457c, this.f173458d, this.f173459f));
    }
}
