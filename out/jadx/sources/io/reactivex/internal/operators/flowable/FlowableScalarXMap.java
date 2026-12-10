package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.ScalarSubscription;
import java.util.concurrent.Callable;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableScalarXMap {

    /* JADX INFO: loaded from: classes11.dex */
    static final class ScalarXMapFlowable<T, R> extends Flowable<R> {

        /* JADX INFO: renamed from: c */
        final Object f172078c;

        /* JADX INFO: renamed from: d */
        final Function f172079d;

        @Override // io.reactivex.Flowable
        /* JADX INFO: renamed from: w */
        public void mo149380w(Subscriber subscriber) {
            try {
                Publisher publisher = (Publisher) ObjectHelper.m149532d(this.f172079d.apply(this.f172078c), "The mapper returned a null Publisher");
                if (!(publisher instanceof Callable)) {
                    publisher.mo149366f(subscriber);
                    return;
                }
                try {
                    Object objCall = ((Callable) publisher).call();
                    if (objCall == null) {
                        EmptySubscription.m150411a(subscriber);
                    } else {
                        subscriber.mo149384e(new ScalarSubscription(subscriber, objCall));
                    }
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    EmptySubscription.m150412b(th, subscriber);
                }
            } catch (Throwable th2) {
                EmptySubscription.m150412b(th2, subscriber);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m149827a(Publisher publisher, Subscriber subscriber, Function function) {
        if (!(publisher instanceof Callable)) {
            return false;
        }
        try {
            Object objCall = ((Callable) publisher).call();
            if (objCall == null) {
                EmptySubscription.m150411a(subscriber);
                return true;
            }
            try {
                Publisher publisher2 = (Publisher) ObjectHelper.m149532d(function.apply(objCall), "The mapper returned a null Publisher");
                if (publisher2 instanceof Callable) {
                    try {
                        Object objCall2 = ((Callable) publisher2).call();
                        if (objCall2 == null) {
                            EmptySubscription.m150411a(subscriber);
                            return true;
                        }
                        subscriber.mo149384e(new ScalarSubscription(subscriber, objCall2));
                    } catch (Throwable th) {
                        Exceptions.m149474b(th);
                        EmptySubscription.m150412b(th, subscriber);
                        return true;
                    }
                } else {
                    publisher2.mo149366f(subscriber);
                }
                return true;
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                EmptySubscription.m150412b(th2, subscriber);
                return true;
            }
        } catch (Throwable th3) {
            Exceptions.m149474b(th3);
            EmptySubscription.m150412b(th3, subscriber);
            return true;
        }
    }
}
