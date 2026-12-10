package io.reactivex.internal.operators.single;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.ResumeSingleObserver;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes3.dex */
public final class SingleDelayWithPublisher<T, U> extends Single<T> {

    /* JADX INFO: renamed from: b */
    final SingleSource f174612b;

    /* JADX INFO: renamed from: c */
    final Publisher f174613c;

    /* JADX INFO: loaded from: classes9.dex */
    static final class OtherSubscriber<T, U> extends AtomicReference<Disposable> implements FlowableSubscriber<U>, Disposable {

        /* JADX INFO: renamed from: b */
        final SingleObserver f174614b;

        /* JADX INFO: renamed from: c */
        final SingleSource f174615c;

        /* JADX INFO: renamed from: d */
        boolean f174616d;

        /* JADX INFO: renamed from: f */
        Subscription f174617f;

        OtherSubscriber(SingleObserver singleObserver, SingleSource singleSource) {
            this.f174614b = singleObserver;
            this.f174615c = singleSource;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return DisposableHelper.m149488b(get());
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f174617f.cancel();
            DisposableHelper.m149487a(this);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f174617f, subscription)) {
                this.f174617f = subscription;
                this.f174614b.mo149442a(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f174616d) {
                return;
            }
            this.f174616d = true;
            this.f174615c.mo149440b(new ResumeSingleObserver(this, this.f174614b));
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f174616d) {
                RxJavaPlugins.m150538s(th);
            } else {
                this.f174616d = true;
                this.f174614b.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f174617f.cancel();
            onComplete();
        }
    }

    @Override // io.reactivex.Single
    /* JADX INFO: renamed from: c */
    protected void mo149441c(SingleObserver singleObserver) {
        this.f174613c.mo149366f(new OtherSubscriber(singleObserver, this.f174612b));
    }
}
