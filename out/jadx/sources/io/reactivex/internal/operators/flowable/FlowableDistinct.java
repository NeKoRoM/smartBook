package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscribers.BasicFuseableSubscriber;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Collection;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableDistinct<T, K> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final Function f171374d;

    /* JADX INFO: renamed from: f */
    final Callable f171375f;

    /* JADX INFO: loaded from: classes8.dex */
    static final class DistinctSubscriber<T, K> extends BasicFuseableSubscriber<T, T> {

        /* JADX INFO: renamed from: h */
        final Collection f171376h;

        /* JADX INFO: renamed from: i */
        final Function f171377i;

        DistinctSubscriber(Subscriber subscriber, Function function, Collection collection) {
            super(subscriber);
            this.f171377i = function;
            this.f171376h = collection;
        }

        @Override // io.reactivex.internal.subscribers.BasicFuseableSubscriber, io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.f171376h.clear();
            super.clear();
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* JADX INFO: renamed from: j */
        public int mo149502j(int i3) {
            return m150390d(i3);
        }

        @Override // io.reactivex.internal.subscribers.BasicFuseableSubscriber, org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f174964f) {
                return;
            }
            this.f174964f = true;
            this.f171376h.clear();
            this.f174961b.onComplete();
        }

        @Override // io.reactivex.internal.subscribers.BasicFuseableSubscriber, org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f174964f) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f174964f = true;
            this.f171376h.clear();
            this.f174961b.onError(th);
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
                if (this.f171376h.add(ObjectHelper.m149532d(this.f171377i.apply(obj), "The keySelector returned a null key"))) {
                    this.f174961b.onNext(obj);
                } else {
                    this.f174962c.request(1L);
                }
            } catch (Throwable th) {
                m150389c(th);
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
            Object objPoll;
            while (true) {
                objPoll = this.f174963d.poll();
                if (objPoll == null || this.f171376h.add(ObjectHelper.m149532d(this.f171377i.apply(objPoll), "The keySelector returned a null key"))) {
                    break;
                }
                if (this.f174965g == 2) {
                    this.f174962c.request(1L);
                }
            }
            return objPoll;
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        try {
            this.f171006c.m149379v(new DistinctSubscriber(subscriber, this.f171374d, (Collection) ObjectHelper.m149532d(this.f171375f.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            EmptySubscription.m150412b(th, subscriber);
        }
    }
}
