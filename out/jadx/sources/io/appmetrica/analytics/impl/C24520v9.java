package io.appmetrica.analytics.impl;

import android.os.Handler;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.InterruptionSafeThread;
import io.appmetrica.analytics.modulesapi.internal.common.ExecutorProvider;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.v9 */
/* JADX INFO: loaded from: classes7.dex */
public final class C24520v9 implements ExecutorProvider {

    /* JADX INFO: renamed from: a */
    public final C24504uj f165862a;

    /* JADX INFO: renamed from: b */
    public final IHandlerExecutor f165863b;

    public C24520v9() {
        C24504uj c24504ujM145389u = C24235ka.m145367h().m145389u();
        this.f165862a = c24504ujM145389u;
        this.f165863b = c24504ujM145389u.m145895c();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ExecutorProvider
    @NotNull
    public final IHandlerExecutor getDefaultExecutor() {
        return this.f165862a.m145893a();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ExecutorProvider
    @NotNull
    public final InterruptionSafeThread getInterruptionThread(@NotNull String str, @NotNull String str2, @NotNull Runnable runnable) {
        return new InterruptionSafeThread(runnable, (str + '-' + str2) + "-" + ThreadFactoryC24024cd.f164520a.incrementAndGet());
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ExecutorProvider
    @NotNull
    public final IHandlerExecutor getModuleExecutor() {
        return this.f165863b;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ExecutorProvider
    @NotNull
    public final IHandlerExecutor getSupportIOExecutor() {
        C24504uj c24504uj = this.f165862a;
        if (c24504uj.f165841f == null) {
            synchronized (c24504uj) {
                try {
                    if (c24504uj.f165841f == null) {
                        c24504uj.f165836a.getClass();
                        HandlerThreadC23895Xa handlerThreadC23895XaM145932a = C24546w9.m145932a("IAA-SIO");
                        c24504uj.f165841f = new C24546w9(handlerThreadC23895XaM145932a, handlerThreadC23895XaM145932a.getLooper(), new Handler(handlerThreadC23895XaM145932a.getLooper()));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c24504uj.f165841f;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ExecutorProvider
    @NotNull
    public final Executor getUiExecutor() {
        return this.f165862a.m145898f();
    }
}
