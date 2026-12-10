package io.reactivex.internal.operators.parallel;

import io.reactivex.parallel.ParallelFlowable;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes11.dex */
public final class ParallelFromArray<T> extends ParallelFlowable<T> {

    /* JADX INFO: renamed from: a */
    final Publisher[] f174445a;

    @Override // io.reactivex.parallel.ParallelFlowable
    /* JADX INFO: renamed from: a */
    public int mo150253a() {
        return this.f174445a.length;
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    /* JADX INFO: renamed from: b */
    public void mo150254b(Subscriber[] subscriberArr) {
        if (m150517c(subscriberArr)) {
            int length = subscriberArr.length;
            for (int i3 = 0; i3 < length; i3++) {
                this.f174445a[i3].mo149366f(subscriberArr[i3]);
            }
        }
    }
}
