package io.reactivex.processors;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import org.reactivestreams.Processor;

/* JADX INFO: loaded from: classes5.dex */
public abstract class FlowableProcessor<T> extends Flowable<T> implements Processor<T, T>, FlowableSubscriber<T> {
    /* JADX INFO: renamed from: z */
    public final FlowableProcessor m150555z() {
        return this instanceof SerializedProcessor ? this : new SerializedProcessor(this);
    }
}
