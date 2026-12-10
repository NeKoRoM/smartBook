package io.reactivex.internal.operators.flowable;

import io.reactivex.functions.Consumer;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscribers.BasicFuseableConditionalSubscriber;
import io.reactivex.internal.subscribers.BasicFuseableSubscriber;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableDoAfterNext<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final Consumer f171388d;

    /* JADX INFO: loaded from: classes2.dex */
    static final class DoAfterConditionalSubscriber<T> extends BasicFuseableConditionalSubscriber<T, T> {

        /* JADX INFO: renamed from: h */
        final Consumer f171389h;

        DoAfterConditionalSubscriber(ConditionalSubscriber conditionalSubscriber, Consumer consumer) {
            super(conditionalSubscriber);
            this.f171389h = consumer;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* JADX INFO: renamed from: j */
        public int mo149502j(int i3) {
            return m150386d(i3);
        }

        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        /* JADX INFO: renamed from: n */
        public boolean mo149534n(Object obj) {
            boolean zMo149534n = this.f174956b.mo149534n(obj);
            try {
                this.f171389h.accept(obj);
            } catch (Throwable th) {
                m150385c(th);
            }
            return zMo149534n;
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f174956b.onNext(obj);
            if (this.f174960g == 0) {
                try {
                    this.f171389h.accept(obj);
                } catch (Throwable th) {
                    m150385c(th);
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
            Object objPoll = this.f174958d.poll();
            if (objPoll != null) {
                this.f171389h.accept(objPoll);
            }
            return objPoll;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class DoAfterSubscriber<T> extends BasicFuseableSubscriber<T, T> {

        /* JADX INFO: renamed from: h */
        final Consumer f171390h;

        DoAfterSubscriber(Subscriber subscriber, Consumer consumer) {
            super(subscriber);
            this.f171390h = consumer;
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
            this.f174961b.onNext(obj);
            if (this.f174965g == 0) {
                try {
                    this.f171390h.accept(obj);
                } catch (Throwable th) {
                    m150389c(th);
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
            Object objPoll = this.f174963d.poll();
            if (objPoll != null) {
                this.f171390h.accept(objPoll);
            }
            return objPoll;
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        if (subscriber instanceof ConditionalSubscriber) {
            this.f171006c.m149379v(new DoAfterConditionalSubscriber((ConditionalSubscriber) subscriber, this.f171388d));
        } else {
            this.f171006c.m149379v(new DoAfterSubscriber(subscriber, this.f171388d));
        }
    }
}
