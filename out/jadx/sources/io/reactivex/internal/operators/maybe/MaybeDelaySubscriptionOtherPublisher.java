package io.reactivex.internal.operators.maybe;

import io.reactivex.FlowableSubscriber;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class MaybeDelaySubscriptionOtherPublisher<T, U> extends AbstractMaybeWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final Publisher f172626c;

    /* JADX INFO: loaded from: classes2.dex */
    static final class DelayMaybeObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T> {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f172627b;

        DelayMaybeObserver(MaybeObserver maybeObserver) {
            this.f172627b = maybeObserver;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            DisposableHelper.m149492i(this, disposable);
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            this.f172627b.onComplete();
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            this.f172627b.onError(th);
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            this.f172627b.onSuccess(obj);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class OtherSubscriber<T> implements FlowableSubscriber<Object>, Disposable {

        /* JADX INFO: renamed from: b */
        final DelayMaybeObserver f172628b;

        /* JADX INFO: renamed from: c */
        MaybeSource f172629c;

        /* JADX INFO: renamed from: d */
        Subscription f172630d;

        OtherSubscriber(MaybeObserver maybeObserver, MaybeSource maybeSource) {
            this.f172628b = new DelayMaybeObserver(maybeObserver);
            this.f172629c = maybeSource;
        }

        /* JADX INFO: renamed from: a */
        void m149902a() {
            MaybeSource maybeSource = this.f172629c;
            this.f172629c = null;
            maybeSource.mo149385b(this.f172628b);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return DisposableHelper.m149488b(this.f172628b.get());
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f172630d.cancel();
            this.f172630d = SubscriptionHelper.CANCELLED;
            DisposableHelper.m149487a(this.f172628b);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f172630d, subscription)) {
                this.f172630d = subscription;
                this.f172628b.f172627b.mo149387a(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            Subscription subscription = this.f172630d;
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (subscription != subscriptionHelper) {
                this.f172630d = subscriptionHelper;
                m149902a();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            Subscription subscription = this.f172630d;
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (subscription == subscriptionHelper) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f172630d = subscriptionHelper;
                this.f172628b.f172627b.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            Subscription subscription = this.f172630d;
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (subscription != subscriptionHelper) {
                subscription.cancel();
                this.f172630d = subscriptionHelper;
                m149902a();
            }
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        this.f172626c.mo149366f(new OtherSubscriber(maybeObserver, this.f172558b));
    }
}
