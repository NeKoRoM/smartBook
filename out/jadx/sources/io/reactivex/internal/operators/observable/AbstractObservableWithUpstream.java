package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.internal.fuseable.HasUpstreamObservableSource;

/* JADX INFO: loaded from: classes12.dex */
abstract class AbstractObservableWithUpstream<T, U> extends Observable<U> implements HasUpstreamObservableSource<T> {

    /* JADX INFO: renamed from: b */
    protected final ObservableSource f173099b;

    AbstractObservableWithUpstream(ObservableSource observableSource) {
        this.f173099b = observableSource;
    }
}
