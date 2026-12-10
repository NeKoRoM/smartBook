package io.reactivex.schedulers;

import io.reactivex.Scheduler;
import io.reactivex.internal.schedulers.ComputationScheduler;
import io.reactivex.internal.schedulers.IoScheduler;
import io.reactivex.internal.schedulers.NewThreadScheduler;
import io.reactivex.internal.schedulers.SingleScheduler;
import io.reactivex.internal.schedulers.TrampolineScheduler;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes10.dex */
public final class Schedulers {

    /* JADX INFO: renamed from: a */
    static final Scheduler f175236a = RxJavaPlugins.m150527h(new SingleTask());

    /* JADX INFO: renamed from: b */
    static final Scheduler f175237b = RxJavaPlugins.m150524e(new ComputationTask());

    /* JADX INFO: renamed from: c */
    static final Scheduler f175238c = RxJavaPlugins.m150525f(new IOTask());

    /* JADX INFO: renamed from: d */
    static final Scheduler f175239d = TrampolineScheduler.m150380i();

    /* JADX INFO: renamed from: e */
    static final Scheduler f175240e = RxJavaPlugins.m150526g(new NewThreadTask());

    static final class ComputationHolder {

        /* JADX INFO: renamed from: a */
        static final Scheduler f175241a = new ComputationScheduler();
    }

    static final class ComputationTask implements Callable<Scheduler> {
        ComputationTask() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Scheduler call() {
            return ComputationHolder.f175241a;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class IOTask implements Callable<Scheduler> {
        IOTask() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Scheduler call() {
            return IoHolder.f175242a;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class IoHolder {

        /* JADX INFO: renamed from: a */
        static final Scheduler f175242a = new IoScheduler();
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class NewThreadHolder {

        /* JADX INFO: renamed from: a */
        static final Scheduler f175243a = new NewThreadScheduler();
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class NewThreadTask implements Callable<Scheduler> {
        NewThreadTask() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Scheduler call() {
            return NewThreadHolder.f175243a;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class SingleHolder {

        /* JADX INFO: renamed from: a */
        static final Scheduler f175244a = new SingleScheduler();
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class SingleTask implements Callable<Scheduler> {
        SingleTask() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Scheduler call() {
            return SingleHolder.f175244a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Scheduler m150588a() {
        return RxJavaPlugins.m150539t(f175238c);
    }

    /* JADX INFO: renamed from: b */
    public static Scheduler m150589b() {
        return RxJavaPlugins.m150541v(f175236a);
    }
}
