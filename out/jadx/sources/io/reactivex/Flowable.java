package io.reactivex;

import io.reactivex.exceptions.Exceptions;
import io.reactivex.flowables.ConnectableFlowable;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.flowable.FlowableFromPublisher;
import io.reactivex.internal.operators.flowable.FlowableJust;
import io.reactivex.internal.operators.flowable.FlowableMap;
import io.reactivex.internal.operators.flowable.FlowableMaterialize;
import io.reactivex.internal.operators.flowable.FlowableObserveOn;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureBuffer;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureDrop;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureLatest;
import io.reactivex.internal.operators.flowable.FlowableReplay;
import io.reactivex.internal.operators.flowable.FlowableSwitchIfEmpty;
import io.reactivex.internal.operators.flowable.FlowableZip;
import io.reactivex.internal.subscribers.StrictSubscriber;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Flowable<T> implements Publisher<T> {

    /* JADX INFO: renamed from: b */
    static final int f170658b = Math.max(1, Integer.getInteger("rx2.buffer-size", 128).intValue());

    /* JADX INFO: renamed from: a */
    public static int m149361a() {
        return f170658b;
    }

    /* JADX INFO: renamed from: g */
    public static Flowable m149362g(Publisher publisher) {
        if (publisher instanceof Flowable) {
            return RxJavaPlugins.m150531l((Flowable) publisher);
        }
        ObjectHelper.m149532d(publisher, "source is null");
        return RxJavaPlugins.m150531l(new FlowableFromPublisher(publisher));
    }

    /* JADX INFO: renamed from: h */
    public static Flowable m149363h(Object obj) {
        ObjectHelper.m149532d(obj, "item is null");
        return RxJavaPlugins.m150531l(new FlowableJust(obj));
    }

    /* JADX INFO: renamed from: y */
    public static Flowable m149364y(Iterable iterable, Function function, boolean z2, int i3) {
        ObjectHelper.m149532d(function, "zipper is null");
        ObjectHelper.m149532d(iterable, "sources is null");
        ObjectHelper.m149533e(i3, "bufferSize");
        return RxJavaPlugins.m150531l(new FlowableZip(null, iterable, function, i3, z2));
    }

    /* JADX INFO: renamed from: b */
    public final Flowable m149365b(Object obj) {
        ObjectHelper.m149532d(obj, "defaultItem is null");
        return m149381x(m149363h(obj));
    }

    @Override // org.reactivestreams.Publisher
    /* JADX INFO: renamed from: f */
    public final void mo149366f(Subscriber subscriber) {
        if (subscriber instanceof FlowableSubscriber) {
            m149379v((FlowableSubscriber) subscriber);
        } else {
            ObjectHelper.m149532d(subscriber, "s is null");
            m149379v(new StrictSubscriber(subscriber));
        }
    }

    /* JADX INFO: renamed from: i */
    public final Flowable m149367i(Function function) {
        ObjectHelper.m149532d(function, "mapper is null");
        return RxJavaPlugins.m150531l(new FlowableMap(this, function));
    }

    /* JADX INFO: renamed from: j */
    public final Flowable m149368j() {
        return RxJavaPlugins.m150531l(new FlowableMaterialize(this));
    }

    /* JADX INFO: renamed from: k */
    public final Flowable m149369k(Scheduler scheduler) {
        return m149370l(scheduler, false, m149361a());
    }

    /* JADX INFO: renamed from: l */
    public final Flowable m149370l(Scheduler scheduler, boolean z2, int i3) {
        ObjectHelper.m149532d(scheduler, "scheduler is null");
        ObjectHelper.m149533e(i3, "bufferSize");
        return RxJavaPlugins.m150531l(new FlowableObserveOn(this, scheduler, z2, i3));
    }

    /* JADX INFO: renamed from: m */
    public final Flowable m149371m() {
        return m149372o(m149361a(), false, true);
    }

    /* JADX INFO: renamed from: o */
    public final Flowable m149372o(int i3, boolean z2, boolean z3) {
        ObjectHelper.m149533e(i3, "capacity");
        return RxJavaPlugins.m150531l(new FlowableOnBackpressureBuffer(this, i3, z3, z2, Functions.f170717c));
    }

    /* JADX INFO: renamed from: p */
    public final Flowable m149373p() {
        return RxJavaPlugins.m150531l(new FlowableOnBackpressureDrop(this));
    }

    /* JADX INFO: renamed from: q */
    public final Flowable m149374q() {
        return RxJavaPlugins.m150531l(new FlowableOnBackpressureLatest(this));
    }

    /* JADX INFO: renamed from: r */
    public final ConnectableFlowable m149375r() {
        return FlowableReplay.m149794E(this);
    }

    /* JADX INFO: renamed from: s */
    public final ConnectableFlowable m149376s(int i3) {
        ObjectHelper.m149533e(i3, "bufferSize");
        return FlowableReplay.m149790A(this, i3);
    }

    /* JADX INFO: renamed from: t */
    public final ConnectableFlowable m149377t(int i3, long j3, TimeUnit timeUnit, Scheduler scheduler) {
        ObjectHelper.m149533e(i3, "bufferSize");
        ObjectHelper.m149532d(timeUnit, "unit is null");
        ObjectHelper.m149532d(scheduler, "scheduler is null");
        ObjectHelper.m149533e(i3, "bufferSize");
        return FlowableReplay.m149792C(this, j3, timeUnit, scheduler, i3);
    }

    /* JADX INFO: renamed from: u */
    public final ConnectableFlowable m149378u(long j3, TimeUnit timeUnit, Scheduler scheduler) {
        ObjectHelper.m149532d(timeUnit, "unit is null");
        ObjectHelper.m149532d(scheduler, "scheduler is null");
        return FlowableReplay.m149791B(this, j3, timeUnit, scheduler);
    }

    /* JADX INFO: renamed from: v */
    public final void m149379v(FlowableSubscriber flowableSubscriber) {
        ObjectHelper.m149532d(flowableSubscriber, "s is null");
        try {
            Subscriber subscriberM150518A = RxJavaPlugins.m150518A(this, flowableSubscriber);
            ObjectHelper.m149532d(subscriberM150518A, "The RxJavaPlugins.onSubscribe hook returned a null FlowableSubscriber. Please check the handler provided to RxJavaPlugins.setOnFlowableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            mo149380w(subscriberM150518A);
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

    /* JADX INFO: renamed from: w */
    protected abstract void mo149380w(Subscriber subscriber);

    /* JADX INFO: renamed from: x */
    public final Flowable m149381x(Publisher publisher) {
        ObjectHelper.m149532d(publisher, "other is null");
        return RxJavaPlugins.m150531l(new FlowableSwitchIfEmpty(this, publisher));
    }
}
