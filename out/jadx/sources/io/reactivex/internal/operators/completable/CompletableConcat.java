package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes.dex */
public final class CompletableConcat extends Completable {

    /* JADX INFO: renamed from: b */
    final Publisher f170837b;

    /* JADX INFO: renamed from: c */
    final int f170838c;

    /* JADX INFO: loaded from: classes13.dex */
    static final class CompletableConcatSubscriber extends AtomicInteger implements FlowableSubscriber<CompletableSource>, Disposable {

        /* JADX INFO: renamed from: b */
        final CompletableObserver f170839b;

        /* JADX INFO: renamed from: c */
        final int f170840c;

        /* JADX INFO: renamed from: d */
        final int f170841d;

        /* JADX INFO: renamed from: f */
        final ConcatInnerObserver f170842f = new ConcatInnerObserver(this);

        /* JADX INFO: renamed from: g */
        final AtomicBoolean f170843g = new AtomicBoolean();

        /* JADX INFO: renamed from: h */
        int f170844h;

        /* JADX INFO: renamed from: i */
        int f170845i;

        /* JADX INFO: renamed from: j */
        SimpleQueue f170846j;

        /* JADX INFO: renamed from: k */
        Subscription f170847k;

        /* JADX INFO: renamed from: l */
        volatile boolean f170848l;

        /* JADX INFO: renamed from: m */
        volatile boolean f170849m;

        /* JADX INFO: loaded from: classes2.dex */
        static final class ConcatInnerObserver extends AtomicReference<Disposable> implements CompletableObserver {

            /* JADX INFO: renamed from: b */
            final CompletableConcatSubscriber f170850b;

            ConcatInnerObserver(CompletableConcatSubscriber completableConcatSubscriber) {
                this.f170850b = completableConcatSubscriber;
            }

            @Override // io.reactivex.CompletableObserver
            /* JADX INFO: renamed from: a */
            public void mo149358a(Disposable disposable) {
                DisposableHelper.m149489c(this, disposable);
            }

            @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
            public void onComplete() {
                this.f170850b.m149563b();
            }

            @Override // io.reactivex.CompletableObserver
            public void onError(Throwable th) {
                this.f170850b.m149564c(th);
            }
        }

        CompletableConcatSubscriber(CompletableObserver completableObserver, int i3) {
            this.f170839b = completableObserver;
            this.f170840c = i3;
            this.f170841d = i3 - (i3 >> 2);
        }

        /* JADX INFO: renamed from: a */
        void m149562a() {
            if (getAndIncrement() != 0) {
                return;
            }
            while (!mo149435d()) {
                if (!this.f170849m) {
                    boolean z2 = this.f170848l;
                    try {
                        CompletableSource completableSource = (CompletableSource) this.f170846j.poll();
                        boolean z3 = completableSource == null;
                        if (z2 && z3) {
                            if (this.f170843g.compareAndSet(false, true)) {
                                this.f170839b.onComplete();
                                return;
                            }
                            return;
                        } else if (!z3) {
                            this.f170849m = true;
                            completableSource.mo149356b(this.f170842f);
                            m149566g();
                        }
                    } catch (Throwable th) {
                        Exceptions.m149474b(th);
                        m149564c(th);
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        void m149563b() {
            this.f170849m = false;
            m149562a();
        }

        /* JADX INFO: renamed from: c */
        void m149564c(Throwable th) {
            if (!this.f170843g.compareAndSet(false, true)) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f170847k.cancel();
                this.f170839b.onError(th);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return DisposableHelper.m149488b(this.f170842f.get());
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f170847k.cancel();
            DisposableHelper.m149487a(this.f170842f);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f170847k, subscription)) {
                this.f170847k = subscription;
                int i3 = this.f170840c;
                long j3 = i3 == Integer.MAX_VALUE ? Long.MAX_VALUE : i3;
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int iMo149502j = queueSubscription.mo149502j(3);
                    if (iMo149502j == 1) {
                        this.f170844h = iMo149502j;
                        this.f170846j = queueSubscription;
                        this.f170848l = true;
                        this.f170839b.mo149358a(this);
                        m149562a();
                        return;
                    }
                    if (iMo149502j == 2) {
                        this.f170844h = iMo149502j;
                        this.f170846j = queueSubscription;
                        this.f170839b.mo149358a(this);
                        subscription.request(j3);
                        return;
                    }
                }
                if (this.f170840c == Integer.MAX_VALUE) {
                    this.f170846j = new SpscLinkedArrayQueue(Flowable.m149361a());
                } else {
                    this.f170846j = new SpscArrayQueue(this.f170840c);
                }
                this.f170839b.mo149358a(this);
                subscription.request(j3);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void onNext(CompletableSource completableSource) {
            if (this.f170844h != 0 || this.f170846j.offer(completableSource)) {
                m149562a();
            } else {
                onError(new MissingBackpressureException());
            }
        }

        /* JADX INFO: renamed from: g */
        void m149566g() {
            if (this.f170844h != 1) {
                int i3 = this.f170845i + 1;
                if (i3 != this.f170841d) {
                    this.f170845i = i3;
                } else {
                    this.f170845i = 0;
                    this.f170847k.request(i3);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f170848l = true;
            m149562a();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (!this.f170843g.compareAndSet(false, true)) {
                RxJavaPlugins.m150538s(th);
            } else {
                DisposableHelper.m149487a(this.f170842f);
                this.f170839b.onError(th);
            }
        }
    }

    @Override // io.reactivex.Completable
    /* JADX INFO: renamed from: c */
    public void mo149357c(CompletableObserver completableObserver) {
        this.f170837b.mo149366f(new CompletableConcatSubscriber(completableObserver, this.f170838c));
    }
}
