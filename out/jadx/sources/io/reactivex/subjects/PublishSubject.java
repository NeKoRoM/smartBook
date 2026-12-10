package io.reactivex.subjects;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class PublishSubject<T> extends Subject<T> {

    /* JADX INFO: renamed from: d */
    static final PublishDisposable[] f175295d = new PublishDisposable[0];

    /* JADX INFO: renamed from: f */
    static final PublishDisposable[] f175296f = new PublishDisposable[0];

    /* JADX INFO: renamed from: b */
    final AtomicReference f175297b = new AtomicReference(f175296f);

    /* JADX INFO: renamed from: c */
    Throwable f175298c;

    /* JADX INFO: loaded from: classes6.dex */
    static final class PublishDisposable<T> extends AtomicBoolean implements Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f175299b;

        /* JADX INFO: renamed from: c */
        final PublishSubject f175300c;

        PublishDisposable(Observer observer, PublishSubject publishSubject) {
            this.f175299b = observer;
            this.f175300c = publishSubject;
        }

        /* JADX INFO: renamed from: a */
        public void m150613a() {
            if (get()) {
                return;
            }
            this.f175299b.onComplete();
        }

        /* JADX INFO: renamed from: b */
        public void m150614b(Throwable th) {
            if (get()) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f175299b.onError(th);
            }
        }

        /* JADX INFO: renamed from: c */
        public void m150615c(Object obj) {
            if (get()) {
                return;
            }
            this.f175299b.onNext(obj);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return get();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (compareAndSet(false, true)) {
                this.f175300c.m150612I(this);
            }
        }
    }

    PublishSubject() {
    }

    /* JADX INFO: renamed from: H */
    public static PublishSubject m150610H() {
        return new PublishSubject();
    }

    /* JADX INFO: renamed from: G */
    boolean m150611G(PublishDisposable publishDisposable) {
        PublishDisposable[] publishDisposableArr;
        PublishDisposable[] publishDisposableArr2;
        do {
            publishDisposableArr = (PublishDisposable[]) this.f175297b.get();
            if (publishDisposableArr == f175295d) {
                return false;
            }
            int length = publishDisposableArr.length;
            publishDisposableArr2 = new PublishDisposable[length + 1];
            System.arraycopy(publishDisposableArr, 0, publishDisposableArr2, 0, length);
            publishDisposableArr2[length] = publishDisposable;
        } while (!AbstractC0565k.m3758a(this.f175297b, publishDisposableArr, publishDisposableArr2));
        return true;
    }

    /* JADX INFO: renamed from: I */
    void m150612I(PublishDisposable publishDisposable) {
        PublishDisposable[] publishDisposableArr;
        PublishDisposable[] publishDisposableArr2;
        do {
            publishDisposableArr = (PublishDisposable[]) this.f175297b.get();
            if (publishDisposableArr == f175295d || publishDisposableArr == f175296f) {
                return;
            }
            int length = publishDisposableArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    i3 = -1;
                    break;
                } else if (publishDisposableArr[i3] == publishDisposable) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 < 0) {
                return;
            }
            if (length == 1) {
                publishDisposableArr2 = f175296f;
            } else {
                PublishDisposable[] publishDisposableArr3 = new PublishDisposable[length - 1];
                System.arraycopy(publishDisposableArr, 0, publishDisposableArr3, 0, i3);
                System.arraycopy(publishDisposableArr, i3 + 1, publishDisposableArr3, i3, (length - i3) - 1);
                publishDisposableArr2 = publishDisposableArr3;
            }
        } while (!AbstractC0565k.m3758a(this.f175297b, publishDisposableArr, publishDisposableArr2));
    }

    @Override // io.reactivex.Observer
    /* JADX INFO: renamed from: a */
    public void mo104236a(Disposable disposable) {
        if (this.f175297b.get() == f175295d) {
            disposable.dispose();
        }
    }

    @Override // io.reactivex.Observer
    public void onComplete() {
        Object obj = this.f175297b.get();
        Object obj2 = f175295d;
        if (obj == obj2) {
            return;
        }
        for (PublishDisposable publishDisposable : (PublishDisposable[]) this.f175297b.getAndSet(obj2)) {
            publishDisposable.m150613a();
        }
    }

    @Override // io.reactivex.Observer
    public void onError(Throwable th) {
        ObjectHelper.m149532d(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        Object obj = this.f175297b.get();
        Object obj2 = f175295d;
        if (obj == obj2) {
            RxJavaPlugins.m150538s(th);
            return;
        }
        this.f175298c = th;
        for (PublishDisposable publishDisposable : (PublishDisposable[]) this.f175297b.getAndSet(obj2)) {
            publishDisposable.m150614b(th);
        }
    }

    @Override // io.reactivex.Observer
    public void onNext(Object obj) {
        ObjectHelper.m149532d(obj, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        for (PublishDisposable publishDisposable : (PublishDisposable[]) this.f175297b.get()) {
            publishDisposable.m150615c(obj);
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        PublishDisposable publishDisposable = new PublishDisposable(observer, this);
        observer.mo104236a(publishDisposable);
        if (m150611G(publishDisposable)) {
            if (publishDisposable.mo149435d()) {
                m150612I(publishDisposable);
            }
        } else {
            Throwable th = this.f175298c;
            if (th != null) {
                observer.onError(th);
            } else {
                observer.onComplete();
            }
        }
    }
}
