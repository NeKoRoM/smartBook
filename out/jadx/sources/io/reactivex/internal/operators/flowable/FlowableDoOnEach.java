package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscribers.BasicFuseableConditionalSubscriber;
import io.reactivex.internal.subscribers.BasicFuseableSubscriber;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes.dex */
public final class FlowableDoOnEach<T> extends AbstractFlowableWithUpstream<T, T> {

    /* JADX INFO: renamed from: d */
    final Consumer f171402d;

    /* JADX INFO: renamed from: f */
    final Consumer f171403f;

    /* JADX INFO: renamed from: g */
    final Action f171404g;

    /* JADX INFO: renamed from: h */
    final Action f171405h;

    /* JADX INFO: loaded from: classes3.dex */
    static final class DoOnEachConditionalSubscriber<T> extends BasicFuseableConditionalSubscriber<T, T> {

        /* JADX INFO: renamed from: h */
        final Consumer f171406h;

        /* JADX INFO: renamed from: i */
        final Consumer f171407i;

        /* JADX INFO: renamed from: j */
        final Action f171408j;

        /* JADX INFO: renamed from: k */
        final Action f171409k;

        DoOnEachConditionalSubscriber(ConditionalSubscriber conditionalSubscriber, Consumer consumer, Consumer consumer2, Action action, Action action2) {
            super(conditionalSubscriber);
            this.f171406h = consumer;
            this.f171407i = consumer2;
            this.f171408j = action;
            this.f171409k = action2;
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
                this.f171406h.accept(obj);
                return this.f174956b.mo149534n(obj);
            } catch (Throwable th) {
                m150385c(th);
                return false;
            }
        }

        @Override // io.reactivex.internal.subscribers.BasicFuseableConditionalSubscriber, org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f174959f) {
                return;
            }
            try {
                this.f171408j.run();
                this.f174959f = true;
                this.f174956b.onComplete();
                try {
                    this.f171409k.run();
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    RxJavaPlugins.m150538s(th);
                }
            } catch (Throwable th2) {
                m150385c(th2);
            }
        }

        @Override // io.reactivex.internal.subscribers.BasicFuseableConditionalSubscriber, org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f174959f) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f174959f = true;
            try {
                this.f171407i.accept(th);
                this.f174956b.onError(th);
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                this.f174956b.onError(new CompositeException(th, th2));
            }
            try {
                this.f171409k.run();
            } catch (Throwable th3) {
                Exceptions.m149474b(th3);
                RxJavaPlugins.m150538s(th3);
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
                this.f171406h.accept(obj);
                this.f174956b.onNext(obj);
            } catch (Throwable th) {
                m150385c(th);
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
            try {
                Object objPoll = this.f174958d.poll();
                if (objPoll != null) {
                    try {
                        this.f171406h.accept(objPoll);
                        this.f171409k.run();
                    } catch (Throwable th) {
                        try {
                            Exceptions.m149474b(th);
                            try {
                                this.f171407i.accept(th);
                                throw ExceptionHelper.m150457c(th);
                            } catch (Throwable th2) {
                                throw new CompositeException(th, th2);
                            }
                        } catch (Throwable th3) {
                            this.f171409k.run();
                            throw th3;
                        }
                    }
                } else if (this.f174960g == 1) {
                    this.f171408j.run();
                    this.f171409k.run();
                }
                return objPoll;
            } catch (Throwable th4) {
                Exceptions.m149474b(th4);
                try {
                    this.f171407i.accept(th4);
                    throw ExceptionHelper.m150457c(th4);
                } catch (Throwable th5) {
                    throw new CompositeException(th4, th5);
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class DoOnEachSubscriber<T> extends BasicFuseableSubscriber<T, T> {

        /* JADX INFO: renamed from: h */
        final Consumer f171410h;

        /* JADX INFO: renamed from: i */
        final Consumer f171411i;

        /* JADX INFO: renamed from: j */
        final Action f171412j;

        /* JADX INFO: renamed from: k */
        final Action f171413k;

        DoOnEachSubscriber(Subscriber subscriber, Consumer consumer, Consumer consumer2, Action action, Action action2) {
            super(subscriber);
            this.f171410h = consumer;
            this.f171411i = consumer2;
            this.f171412j = action;
            this.f171413k = action2;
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
            try {
                this.f171412j.run();
                this.f174964f = true;
                this.f174961b.onComplete();
                try {
                    this.f171413k.run();
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    RxJavaPlugins.m150538s(th);
                }
            } catch (Throwable th2) {
                m150389c(th2);
            }
        }

        @Override // io.reactivex.internal.subscribers.BasicFuseableSubscriber, org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f174964f) {
                RxJavaPlugins.m150538s(th);
                return;
            }
            this.f174964f = true;
            try {
                this.f171411i.accept(th);
                this.f174961b.onError(th);
            } catch (Throwable th2) {
                Exceptions.m149474b(th2);
                this.f174961b.onError(new CompositeException(th, th2));
            }
            try {
                this.f171413k.run();
            } catch (Throwable th3) {
                Exceptions.m149474b(th3);
                RxJavaPlugins.m150538s(th3);
            }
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
                this.f171410h.accept(obj);
                this.f174961b.onNext(obj);
            } catch (Throwable th) {
                m150389c(th);
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public Object poll() throws Exception {
            try {
                Object objPoll = this.f174963d.poll();
                if (objPoll != null) {
                    try {
                        this.f171410h.accept(objPoll);
                        this.f171413k.run();
                    } catch (Throwable th) {
                        try {
                            Exceptions.m149474b(th);
                            try {
                                this.f171411i.accept(th);
                                throw ExceptionHelper.m150457c(th);
                            } catch (Throwable th2) {
                                throw new CompositeException(th, th2);
                            }
                        } catch (Throwable th3) {
                            this.f171413k.run();
                            throw th3;
                        }
                    }
                } else if (this.f174965g == 1) {
                    this.f171412j.run();
                    this.f171413k.run();
                }
                return objPoll;
            } catch (Throwable th4) {
                Exceptions.m149474b(th4);
                try {
                    this.f171411i.accept(th4);
                    throw ExceptionHelper.m150457c(th4);
                } catch (Throwable th5) {
                    throw new CompositeException(th4, th5);
                }
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* JADX INFO: renamed from: w */
    protected void mo149380w(Subscriber subscriber) {
        if (subscriber instanceof ConditionalSubscriber) {
            this.f171006c.m149379v(new DoOnEachConditionalSubscriber((ConditionalSubscriber) subscriber, this.f171402d, this.f171403f, this.f171404g, this.f171405h));
        } else {
            this.f171006c.m149379v(new DoOnEachSubscriber(subscriber, this.f171402d, this.f171403f, this.f171404g, this.f171405h));
        }
    }
}
