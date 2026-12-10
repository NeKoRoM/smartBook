package io.reactivex.internal.operators.flowable;

import io.reactivex.Emitter;
import io.reactivex.Flowable;
import io.reactivex.Scheduler;
import io.reactivex.flowables.ConnectableFlowable;
import io.reactivex.functions.Action;
import io.reactivex.functions.BiConsumer;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableInternalHelper {

    /* JADX INFO: loaded from: classes14.dex */
    static final class BufferedReplayCallable<T> implements Callable<ConnectableFlowable<T>> {

        /* JADX INFO: renamed from: b */
        private final Flowable f171658b;

        /* JADX INFO: renamed from: c */
        private final int f171659c;

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ConnectableFlowable call() {
            return this.f171658b.m149376s(this.f171659c);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class BufferedTimedReplay<T> implements Callable<ConnectableFlowable<T>> {

        /* JADX INFO: renamed from: b */
        private final Flowable f171660b;

        /* JADX INFO: renamed from: c */
        private final int f171661c;

        /* JADX INFO: renamed from: d */
        private final long f171662d;

        /* JADX INFO: renamed from: f */
        private final TimeUnit f171663f;

        /* JADX INFO: renamed from: g */
        private final Scheduler f171664g;

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ConnectableFlowable call() {
            return this.f171660b.m149377t(this.f171661c, this.f171662d, this.f171663f, this.f171664g);
        }
    }

    static final class FlatMapIntoIterable<T, U> implements Function<T, Publisher<U>> {

        /* JADX INFO: renamed from: b */
        private final Function f171665b;

        @Override // io.reactivex.functions.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Publisher apply(Object obj) {
            return new FlowableFromIterable((Iterable) ObjectHelper.m149532d(this.f171665b.apply(obj), "The mapper returned a null Iterable"));
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static final class FlatMapWithCombinerInner<U, R, T> implements Function<U, R> {

        /* JADX INFO: renamed from: b */
        private final BiFunction f171666b;

        /* JADX INFO: renamed from: c */
        private final Object f171667c;

        FlatMapWithCombinerInner(BiFunction biFunction, Object obj) {
            this.f171666b = biFunction;
            this.f171667c = obj;
        }

        @Override // io.reactivex.functions.Function
        public Object apply(Object obj) {
            return this.f171666b.apply(this.f171667c, obj);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static final class FlatMapWithCombinerOuter<T, R, U> implements Function<T, Publisher<R>> {

        /* JADX INFO: renamed from: b */
        private final BiFunction f171668b;

        /* JADX INFO: renamed from: c */
        private final Function f171669c;

        @Override // io.reactivex.functions.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Publisher apply(Object obj) {
            return new FlowableMapPublisher((Publisher) ObjectHelper.m149532d(this.f171669c.apply(obj), "The mapper returned a null Publisher"), new FlatMapWithCombinerInner(this.f171668b, obj));
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static final class ItemDelayFunction<T, U> implements Function<T, Publisher<T>> {

        /* JADX INFO: renamed from: b */
        final Function f171670b;

        @Override // io.reactivex.functions.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Publisher apply(Object obj) {
            return new FlowableTakePublisher((Publisher) ObjectHelper.m149532d(this.f171670b.apply(obj), "The itemDelay returned a null Publisher"), 1L).m149367i(Functions.m149508b(obj)).m149365b(obj);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class ReplayCallable<T> implements Callable<ConnectableFlowable<T>> {

        /* JADX INFO: renamed from: b */
        private final Flowable f171671b;

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ConnectableFlowable call() {
            return this.f171671b.m149375r();
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class ReplayFunction<T, R> implements Function<Flowable<T>, Publisher<R>> {

        /* JADX INFO: renamed from: b */
        private final Function f171672b;

        /* JADX INFO: renamed from: c */
        private final Scheduler f171673c;

        @Override // io.reactivex.functions.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Publisher apply(Flowable flowable) {
            return Flowable.m149362g((Publisher) ObjectHelper.m149532d(this.f171672b.apply(flowable), "The selector returned a null Publisher")).m149369k(this.f171673c);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public enum RequestMax implements Consumer<Subscription> {
        INSTANCE;

        @Override // io.reactivex.functions.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Subscription subscription) {
            subscription.request(Long.MAX_VALUE);
        }
    }

    static final class SimpleBiGenerator<T, S> implements BiFunction<S, Emitter<T>, S> {

        /* JADX INFO: renamed from: b */
        final BiConsumer f171676b;

        @Override // io.reactivex.functions.BiFunction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object apply(Object obj, Emitter emitter) {
            this.f171676b.accept(obj, emitter);
            return obj;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class SimpleGenerator<T, S> implements BiFunction<S, Emitter<T>, S> {

        /* JADX INFO: renamed from: b */
        final Consumer f171677b;

        @Override // io.reactivex.functions.BiFunction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object apply(Object obj, Emitter emitter) {
            this.f171677b.accept(emitter);
            return obj;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static final class SubscriberOnComplete<T> implements Action {

        /* JADX INFO: renamed from: b */
        final Subscriber f171678b;

        @Override // io.reactivex.functions.Action
        public void run() {
            this.f171678b.onComplete();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static final class SubscriberOnError<T> implements Consumer<Throwable> {

        /* JADX INFO: renamed from: b */
        final Subscriber f171679b;

        @Override // io.reactivex.functions.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) {
            this.f171679b.onError(th);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static final class SubscriberOnNext<T> implements Consumer<T> {

        /* JADX INFO: renamed from: b */
        final Subscriber f171680b;

        @Override // io.reactivex.functions.Consumer
        public void accept(Object obj) {
            this.f171680b.onNext(obj);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class TimedReplay<T> implements Callable<ConnectableFlowable<T>> {

        /* JADX INFO: renamed from: b */
        private final Flowable f171681b;

        /* JADX INFO: renamed from: c */
        private final long f171682c;

        /* JADX INFO: renamed from: d */
        private final TimeUnit f171683d;

        /* JADX INFO: renamed from: f */
        private final Scheduler f171684f;

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ConnectableFlowable call() {
            return this.f171681b.m149378u(this.f171682c, this.f171683d, this.f171684f);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class ZipIterableFunction<T, R> implements Function<List<Publisher<? extends T>>, Publisher<? extends R>> {

        /* JADX INFO: renamed from: b */
        private final Function f171685b;

        @Override // io.reactivex.functions.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Publisher apply(List list) {
            return Flowable.m149364y(list, this.f171685b, false, Flowable.m149361a());
        }
    }
}
