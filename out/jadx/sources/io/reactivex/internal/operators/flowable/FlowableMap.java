package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscribers.BasicFuseableConditionalSubscriber;
import io.reactivex.internal.subscribers.BasicFuseableSubscriber;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableMap<T, U> extends AbstractFlowableWithUpstream<T, U> {

    /* JADX INFO: renamed from: d */
    final Function f171741d;

    /* JADX INFO: loaded from: classes3.dex */
    static final class MapConditionalSubscriber<T, U> extends BasicFuseableConditionalSubscriber<T, U> {

        /* JADX INFO: renamed from: h */
        final Function f171742h;

        MapConditionalSubscriber(ConditionalSubscriber conditionalSubscriber, Function function) {
            super(conditionalSubscriber);
            this.f171742h = function;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* JADX INFO: renamed from: j */
        public int mo149502j(int i3) {
            return m150386d(i3);
        }

        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        /* JADX INFO: renamed from: n */
        public boolean mo149534n(Object obj) {
            if (this.f174959f) {
                return false;
            }
            try {
                return this.f174956b.mo149534n(ObjectHelper.m149532d(this.f171742h.apply(obj), "The mapper function returned a null value."));
            } catch (Throwable th) {
                m150385c(th);
                return true;
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f174959f) {
                return;
            }
            if (this.f174960g != 0) {
                this.f174956b.onNext(null);
                return;
            }
            try {
                this.f174956b.onNext(ObjectHelper.m149532d(this.f171742h.apply(obj), "The mapper function returned a null value."));
            } catch (Throwable th) {
                m150385c(th);
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
            Object objPoll = this.f174958d.poll();
            if (objPoll != null) {
                return ObjectHelper.m149532d(this.f171742h.apply(objPoll), "The mapper function returned a null value.");
            }
            return null;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class MapSubscriber<T, U> extends BasicFuseableSubscriber<T, U> {

        /* JADX INFO: renamed from: h */
        final Function f171743h;

        MapSubscriber(Subscriber subscriber, Function function) {
            super(subscriber);
            this.f171743h = function;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* JADX INFO: renamed from: j */
        public int mo149502j(int i3) {
            return m150390d(i3);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (this.f174964f) {
                return;
            }
            if (this.f174965g != 0) {
                this.f174961b.onNext(null);
                return;
            }
            try {
                this.f174961b.onNext(ObjectHelper.m149532d(this.f171743h.apply(obj), "The mapper function returned a null value."));
            } catch (Throwable th) {
                m150389c(th);
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
            Object objPoll = this.f174963d.poll();
            if (objPoll != null) {
                return ObjectHelper.m149532d(this.f171743h.apply(objPoll), "The mapper function returned a null value.");
            }
            return null;
        }
    }

    public FlowableMap(Flowable flowable, Function function) {
        super(flowable);
        this.f171741d = function;
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        if (subscriber instanceof ConditionalSubscriber) {
            this.f171006c.m149379v(new MapConditionalSubscriber((ConditionalSubscriber) subscriber, this.f171741d));
        } else {
            this.f171006c.m149379v(new MapSubscriber(subscriber, this.f171741d));
        }
    }
}
