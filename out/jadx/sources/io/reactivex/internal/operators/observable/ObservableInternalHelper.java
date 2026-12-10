package io.reactivex.internal.operators.observable;

import io.reactivex.Emitter;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.functions.Action;
import io.reactivex.functions.BiConsumer;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.observables.ConnectableObservable;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class ObservableInternalHelper {

    /* JADX INFO: loaded from: classes12.dex */
    static final class BufferedReplayCallable<T> implements Callable<ConnectableObservable<T>> {

        /* JADX INFO: renamed from: b */
        private final Observable f173650b;

        /* JADX INFO: renamed from: c */
        private final int f173651c;

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ConnectableObservable call() {
            return this.f173650b.m149421u(this.f173651c);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class BufferedTimedReplayCallable<T> implements Callable<ConnectableObservable<T>> {

        /* JADX INFO: renamed from: b */
        private final Observable f173652b;

        /* JADX INFO: renamed from: c */
        private final int f173653c;

        /* JADX INFO: renamed from: d */
        private final long f173654d;

        /* JADX INFO: renamed from: f */
        private final TimeUnit f173655f;

        /* JADX INFO: renamed from: g */
        private final Scheduler f173656g;

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ConnectableObservable call() {
            return this.f173652b.m149422v(this.f173653c, this.f173654d, this.f173655f, this.f173656g);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static final class FlatMapIntoIterable<T, U> implements Function<T, ObservableSource<U>> {

        /* JADX INFO: renamed from: b */
        private final Function f173657b;

        @Override // io.reactivex.functions.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ObservableSource apply(Object obj) {
            return new ObservableFromIterable((Iterable) ObjectHelper.m149532d(this.f173657b.apply(obj), "The mapper returned a null Iterable"));
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class FlatMapWithCombinerInner<U, R, T> implements Function<U, R> {

        /* JADX INFO: renamed from: b */
        private final BiFunction f173658b;

        /* JADX INFO: renamed from: c */
        private final Object f173659c;

        FlatMapWithCombinerInner(BiFunction biFunction, Object obj) {
            this.f173658b = biFunction;
            this.f173659c = obj;
        }

        @Override // io.reactivex.functions.Function
        public Object apply(Object obj) {
            return this.f173658b.apply(this.f173659c, obj);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static final class FlatMapWithCombinerOuter<T, R, U> implements Function<T, ObservableSource<R>> {

        /* JADX INFO: renamed from: b */
        private final BiFunction f173660b;

        /* JADX INFO: renamed from: c */
        private final Function f173661c;

        @Override // io.reactivex.functions.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ObservableSource apply(Object obj) {
            return new ObservableMap((ObservableSource) ObjectHelper.m149532d(this.f173661c.apply(obj), "The mapper returned a null ObservableSource"), new FlatMapWithCombinerInner(this.f173660b, obj));
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static final class ItemDelayFunction<T, U> implements Function<T, ObservableSource<T>> {

        /* JADX INFO: renamed from: b */
        final Function f173662b;

        @Override // io.reactivex.functions.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ObservableSource apply(Object obj) {
            return new ObservableTake((ObservableSource) ObjectHelper.m149532d(this.f173662b.apply(obj), "The itemDelay returned a null ObservableSource"), 1L).m149415o(Functions.m149508b(obj)).m149411h(obj);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    enum MapToInt implements Function<Object, Object> {
        INSTANCE;

        @Override // io.reactivex.functions.Function
        public Object apply(Object obj) {
            return 0;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static final class ObserverOnComplete<T> implements Action {

        /* JADX INFO: renamed from: b */
        final Observer f173665b;

        @Override // io.reactivex.functions.Action
        public void run() {
            this.f173665b.onComplete();
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static final class ObserverOnError<T> implements Consumer<Throwable> {

        /* JADX INFO: renamed from: b */
        final Observer f173666b;

        @Override // io.reactivex.functions.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) {
            this.f173666b.onError(th);
        }
    }

    static final class ObserverOnNext<T> implements Consumer<T> {

        /* JADX INFO: renamed from: b */
        final Observer f173667b;

        @Override // io.reactivex.functions.Consumer
        public void accept(Object obj) {
            this.f173667b.onNext(obj);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class ReplayCallable<T> implements Callable<ConnectableObservable<T>> {

        /* JADX INFO: renamed from: b */
        private final Observable f173668b;

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ConnectableObservable call() {
            return this.f173668b.m149420t();
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class ReplayFunction<T, R> implements Function<Observable<T>, ObservableSource<R>> {

        /* JADX INFO: renamed from: b */
        private final Function f173669b;

        /* JADX INFO: renamed from: c */
        private final Scheduler f173670c;

        @Override // io.reactivex.functions.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ObservableSource apply(Observable observable) {
            return Observable.m149398D((ObservableSource) ObjectHelper.m149532d(this.f173669b.apply(observable), "The selector returned a null ObservableSource")).m149417q(this.f173670c);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static final class SimpleBiGenerator<T, S> implements BiFunction<S, Emitter<T>, S> {

        /* JADX INFO: renamed from: b */
        final BiConsumer f173671b;

        @Override // io.reactivex.functions.BiFunction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object apply(Object obj, Emitter emitter) {
            this.f173671b.accept(obj, emitter);
            return obj;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class SimpleGenerator<T, S> implements BiFunction<S, Emitter<T>, S> {

        /* JADX INFO: renamed from: b */
        final Consumer f173672b;

        @Override // io.reactivex.functions.BiFunction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object apply(Object obj, Emitter emitter) {
            this.f173672b.accept(emitter);
            return obj;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class TimedReplayCallable<T> implements Callable<ConnectableObservable<T>> {

        /* JADX INFO: renamed from: b */
        private final Observable f173673b;

        /* JADX INFO: renamed from: c */
        private final long f173674c;

        /* JADX INFO: renamed from: d */
        private final TimeUnit f173675d;

        /* JADX INFO: renamed from: f */
        private final Scheduler f173676f;

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ConnectableObservable call() {
            return this.f173673b.m149423w(this.f173674c, this.f173675d, this.f173676f);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static final class ZipIterableFunction<T, R> implements Function<List<ObservableSource<? extends T>>, ObservableSource<? extends R>> {

        /* JADX INFO: renamed from: b */
        private final Function f173677b;

        @Override // io.reactivex.functions.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ObservableSource apply(List list) {
            return Observable.m149399E(list, this.f173677b, false, Observable.m149400g());
        }
    }
}
