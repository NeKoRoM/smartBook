package io.reactivex.android.schedulers;

import android.os.Handler;
import android.os.Looper;
import io.reactivex.Scheduler;
import io.reactivex.android.plugins.RxAndroidPlugins;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes10.dex */
public final class AndroidSchedulers {

    /* JADX INFO: renamed from: a */
    private static final Scheduler f170681a = RxAndroidPlugins.m149449d(new Callable<Scheduler>() { // from class: io.reactivex.android.schedulers.AndroidSchedulers.1
        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Scheduler call() {
            return MainHolder.f170682a;
        }
    });

    /* JADX INFO: loaded from: classes8.dex */
    private static final class MainHolder {

        /* JADX INFO: renamed from: a */
        static final Scheduler f170682a = new HandlerScheduler(new Handler(Looper.getMainLooper()), false);
    }

    /* JADX INFO: renamed from: a */
    public static Scheduler m149451a() {
        return RxAndroidPlugins.m149450e(f170681a);
    }
}
