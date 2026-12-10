package io.reactivex.internal.operators.flowable;

import io.reactivex.functions.BiPredicate;
import io.reactivex.functions.Function;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscribers.BasicFuseableConditionalSubscriber;
import io.reactivex.internal.subscribers.BasicFuseableSubscriber;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableDistinctUntilChanged<T, K> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final Function f171378d;

    /* JADX INFO: renamed from: f */
    final BiPredicate f171379f;

    /* JADX INFO: loaded from: classes14.dex */
    static final class DistinctUntilChangedConditionalSubscriber<T, K> extends BasicFuseableConditionalSubscriber<T, T> {

        /* JADX INFO: renamed from: h */
        final Function f171380h;

        /* JADX INFO: renamed from: i */
        final BiPredicate f171381i;

        /* JADX INFO: renamed from: j */
        Object f171382j;

        /* JADX INFO: renamed from: k */
        boolean f171383k;

        DistinctUntilChangedConditionalSubscriber(ConditionalSubscriber conditionalSubscriber, Function function, BiPredicate biPredicate) {
            super(conditionalSubscriber);
            this.f171380h = function;
            this.f171381i = biPredicate;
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
            if (this.f174960g != 0) {
                return this.f174956b.mo149534n(obj);
            }
            try {
                Object objApply = this.f171380h.apply(obj);
                if (this.f171383k) {
                    boolean zMo149476a = this.f171381i.mo149476a(this.f171382j, objApply);
                    this.f171382j = objApply;
                    if (zMo149476a) {
                        return false;
                    }
                } else {
                    this.f171383k = true;
                    this.f171382j = objApply;
                }
                this.f174956b.onNext(obj);
                return true;
            } catch (Throwable th) {
                m150385c(th);
                return true;
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (mo149534n(obj)) {
                return;
            }
            this.f174957c.request(1L);
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
            while (true) {
                Object objPoll = this.f174958d.poll();
                if (objPoll == null) {
                    return null;
                }
                Object objApply = this.f171380h.apply(objPoll);
                if (!this.f171383k) {
                    this.f171383k = true;
                    this.f171382j = objApply;
                    return objPoll;
                }
                if (!this.f171381i.mo149476a(this.f171382j, objApply)) {
                    this.f171382j = objApply;
                    return objPoll;
                }
                this.f171382j = objApply;
                if (this.f174960g != 1) {
                    this.f174957c.request(1L);
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class DistinctUntilChangedSubscriber<T, K> extends BasicFuseableSubscriber<T, T> implements ConditionalSubscriber<T> {

        /* JADX INFO: renamed from: h */
        final Function f171384h;

        /* JADX INFO: renamed from: i */
        final BiPredicate f171385i;

        /* JADX INFO: renamed from: j */
        Object f171386j;

        /* JADX INFO: renamed from: k */
        boolean f171387k;

        DistinctUntilChangedSubscriber(Subscriber subscriber, Function function, BiPredicate biPredicate) {
            super(subscriber);
            this.f171384h = function;
            this.f171385i = biPredicate;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* JADX INFO: renamed from: j */
        public int mo149502j(int i3) {
            return m150390d(i3);
        }

        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        /* JADX INFO: renamed from: n */
        public boolean mo149534n(Object obj) {
            if (this.f174964f) {
                return false;
            }
            if (this.f174965g != 0) {
                this.f174961b.onNext(obj);
                return true;
            }
            try {
                Object objApply = this.f171384h.apply(obj);
                if (this.f171387k) {
                    boolean zMo149476a = this.f171385i.mo149476a(this.f171386j, objApply);
                    this.f171386j = objApply;
                    if (zMo149476a) {
                        return false;
                    }
                } else {
                    this.f171387k = true;
                    this.f171386j = objApply;
                }
                this.f174961b.onNext(obj);
                return true;
            } catch (Throwable th) {
                m150389c(th);
                return true;
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            if (mo149534n(obj)) {
                return;
            }
            this.f174962c.request(1L);
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() {
            while (true) {
                Object objPoll = this.f174963d.poll();
                if (objPoll == null) {
                    return null;
                }
                Object objApply = this.f171384h.apply(objPoll);
                if (!this.f171387k) {
                    this.f171387k = true;
                    this.f171386j = objApply;
                    return objPoll;
                }
                if (!this.f171385i.mo149476a(this.f171386j, objApply)) {
                    this.f171386j = objApply;
                    return objPoll;
                }
                this.f171386j = objApply;
                if (this.f174965g != 1) {
                    this.f174962c.request(1L);
                }
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        if (subscriber instanceof ConditionalSubscriber) {
            this.f171006c.m149379v(new DistinctUntilChangedConditionalSubscriber((ConditionalSubscriber) subscriber, this.f171378d, this.f171379f));
        } else {
            this.f171006c.m149379v(new DistinctUntilChangedSubscriber(subscriber, this.f171378d, this.f171379f));
        }
    }
}
