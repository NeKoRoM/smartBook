package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.observers.LambdaConsumerIntrospection;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes4.dex */
public final class LambdaSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T>, Subscription, Disposable, LambdaConsumerIntrospection {

    /* JADX INFO: renamed from: b */
    final Consumer f174994b;

    /* JADX INFO: renamed from: c */
    final Consumer f174995c;

    /* JADX INFO: renamed from: d */
    final Action f174996d;

    /* JADX INFO: renamed from: f */
    final Consumer f174997f;

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        SubscriptionHelper.m150419a(this);
    }

    @Override // io.reactivex.disposables.Disposable
    /* JADX INFO: renamed from: d */
    public boolean mo149435d() {
        return get() == SubscriptionHelper.CANCELLED;
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        cancel();
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    /* JADX INFO: renamed from: e */
    public void mo149384e(Subscription subscription) {
        if (SubscriptionHelper.m150424g(this, subscription)) {
            try {
                this.f174997f.accept(this);
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                subscription.cancel();
                onError(th);
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        Subscription subscription = get();
        SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
        if (subscription != subscriptionHelper) {
            lazySet(subscriptionHelper);
            try {
                this.f174996d.run();
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                RxJavaPlugins.m150538s(th);
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th) {
        Subscription subscription = get();
        SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
        if (subscription == subscriptionHelper) {
            RxJavaPlugins.m150538s(th);
            return;
        }
        lazySet(subscriptionHelper);
        try {
            this.f174995c.accept(th);
        } catch (Throwable th2) {
            Exceptions.m149474b(th2);
            RxJavaPlugins.m150538s(new CompositeException(th, th2));
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(Object obj) {
        if (mo149435d()) {
            return;
        }
        try {
            this.f174994b.accept(obj);
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            get().cancel();
            onError(th);
        }
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j3) {
        get().request(j3);
    }
}
