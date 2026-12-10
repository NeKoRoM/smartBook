package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes7.dex */
public final class CompletableMerge extends Completable {

    /* JADX INFO: renamed from: b */
    final Publisher f170912b;

    /* JADX INFO: renamed from: c */
    final int f170913c;

    /* JADX INFO: renamed from: d */
    final boolean f170914d;

    /* JADX INFO: loaded from: classes2.dex */
    static final class CompletableMergeSubscriber extends AtomicInteger implements FlowableSubscriber<CompletableSource>, Disposable {

        /* JADX INFO: renamed from: b */
        final CompletableObserver f170915b;

        /* JADX INFO: renamed from: c */
        final int f170916c;

        /* JADX INFO: renamed from: d */
        final boolean f170917d;

        /* JADX INFO: renamed from: h */
        Subscription f170920h;

        /* JADX INFO: renamed from: g */
        final CompositeDisposable f170919g = new CompositeDisposable();

        /* JADX INFO: renamed from: f */
        final AtomicThrowable f170918f = new AtomicThrowable();

        /* JADX INFO: loaded from: classes12.dex */
        final class MergeInnerObserver extends AtomicReference<Disposable> implements CompletableObserver, Disposable {
            MergeInnerObserver() {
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
                CompletableMergeSubscriber.this.m149572a(this);
            }

            @Override // io.reactivex.CompletableObserver
            public void onError(Throwable th) {
                CompletableMergeSubscriber.this.m149573b(this, th);
            }
        }

        CompletableMergeSubscriber(CompletableObserver completableObserver, int i3, boolean z2) {
            this.f170915b = completableObserver;
            this.f170916c = i3;
            this.f170917d = z2;
            lazySet(1);
        }

        /* JADX INFO: renamed from: a */
        void m149572a(MergeInnerObserver mergeInnerObserver) {
            this.f170919g.mo149457b(mergeInnerObserver);
            if (decrementAndGet() != 0) {
                if (this.f170916c != Integer.MAX_VALUE) {
                    this.f170920h.request(1L);
                }
            } else {
                Throwable th = this.f170918f.get();
                if (th != null) {
                    this.f170915b.onError(th);
                } else {
                    this.f170915b.onComplete();
                }
            }
        }

        /* JADX INFO: renamed from: b */
        void m149573b(MergeInnerObserver mergeInnerObserver, Throwable th) {
            this.f170919g.mo149457b(mergeInnerObserver);
            if (!this.f170917d) {
                this.f170920h.cancel();
                this.f170919g.dispose();
                if (!this.f170918f.m150436a(th)) {
                    RxJavaPlugins.m150538s(th);
                    return;
                } else {
                    if (getAndSet(0) > 0) {
                        this.f170915b.onError(this.f170918f.m150437b());
                        return;
                    }
                    return;
                }
            }
            if (!this.f170918f.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
            } else if (decrementAndGet() == 0) {
                this.f170915b.onError(this.f170918f.m150437b());
            } else if (this.f170916c != Integer.MAX_VALUE) {
                this.f170920h.request(1L);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onNext(CompletableSource completableSource) {
            getAndIncrement();
            MergeInnerObserver mergeInnerObserver = new MergeInnerObserver();
            this.f170919g.mo149458c(mergeInnerObserver);
            completableSource.mo149356b(mergeInnerObserver);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f170919g.mo149435d();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f170920h.cancel();
            this.f170919g.dispose();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f170920h, subscription)) {
                this.f170920h = subscription;
                this.f170915b.mo149358a(this);
                int i3 = this.f170916c;
                if (i3 == Integer.MAX_VALUE) {
                    subscription.request(Long.MAX_VALUE);
                } else {
                    subscription.request(i3);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (decrementAndGet() == 0) {
                if (this.f170918f.get() != null) {
                    this.f170915b.onError(this.f170918f.m150437b());
                } else {
                    this.f170915b.onComplete();
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f170917d) {
                if (!this.f170918f.m150436a(th)) {
                    RxJavaPlugins.m150538s(th);
                    return;
                } else {
                    if (decrementAndGet() == 0) {
                        this.f170915b.onError(this.f170918f.m150437b());
                        return;
                    }
                    return;
                }
            }
            this.f170919g.dispose();
            if (!this.f170918f.m150436a(th)) {
                RxJavaPlugins.m150538s(th);
            } else if (getAndSet(0) > 0) {
                this.f170915b.onError(this.f170918f.m150437b());
            }
        }
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    public void mo149357c(CompletableObserver completableObserver) {
        this.f170912b.mo149366f(new CompletableMergeSubscriber(completableObserver, this.f170913c, this.f170914d));
    }
}
