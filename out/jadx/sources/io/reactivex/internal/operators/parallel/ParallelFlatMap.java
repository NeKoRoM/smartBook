package io.reactivex.internal.operators.parallel;

import io.reactivex.functions.Function;
import io.reactivex.internal.operators.flowable.FlowableFlatMap;
import io.reactivex.parallel.ParallelFlowable;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes.dex */
public final class ParallelFlatMap<T, R> extends ParallelFlowable<R> {

    /* JADX INFO: renamed from: a */
    final ParallelFlowable f174440a;

    /* JADX INFO: renamed from: b */
    final Function f174441b;

    /* JADX INFO: renamed from: c */
    final boolean f174442c;

    /* JADX INFO: renamed from: d */
    final int f174443d;

    /* JADX INFO: renamed from: e */
    final int f174444e;

    @Override // io.reactivex.parallel.ParallelFlowable
    /* JADX INFO: renamed from: a */
    public int mo150253a() {
        return this.f174440a.mo150253a();
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    /* JADX INFO: renamed from: b */
    public void mo150254b(Subscriber[] subscriberArr) {
        if (m150517c(subscriberArr)) {
            int length = subscriberArr.length;
            Subscriber[] subscriberArr2 = new Subscriber[length];
            for (int i3 = 0; i3 < length; i3++) {
                subscriberArr2[i3] = FlowableFlatMap.m149650z(subscriberArr[i3], this.f174441b, this.f174442c, this.f174443d, this.f174444e);
            }
            this.f174440a.mo150254b(subscriberArr2);
        }
    }
}
