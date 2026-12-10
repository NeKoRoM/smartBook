package io.reactivex.internal.subscriptions;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.exceptions.ProtocolViolationException;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes13.dex */
public enum SubscriptionHelper implements Subscription {
    CANCELLED;

    /* JADX INFO: renamed from: a */
    public static boolean m150419a(AtomicReference atomicReference) {
        Subscription subscription;
        Subscription subscription2 = (Subscription) atomicReference.get();
        SubscriptionHelper subscriptionHelper = CANCELLED;
        if (subscription2 == subscriptionHelper || (subscription = (Subscription) atomicReference.getAndSet(subscriptionHelper)) == subscriptionHelper) {
            return false;
        }
        if (subscription == null) {
            return true;
        }
        subscription.cancel();
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static void m150420b(AtomicReference atomicReference, AtomicLong atomicLong, long j3) {
        Subscription subscription = (Subscription) atomicReference.get();
        if (subscription != null) {
            subscription.request(j3);
            return;
        }
        if (m150426j(j3)) {
            BackpressureHelper.m150438a(atomicLong, j3);
            Subscription subscription2 = (Subscription) atomicReference.get();
            if (subscription2 != null) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet != 0) {
                    subscription2.request(andSet);
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m150421c(AtomicReference atomicReference, AtomicLong atomicLong, Subscription subscription) {
        if (!m150424g(atomicReference, subscription)) {
            return false;
        }
        long andSet = atomicLong.getAndSet(0L);
        if (andSet == 0) {
            return true;
        }
        subscription.request(andSet);
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static void m150422d(long j3) {
        RxJavaPlugins.m150538s(new ProtocolViolationException("More produced than requested: " + j3));
    }

    /* JADX INFO: renamed from: e */
    public static void m150423e() {
        RxJavaPlugins.m150538s(new ProtocolViolationException("Subscription already set!"));
    }

    /* JADX INFO: renamed from: g */
    public static boolean m150424g(AtomicReference atomicReference, Subscription subscription) {
        ObjectHelper.m149532d(subscription, "s is null");
        if (AbstractC0565k.m3758a(atomicReference, null, subscription)) {
            return true;
        }
        subscription.cancel();
        if (atomicReference.get() == CANCELLED) {
            return false;
        }
        m150423e();
        return false;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m150425i(AtomicReference atomicReference, Subscription subscription, long j3) {
        if (!m150424g(atomicReference, subscription)) {
            return false;
        }
        subscription.request(j3);
        return true;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m150426j(long j3) {
        if (j3 > 0) {
            return true;
        }
        RxJavaPlugins.m150538s(new IllegalArgumentException("n > 0 required but it was " + j3));
        return false;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m150427k(Subscription subscription, Subscription subscription2) {
        if (subscription2 == null) {
            RxJavaPlugins.m150538s(new NullPointerException("next is null"));
            return false;
        }
        if (subscription == null) {
            return true;
        }
        subscription2.cancel();
        m150423e();
        return false;
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j3) {
    }
}
