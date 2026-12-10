package io.reactivex.plugins;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.exceptions.UndeliverableException;
import io.reactivex.flowables.ConnectableFlowable;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.BooleanSupplier;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observables.ConnectableObservable;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes.dex */
public final class RxJavaPlugins {

    /* JADX INFO: renamed from: a */
    static volatile Consumer f175118a;

    /* JADX INFO: renamed from: b */
    static volatile Function f175119b;

    /* JADX INFO: renamed from: c */
    static volatile Function f175120c;

    /* JADX INFO: renamed from: d */
    static volatile Function f175121d;

    /* JADX INFO: renamed from: e */
    static volatile Function f175122e;

    /* JADX INFO: renamed from: f */
    static volatile Function f175123f;

    /* JADX INFO: renamed from: g */
    static volatile Function f175124g;

    /* JADX INFO: renamed from: h */
    static volatile Function f175125h;

    /* JADX INFO: renamed from: i */
    static volatile Function f175126i;

    /* JADX INFO: renamed from: j */
    static volatile Function f175127j;

    /* JADX INFO: renamed from: k */
    static volatile Function f175128k;

    /* JADX INFO: renamed from: l */
    static volatile Function f175129l;

    /* JADX INFO: renamed from: m */
    static volatile Function f175130m;

    /* JADX INFO: renamed from: n */
    static volatile Function f175131n;

    /* JADX INFO: renamed from: o */
    static volatile Function f175132o;

    /* JADX INFO: renamed from: p */
    static volatile BiFunction f175133p;

    /* JADX INFO: renamed from: q */
    static volatile BiFunction f175134q;

    /* JADX INFO: renamed from: r */
    static volatile BiFunction f175135r;

    /* JADX INFO: renamed from: s */
    static volatile BiFunction f175136s;

    /* JADX INFO: renamed from: t */
    static volatile BiFunction f175137t;

    /* JADX INFO: renamed from: u */
    static volatile BooleanSupplier f175138u;

    /* JADX INFO: renamed from: v */
    static volatile boolean f175139v;

    /* JADX INFO: renamed from: A */
    public static Subscriber m150518A(Flowable flowable, Subscriber subscriber) {
        BiFunction biFunction = f175133p;
        return biFunction != null ? (Subscriber) m150520a(biFunction, flowable, subscriber) : subscriber;
    }

    /* JADX INFO: renamed from: B */
    static void m150519B(Throwable th) {
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
    }

    /* JADX INFO: renamed from: a */
    static Object m150520a(BiFunction biFunction, Object obj, Object obj2) {
        try {
            return biFunction.apply(obj, obj2);
        } catch (Throwable th) {
            throw ExceptionHelper.m150459e(th);
        }
    }

    /* JADX INFO: renamed from: b */
    static Object m150521b(Function function, Object obj) {
        try {
            return function.apply(obj);
        } catch (Throwable th) {
            throw ExceptionHelper.m150459e(th);
        }
    }

    /* JADX INFO: renamed from: c */
    static Scheduler m150522c(Function function, Callable callable) {
        return (Scheduler) ObjectHelper.m149532d(m150521b(function, callable), "Scheduler Callable result can't be null");
    }

    /* JADX INFO: renamed from: d */
    static Scheduler m150523d(Callable callable) {
        try {
            return (Scheduler) ObjectHelper.m149532d(callable.call(), "Scheduler Callable result can't be null");
        } catch (Throwable th) {
            throw ExceptionHelper.m150459e(th);
        }
    }

    /* JADX INFO: renamed from: e */
    public static Scheduler m150524e(Callable callable) {
        ObjectHelper.m149532d(callable, "Scheduler Callable can't be null");
        Function function = f175120c;
        return function == null ? m150523d(callable) : m150522c(function, callable);
    }

    /* JADX INFO: renamed from: f */
    public static Scheduler m150525f(Callable callable) {
        ObjectHelper.m149532d(callable, "Scheduler Callable can't be null");
        Function function = f175122e;
        return function == null ? m150523d(callable) : m150522c(function, callable);
    }

    /* JADX INFO: renamed from: g */
    public static Scheduler m150526g(Callable callable) {
        ObjectHelper.m149532d(callable, "Scheduler Callable can't be null");
        Function function = f175123f;
        return function == null ? m150523d(callable) : m150522c(function, callable);
    }

    /* JADX INFO: renamed from: h */
    public static Scheduler m150527h(Callable callable) {
        ObjectHelper.m149532d(callable, "Scheduler Callable can't be null");
        Function function = f175121d;
        return function == null ? m150523d(callable) : m150522c(function, callable);
    }

