package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableElementAtMaybe<T> extends Maybe<T> implements FuseToFlowable<T> {

    /* JADX INFO: renamed from: b */
    final Flowable f171431b;

    /* JADX INFO: renamed from: c */
    final long f171432c;

    /* JADX INFO: loaded from: classes9.dex */
    static final class ElementAtSubscriber<T> implements FlowableSubscriber<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f171433b;

        /* JADX INFO: renamed from: c */
        final long f171434c;

        /* JADX INFO: renamed from: d */
        Subscription f171435d;

        /* JADX INFO: renamed from: f */
        long f171436f;

        /* JADX INFO: renamed from: g */
        boolean f171437g;

        ElementAtSubscriber(MaybeObserver maybeObserver, long j3) {
            this.f171433b = maybeObserver;
            this.f171434c = j3;
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f171435d == SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f171435d.cancel();
            this.f171435d = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            if (SubscriptionHelper.m150427k(this.f171435d, subscription)) {
                this.f171435d = subscription;
                this.f171433b.mo149387a(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f171435d = SubscriptionHelper.CANCELLED;
            if (this.f171437g) {
                return;
            }
            this.f171437g = true;
            this.f171433b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f171437g) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f171437g = true;
            this.f171435d = SubscriptionHelper.CANCELLED;
            this.f171433b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f171437g) {
                return;
            }
            long j3 = this.f171436f;
            if (j3 != this.f171434c) {
                this.f171436f = j3 + 1;
                return;
            }
            this.f171437g = true;
            this.f171435d.cancel();
            this.f171435d = SubscriptionHelper.CANCELLED;
            this.f171433b.onSuccess(obj);
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        this.f171431b.m149379v(new ElementAtSubscriber(maybeObserver, this.f171432c));
    }
}
