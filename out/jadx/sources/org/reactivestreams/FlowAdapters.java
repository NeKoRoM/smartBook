package org.reactivestreams;

import java.util.concurrent.Flow;

/* JADX INFO: loaded from: classes10.dex */
public final class FlowAdapters {

    /* JADX INFO: loaded from: classes.dex */
    static final class FlowPublisherFromReactive<T> implements Flow.Publisher<T> {

        /* JADX INFO: renamed from: a */
        final Publisher f187505a;

        @Override // java.util.concurrent.Flow.Publisher
        public void subscribe(Flow.Subscriber subscriber) {
            this.f187505a.mo149366f(subscriber == null ? null : new ReactiveToFlowSubscriber(subscriber));
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static final class FlowToReactiveProcessor<T, U> implements Flow.Processor<T, U> {

        /* JADX INFO: renamed from: a */
        final Processor f187506a;

        @Override // java.util.concurrent.Flow.Subscriber
        public void onComplete() {
            this.f187506a.onComplete();
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onError(Throwable th) {
            this.f187506a.onError(th);
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onNext(Object obj) {
            this.f187506a.onNext(obj);
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onSubscribe(Flow.Subscription subscription) {
            this.f187506a.mo149384e(subscription == null ? null : new ReactiveToFlowSubscription(subscription));
        }

        @Override // java.util.concurrent.Flow.Publisher
        public void subscribe(Flow.Subscriber subscriber) {
            this.f187506a.mo149366f(subscriber == null ? null : new ReactiveToFlowSubscriber(subscriber));
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class FlowToReactiveSubscriber<T> implements Flow.Subscriber<T> {

        /* JADX INFO: renamed from: a */
        final Subscriber f187507a;

        public FlowToReactiveSubscriber(Subscriber subscriber) {
            this.f187507a = subscriber;
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onComplete() {
            this.f187507a.onComplete();
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onError(Throwable th) {
            this.f187507a.onError(th);
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onNext(Object obj) {
            this.f187507a.onNext(obj);
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onSubscribe(Flow.Subscription subscription) {
            this.f187507a.mo149384e(subscription == null ? null : new ReactiveToFlowSubscription(subscription));
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class FlowToReactiveSubscription implements Flow.Subscription {

        /* JADX INFO: renamed from: a */
        final Subscription f187508a;

        public FlowToReactiveSubscription(Subscription subscription) {
            this.f187508a = subscription;
        }

        @Override // java.util.concurrent.Flow.Subscription
        public void cancel() {
            this.f187508a.cancel();
        }

        @Override // java.util.concurrent.Flow.Subscription
        public void request(long j3) {
            this.f187508a.request(j3);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static final class ReactivePublisherFromFlow<T> implements Publisher<T> {

        /* JADX INFO: renamed from: b */
        final Flow.Publisher f187509b;

        @Override // org.reactivestreams.Publisher
        /* JADX INFO: renamed from: f */
        public void mo149366f(Subscriber subscriber) {
            this.f187509b.subscribe(subscriber == null ? null : new FlowToReactiveSubscriber(subscriber));
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class ReactiveToFlowProcessor<T, U> implements Processor<T, U> {

        /* JADX INFO: renamed from: b */
        final Flow.Processor f187510b;

        @Override // org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            this.f187510b.onSubscribe(subscription == null ? null : new FlowToReactiveSubscription(subscription));
        }

        @Override // org.reactivestreams.Publisher
        /* JADX INFO: renamed from: f */
        public void mo149366f(Subscriber subscriber) {
            this.f187510b.subscribe(subscriber == null ? null : new FlowToReactiveSubscriber(subscriber));
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f187510b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f187510b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f187510b.onNext(obj);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static final class ReactiveToFlowSubscriber<T> implements Subscriber<T> {

        /* JADX INFO: renamed from: b */
        final Flow.Subscriber f187511b;

        public ReactiveToFlowSubscriber(Flow.Subscriber subscriber) {
            this.f187511b = subscriber;
        }

        @Override // org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: e */
        public void mo149384e(Subscription subscription) {
            this.f187511b.onSubscribe(subscription == null ? null : new FlowToReactiveSubscription(subscription));
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.f187511b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.f187511b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            this.f187511b.onNext(obj);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static final class ReactiveToFlowSubscription implements Subscription {

        /* JADX INFO: renamed from: b */
        final Flow.Subscription f187512b;

        public ReactiveToFlowSubscription(Flow.Subscription subscription) {
            this.f187512b = subscription;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f187512b.cancel();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j3) {
            this.f187512b.request(j3);
        }
    }
}
