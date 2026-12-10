package io.reactivex.android.plugins;

import io.reactivex.Scheduler;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes7.dex */
public final class RxAndroidPlugins {

    /* JADX INFO: renamed from: a */
    private static volatile Function f170679a;

    /* JADX INFO: renamed from: b */
    private static volatile Function f170680b;

    /* JADX INFO: renamed from: a */
    static Object m149446a(Function function, Object obj) {
        try {
            return function.apply(obj);
        } catch (Throwable th) {
            throw Exceptions.m149473a(th);
        }
    }

    /* JADX INFO: renamed from: b */
    static Scheduler m149447b(Function function, Callable callable) {
        Scheduler scheduler = (Scheduler) m149446a(function, callable);
        if (scheduler != null) {
            return scheduler;
        }
        throw new NullPointerException("Scheduler Callable returned null");
    }

    /* JADX INFO: renamed from: c */
    static Scheduler m149448c(Callable callable) {
        try {
            Scheduler scheduler = (Scheduler) callable.call();
            if (scheduler != null) {
                return scheduler;
            }
            throw new NullPointerException("Scheduler Callable returned null");
        } catch (Throwable th) {
            throw Exceptions.m149473a(th);
        }
    }

    /* JADX INFO: renamed from: d */
    public static Scheduler m149449d(Callable callable) {
        if (callable == null) {
            throw new NullPointerException("scheduler == null");
        }
        Function function = f170679a;
        return function == null ? m149448c(callable) : m149447b(function, callable);
    }

    /* JADX INFO: renamed from: e */
    public static Scheduler m149450e(Scheduler scheduler) {
        if (scheduler == null) {
            throw new NullPointerException("scheduler == null");
        }
        Function function = f170680b;
        return function == null ? scheduler : (Scheduler) m149446a(function, scheduler);
    }
}
