package io.reactivex;

import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.flowable.FlowableFromObservable;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureError;
import io.reactivex.internal.operators.observable.ObservableBuffer;
import io.reactivex.internal.operators.observable.ObservableDoOnEach;
import io.reactivex.internal.operators.observable.ObservableFromIterable;
import io.reactivex.internal.operators.observable.ObservableFromUnsafeSource;
import io.reactivex.internal.operators.observable.ObservableIgnoreElementsCompletable;
import io.reactivex.internal.operators.observable.ObservableJust;
import io.reactivex.internal.operators.observable.ObservableMap;
import io.reactivex.internal.operators.observable.ObservableMaterialize;
import io.reactivex.internal.operators.observable.ObservableObserveOn;
import io.reactivex.internal.operators.observable.ObservablePublish;
import io.reactivex.internal.operators.observable.ObservableReplay;
import io.reactivex.internal.operators.observable.ObservableSingleMaybe;
import io.reactivex.internal.operators.observable.ObservableSingleSingle;
import io.reactivex.internal.operators.observable.ObservableSubscribeOn;
import io.reactivex.internal.operators.observable.ObservableSwitchIfEmpty;
import io.reactivex.internal.operators.observable.ObservableZip;
import io.reactivex.internal.util.ArrayListSupplier;
import io.reactivex.observables.ConnectableObservable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class Observable<T> implements ObservableSource<T> {

    /* JADX INFO: renamed from: io.reactivex.Observable$1 */
    /* JADX INFO: loaded from: classes6.dex */
    static /* synthetic */ class C247601 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f170661a;

        static {
            int[] iArr = new int[BackpressureStrategy.values().length];
            f170661a = iArr;
            try {
                iArr[BackpressureStrategy.DROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f170661a[BackpressureStrategy.LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f170661a[BackpressureStrategy.MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f170661a[BackpressureStrategy.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: D */
    public static Observable m149398D(ObservableSource observableSource) {
        ObjectHelper.m149532d(observableSource, "source is null");
        return observableSource instanceof Observable ? RxJavaPlugins.m150533n((Observable) observableSource) : RxJavaPlugins.m150533n(new ObservableFromUnsafeSource(observableSource));
    }

    /* JADX INFO: renamed from: E */
    public static Observable m149399E(Iterable iterable, Function function, boolean z2, int i3) {
        ObjectHelper.m149532d(function, "zipper is null");
        ObjectHelper.m149532d(iterable, "sources is null");
        ObjectHelper.m149533e(i3, "bufferSize");
        return RxJavaPlugins.m150533n(new ObservableZip(null, iterable, function, i3, z2));
    }

    /* JADX INFO: renamed from: g */
    public static int m149400g() {
        return Flowable.m149361a();
    }

    /* JADX INFO: renamed from: j */
    private Observable m149401j(Consumer consumer, Consumer consumer2, Action action, Action action2) {
        ObjectHelper.m149532d(consumer, "onNext is null");
        ObjectHelper.m149532d(consumer2, "onError is null");
        ObjectHelper.m149532d(action, "onComplete is null");
        ObjectHelper.m149532d(action2, "onAfterTerminate is null");
        return RxJavaPlugins.m150533n(new ObservableDoOnEach(this, consumer, consumer2, action, action2));
    }

    /* JADX INFO: renamed from: l */
    public static Observable m149402l(Iterable iterable) {
        ObjectHelper.m149532d(iterable, "source is null");
        return RxJavaPlugins.m150533n(new ObservableFromIterable(iterable));
    }

    /* JADX INFO: renamed from: n */
    public static Observable m149403n(Object obj) {
        ObjectHelper.m149532d(obj, "item is null");
        return RxJavaPlugins.m150533n(new ObservableJust(obj));
    }

    /* JADX INFO: renamed from: A */
    public final Observable m149404A(Scheduler scheduler) {
        ObjectHelper.m149532d(scheduler, "scheduler is null");
        return RxJavaPlugins.m150533n(new ObservableSubscribeOn(this, scheduler));
    }

    /* JADX INFO: renamed from: B */
    public final Observable m149405B(ObservableSource observableSource) {
        ObjectHelper.m149532d(observableSource, "other is null");
        return RxJavaPlugins.m150533n(new ObservableSwitchIfEmpty(this, observableSource));
    }

    /* JADX INFO: renamed from: C */
    public final Flowable m149406C(BackpressureStrategy backpressureStrategy) {
        FlowableFromObservable flowableFromObservable = new FlowableFromObservable(this);
        int i3 = C247601.f170661a[backpressureStrategy.ordinal()];
        if (i3 == 1) {
            return flowableFromObservable.m149373p();
        }
        if (i3 == 2) {
            return flowableFromObservable.m149374q();
        }
        if (i3 != 3) {
            return i3 != 4 ? flowableFromObservable.m149371m() : RxJavaPlugins.m150531l(new FlowableOnBackpressureError(flowableFromObservable));
        }
        return flowableFromObservable;
    }

    @Override // io.reactivex.ObservableSource
    /* JADX INFO: renamed from: b */
    public final void mo149407b(Observer observer) {
        ObjectHelper.m149532d(observer, "observer is null");
        try {
            Observer observerM150544y = RxJavaPlugins.m150544y(this, observer);
            ObjectHelper.m149532d(observerM150544y, "The RxJavaPlugins.onSubscribe hook returned a null Observer. Please change the handler provided to RxJavaPlugins.setOnObservableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            mo149426z(observerM150544y);
        } catch (NullPointerException e3) {
            throw e3;
        } catch (Throwable th) {
            Exceptions.m149474b(th);
            RxJavaPlugins.m150538s(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    /* JADX INFO: renamed from: d */
    public final Observable m149408d(int i3) {
        return m149409e(i3, i3);
    }

    /* JADX INFO: renamed from: e */
    public final Observable m149409e(int i3, int i4) {
        return m149410f(i3, i4, ArrayListSupplier.m150433b());
    }

    /* JADX INFO: renamed from: f */
    public final Observable m149410f(int i3, int i4, Callable callable) {
        ObjectHelper.m149533e(i3, "count");
        ObjectHelper.m149533e(i4, "skip");
        ObjectHelper.m149532d(callable, "bufferSupplier is null");
        return RxJavaPlugins.m150533n(new ObservableBuffer(this, i3, i4, callable));
    }

    /* JADX INFO: renamed from: h */
    public final Observable m149411h(Object obj) {
        ObjectHelper.m149532d(obj, "defaultItem is null");
        return m149405B(m149403n(obj));
    }

    /* JADX INFO: renamed from: i */
    public final Observable m149412i(Action action) {
        return m149401j(Functions.m149507a(), Functions.m149507a(), action, Functions.f170717c);
    }

    /* JADX INFO: renamed from: k */
    public final Observable m149413k(Consumer consumer) {
        Consumer consumerM149507a = Functions.m149507a();
        Action action = Functions.f170717c;
        return m149401j(consumerM149507a, consumer, action, action);
    }

    /* JADX INFO: renamed from: m */
    public final Completable m149414m() {
        return RxJavaPlugins.m150530k(new ObservableIgnoreElementsCompletable(this));
    }

    /* JADX INFO: renamed from: o */
    public final Observable m149415o(Function function) {
        ObjectHelper.m149532d(function, "mapper is null");
        return RxJavaPlugins.m150533n(new ObservableMap(this, function));
    }

    /* JADX INFO: renamed from: p */
    public final Observable m149416p() {
        return RxJavaPlugins.m150533n(new ObservableMaterialize(this));
    }

    /* JADX INFO: renamed from: q */
    public final Observable m149417q(Scheduler scheduler) {
        return m149418r(scheduler, false, m149400g());
    }

    /* JADX INFO: renamed from: r */
    public final Observable m149418r(Scheduler scheduler, boolean z2, int i3) {
        ObjectHelper.m149532d(scheduler, "scheduler is null");
        ObjectHelper.m149533e(i3, "bufferSize");
        return RxJavaPlugins.m150533n(new ObservableObserveOn(this, scheduler, z2, i3));
    }

    /* JADX INFO: renamed from: s */
    public final ConnectableObservable m149419s() {
        return ObservablePublish.m150127H(this);
    }

    /* JADX INFO: renamed from: t */
    public final ConnectableObservable m149420t() {
        return ObservableReplay.m150152L(this);
    }

    /* JADX INFO: renamed from: u */
    public final ConnectableObservable m149421u(int i3) {
        ObjectHelper.m149533e(i3, "bufferSize");
        return ObservableReplay.m150148H(this, i3);
    }

    /* JADX INFO: renamed from: v */
    public final ConnectableObservable m149422v(int i3, long j3, TimeUnit timeUnit, Scheduler scheduler) {
        ObjectHelper.m149533e(i3, "bufferSize");
        ObjectHelper.m149532d(timeUnit, "unit is null");
        ObjectHelper.m149532d(scheduler, "scheduler is null");
        return ObservableReplay.m150150J(this, j3, timeUnit, scheduler, i3);
    }

    /* JADX INFO: renamed from: w */
    public final ConnectableObservable m149423w(long j3, TimeUnit timeUnit, Scheduler scheduler) {
        ObjectHelper.m149532d(timeUnit, "unit is null");
        ObjectHelper.m149532d(scheduler, "scheduler is null");
        return ObservableReplay.m150149I(this, j3, timeUnit, scheduler);
    }

    /* JADX INFO: renamed from: x */
    public final Maybe m149424x() {
        return RxJavaPlugins.m150532m(new ObservableSingleMaybe(this));
    }

    /* JADX INFO: renamed from: y */
    public final Single m149425y() {
        return RxJavaPlugins.m150534o(new ObservableSingleSingle(this, null));
    }

    /* JADX INFO: renamed from: z */
    protected abstract void mo149426z(Observer observer);
}
