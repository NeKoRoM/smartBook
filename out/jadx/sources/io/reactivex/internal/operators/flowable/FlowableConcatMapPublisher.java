package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import io.reactivex.internal.util.ErrorMode;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes14.dex */
public final class FlowableConcatMapPublisher<T, R> extends Flowable<R> {

    /* JADX INFO: renamed from: c */
    final Publisher f171281c;

    /* JADX INFO: renamed from: d */
    final Function f171282d;

    /* JADX INFO: renamed from: f */
    final int f171283f;

    /* JADX INFO: renamed from: g */
    final ErrorMode f171284g;

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        if (FlowableScalarXMap.m149827a(this.f171281c, subscriber, this.f171282d)) {
            return;
        }
        this.f171281c.mo149366f(FlowableConcatMap.m149621z(subscriber, this.f171282d, this.f171283f, this.f171284g));
    }
}
