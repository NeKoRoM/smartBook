package io.reactivex.internal.operators.observable;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.QueueDrainObserver;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.QueueDrainHelper;
import io.reactivex.observers.SerializedObserver;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableBufferTimed<T, U extends Collection<? super T>> extends AbstractObservableWithUpstream<T, U> {

    /* JADX INFO: renamed from: c */
    final long f173212c;

    /* JADX INFO: renamed from: d */
    final long f173213d;

    /* JADX INFO: renamed from: f */
    final TimeUnit f173214f;

    /* JADX INFO: renamed from: g */
    final Scheduler f173215g;

    /* JADX INFO: renamed from: h */
    final Callable f173216h;

    /* JADX INFO: renamed from: i */
    final int f173217i;

    /* JADX INFO: renamed from: j */
    final boolean f173218j;

    /* JADX INFO: loaded from: classes2.dex */
    static final class BufferExactBoundedObserver<T, U extends Collection<? super T>> extends QueueDrainObserver<T, U, U> implements Runnable, Disposable {

        /* JADX INFO: renamed from: i */
        final Callable f173219i;

        /* JADX INFO: renamed from: j */
        final long f173220j;

        /* JADX INFO: renamed from: k */
        final TimeUnit f173221k;

        /* JADX INFO: renamed from: l */
        final int f173222l;

        /* JADX INFO: renamed from: m */
        final boolean f173223m;

        /* JADX INFO: renamed from: n */
        final Scheduler.Worker f173224n;

        /* JADX INFO: renamed from: o */
        Collection f173225o;

        /* JADX INFO: renamed from: p */
        Disposable f173226p;

        /* JADX INFO: renamed from: q */
        Disposable f173227q;

        /* JADX INFO: renamed from: r */
        long f173228r;

        /* JADX INFO: renamed from: s */
        long f173229s;

        BufferExactBoundedObserver(Observer observer, Callable callable, long j3, TimeUnit timeUnit, int i3, boolean z2, Scheduler.Worker worker) {
            super(observer, new MpscLinkedQueue());
            this.f173219i = callable;
            this.f173220j = j3;
            this.f173221k = timeUnit;
            this.f173222l = i3;
            this.f173223m = z2;
            this.f173224n = worker;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173227q, disposable)) {
                this.f173227q = disposable;
                try {
                    this.f173225o = (Collection) ObjectHelper.m149532d(this.f173219i.call(), "The buffer supplied is null");
                    this.f170807c.mo104236a(this);
                    Scheduler.Worker worker = this.f173224n;
                    long j3 = this.f173220j;
                    this.f173226p = worker.mo149439e(this, j3, j3, this.f173221k);
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    disposable.dispose();
                    EmptyDisposable.m149500n(th, this.f170807c);
                    this.f173224n.dispose();
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f170809f;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (this.f170809f) {
                return;
            }
            this.f170809f = true;
            this.f173227q.dispose();
            this.f173224n.dispose();
            synchronized (this) {
                this.f173225o = null;
            }
        }

        @Override // io.reactivex.internal.observers.QueueDrainObserver, io.reactivex.internal.util.ObservableQueueDrain
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void mo149556g(Observer observer, Collection collection) {
            observer.onNext(collection);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            Collection collection;
            this.f173224n.dispose();
            synchronized (this) {
                collection = this.f173225o;
                this.f173225o = null;
            }
            if (collection != null) {
                this.f170808d.offer(collection);
                this.f170810g = true;
                if (m149554e()) {
                    QueueDrainHelper.m150494d(this.f170808d, this.f170807c, false, this, this);
                }
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            synchronized (this) {
                this.f173225o = null;
            }
            this.f170807c.onError(th);
            this.f173224n.dispose();
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            synchronized (this) {
                try {
                    Collection collection = this.f173225o;
                    if (collection == null) {
                        return;
                    }
                    collection.add(obj);
                    if (collection.size() < this.f173222l) {
                        return;
                    }
                    this.f173225o = null;
                    this.f173228r++;
                    if (this.f173223m) {
                        this.f173226p.dispose();
                    }
                    m149559j(collection, false, this);
                    try {
                        Collection collection2 = (Collection) ObjectHelper.m149532d(this.f173219i.call(), "The buffer supplied is null");
                        synchronized (this) {
                            this.f173225o = collection2;
                            this.f173229s++;
                        }
                        if (this.f173223m) {
                            Scheduler.Worker worker = this.f173224n;
                            long j3 = this.f173220j;
                            this.f173226p = worker.mo149439e(this, j3, j3, this.f173221k);
                        }
                    } catch (Throwable th) {
                        Exceptions.m149474b(th);
                        this.f170807c.onError(th);
                        dispose();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Collection collection = (Collection) ObjectHelper.m149532d(this.f173219i.call(), "The bufferSupplier returned a null buffer");
                synchronized (this) {
                    Collection collection2 = this.f173225o;
                    if (collection2 != null && this.f173228r == this.f173229s) {
                        this.f173225o = collection;
                        m149559j(collection2, false, this);
                    }
                }
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                dispose();
                this.f170807c.onError(th);
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class BufferExactUnboundedObserver<T, U extends Collection<? super T>> extends QueueDrainObserver<T, U, U> implements Runnable, Disposable {

        /* JADX INFO: renamed from: i */
        final Callable f173230i;

        /* JADX INFO: renamed from: j */
        final long f173231j;

        /* JADX INFO: renamed from: k */
        final TimeUnit f173232k;

        /* JADX INFO: renamed from: l */
        final Scheduler f173233l;

        /* JADX INFO: renamed from: m */
        Disposable f173234m;

        /* JADX INFO: renamed from: n */
        Collection f173235n;

        /* JADX INFO: renamed from: o */
        final AtomicReference f173236o;

        BufferExactUnboundedObserver(Observer observer, Callable callable, long j3, TimeUnit timeUnit, Scheduler scheduler) {
            super(observer, new MpscLinkedQueue());
            this.f173236o = new AtomicReference();
            this.f173230i = callable;
            this.f173231j = j3;
            this.f173232k = timeUnit;
            this.f173233l = scheduler;
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173234m, disposable)) {
                this.f173234m = disposable;
                try {
                    this.f173235n = (Collection) ObjectHelper.m149532d(this.f173230i.call(), "The buffer supplied is null");
                    this.f170807c.mo104236a(this);
                    if (this.f170809f) {
                        return;
                    }
                    Scheduler scheduler = this.f173233l;
                    long j3 = this.f173231j;
                    Disposable disposableMo149434h = scheduler.mo149434h(this, j3, j3, this.f173232k);
                    if (AbstractC0565k.m3758a(this.f173236o, null, disposableMo149434h)) {
                        return;
                    }
                    disposableMo149434h.dispose();
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    dispose();
                    EmptyDisposable.m149500n(th, this.f170807c);
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f173236o.get() == DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.m149487a(this.f173236o);
            this.f173234m.dispose();
        }

        @Override // io.reactivex.internal.observers.QueueDrainObserver, io.reactivex.internal.util.ObservableQueueDrain
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void mo149556g(Observer observer, Collection collection) {
            this.f170807c.onNext(collection);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            Collection collection;
            synchronized (this) {
                collection = this.f173235n;
                this.f173235n = null;
            }
            if (collection != null) {
                this.f170808d.offer(collection);
                this.f170810g = true;
                if (m149554e()) {
                    QueueDrainHelper.m150494d(this.f170808d, this.f170807c, false, null, this);
                }
            }
            DisposableHelper.m149487a(this.f173236o);
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            synchronized (this) {
                this.f173235n = null;
            }
            this.f170807c.onError(th);
            DisposableHelper.m149487a(this.f173236o);
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            synchronized (this) {
                try {
                    Collection collection = this.f173235n;
                    if (collection == null) {
                        return;
                    }
                    collection.add(obj);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Collection collection;
            try {
                Collection collection2 = (Collection) ObjectHelper.m149532d(this.f173230i.call(), "The bufferSupplier returned a null buffer");
                synchronized (this) {
                    try {
                        collection = this.f173235n;
                        if (collection != null) {
                            this.f173235n = collection2;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (collection == null) {
                    DisposableHelper.m149487a(this.f173236o);
                } else {
                    m149558i(collection, false, this);
                }
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                this.f170807c.onError(th2);
                dispose();
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class BufferSkipBoundedObserver<T, U extends Collection<? super T>> extends QueueDrainObserver<T, U, U> implements Runnable, Disposable {

        /* JADX INFO: renamed from: i */
        final Callable f173237i;

        /* JADX INFO: renamed from: j */
        final long f173238j;

        /* JADX INFO: renamed from: k */
        final long f173239k;

        /* JADX INFO: renamed from: l */
        final TimeUnit f173240l;

        /* JADX INFO: renamed from: m */
        final Scheduler.Worker f173241m;

        /* JADX INFO: renamed from: n */
        final List f173242n;

        /* JADX INFO: renamed from: o */
        Disposable f173243o;

        /* JADX INFO: loaded from: classes10.dex */
        final class RemoveFromBuffer implements Runnable {

            /* JADX INFO: renamed from: b */
            private final Collection f173244b;

            RemoveFromBuffer(Collection collection) {
                this.f173244b = collection;
            }

            @Override // java.lang.Runnable
            public void run() {
                synchronized (BufferSkipBoundedObserver.this) {
                    BufferSkipBoundedObserver.this.f173242n.remove(this.f173244b);
                }
                BufferSkipBoundedObserver bufferSkipBoundedObserver = BufferSkipBoundedObserver.this;
                bufferSkipBoundedObserver.m149559j(this.f173244b, false, bufferSkipBoundedObserver.f173241m);
            }
        }

        /* JADX INFO: loaded from: classes14.dex */
        final class RemoveFromBufferEmit implements Runnable {

            /* JADX INFO: renamed from: b */
            private final Collection f173246b;

            RemoveFromBufferEmit(Collection collection) {
                this.f173246b = collection;
            }

            @Override // java.lang.Runnable
            public void run() {
                synchronized (BufferSkipBoundedObserver.this) {
                    BufferSkipBoundedObserver.this.f173242n.remove(this.f173246b);
                }
                BufferSkipBoundedObserver bufferSkipBoundedObserver = BufferSkipBoundedObserver.this;
                bufferSkipBoundedObserver.m149559j(this.f173246b, false, bufferSkipBoundedObserver.f173241m);
            }
        }

        BufferSkipBoundedObserver(Observer observer, Callable callable, long j3, long j4, TimeUnit timeUnit, Scheduler.Worker worker) {
            super(observer, new MpscLinkedQueue());
            this.f173237i = callable;
            this.f173238j = j3;
            this.f173239k = j4;
            this.f173240l = timeUnit;
            this.f173241m = worker;
            this.f173242n = new LinkedList();
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f173243o, disposable)) {
                this.f173243o = disposable;
                try {
                    Collection collection = (Collection) ObjectHelper.m149532d(this.f173237i.call(), "The buffer supplied is null");
                    this.f173242n.add(collection);
                    this.f170807c.mo104236a(this);
                    Scheduler.Worker worker = this.f173241m;
                    long j3 = this.f173239k;
                    worker.mo149439e(this, j3, j3, this.f173240l);
                    this.f173241m.mo149438c(new RemoveFromBufferEmit(collection), this.f173238j, this.f173240l);
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    disposable.dispose();
                    EmptyDisposable.m149500n(th, this.f170807c);
                    this.f173241m.dispose();
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f170809f;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (this.f170809f) {
                return;
            }
            this.f170809f = true;
            m150017n();
            this.f173243o.dispose();
            this.f173241m.dispose();
        }

        @Override // io.reactivex.internal.observers.QueueDrainObserver, io.reactivex.internal.util.ObservableQueueDrain
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void mo149556g(Observer observer, Collection collection) {
            observer.onNext(collection);
        }

        /* JADX INFO: renamed from: n */
        void m150017n() {
            synchronized (this) {
                this.f173242n.clear();
            }
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            ArrayList arrayList;
            synchronized (this) {
                arrayList = new ArrayList(this.f173242n);
                this.f173242n.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.f170808d.offer((Collection) it.next());
            }
            this.f170810g = true;
            if (m149554e()) {
                QueueDrainHelper.m150494d(this.f170808d, this.f170807c, false, this.f173241m, this);
            }
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f170810g = true;
            m150017n();
            this.f170807c.onError(th);
            this.f173241m.dispose();
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            synchronized (this) {
                try {
                    Iterator it = this.f173242n.iterator();
                    while (it.hasNext()) {
                        ((Collection) it.next()).add(obj);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f170809f) {
                return;
            }
            try {
                Collection collection = (Collection) ObjectHelper.m149532d(this.f173237i.call(), "The bufferSupplier returned a null buffer");
                synchronized (this) {
                    try {
                        if (this.f170809f) {
                            return;
                        }
                        this.f173242n.add(collection);
                        this.f173241m.mo149438c(new RemoveFromBuffer(collection), this.f173238j, this.f173240l);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                this.f170807c.onError(th2);
                dispose();
            }
        }
    }

    @Override // io.reactivex.Observable
    /* JADX INFO: renamed from: z */
    protected void mo149426z(Observer observer) {
        if (this.f173212c == this.f173213d && this.f173217i == Integer.MAX_VALUE) {
            this.f173099b.mo149407b(new BufferExactUnboundedObserver(new SerializedObserver(observer), this.f173216h, this.f173212c, this.f173214f, this.f173215g));
            return;
        }
        Scheduler.Worker workerMo149430c = this.f173215g.mo149430c();
        if (this.f173212c == this.f173213d) {
            this.f173099b.mo149407b(new BufferExactBoundedObserver(new SerializedObserver(observer), this.f173216h, this.f173212c, this.f173214f, this.f173217i, this.f173218j, workerMo149430c));
        } else {
            this.f173099b.mo149407b(new BufferSkipBoundedObserver(new SerializedObserver(observer), this.f173216h, this.f173212c, this.f173213d, this.f173214f, workerMo149430c));
        }
    }
}
