package io.appmetrica.analytics.impl;

import android.content.Intent;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleServiceLifecycleController;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleServiceLifecycleObserver;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Kc */
/* JADX INFO: loaded from: classes.dex */
public final class C23586Kc implements ModuleServiceLifecycleController {

    /* JADX INFO: renamed from: a */
    public final C23623M1 f163496a;

    public C23586Kc(@NotNull C23623M1 c23623m1) {
        this.f163496a = c23623m1;
    }

    /* JADX INFO: renamed from: a */
    public static final void m144305a(ModuleServiceLifecycleObserver moduleServiceLifecycleObserver, Intent intent) {
        moduleServiceLifecycleObserver.onFirstClientConnected();
    }

    /* JADX INFO: renamed from: b */
    public static final void m144306b(ModuleServiceLifecycleObserver moduleServiceLifecycleObserver, Intent intent) {
        moduleServiceLifecycleObserver.onAllClientsDisconnected();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ModuleServiceLifecycleController
    public final void registerObserver(@NotNull final ModuleServiceLifecycleObserver moduleServiceLifecycleObserver) {
        C23623M1 c23623m1 = this.f163496a;
        c23623m1.f163553b.put(new InterfaceC23599L1() { // from class: io.appmetrica.analytics.impl.jo
            @Override // io.appmetrica.analytics.impl.InterfaceC23599L1
            /* JADX INFO: renamed from: a */
            public final void mo143969a(Intent intent) {
                C23586Kc.m144305a(moduleServiceLifecycleObserver, intent);
            }
        }, new C23503H1(c23623m1));
        C23623M1 c23623m2 = this.f163496a;
        c23623m2.f163554c.put(new InterfaceC23599L1() { // from class: io.appmetrica.analytics.impl.ko
            @Override // io.appmetrica.analytics.impl.InterfaceC23599L1
            /* JADX INFO: renamed from: a */
            public final void mo143969a(Intent intent) {
                C23586Kc.m144306b(moduleServiceLifecycleObserver, intent);
            }
        }, new C23551J1(c23623m2));
    }
}
