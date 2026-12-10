package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.control.DataSendingRestrictionController;
import io.appmetrica.analytics.coreapi.internal.crypto.CryptoProvider;
import io.appmetrica.analytics.coreapi.internal.identifiers.PlatformIdentifiers;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrier;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.FirstExecutionConditionService;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.SdkEnvironmentProvider;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.applicationstate.ApplicationStateProvider;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.batteryinfo.ChargeTypeProvider;
import io.appmetrica.analytics.modulesapi.internal.common.ExecutorProvider;
import io.appmetrica.analytics.modulesapi.internal.common.ModuleSelfReporter;
import io.appmetrica.analytics.modulesapi.internal.service.LocationServiceApi;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleServiceLifecycleController;
import io.appmetrica.analytics.modulesapi.internal.service.ServiceContext;
import io.appmetrica.analytics.modulesapi.internal.service.ServiceNetworkContext;
import io.appmetrica.analytics.modulesapi.internal.service.ServiceStorageProvider;
import io.appmetrica.analytics.modulesapi.internal.service.ServiceWakeLock;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.nj */
/* JADX INFO: loaded from: classes4.dex */
public final class C24322nj implements ServiceContext {

    /* JADX INFO: renamed from: a */
    public final ModuleServiceLifecycleController f165428a;

    /* JADX INFO: renamed from: b */
    public final C24316nd f165429b = new C24316nd(getContext());

    /* JADX INFO: renamed from: c */
    public final C23562Jc f165430c = new C23562Jc();

    /* JADX INFO: renamed from: d */
    public final C23473Fj f165431d = new C23473Fj(getContext(), new C23449Ej(new C23647N1()));

    /* JADX INFO: renamed from: e */
    public final C23374Bj f165432e = new C23374Bj(getContext(), C24235ka.m145367h().m145391w(), C23939Z6.m144815a(getContext()).m144826h());

    /* JADX INFO: renamed from: f */
    public final C24520v9 f165433f = new C24520v9();

    /* JADX INFO: renamed from: g */
    public final C24413r6 f165434g = new C24413r6();

    public C24322nj(@NotNull ModuleServiceLifecycleController moduleServiceLifecycleController) {
        this.f165428a = moduleServiceLifecycleController;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C24316nd m145590a() {
        return this.f165429b;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final C23562Jc m145591b() {
        return this.f165430c;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final C23374Bj m145592c() {
        return this.f165432e;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final C23473Fj m145593d() {
        return this.f165431d;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceContext
    @NotNull
    public final ActivationBarrier getActivationBarrier() {
        return C24235ka.f165164C.f165166B.getActivationBarrier();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceContext
    @NotNull
    public final ApplicationStateProvider getApplicationStateProvider() {
        return C24235ka.f165164C.m145377i().f166061b;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceContext
    @NotNull
    public final ChargeTypeProvider getChargeTypeProvider() {
        C24235ka c24235ka = C24235ka.f165164C;
        C23935Z2 c23935z2 = c24235ka.f165171e;
        if (c23935z2 == null) {
            synchronized (c24235ka) {
                try {
                    c23935z2 = c24235ka.f165171e;
                    if (c23935z2 == null) {
                        c23935z2 = new C23935Z2(c24235ka.f165170d.m145893a(), c24235ka.m145377i().f166060a);
                        c24235ka.f165171e = c23935z2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c23935z2;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceContext
    @NotNull
    public final Context getContext() {
        return C24235ka.f165164C.f165167a;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceContext
    @NotNull
    public final CryptoProvider getCryptoProvider() {
        return this.f165434g;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceContext
    @NotNull
    public final DataSendingRestrictionController getDataSendingRestrictionController() {
        return C24235ka.f165164C.m145375f();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceContext
    @NotNull
    public final ExecutorProvider getExecutorProvider() {
        return this.f165433f;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceContext
    @NotNull
    public final FirstExecutionConditionService getFirstExecutionConditionService() {
        return C24235ka.f165164C.f165166B.getFirstExecutionService();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceContext
    @NotNull
    public final LocationServiceApi getLocationServiceApi() {
        return C24235ka.f165164C.m145378j();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceContext
    @NotNull
    public final ModuleServiceLifecycleController getModuleServiceLifecycleController() {
        return this.f165428a;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceContext
    public final ServiceNetworkContext getNetworkContext() {
        return this.f165429b;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceContext
    @NotNull
    public final PlatformIdentifiers getPlatformIdentifiers() {
        return C24235ka.f165164C.m145384p();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceContext
    @NotNull
    public final SdkEnvironmentProvider getSdkEnvironmentProvider() {
        return C24235ka.f165164C.m145387s();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceContext
    public final ModuleSelfReporter getSelfReporter() {
        return this.f165430c;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceContext
    public final ServiceStorageProvider getServiceStorageProvider() {
        return this.f165432e;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceContext
    public final ServiceWakeLock getServiceWakeLock() {
        return this.f165431d;
    }
}
