package io.reactivex.internal.operators.flowable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes6.dex */
public final class FlowableFlatMapCompletableCompletable<T> extends Completable implements FuseToFlowable<T> {

    /* JADX INFO: renamed from: b */
    final Flowable f171495b;

    /* JADX INFO: renamed from: c */
    final Function f171496c;

    /* JADX INFO: renamed from: d */
    final int f171497d;

    /* JADX INFO: renamed from: f */
    final boolean f171498f;

    /* JADX INFO: loaded from: classes13.dex */
    static final class FlatMapCompletableMainSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final CompletableObserver f171499b;

        /* JADX INFO: renamed from: d */
        final Function f171501d;

        /* JADX INFO: renamed from: f */
        final boolean f171502f;

        /* JADX INFO: renamed from: h */
        final int f171504h;

        /* JADX INFO: renamed from: i */
        Subscription f171505i;

        /* JADX INFO: renamed from: j */
        volatile boolean f171506j;

        /* JADX INFO: renamed from: c */
        final AtomicThrowable f171500c = new AtomicThrowable();

        /* JADX INFO: renamed from: g */
        final CompositeDisposable f171503g = new CompositeDisposable();

        /* JADX INFO: loaded from: classes14.dex */
        final class InnerObserver extends AtomicReference<Disposable> implements CompletableObserver, Disposable {
            InnerObserver() {
            }

            @Override // io.reactivex.CompletableObserver
            /* JADX INFO: renamed from: a */
            public void mo149358a(Disposable disposable) {
                DisposableHelper.m149492i(this, disposable);
            }

            @Override // io.reactivex.disposables.Disposable
            /* JADX INFO: renamed from: d */
            public boolean mo149435d() {
                return DisposableHelper.m149488b(get());
            }

            @Override // io.reactivex.disposables.Disposable
            public void dispose() {
                DisposableHelper.m149487a(this);
            }

            @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
            public void onComplete() {
                FlatMapCompletableMainSubscriber.this.m149666a(this);
            }

            @Override // io.reactivex.CompletableObserver
            public void onError(Throwable th) {
                FlatMapCompletableMainSubscriber.this.m149667b(this, th);
            }
        }

        FlatMapCompletableMainSubscriber(CompletableObserver completableObserver, Function function, boolean z2, int i3) {
            this.f171499b = completableObserver;
            this.f171501d = function;
            this.f171502f = z2;
            this.f171504h = i3;
            lazySet(1);
        }

        /* JADX INFO: renamed from: a */
        void m149666a(InnerObserver innerObserver) {
            this.f171503g.mo149457b(innerObserver);
            onComplete();
        }

        /* JADX INFO: renamed from: b */
        void m149667b(InnerObserver innerObserver, Throwable th) {
            this.f171503g.mo149457b(innerObserver);
            onError(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f171503g.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f171506j = true;
            this.f171505i.cancel();
            this.f171503g.dispose();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171505i, subscription)) {
                this.f171505i = subscription;
                this.f171499b.mo149358a(this);
                int i3 = this.f171504h;
                if (i3 == Integer.MAX_VALUE) {
                    subscription.request(Long.MAX_VALUE);
                } else {
                    subscription.request(i3);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (decrementAndGet() != 0) {
                if (this.f171504h != Integer.MAX_VALUE) {
                    this.f171505i.request(1L);
                }
            } else {
                Throwable thM150437b = this.f171500c.m150437b();
                if (thM150437b != null) {
                    this.f171499b.onError(thM150437b);
                } else {
                    this.f171499b.onComplete();
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (!this.f171500c.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            if (!this.f171502f) {
                dispose();
                if (getAndSet(0) > 0) {
                    this.f171499b.onError(this.f171500c.m150437b());
                    return;
                }
                return;
            }
            if (decrementAndGet() == 0) {
                this.f171499b.onError(this.f171500c.m150437b());
            } else if (this.f171504h != Integer.MAX_VALUE) {
                this.f171505i.request(1L);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            try {
                CompletableSource completableSource = (CompletableSource) ObjectHelper.m149532d(this.f171501d.apply(obj), "The mapper returned a null CompletableSource");
                getAndIncrement();
                InnerObserver innerObserver = new InnerObserver();
                if (this.f171506j || !this.f171503g.mo149458c(innerObserver)) {
                    return;
                }
                completableSource.mo149356b(innerObserver);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                this.f171505i.cancel();
                onError(th);
            }
        }
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    protected void mo149357c(CompletableObserver completableObserver) {
        this.f171495b.m149379v(new FlatMapCompletableMainSubscriber(completableObserver, this.f171496c, this.f171498f, this.f171497d));
    }
}
