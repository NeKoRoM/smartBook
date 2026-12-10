package io.reactivex.internal.operators.single;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.NoSuchElementException;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes2.dex */
public final class SingleFromPublisher<T> extends Single<T> {

    /* JADX INFO: renamed from: b */
    final Publisher f174718b;

    /* JADX INFO: loaded from: classes13.dex */
    static final class ToSingleObserver<T> implements FlowableSubscriber<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f174719b;

        /* JADX INFO: renamed from: c */
        Subscription f174720c;

        /* JADX INFO: renamed from: d */
        Object f174721d;

        /* JADX INFO: renamed from: f */
        boolean f174722f;

        /* JADX INFO: renamed from: g */
        volatile boolean f174723g;

        ToSingleObserver(SingleObserver singleObserver) {
            this.f174719b = singleObserver;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f174723g;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f174723g = true;
            this.f174720c.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f174720c, subscription)) {
                this.f174720c = subscription;
                this.f174719b.mo149442a(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f174722f) {
                return;
            }
            this.f174722f = true;
            Object obj = this.f174721d;
            this.f174721d = null;
            if (obj == null) {
                this.f174719b.onError(new NoSuchElementException("The source Publisher is empty"));
            } else {
                this.f174719b.onSuccess(obj);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f174722f) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f174722f = true;
            this.f174721d = null;
            this.f174719b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f174722f) {
                return;
            }
            if (this.f174721d == null) {
                this.f174721d = obj;
                return;
            }
            this.f174720c.cancel();
            this.f174722f = true;
            this.f174721d = null;
            this.f174719b.onError(new IndexOutOfBoundsException("Too many elements in the Publisher"));
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        this.f174718b.mo149366f(new ToSingleObserver(singleObserver));
    }
}
