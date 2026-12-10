package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.flowables.ConnectableFlowable;
import io.reactivex.functions.Consumer;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableAutoConnect<T> extends Flowable<T> {

    /* JADX INFO: renamed from: c */
    final ConnectableFlowable f171066c;

    /* JADX INFO: renamed from: d */
    final int f171067d;

    /* JADX INFO: renamed from: f */
    final Consumer f171068f;

    /* JADX INFO: renamed from: g */
    final AtomicInteger f171069g;

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    public void mo149380w(Subscriber subscriber) {
        this.f171066c.mo149366f(subscriber);
        if (this.f171069g.incrementAndGet() == this.f171067d) {
            this.f171066c.mo149475z(this.f171068f);
        }
    }
}