    /* JADX INFO: renamed from: i */
    static boolean m150528i(Throwable th) {
        return (th instanceof OnErrorNotImplementedException) || (th instanceof MissingBackpressureException) || (th instanceof IllegalStateException) || (th instanceof NullPointerException) || (th instanceof IllegalArgumentException) || (th instanceof CompositeException);
    }

    /* JADX INFO: renamed from: j */
    public static boolean m150529j() {
        return f175139v;
    }

    /* JADX INFO: renamed from: k */
    public static Completable m150530k(Completable completable) {
        Function function = f175132o;
        return function != null ? (Completable) m150521b(function, completable) : completable;
    }

    /* JADX INFO: renamed from: l */
    public static Flowable m150531l(Flowable flowable) {
        Function function = f175126i;
        return function != null ? (Flowable) m150521b(function, flowable) : flowable;
    }

    /* JADX INFO: renamed from: m */
    public static Maybe m150532m(Maybe maybe) {
        Function function = f175130m;
        return function != null ? (Maybe) m150521b(function, maybe) : maybe;
    }

    /* JADX INFO: renamed from: n */
    public static Observable m150533n(Observable observable) {
        Function function = f175128k;
        return function != null ? (Observable) m150521b(function, observable) : observable;
    }

    /* JADX INFO: renamed from: o */
    public static Single m150534o(Single single) {
        Function function = f175131n;
        return function != null ? (Single) m150521b(function, single) : single;
    }

    /* JADX INFO: renamed from: p */
    public static ConnectableFlowable m150535p(ConnectableFlowable connectableFlowable) {
        Function function = f175127j;
        return function != null ? (ConnectableFlowable) m150521b(function, connectableFlowable) : connectableFlowable;
    }

    /* JADX INFO: renamed from: q */
    public static ConnectableObservable m150536q(ConnectableObservable connectableObservable) {
        Function function = f175129l;
        return function != null ? (ConnectableObservable) m150521b(function, connectableObservable) : connectableObservable;
    }

    /* JADX INFO: renamed from: r */
    public static boolean m150537r() {
        BooleanSupplier booleanSupplier = f175138u;
        if (booleanSupplier == null) {
            return false;
        }
        try {
            return booleanSupplier.mo149477a();
        } catch (Throwable th) {
            throw ExceptionHelper.m150459e(th);
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m150538s(Throwable th) {
        Consumer consumer = f175118a;
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        } else if (!m150528i(th)) {
            th = new UndeliverableException(th);
        }
        if (consumer != null) {
            try {
                consumer.accept(th);
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                m150519B(th2);
            }
        }
        th.printStackTrace();
        m150519B(th);
    }

    /* JADX INFO: renamed from: t */
    public static Scheduler m150539t(Scheduler scheduler) {
        Function function = f175125h;
        return function == null ? scheduler : (Scheduler) m150521b(function, scheduler);
    }

    /* JADX INFO: renamed from: u */
    public static Runnable m150540u(Runnable runnable) {
        ObjectHelper.m149532d(runnable, "run is null");
        Function function = f175119b;
        return function == null ? runnable : (Runnable) m150521b(function, runnable);
    }

    /* JADX INFO: renamed from: v */
    public static Scheduler m150541v(Scheduler scheduler) {
        Function function = f175124g;
        return function == null ? scheduler : (Scheduler) m150521b(function, scheduler);
    }

    /* JADX INFO: renamed from: w */
    public static CompletableObserver m150542w(Completable completable, CompletableObserver completableObserver) {
        BiFunction biFunction = f175137t;
        return biFunction != null ? (CompletableObserver) m150520a(biFunction, completable, completableObserver) : completableObserver;
    }

    /* JADX INFO: renamed from: x */
    public static MaybeObserver m150543x(Maybe maybe, MaybeObserver maybeObserver) {
        BiFunction biFunction = f175134q;
        return biFunction != null ? (MaybeObserver) m150520a(biFunction, maybe, maybeObserver) : maybeObserver;
    }

    /* JADX INFO: renamed from: y */
    public static Observer m150544y(Observable observable, Observer observer) {
        BiFunction biFunction = f175135r;
        return biFunction != null ? (Observer) m150520a(biFunction, observable, observer) : observer;
    }

    /* JADX INFO: renamed from: z */
    public static SingleObserver m150545z(Single single, SingleObserver singleObserver) {
        BiFunction biFunction = f175136s;
        return biFunction != null ? (SingleObserver) m150520a(biFunction, single, singleObserver) : singleObserver;
    }
}
