package io.reactivex.internal.util;

import androidx.compose.animation.core.AbstractC0565k;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.ProtocolViolationException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes6.dex */
public final class EndConsumerHelper {
    /* JADX INFO: renamed from: a */
    public static String m150449a(String str) {
        return "It is not allowed to subscribe with a(n) " + str + " multiple times. Please create a fresh instance of " + str + " and subscribe that to the target source instead.";
    }

    /* JADX INFO: renamed from: b */
    public static void m150450b(Class cls) {
        RxJavaPlugins.m150538s(new ProtocolViolationException(m150449a(cls.getName())));
    }

    /* JADX INFO: renamed from: c */
    public static boolean m150451c(AtomicReference atomicReference, Disposable disposable, Class cls) {
        ObjectHelper.m149532d(disposable, "next is null");
        if (AbstractC0565k.m3758a(atomicReference, null, disposable)) {
            return true;
        }
        disposable.dispose();
        if (atomicReference.get() == DisposableHelper.DISPOSED) {
            return false;
        }
        m150450b(cls);
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m150452d(AtomicReference atomicReference, Subscription subscription, Class cls) {
        ObjectHelper.m149532d(subscription, "next is null");
        if (AbstractC0565k.m3758a(atomicReference, null, subscription)) {
            return true;
        }
        subscription.cancel();
        if (atomicReference.get() == SubscriptionHelper.CANCELLED) {
            return false;
        }
        m150450b(cls);
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m150453e(Disposable disposable, Disposable disposable2, Class cls) {
        ObjectHelper.m149532d(disposable2, "next is null");
        if (disposable == null) {
            return true;
        }
        disposable2.dispose();
        if (disposable == DisposableHelper.DISPOSED) {
            return false;
        }
        m150450b(cls);
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m150454f(Subscription subscription, Subscription subscription2, Class cls) {
        ObjectHelper.m149532d(subscription2, "next is null");
        if (subscription == null) {
            return true;
        }
        subscription2.cancel();
        if (subscription == SubscriptionHelper.CANCELLED) {
            return false;
        }
        m150450b(cls);
        return false;
    }
}
