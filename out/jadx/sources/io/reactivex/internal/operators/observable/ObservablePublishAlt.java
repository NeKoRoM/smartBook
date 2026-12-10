package io.reactivex.internal.operators.observable;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.ResettableConnectable;
import io.reactivex.internal.fuseable.HasUpstreamObservableSource;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observables.ConnectableObservable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
public final class ObservablePublishAlt<T> extends ConnectableObservable<T> implements HasUpstreamObservableSource<T>, ResettableConnectable {

    /* JADX INFO: renamed from: b */
    final ObservableSource f173806b;

    /* JADX INFO: renamed from: c */
    final AtomicReference f173807c;

    static final class InnerDisposable<T> extends AtomicReference<PublishConnection<T>> implements Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173808b;

        InnerDisposable(Observer observer, PublishConnection publishConnection) {
            this.f173808b = observer;
            lazySet(publishConnection);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return get() == null;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            PublishConnection<T> andSet = getAndSet(null);
            if (andSet != null) {
                andSet.m150133c(this);
            }
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class PublishConnection<T> extends AtomicReference<InnerDisposable<T>[]> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: g */
        static final InnerDisposable[] f173809g = new InnerDisposable[0];

        /* JADX INFO: renamed from: h */
        static final InnerDisposable[] f173810h = new InnerDisposable[0];

        /* JADX INFO: renamed from: c */
        final AtomicReference f173812c;

        /* JADX INFO: renamed from: f */
        Throwable f173814f;

        /* JADX INFO: renamed from: b */
        final AtomicBoolean f173811b = new AtomicBoolean();

        /* JADX INFO: renamed from: d */
        final AtomicReference f173813d = new AtomicReference();

        PublishConnection(AtomicReference atomicReference) {
            this.f173812c = atomicReference;
            lazySet(f173809g);
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            DisposableHelper.m149492i(this.f173813d, disposable);
        }

        /* JADX INFO: renamed from: b */
        public boolean m150132b(InnerDisposable innerDisposable) {
            InnerDisposable<T>[] innerDisposableArr;
            InnerDisposable[] innerDisposableArr2;
            do {
                innerDisposableArr = get();
                if (innerDisposableArr == f173810h) {
                    return false;
                }
                int length = innerDisposableArr.length;
                innerDisposableArr2 = new InnerDisposable[length + 1];
                System.arraycopy(innerDisposableArr, 0, innerDisposableArr2, 0, length);
                innerDisposableArr2[length] = innerDisposable;
            } while (!compareAndSet(innerDisposableArr, innerDisposableArr2));
            return true;
        }

        /* JADX INFO: renamed from: c */
        public void m150133c(InnerDisposable innerDisposable) {
            InnerDisposable<T>[] innerDisposableArr;
            InnerDisposable[] innerDisposableArr2;
            do {
                innerDisposableArr = get();
                int length = innerDisposableArr.length;
                if (length == 0) {
                    return;
                }
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        i3 = -1;
                        break;
                    } else if (innerDisposableArr[i3] == innerDisposable) {
                        break;
                    } else {
                        i3++;
                    }
                }
                if (i3 < 0) {
                    return;
                }
                innerDisposableArr2 = f173809g;
                if (length != 1) {
                    innerDisposableArr2 = new InnerDisposable[length - 1];
                    System.arraycopy(innerDisposableArr, 0, innerDisposableArr2, 0, i3);
                    System.arraycopy(innerDisposableArr, i3 + 1, innerDisposableArr2, i3, (length - i3) - 1);
                }
            } while (!compareAndSet(innerDisposableArr, innerDisposableArr2));
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return get() == f173810h;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            getAndSet(f173810h);
            AbstractC0565k.m3758a(this.f173812c, this, null);
            DisposableHelper.m149487a(this.f173813d);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f173813d.lazySet(DisposableHelper.DISPOSED);
            for (InnerDisposable<T> innerDisposable : getAndSet(f173810h)) {
                innerDisposable.f173808b.onComplete();
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f173814f = th;
            this.f173813d.lazySet(DisposableHelper.DISPOSED);
            for (InnerDisposable<T> innerDisposable : getAndSet(f173810h)) {
                innerDisposable.f173808b.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            for (InnerDisposable<T> innerDisposable : get()) {
                innerDisposable.f173808b.onNext(obj);
            }
        }
    }

    @Override // io.reactivex.observables.ConnectableObservable
    /* JADX INFO: renamed from: G */
    public void mo150128G(Consumer consumer) {
        PublishConnection publishConnection;
        while (true) {
            publishConnection = (PublishConnection) this.f173807c.get();
            if (publishConnection != null && !publishConnection.mo149435d()) {
                break;
            }
            PublishConnection publishConnection2 = new PublishConnection(this.f173807c);
            if (AbstractC0565k.m3758a(this.f173807c, publishConnection, publishConnection2)) {
                publishConnection = publishConnection2;
                break;
            }
        }
        boolean z2 = false;
        if (!publishConnection.f173811b.get() && publishConnection.f173811b.compareAndSet(false, true)) {
            z2 = true;
        }
        try {
            consumer.accept(publishConnection);
            if (z2) {
                this.f173806b.mo149407b(publishConnection);
            }
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            throw ExceptionHelper.m150459e(th);
        }
    }

    @Override // io.reactivex.internal.disposables.ResettableConnectable
    /* JADX INFO: renamed from: c */
    public void mo149504c(Disposable disposable) {
        AbstractC0565k.m3758a(this.f173807c, (PublishConnection) disposable, null);
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        PublishConnection publishConnection;
        while (true) {
            publishConnection = (PublishConnection) this.f173807c.get();
            if (publishConnection != null) {
                break;
            }
            PublishConnection publishConnection2 = new PublishConnection(this.f173807c);
            if (AbstractC0565k.m3758a(this.f173807c, publishConnection, publishConnection2)) {
                publishConnection = publishConnection2;
                break;
            }
        }
        InnerDisposable innerDisposable = new InnerDisposable(observer, publishConnection);
        observer.mo104236a(innerDisposable);
        if (publishConnection.m150132b(innerDisposable)) {
            if (innerDisposable.mo149435d()) {
                publishConnection.m150133c(innerDisposable);
            }
        } else {
            Throwable th = publishConnection.f173814f;
            if (th != null) {
                observer.onError(th);
            } else {
                observer.onComplete();
            }
        }
    }
}
