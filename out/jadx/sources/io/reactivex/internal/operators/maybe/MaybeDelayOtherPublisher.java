package io.reactivex.internal.operators.maybe;

import io.reactivex.FlowableSubscriber;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes6.dex */
public final class MaybeDelayOtherPublisher<T, U> extends AbstractMaybeWithUpstream<T, T> {

    /* JADX INFO: renamed from: c */
    final Publisher f172619c;

    /* JADX INFO: loaded from: classes.dex */
    static final class DelayMaybeObserver<T, U> implements MaybeObserver<T>, Disposable {

        /* JADX INFO: renamed from: b */
        final OtherSubscriber f172620b;

        /* JADX INFO: renamed from: c */
        final Publisher f172621c;

        /* JADX INFO: renamed from: d */
        Disposable f172622d;

        DelayMaybeObserver(MaybeObserver maybeObserver, Publisher publisher) {
            this.f172620b = new OtherSubscriber(maybeObserver);
            this.f172621c = publisher;
        }

        @Override // io.reactivex.MaybeObserver
        /* JADX INFO: renamed from: a */
        public void mo149387a(Disposable disposable) {
            if (DisposableHelper.m149494k(this.f172622d, disposable)) {
                this.f172622d = disposable;
                this.f172620b.f172623b.mo149387a(this);
            }
        }

        /* JADX INFO: renamed from: b */
        void m149901b() {
            this.f172621c.mo149366f(this.f172620b);
        }

        @Override // io.reactivex.disposables.Disposable
        /* JADX INFO: renamed from: d */
        public boolean mo149435d() {
            return this.f172620b.get() == SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.f172622d.dispose();
            this.f172622d = DisposableHelper.DISPOSED;
            SubscriptionHelper.m150419a(this.f172620b);
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            this.f172622d = DisposableHelper.DISPOSED;
            m149901b();
        }

        @Override // io.reactivex.MaybeObserver
        public void onError(Throwable th) {
            this.f172622d = DisposableHelper.DISPOSED;
            this.f172620b.f172625d = th;
            m149901b();
        }

        @Override // io.reactivex.MaybeObserver
        public void onSuccess(Object obj) {
            this.f172622d = DisposableHelper.DISPOSED;
            this.f172620b.f172624c = obj;
            m149901b();
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class OtherSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<Object> {

        /* JADX INFO: renamed from: b */
        final MaybeObserver f172623b;

        /* JADX INFO: renamed from: c */
        Object f172624c;

        /* JADX INFO: renamed from: d */
        Throwable f172625d;

        OtherSubscriber(MaybeObserver maybeObserver) {
            this.f172623b = maybeObserver;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            SubscriptionHelper.m150425i(this, subscription, Long.MAX_VALUE);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            Throwable th = this.f172625d;
            if (th != null) {
                this.f172623b.onError(th);
                return;
            }
            Object obj = this.f172624c;
            if (obj != null) {
                this.f172623b.onSuccess(obj);
            } else {
                this.f172623b.onComplete();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            Throwable th2 = this.f172625d;
            if (th2 == null) {
                this.f172623b.onError(th);
            } else {
                this.f172623b.onError(new CompositeException(th2, th));
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            Subscription subscription = get();
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (subscription != subscriptionHelper) {
                lazySet(subscriptionHelper);
                subscription.cancel();
                onComplete();
            }
        }
    }

    @Override // io.reactivex.Maybe
    /* JADX INFO: renamed from: c */
    protected void mo149386c(MaybeObserver maybeObserver) {
        this.f172558b.mo149385b(new DelayMaybeObserver(maybeObserver, this.f172619c));
    }
}
