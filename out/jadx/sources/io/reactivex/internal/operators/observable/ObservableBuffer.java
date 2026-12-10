package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
public final class ObservableBuffer<T, U extends Collection<? super T>> extends AbstractObservableWithUpstream<T, U> {

    /* JADX INFO: renamed from: c */
    final int f173161c;

    /* JADX INFO: renamed from: d */
    final int f173162d;

    /* JADX INFO: renamed from: f */
    final Callable f173163f;

    /* JADX INFO: loaded from: classes3.dex */
    static final class BufferExactObserver<T, U extends Collection<? super T>> implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173164b;

        /* JADX INFO: renamed from: c */
        final int f173165c;

        /* JADX INFO: renamed from: d */
        final Callable f173166d;

        /* JADX INFO: renamed from: f */
        Collection f173167f;

        /* JADX INFO: renamed from: g */
        int f173168g;

        /* JADX INFO: renamed from: h */
        Disposable f173169h;

        BufferExactObserver(Observer observer, int i3, Callable callable) {
            this.f173164b = observer;
            this.f173165c = i3;
            this.f173166d = callable;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173169h, disposable)) {
                this.f173169h = disposable;
                this.f173164b.mo104236a(this);
            }
        }

        /* JADX INFO: renamed from: b */
        boolean m150001b() {
            try {
                this.f173167f = (Collection) ObjectHelper.m149532d(this.f173166d.call(), "Empty buffer supplied");
                return true;
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f173167f = null;
                Disposable disposable = this.f173169h;
                if (disposable == null) {
                    EmptyDisposable.m149500n(th, this.f173164b);
                    return false;
                }
                disposable.dispose();
                this.f173164b.onError(th);
                return false;
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173169h.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173169h.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            Collection collection = this.f173167f;
            if (collection != null) {
                this.f173167f = null;
                if (!collection.isEmpty()) {
                    this.f173164b.onNext(collection);
                }
                this.f173164b.onComplete();
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f173167f = null;
            this.f173164b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            Collection collection = this.f173167f;
            if (collection != null) {
                collection.add(obj);
                int i3 = this.f173168g + 1;
                this.f173168g = i3;
                if (i3 >= this.f173165c) {
                    this.f173164b.onNext(collection);
                    this.f173168g = 0;
                    m150001b();
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static final class BufferSkipObserver<T, U extends Collection<? super T>> extends AtomicBoolean implements Observer<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final Observer f173170b;

        /* JADX INFO: renamed from: c */
        final int f173171c;

        /* JADX INFO: renamed from: d */
        final int f173172d;

        /* JADX INFO: renamed from: f */
        final Callable f173173f;

        /* JADX INFO: renamed from: g */
        Disposable f173174g;

        /* JADX INFO: renamed from: h */
        final ArrayDeque f173175h = new ArrayDeque();

        /* JADX INFO: renamed from: i */
        long f173176i;

        BufferSkipObserver(Observer observer, int i3, int i4, Callable callable) {
            this.f173170b = observer;
            this.f173171c = i3;
            this.f173172d = i4;
            this.f173173f = callable;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173174g, disposable)) {
                this.f173174g = disposable;
                this.f173170b.mo104236a(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173174g.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f173174g.dispose();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            while (!this.f173175h.isEmpty()) {
                this.f173170b.onNext(this.f173175h.poll());
            }
            this.f173170b.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f173175h.clear();
            this.f173170b.onError(th);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            long j3 = this.f173176i;
            this.f173176i = 1 + j3;
            if (j3 % ((long) this.f173172d) == 0) {
                try {
                    this.f173175h.offer((Collection) ObjectHelper.m149532d(this.f173173f.call(), "The bufferSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources."));
                } catch (Throwable th) {
                    this.f173175h.clear();
                    this.f173174g.dispose();
                    this.f173170b.onError(th);
                    return;
                }
            }
            Iterator it = this.f173175h.iterator();
            while (it.hasNext()) {
                Collection collection = (Collection) it.next();
                collection.add(obj);
                if (this.f173171c <= collection.size()) {
                    it.remove();
                    this.f173170b.onNext(collection);
                }
            }
        }
    }

    public ObservableBuffer(ObservableSource observableSource, int i3, int i4, Callable callable) {
        super(observableSource);
        this.f173161c = i3;
        this.f173162d = i4;
        this.f173163f = callable;
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        int i3 = this.f173162d;
        int i4 = this.f173161c;
        if (i3 != i4) {
            this.f173099b.mo149407b(new BufferSkipObserver(observer, this.f173161c, this.f173162d, this.f173163f));
            return;
        }
        BufferExactObserver bufferExactObserver = new BufferExactObserver(observer, i4, this.f173163f);
        if (bufferExactObserver.m150001b()) {
            this.f173099b.mo149407b(bufferExactObserver);
        }
    }
}
