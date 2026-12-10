package io.reactivex.subjects;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.AppendOnlyLinkedArrayList;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes11.dex */
public final class BehaviorSubject<T> extends Subject<T> {

    /* JADX INFO: renamed from: i */
    private static final Object[] f175265i = new Object[0];

    /* JADX INFO: renamed from: j */
    static final BehaviorDisposable[] f175266j = new BehaviorDisposable[0];

    /* JADX INFO: renamed from: k */
    static final BehaviorDisposable[] f175267k = new BehaviorDisposable[0];

    /* JADX INFO: renamed from: b */
    final AtomicReference f175268b;

    /* JADX INFO: renamed from: c */
    final AtomicReference f175269c;

    /* JADX INFO: renamed from: d */
    final Lock f175270d;

    /* JADX INFO: renamed from: f */
    final Lock f175271f;

    /* JADX INFO: renamed from: g */
    final AtomicReference f175272g;

    /* JADX INFO: renamed from: h */
    long f175273h;

    /* JADX INFO: loaded from: classes5.dex */
    static final class BehaviorDisposable<T> implements Disposable, AppendOnlyLinkedArrayList.NonThrowingPredicate<Object> {

        /* JADX INFO: renamed from: b */
        final Observer f175274b;

        /* JADX INFO: renamed from: c */
        final BehaviorSubject f175275c;

        /* JADX INFO: renamed from: d */
        boolean f175276d;

        /* JADX INFO: renamed from: f */
        boolean f175277f;

        /* JADX INFO: renamed from: g */
        AppendOnlyLinkedArrayList f175278g;

        /* JADX INFO: renamed from: h */
        boolean f175279h;

        /* JADX INFO: renamed from: i */
        volatile boolean f175280i;

        /* JADX INFO: renamed from: j */
        long f175281j;

        BehaviorDisposable(Observer observer, BehaviorSubject behaviorSubject) {
            this.f175274b = observer;
            this.f175275c = behaviorSubject;
        }

