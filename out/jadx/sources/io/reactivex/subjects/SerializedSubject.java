package io.reactivex.subjects;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.util.AppendOnlyLinkedArrayList;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes5.dex */
final class SerializedSubject<T> extends Subject<T> implements AppendOnlyLinkedArrayList.NonThrowingPredicate<Object> {

    /* JADX INFO: renamed from: b */
    final Subject f175330b;

    /* JADX INFO: renamed from: c */
    boolean f175331c;

    /* JADX INFO: renamed from: d */
    AppendOnlyLinkedArrayList f175332d;

    /* JADX INFO: renamed from: f */
    volatile boolean f175333f;

    SerializedSubject(Subject subject) {
        this.f175330b = subject;
    }

    /* JADX INFO: renamed from: G */
    void m150627G() {
        AppendOnlyLinkedArrayList appendOnlyLinkedArrayList;
        while (true) {
            synchronized (this) {
                try {
                    appendOnlyLinkedArrayList = this.f175332d;
                    if (appendOnlyLinkedArrayList == null) {
                        this.f175331c = false;
                        return;
                    }
                    this.f175332d = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            appendOnlyLinkedArrayList.m150431d(this);
        }
    }

    @Override // io.reactivex.Observer
    /* JADX INFO: renamed from: a */
    public void mo104236a(Disposable disposable) {
        boolean z2 = true;
        if (!this.f175333f) {
            synchronized (this) {
                try {
                    if (!this.f175333f) {
                        if (this.f175331c) {
                            AppendOnlyLinkedArrayList appendOnlyLinkedArrayList = this.f175332d;
                            if (appendOnlyLinkedArrayList == null) {
                                appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList(4);
                                this.f175332d = appendOnlyLinkedArrayList;
                            }
                            appendOnlyLinkedArrayList.m150430c(NotificationLite.m150475g(disposable));
                            return;
                        }
                        this.f175331c = true;
                        z2 = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (z2) {
            disposable.dispose();
        } else {
            this.f175330b.mo104236a(disposable);
            m150627G();
        }
    }

    @Override // io.reactivex.Observer
    public void onComplete() {
        if (this.f175333f) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f175333f) {
                    return;
                }
                this.f175333f = true;
                if (!this.f175331c) {
                    this.f175331c = true;
                    this.f175330b.onComplete();
                    return;
                }
                AppendOnlyLinkedArrayList appendOnlyLinkedArrayList = this.f175332d;
                if (appendOnlyLinkedArrayList == null) {
                    appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList(4);
                    this.f175332d = appendOnlyLinkedArrayList;
                }
                appendOnlyLinkedArrayList.m150430c(NotificationLite.m150474e());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.reactivex.Observer
    public void onError(Throwable th) {
        if (this.f175333f) {
            RxJavaPlugins.m150538s(th);
            return;
        }
        synchronized (this) {
            try {
                boolean z2 = true;
                if (!this.f175333f) {
                    this.f175333f = true;
                    if (this.f175331c) {
                        AppendOnlyLinkedArrayList appendOnlyLinkedArrayList = this.f175332d;
                        if (appendOnlyLinkedArrayList == null) {
                            appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList(4);
                            this.f175332d = appendOnlyLinkedArrayList;
                        }
                        appendOnlyLinkedArrayList.m150432e(NotificationLite.m150476i(th));
                        return;
                    }
                    this.f175331c = true;
                    z2 = false;
                }
                if (z2) {
                    RxJavaPlugins.m150538s(th);
                } else {
                    this.f175330b.onError(th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.reactivex.Observer
    public void onNext(Object obj) {
        if (this.f175333f) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f175333f) {
                    return;
                }
                if (!this.f175331c) {
                    this.f175331c = true;
                    this.f175330b.onNext(obj);
                    m150627G();
                } else {
                    AppendOnlyLinkedArrayList appendOnlyLinkedArrayList = this.f175332d;
                    if (appendOnlyLinkedArrayList == null) {
                        appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList(4);
                        this.f175332d = appendOnlyLinkedArrayList;
                    }
                    appendOnlyLinkedArrayList.m150430c(NotificationLite.m150481p(obj));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.reactivex.internal.util.AppendOnlyLinkedArrayList.NonThrowingPredicate, io.reactivex.functions.Predicate
    public boolean test(Object obj) {
        return NotificationLite.m150472c(obj, this.f175330b);
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        this.f175330b.mo149407b(observer);
    }
}
