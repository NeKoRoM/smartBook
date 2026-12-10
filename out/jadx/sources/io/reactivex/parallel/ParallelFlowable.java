package io.reactivex.parallel;

import io.reactivex.internal.subscriptions.EmptySubscription;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ParallelFlowable<T> {
    /* JADX INFO: renamed from: a */
    public abstract int mo150253a();

    /* JADX INFO: renamed from: b */
    public abstract void mo150254b(Subscriber[] subscriberArr);

    /* JADX INFO: renamed from: c */
    protected final boolean m150517c(Subscriber[] subscriberArr) {
        int iMo150253a = mo150253a();
        if (subscriberArr.length == iMo150253a) {
            return true;
        }
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException("parallelism = " + iMo150253a + ", subscribers = " + subscriberArr.length);
        for (Subscriber subscriber : subscriberArr) {
            EmptySubscription.m150412b(illegalArgumentException, subscriber);
        }
        return false;
    }
}