        /* JADX INFO: renamed from: a */
        void m150603a() {
            if (this.f175280i) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.f175280i) {
                        return;
                    }
                    if (this.f175276d) {
                        return;
                    }
                    BehaviorSubject behaviorSubject = this.f175275c;
                    Lock lock = behaviorSubject.f175270d;
                    lock.lock();
                    this.f175281j = behaviorSubject.f175273h;
                    Object obj = behaviorSubject.f175268b.get();
                    lock.unlock();
                    this.f175277f = obj != null;
                    this.f175276d = true;
                    if (obj == null || test(obj)) {
                        return;
                    }
                    m150604b();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        void m150604b() {
            AppendOnlyLinkedArrayList appendOnlyLinkedArrayList;
            while (!this.f175280i) {
                synchronized (this) {
                    try {
                        appendOnlyLinkedArrayList = this.f175278g;
                        if (appendOnlyLinkedArrayList == null) {
                            this.f175277f = false;
                            return;
                        }
                        this.f175278g = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                appendOnlyLinkedArrayList.m150431d(this);
            }
        }

        /* JADX INFO: renamed from: c */
        void m150605c(Object obj, long j3) {
            if (this.f175280i) {
                return;
            }
            if (!this.f175279h) {
                synchronized (this) {
                    try {
                        if (this.f175280i) {
                            return;
                        }
                        if (this.f175281j == j3) {
                            return;
                        }
                        if (this.f175277f) {
                            AppendOnlyLinkedArrayList appendOnlyLinkedArrayList = this.f175278g;
                            if (appendOnlyLinkedArrayList == null) {
                                appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList(4);
                                this.f175278g = appendOnlyLinkedArrayList;
                            }
                            appendOnlyLinkedArrayList.m150430c(obj);
                            return;
                        }
                        this.f175276d = true;
                        this.f175279h = true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            test(obj);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f175280i;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (this.f175280i) {
                return;
            }
            this.f175280i = true;
            this.f175275c.m150600H(this);
        }

        @Override // io.reactivex.internal.util.AppendOnlyLinkedArrayList.NonThrowingPredicate, io.reactivex.functions.Predicate
        public boolean test(Object obj) {
            return this.f175280i || NotificationLite.m150470a(obj, this.f175274b);
        }
    }

    /* JADX INFO: renamed from: G */
    boolean m150599G(BehaviorDisposable behaviorDisposable) {
        BehaviorDisposable[] behaviorDisposableArr;
        BehaviorDisposable[] behaviorDisposableArr2;
        do {
            behaviorDisposableArr = (BehaviorDisposable[]) this.f175269c.get();
            if (behaviorDisposableArr == f175267k) {
                return false;
            }
            int length = behaviorDisposableArr.length;
            behaviorDisposableArr2 = new BehaviorDisposable[length + 1];
            System.arraycopy(behaviorDisposableArr, 0, behaviorDisposableArr2, 0, length);
            behaviorDisposableArr2[length] = behaviorDisposable;
        } while (!AbstractC0565k.m3758a(this.f175269c, behaviorDisposableArr, behaviorDisposableArr2));
        return true;
    }

    /* JADX INFO: renamed from: H */
    void m150600H(BehaviorDisposable behaviorDisposable) {
        BehaviorDisposable[] behaviorDisposableArr;
        BehaviorDisposable[] behaviorDisposableArr2;
        do {
            behaviorDisposableArr = (BehaviorDisposable[]) this.f175269c.get();
            int length = behaviorDisposableArr.length;
            if (length == 0) {
                return;
            }
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    i3 = -1;
                    break;
                } else if (behaviorDisposableArr[i3] == behaviorDisposable) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 < 0) {
                return;
            }
            if (length == 1) {
                behaviorDisposableArr2 = f175266j;
            } else {
                BehaviorDisposable[] behaviorDisposableArr3 = new BehaviorDisposable[length - 1];
                System.arraycopy(behaviorDisposableArr, 0, behaviorDisposableArr3, 0, i3);
                System.arraycopy(behaviorDisposableArr, i3 + 1, behaviorDisposableArr3, i3, (length - i3) - 1);
                behaviorDisposableArr2 = behaviorDisposableArr3;
            }
        } while (!AbstractC0565k.m3758a(this.f175269c, behaviorDisposableArr, behaviorDisposableArr2));
    }

    /* JADX INFO: renamed from: I */
    void m150601I(Object obj) {
        this.f175271f.lock();
        this.f175273h++;
        this.f175268b.lazySet(obj);
        this.f175271f.unlock();
    }

    /* JADX INFO: renamed from: J */
    BehaviorDisposable[] m150602J(Object obj) {
        AtomicReference atomicReference = this.f175269c;
        BehaviorDisposable[] behaviorDisposableArr = f175267k;
        BehaviorDisposable[] behaviorDisposableArr2 = (BehaviorDisposable[]) atomicReference.getAndSet(behaviorDisposableArr);
        if (behaviorDisposableArr2 != behaviorDisposableArr) {
            m150601I(obj);
        }
        return behaviorDisposableArr2;
    }

    @Override // io.reactivex.Observer
    /* JADX INFO: renamed from: a */
    public void mo104236a(Disposable disposable) {
        if (this.f175272g.get() != null) {
            disposable.dispose();
        }
    }

    @Override // io.reactivex.Observer
    public void onComplete() {
        if (AbstractC0565k.m3758a(this.f175272g, null, ExceptionHelper.f175049a)) {
            Object objM150474e = NotificationLite.m150474e();
            for (BehaviorDisposable behaviorDisposable : m150602J(objM150474e)) {
                behaviorDisposable.m150605c(objM150474e, this.f175273h);
            }
        }
    }

    @Override // io.reactivex.Observer
    public void onError(Throwable th) {
        ObjectHelper.m149532d(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!AbstractC0565k.m3758a(this.f175272g, null, th)) {
            RxJavaPlugins.m150538s(th);
            return;
        }
        Object objM150476i = NotificationLite.m150476i(th);
        for (BehaviorDisposable behaviorDisposable : m150602J(objM150476i)) {
            behaviorDisposable.m150605c(objM150476i, this.f175273h);
        }
    }

    @Override // io.reactivex.Observer
    public void onNext(Object obj) {
        ObjectHelper.m149532d(obj, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f175272g.get() != null) {
            return;
        }
        Object objM150481p = NotificationLite.m150481p(obj);
        m150601I(objM150481p);
        for (BehaviorDisposable behaviorDisposable : (BehaviorDisposable[]) this.f175269c.get()) {
            behaviorDisposable.m150605c(objM150481p, this.f175273h);
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        BehaviorDisposable behaviorDisposable = new BehaviorDisposable(observer, this);
        observer.mo104236a(behaviorDisposable);
        if (m150599G(behaviorDisposable)) {
            if (behaviorDisposable.f175280i) {
                m150600H(behaviorDisposable);
                return;
            } else {
                behaviorDisposable.m150603a();
                return;
            }
        }
        Throwable th = (Throwable) this.f175272g.get();
        if (th == ExceptionHelper.f175049a) {
            observer.onComplete();
        } else {
            observer.onError(th);
        }
    }
}
