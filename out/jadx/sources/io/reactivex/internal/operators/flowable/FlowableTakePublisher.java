package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableTakePublisher<T> extends Flowable<T> {

    /* JADX INFO: renamed from: c */
    final Publisher f172253c;

    /* JADX INFO: renamed from: d */
    final long f172254d;

    public FlowableTakePublisher(Publisher publisher, long j3) {
        this.f172253c = publisher;
        this.f172254d = j3;
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f172253c.mo149366f(new FlowableTake.TakeSubscriber(subscriber, this.f172254d));
    }
}
