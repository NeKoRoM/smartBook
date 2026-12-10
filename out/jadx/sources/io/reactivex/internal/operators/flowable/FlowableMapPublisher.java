package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableMapPublisher<T, U> extends Flowable<U> {

    /* JADX INFO: renamed from: c */
    final Publisher f171750c;

    /* JADX INFO: renamed from: d */
    final Function f171751d;

    public FlowableMapPublisher(Publisher publisher, Function function) {
        this.f171750c = publisher;
        this.f171751d = function;
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171750c.mo149366f(new FlowableMap.MapSubscriber(subscriber, this.f171751d));
    }
}
