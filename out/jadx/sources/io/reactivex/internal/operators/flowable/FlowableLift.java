package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableOperator;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes3.dex */
public final class FlowableLift<R, T> extends AbstractFlowableWithUpstream<T, R> {

    /* JADX INFO: renamed from: d */
    final FlowableOperator f171736d;

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    public void mo149380w(Subscriber subscriber) {
        try {
            Subscriber subscriberM149383a = this.f171736d.m149383a(subscriber);
            if (subscriberM149383a != null) {
                this.f171006c.mo149366f(subscriberM149383a);
                return;
            }
            throw new NullPointerException("Operator " + this.f171736d + " returned a null Subscriber");
        } catch (NullPointerException e3) {
            throw e3;
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            RxJavaPlugins.m150538s(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }
}
