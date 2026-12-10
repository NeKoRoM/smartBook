package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.BasicQueueDisposable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class ObservableFromIterable<T> extends Observable<T> {

    /* JADX INFO: renamed from: b */
    final Iterable f173573b;

    /* JADX INFO: loaded from: classes7.dex */
    static final class FromIterableDisposable<T> extends BasicQueueDisposable<T> {

        /* JADX INFO: renamed from: b */
        final Observer f173574b;

        /* JADX INFO: renamed from: c */
        final Iterator f173575c;

        /* JADX INFO: renamed from: d */
        volatile boolean f173576d;

        /* JADX INFO: renamed from: f */
        boolean f173577f;

        /* JADX INFO: renamed from: g */
        boolean f173578g;

        /* JADX INFO: renamed from: h */
        boolean f173579h;

        FromIterableDisposable(Observer observer, Iterator it) {
            this.f173574b = observer;
            this.f173575c = it;
        }

        /* JADX INFO: renamed from: b */
        void m150072b() {
            while (!mo149435d()) {
                try {
                    this.f173574b.onNext(ObjectHelper.m149532d(this.f173575c.next(), "The iterator returned a null value"));
                    if (mo149435d()) {
                        return;
                    }
                    try {
                        if (!this.f173575c.hasNext()) {
                            if (mo149435d()) {
                                return;
                            }
                            this.f173574b.onComplete();
                            return;
                        }
                    } catch (Throwable th) {
                        Exceptions.m149474b(th);
                        this.f173574b.onError(th);
                        return;
                    }
                } catch (Throwable th2) {
                    Exceptions.m149474b(th2);
                    this.f173574b.onError(th2);
                    return;
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.f173578g = true;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173576d;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173576d = true;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public boolean isEmpty() {
            return this.f173578g;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* JADX INFO: renamed from: j */
        public int mo149502j(int i3) {
            if ((i3 & 1) == 0) {
                return 0;
            }
            this.f173577f = true;
            return 1;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
            if (this.f173578g) {
                return null;
            }
            if (!this.f173579h) {
                this.f173579h = true;
            } else if (!this.f173575c.hasNext()) {
                this.f173578g = true;
                return null;
            }
            return ObjectHelper.m149532d(this.f173575c.next(), "The iterator returned a null value");
        }
    }

    public ObservableFromIterable(Iterable iterable) {
        this.f173573b = iterable;
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    public void mo149426z(Observer observer) {
        try {
            Iterator<T> it = this.f173573b.iterator();
            try {
                if (!it.hasNext()) {
                    EmptyDisposable.m149497c(observer);
                    return;
                }
                FromIterableDisposable fromIterableDisposable = new FromIterableDisposable(observer, it);
                observer.mo104236a(fromIterableDisposable);
                if (fromIterableDisposable.f173577f) {
                    return;
                }
                fromIterableDisposable.m150072b();
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                EmptyDisposable.m149500n(th, observer);
            }
        } catch (Throwable th2) {
            Exceptions.m149474b(th2);
            EmptyDisposable.m149500n(th2, observer);
        }
    }
}
