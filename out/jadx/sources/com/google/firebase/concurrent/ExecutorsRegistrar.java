package com.google.firebase.concurrent;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.StrictMode;
import com.google.firebase.annotations.concurrent.Background;
import com.google.firebase.annotations.concurrent.Blocking;
import com.google.firebase.annotations.concurrent.Lightweight;
import com.google.firebase.annotations.concurrent.UiThread;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Lazy;
import com.google.firebase.components.Qualified;
import com.google.firebase.inject.Provider;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ThreadPoolCreation"})
public class ExecutorsRegistrar implements ComponentRegistrar {

    /* JADX INFO: renamed from: a */
    static final Lazy f89009a = new Lazy(new Provider() { // from class: com.google.firebase.concurrent.p
        @Override // com.google.firebase.inject.Provider
        public final Object get() {
            return ExecutorsRegistrar.m82617p();
        }
    });

    /* JADX INFO: renamed from: b */
    static final Lazy f89010b = new Lazy(new Provider() { // from class: com.google.firebase.concurrent.q
        @Override // com.google.firebase.inject.Provider
        public final Object get() {
            return ExecutorsRegistrar.m82618q();
        }
    });

    /* JADX INFO: renamed from: c */
    static final Lazy f89011c = new Lazy(new Provider() { // from class: com.google.firebase.concurrent.r
        @Override // com.google.firebase.inject.Provider
        public final Object get() {
            return ExecutorsRegistrar.m82619r();
        }
    });

    /* JADX INFO: renamed from: d */
    static final Lazy f89012d = new Lazy(new Provider() { // from class: com.google.firebase.concurrent.s
        @Override // com.google.firebase.inject.Provider
        public final Object get() {
            return ExecutorsRegistrar.m82620s();
        }
    });

    /* JADX INFO: renamed from: i */
    private static StrictMode.ThreadPolicy m82610i() {
        StrictMode.ThreadPolicy.Builder builderDetectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 23) {
            builderDetectNetwork.detectResourceMismatches();
            if (i3 >= 26) {
                builderDetectNetwork.detectUnbufferedIo();
            }
        }
        return builderDetectNetwork.penaltyLog().build();
    }

    /* JADX INFO: renamed from: j */
    private static ThreadFactory m82611j(String str, int i3) {
        return new CustomThreadFactory(str, i3, null);
    }

    /* JADX INFO: renamed from: k */
    private static ThreadFactory m82612k(String str, int i3, StrictMode.ThreadPolicy threadPolicy) {
        return new CustomThreadFactory(str, i3, threadPolicy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static /* synthetic */ ScheduledExecutorService m82613l(ComponentContainer componentContainer) {
        return (ScheduledExecutorService) f89009a.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static /* synthetic */ ScheduledExecutorService m82614m(ComponentContainer componentContainer) {
        return (ScheduledExecutorService) f89011c.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static /* synthetic */ ScheduledExecutorService m82615n(ComponentContainer componentContainer) {
        return (ScheduledExecutorService) f89010b.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static /* synthetic */ Executor m82616o(ComponentContainer componentContainer) {
        return UiExecutor.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static /* synthetic */ ScheduledExecutorService m82617p() {
        return m82622u(Executors.newFixedThreadPool(4, m82612k("Firebase Background", 10, m82610i())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static /* synthetic */ ScheduledExecutorService m82618q() {
        return m82622u(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), m82612k("Firebase Lite", 0, m82621t())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static /* synthetic */ ScheduledExecutorService m82619r() {
        return m82622u(Executors.newCachedThreadPool(m82611j("Firebase Blocking", 11)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static /* synthetic */ ScheduledExecutorService m82620s() {
        return Executors.newSingleThreadScheduledExecutor(m82611j("Firebase Scheduler", 0));
    }

    /* JADX INFO: renamed from: t */
    private static StrictMode.ThreadPolicy m82621t() {
        return new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build();
    }

    /* JADX INFO: renamed from: u */
    private static ScheduledExecutorService m82622u(ExecutorService executorService) {
        return new DelegatingScheduledExecutorService(executorService, (ScheduledExecutorService) f89012d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        return Arrays.asList(Component.m82444d(Qualified.m82562a(Background.class, ScheduledExecutorService.class), Qualified.m82562a(Background.class, ExecutorService.class), Qualified.m82562a(Background.class, Executor.class)).m82469f(new ComponentFactory() { // from class: com.google.firebase.concurrent.t
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return ExecutorsRegistrar.m82613l(componentContainer);
            }
        }).m82467d(), Component.m82444d(Qualified.m82562a(Blocking.class, ScheduledExecutorService.class), Qualified.m82562a(Blocking.class, ExecutorService.class), Qualified.m82562a(Blocking.class, Executor.class)).m82469f(new ComponentFactory() { // from class: com.google.firebase.concurrent.u
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return ExecutorsRegistrar.m82614m(componentContainer);
            }
        }).m82467d(), Component.m82444d(Qualified.m82562a(Lightweight.class, ScheduledExecutorService.class), Qualified.m82562a(Lightweight.class, ExecutorService.class), Qualified.m82562a(Lightweight.class, Executor.class)).m82469f(new ComponentFactory() { // from class: com.google.firebase.concurrent.v
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return ExecutorsRegistrar.m82615n(componentContainer);
            }
        }).m82467d(), Component.m82443c(Qualified.m82562a(UiThread.class, Executor.class)).m82469f(new ComponentFactory() { // from class: com.google.firebase.concurrent.w
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return ExecutorsRegistrar.m82616o(componentContainer);
            }
        }).m82467d());
    }
}
