package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import io.reactivex.internal.util.ErrorMode;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableConcatMapEagerPublisher<T, R> extends Flowable<R> {

    /* JADX INFO: renamed from: c */
    final Publisher f171276c;

    /* JADX INFO: renamed from: d */
    final Function f171277d;

    /* JADX INFO: renamed from: f */
    final int f171278f;

    /* JADX INFO: renamed from: g */
    final int f171279g;

    /* JADX INFO: renamed from: h */
    final ErrorMode f171280h;

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        this.f171276c.mo149366f(new FlowableConcatMapEager.ConcatMapEagerDelayErrorSubscriber(subscriber, this.f171277d, this.f171278f, this.f171279g, this.f171280h));
    }
}
