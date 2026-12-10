package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.flowables.ConnectableFlowable;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.ResettableConnectable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableRefCount<T> extends Flowable<T> {

    /* JADX INFO: renamed from: c */
    final ConnectableFlowable f171959c;

    /* JADX INFO: renamed from: d */
    final int f171960d;

    /* JADX INFO: renamed from: f */
    final long f171961f;

    /* JADX INFO: renamed from: g */
    final TimeUnit f171962g;

    /* JADX INFO: renamed from: h */
    final Scheduler f171963h;

    /* JADX INFO: renamed from: i */
    RefConnection f171964i;

    /* JADX INFO: loaded from: classes10.dex */
    static final class RefConnection extends AtomicReference<Disposable> implements Runnable, Consumer<Disposable> {

        /* JADX INFO: renamed from: b */
        final FlowableRefCount f171965b;

        /* JADX INFO: renamed from: c */
        Disposable f171966c;

        /* JADX INFO: renamed from: d */
        long f171967d;

        /* JADX INFO: renamed from: f */
        boolean f171968f;

        /* JADX INFO: renamed from: g */
        boolean f171969g;

        RefConnection(FlowableRefCount flowableRefCount) {
            this.f171965b = flowableRefCount;
        }

        @Override // io.reactivex.functions.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Disposable disposable) {
            DisposableHelper.m149489c(this, disposable);
            synchronized (this.f171965b) {
                try {
                    if (this.f171969g) {
                        ((ResettableConnectable) this.f171965b.f171959c).mo149504c(disposable);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f171965b.m149784D(this);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class RefCountSubscriber<T> extends AtomicBoolean implements FlowableSubscriber<T>, Subscription {

        /* JADX INFO: renamed from: b */
        final Subscriber f171970b;

        /* JADX INFO: renamed from: c */
        final FlowableRefCount f171971c;

        /* JADX INFO: renamed from: d */
        final RefConnection f171972d;

        /* JADX INFO: renamed from: f */
        Subscription f171973f;

        RefCountSubscriber(Subscriber subscriber, FlowableRefCount flowableRefCount, RefConnection refConnection) {
            this.f171970b = subscriber;
            this.f171971c = flowableRefCount;
            this.f171972d = refConnection;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f171973f.cancel();
            if (compareAndSet(false, true)) {
                this.f171971c.m149785z(this.f171972d);
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171973f, subscription)) {
                this.f171973f = subscription;
                this.f171970b.mo149384e(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (compareAndSet(false, true)) {
                this.f171971c.m149783C(this.f171972d);
                this.f171970b.onComplete();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (!compareAndSet(false, true)) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f171971c.m149783C(this.f171972d);
                this.f171970b.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f171970b.onNext(obj);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            this.f171973f.request(j3);
        }
    }

    /* JADX INFO: renamed from: A */
    void m149781A(RefConnection refConnection) {
        Disposable disposable = refConnection.f171966c;
        if (disposable != null) {
            disposable.dispose();
            refConnection.f171966c = null;
        }
    }

    /* JADX INFO: renamed from: B */
    void m149782B(RefConnection refConnection) {
        Publisher publisher = this.f171959c;
        if (publisher instanceof Disposable) {
            ((Disposable) publisher).dispose();
        } else if (publisher instanceof ResettableConnectable) {
            ((ResettableConnectable) publisher).mo149504c(refConnection.get());
        }
    }

    /* JADX INFO: renamed from: C */
    void m149783C(RefConnection refConnection) {
        synchronized (this) {
            try {
                if (this.f171959c instanceof FlowablePublishClassic) {
                    RefConnection refConnection2 = this.f171964i;
                    if (refConnection2 != null && refConnection2 == refConnection) {
                        this.f171964i = null;
                        m149781A(refConnection);
                    }
                    long j3 = refConnection.f171967d - 1;
                    refConnection.f171967d = j3;
                    if (j3 == 0) {
                        m149782B(refConnection);
                    }
                } else {
                    RefConnection refConnection3 = this.f171964i;
                    if (refConnection3 != null && refConnection3 == refConnection) {
                        m149781A(refConnection);
                        long j4 = refConnection.f171967d - 1;
                        refConnection.f171967d = j4;
                        if (j4 == 0) {
                            this.f171964i = null;
                            m149782B(refConnection);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: D */
    void m149784D(RefConnection refConnection) {
        synchronized (this) {
            try {
                if (refConnection.f171967d == 0 && refConnection == this.f171964i) {
                    this.f171964i = null;
                    Disposable disposable = refConnection.get();
                    DisposableHelper.m149487a(refConnection);
                    Publisher publisher = this.f171959c;
                    if (publisher instanceof Disposable) {
                        ((Disposable) publisher).dispose();
                    } else if (publisher instanceof ResettableConnectable) {
                        if (disposable == null) {
                            refConnection.f171969g = true;
                        } else {
                            ((ResettableConnectable) publisher).mo149504c(disposable);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        RefConnection refConnection;
        boolean z2;
        Disposable disposable;
        synchronized (this) {
            try {
                refConnection = this.f171964i;
                if (refConnection == null) {
                    refConnection = new RefConnection(this);
                    this.f171964i = refConnection;
                }
                long j3 = refConnection.f171967d;
                if (j3 == 0 && (disposable = refConnection.f171966c) != null) {
                    disposable.dispose();
                }
                long j4 = j3 + 1;
                refConnection.f171967d = j4;
                if (refConnection.f171968f || j4 != this.f171960d) {
                    z2 = false;
                } else {
                    z2 = true;
                    refConnection.f171968f = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f171959c.m149379v(new RefCountSubscriber(subscriber, this, refConnection));
        if (z2) {
            this.f171959c.mo149475z(refConnection);
        }
    }

    /* JADX INFO: renamed from: z */
    void m149785z(RefConnection refConnection) {
        synchronized (this) {
            try {
                RefConnection refConnection2 = this.f171964i;
                if (refConnection2 != null && refConnection2 == refConnection) {
                    long j3 = refConnection.f171967d - 1;
                    refConnection.f171967d = j3;
                    if (j3 == 0 && refConnection.f171968f) {
                        if (this.f171961f == 0) {
                            m149784D(refConnection);
                            return;
                        }
                        SequentialDisposable sequentialDisposable = new SequentialDisposable();
                        refConnection.f171966c = sequentialDisposable;
                        sequentialDisposable.m149505a(this.f171963h.mo149433g(refConnection, this.f171961f, this.f171962g));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
