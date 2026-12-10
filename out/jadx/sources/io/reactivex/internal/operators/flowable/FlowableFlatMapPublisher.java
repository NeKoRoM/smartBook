package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableFlatMapPublisher<T, U> extends Flowable<U> {

    /* JADX INFO: renamed from: c */
    final Publisher f171523c;

    /* JADX INFO: renamed from: d */
    final Function f171524d;

    /* JADX INFO: renamed from: f */
    final boolean f171525f;

    /* JADX INFO: renamed from: g */
    final int f171526g;

    /* JADX INFO: renamed from: h */
    final int f171527h;

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        if (FlowableScalarXMap.m149827a(this.f171523c, subscriber, this.f171524d)) {
            return;
        }
        this.f171523c.mo149366f(FlowableFlatMap.m149650z(subscriber, this.f171524d, this.f171525f, this.f171526g, this.f171527h));
    }
}
