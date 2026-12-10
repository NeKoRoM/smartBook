package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.EmptySubscription;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowableError<T> extends Flowable<T> {

    /* JADX INFO: renamed from: c */
    final Callable f171448c;

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    public void mo149380w(Subscriber subscriber) {
        try {
            th = (Throwable) ObjectHelper.m149532d(this.f171448c.call(), "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
        } catch (Throwable th) {
            th = th;
            Exceptions.m149474b(th);
        }
        EmptySubscription.m150412b(th, subscriber);
    }
}
