package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes9.dex */
public final class BlockingObservableIterable<T> implements Iterable<T> {

    /* JADX INFO: renamed from: b */
    final ObservableSource f173100b;

    /* JADX INFO: renamed from: c */
    final int f173101c;

    /* JADX INFO: loaded from: classes12.dex */
    static final class BlockingObservableIterator<T> extends AtomicReference<Disposable> implements Observer<T>, Iterator<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final SpscLinkedArrayQueue f173102b;

        /* JADX INFO: renamed from: c */
        final Lock f173103c;

        /* JADX INFO: renamed from: d */
        final Condition f173104d;

        /* JADX INFO: renamed from: f */
        volatile boolean f173105f;

        /* JADX INFO: renamed from: g */
        volatile Throwable f173106g;

        BlockingObservableIterator(int i3) {
            this.f173102b = new SpscLinkedArrayQueue(i3);
            ReentrantLock reentrantLock = new ReentrantLock();
            this.f173103c = reentrantLock;
            this.f173104d = reentrantLock.newCondition();
        }

        @Override // io.reactivex.Observer
        /* JADX INFO: renamed from: a */
        public void mo104236a(Disposable disposable) {
            DisposableHelper.m149492i(this, disposable);
        }

        /* JADX INFO: renamed from: b */
        void m149991b() {
            this.f173103c.lock();
            try {
                this.f173104d.signalAll();
            } finally {
                this.f173103c.unlock();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return DisposableHelper.m149488b(get());
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.m149487a(this);
            m149991b();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (!mo149435d()) {
                boolean z2 = this.f173105f;
                boolean zIsEmpty = this.f173102b.isEmpty();
                if (z2) {
                    Throwable th = this.f173106g;
                    if (th != null) {
                        throw ExceptionHelper.m150459e(th);
                    }
                    if (zIsEmpty) {
                        return false;
                    }
                }
                if (!zIsEmpty) {
                    return true;
                }
                try {
                    BlockingHelper.m150444a();
                    this.f173103c.lock();
                    while (!this.f173105f && this.f173102b.isEmpty() && !mo149435d()) {
                        try {
                            this.f173104d.await();
                        } catch (Throwable th2) {
                            this.f173103c.unlock();
                            throw th2;
                        }
                    }
                    this.f173103c.unlock();
                } catch (InterruptedException e3) {
                    DisposableHelper.m149487a(this);
                    m149991b();
                    throw ExceptionHelper.m150459e(e3);
                }
            }
            Throwable th3 = this.f173106g;
            if (th3 == null) {
                return false;
            }
            throw ExceptionHelper.m150459e(th3);
        }

        @Override // java.util.Iterator
        public Object next() {
            if (hasNext()) {
                return this.f173102b.poll();
            }
            throw new NoSuchElementException();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.f173105f = true;
            m149991b();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.f173106g = th;
            this.f173105f = true;
            m149991b();
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
            this.f173102b.offer(obj);
            m149991b();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("remove");
        }
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        BlockingObservableIterator blockingObservableIterator = new BlockingObservableIterator(this.f173101c);
        this.f173100b.mo149407b(blockingObservableIterator);
        return blockingObservableIterator;
    }
}
