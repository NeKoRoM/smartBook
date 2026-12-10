package io.reactivex.internal.operators.observable;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.HasUpstreamObservableSource;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observables.ConnectableObservable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class ObservablePublish<T> extends ConnectableObservable<T> implements HasUpstreamObservableSource<T>, ObservablePublishClassic<T> {

    /* JADX INFO: renamed from: b */
    final ObservableSource f173795b;

    /* JADX INFO: renamed from: c */
    final AtomicReference f173796c;

    /* JADX INFO: renamed from: d */
    final ObservableSource f173797d;

    /* JADX INFO: loaded from: classes14.dex */
    static final class InnerDisposable<T> extends AtomicReference<Object> implements Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173798b;

        InnerDisposable(Observer observer) {
            this.f173798b = observer;
        }

        /* JADX INFO: renamed from: a */
        void m150129a(PublishObserver publishObserver) {
            if (compareAndSet(null, publishObserver)) {
                return;
            }
            publishObserver.m150131c(this);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return get() == this;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            Object andSet = getAndSet(this);
            if (andSet == null || andSet == this) {
                return;
            }
            ((PublishObserver) andSet).m150131c(this);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class PublishObserver<T> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: g */
        static final InnerDisposable[] f173799g = new InnerDisposable[0];

        /* JADX INFO: renamed from: h */
        static final InnerDisposable[] f173800h = new InnerDisposable[0];

        /* JADX INFO: renamed from: b */
        final AtomicReference f173801b;

        /* JADX INFO: renamed from: f */
        final AtomicReference f173804f = new AtomicReference();

        /* JADX INFO: renamed from: c */
        final AtomicReference f173802c = new AtomicReference(f173799g);

        /* JADX INFO: renamed from: d */
        final AtomicBoolean f173803d = new AtomicBoolean();

        PublishObserver(AtomicReference atomicReference) {
            this.f173801b = atomicReference;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            DisposableHelper.m149492i(this.f173804f, disposable);
        }

        /* JADX INFO: renamed from: b */
        boolean m150130b(InnerDisposable innerDisposable) {
            InnerDisposable[] innerDisposableArr;
            InnerDisposable[] innerDisposableArr2;
            do {
                innerDisposableArr = (InnerDisposable[]) this.f173802c.get();
                if (innerDisposableArr == f173800h) {
                    return false;
                }
                int length = innerDisposableArr.length;
                innerDisposableArr2 = new InnerDisposable[length + 1];
                System.arraycopy(innerDisposableArr, 0, innerDisposableArr2, 0, length);
                innerDisposableArr2[length] = innerDisposable;
            } while (!AbstractC0565k.m3758a(this.f173802c, innerDisposableArr, innerDisposableArr2));
            return true;
        }

        /* JADX INFO: renamed from: c */
        void m150131c(InnerDisposable innerDisposable) {
            InnerDisposable[] innerDisposableArr;
            InnerDisposable[] innerDisposableArr2;
            do {
                innerDisposableArr = (InnerDisposable[]) this.f173802c.get();
                int length = innerDisposableArr.length;
                if (length == 0) {
                    return;
                }
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        i3 = -1;
                        break;
                    } else if (innerDisposableArr[i3].equals(innerDisposable)) {
                        break;
                    } else {
                        i3++;
                    }
                }
                if (i3 < 0) {
                    return;
                }
                if (length == 1) {
                    innerDisposableArr2 = f173799g;
                } else {
                    InnerDisposable[] innerDisposableArr3 = new InnerDisposable[length - 1];
                    System.arraycopy(innerDisposableArr, 0, innerDisposableArr3, 0, i3);
                    System.arraycopy(innerDisposableArr, i3 + 1, innerDisposableArr3, i3, (length - i3) - 1);
                    innerDisposableArr2 = innerDisposableArr3;
                }
            } while (!AbstractC0565k.m3758a(this.f173802c, innerDisposableArr, innerDisposableArr2));
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173802c.get() == f173800h;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            AtomicReference atomicReference = this.f173802c;
            InnerDisposable[] innerDisposableArr = f173800h;
            if (((InnerDisposable[]) atomicReference.getAndSet(innerDisposableArr)) != innerDisposableArr) {
                AbstractC0565k.m3758a(this.f173801b, this, null);
                DisposableHelper.m149487a(this.f173804f);
            }
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            AbstractC0565k.m3758a(this.f173801b, this, null);
            for (InnerDisposable innerDisposable : (InnerDisposable[]) this.f173802c.getAndSet(f173800h)) {
                innerDisposable.f173798b.onComplete();
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            AbstractC0565k.m3758a(this.f173801b, this, null);
            InnerDisposable[] innerDisposableArr = (InnerDisposable[]) this.f173802c.getAndSet(f173800h);
            if (innerDisposableArr.length == 0) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            for (InnerDisposable innerDisposable : innerDisposableArr) {
                innerDisposable.f173798b.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            for (InnerDisposable innerDisposable : (InnerDisposable[]) this.f173802c.get()) {
                innerDisposable.f173798b.onNext(obj);
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static final class PublishSource<T> implements ObservableSource<T> {

        /* JADX INFO: renamed from: b */
        private final AtomicReference f173805b;

        PublishSource(AtomicReference atomicReference) {
            this.f173805b = atomicReference;
        }

        @Override // io.reactivex.ObservableSource
        /* JADX INFO: renamed from: b */
        public void mo149407b(Observer observer) {
            InnerDisposable innerDisposable = new InnerDisposable(observer);
            observer.mo104236a(innerDisposable);
            while (true) {
                PublishObserver publishObserver = (PublishObserver) this.f173805b.get();
                if (publishObserver == null || publishObserver.mo149435d()) {
                    PublishObserver publishObserver2 = new PublishObserver(this.f173805b);
                    if (AbstractC0565k.m3758a(this.f173805b, publishObserver, publishObserver2)) {
                        publishObserver = publishObserver2;
                    } else {
                        continue;
                    }
                }
                if (publishObserver.m150130b(innerDisposable)) {
                    innerDisposable.m150129a(publishObserver);
                    return;
                }
            }
        }
    }

    private ObservablePublish(ObservableSource observableSource, ObservableSource observableSource2, AtomicReference atomicReference) {
        this.f173797d = observableSource;
        this.f173795b = observableSource2;
        this.f173796c = atomicReference;
    }

    /* JADX INFO: renamed from: H */
    public static ConnectableObservable m150127H(ObservableSource observableSource) {
        AtomicReference atomicReference = new AtomicReference();
        return RxJavaPlugins.m150536q(new ObservablePublish(new PublishSource(atomicReference), observableSource, atomicReference));
    }

    @Override // io.reactivex.observables.ConnectableObservable
    /* JADX INFO: renamed from: G */
    public void mo150128G(Consumer consumer) {
        PublishObserver publishObserver;
        while (true) {
            publishObserver = (PublishObserver) this.f173796c.get();
            if (publishObserver != null && !publishObserver.mo149435d()) {
                break;
            }
            PublishObserver publishObserver2 = new PublishObserver(this.f173796c);
            if (AbstractC0565k.m3758a(this.f173796c, publishObserver, publishObserver2)) {
                publishObserver = publishObserver2;
                break;
            }
        }
        boolean z2 = false;
        if (!publishObserver.f173803d.get() && publishObserver.f173803d.compareAndSet(false, true)) {
            z2 = true;
        }
        try {
            consumer.accept(publishObserver);
            if (z2) {
                this.f173795b.mo149407b(publishObserver);
            }
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            throw ExceptionHelper.m150459e(th);
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        this.f173797d.mo149407b(observer);
    }
}
