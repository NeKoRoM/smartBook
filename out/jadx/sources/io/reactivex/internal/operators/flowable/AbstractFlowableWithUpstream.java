package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.HasUpstreamPublisher;

/* JADX INFO: loaded from: classes8.dex */
abstract class AbstractFlowableWithUpstream<T, R> extends Flowable<R> implements HasUpstreamPublisher<T> {

    /* JADX INFO: renamed from: c */
    protected final Flowable f171006c;

    AbstractFlowableWithUpstream(Flowable flowable) {
        this.f171006c = (Flowable) ObjectHelper.m149532d(flowable, "source is null");
    }
}
