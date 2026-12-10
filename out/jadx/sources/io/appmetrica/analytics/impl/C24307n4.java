package io.appmetrica.analytics.impl;

import android.os.Bundle;
import io.appmetrica.analytics.coreapi.internal.identifiers.SdkIdentifiers;
import io.appmetrica.analytics.modulesapi.internal.client.ModuleClientEntryPoint;
import io.appmetrica.analytics.modulesapi.internal.client.ServiceConfigExtensionConfiguration;
import io.appmetrica.analytics.modulesapi.internal.client.ServiceConfigUpdateListener;
import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdRevenueProcessor;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ExceptionsKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.n4 */
/* JADX INFO: loaded from: classes13.dex */
public final class C24307n4 {

    /* JADX INFO: renamed from: a */
    public final C24281m4 f165369a = new C24281m4();

    /* JADX INFO: renamed from: b */
    public final CopyOnWriteArrayList f165370b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c */
    public InterfaceC23603L5 f165371c;

    /* JADX INFO: renamed from: a */
    public static void m145549a(String str, String str2, Throwable th) {
        C24110fj c24110fj = AbstractC23472Fi.f163245a;
        Map mapG = MapsKt.m151196g(TuplesKt.m150704a(str, MapsKt.m151196g(TuplesKt.m150704a(str2, ExceptionsKt.m150663b(th)))));
        c24110fj.getClass();
        c24110fj.m145146a(new C24057dj("client_module_errors", mapG));
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final ModuleAdRevenueProcessor m145550a() {
        C23675O5 c23675o5;
        InterfaceC23603L5 interfaceC23603L5 = this.f165371c;
        if (interfaceC23603L5 == null || (c23675o5 = ((C23936Z3) interfaceC23603L5).f164239b) == null) {
            return null;
        }
        return c23675o5.f163646b;
    }

    /* JADX INFO: renamed from: a */
    public final void m145551a(@Nullable Bundle bundle, @NotNull SdkIdentifiers sdkIdentifiers) {
        if (bundle == null) {
            return;
        }
        for (ModuleClientEntryPoint moduleClientEntryPoint : this.f165370b) {
            try {
                ServiceConfigExtensionConfiguration serviceConfigExtensionConfiguration = moduleClientEntryPoint.getServiceConfigExtensionConfiguration();
                if (serviceConfigExtensionConfiguration != null) {
                    ServiceConfigUpdateListener serviceConfigUpdateListener = serviceConfigExtensionConfiguration.getServiceConfigUpdateListener();
                    C24281m4 c24281m4 = this.f165369a;
                    String identifier = moduleClientEntryPoint.getIdentifier();
                    c24281m4.getClass();
                    Bundle bundle2 = bundle.getBundle(identifier);
                    C24255l4 c24255l4 = bundle2 != null ? new C24255l4(sdkIdentifiers, serviceConfigExtensionConfiguration.getBundleConverter().fromBundle(bundle2)) : null;
                    if (c24255l4 != null) {
                        serviceConfigUpdateListener.onServiceConfigUpdated(c24255l4);
                    }
                }
            } catch (Throwable th) {
                m145549a(moduleClientEntryPoint.getIdentifier(), "notifyModulesWithConfig", th);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m145552a(@NotNull InterfaceC23603L5 interfaceC23603L5) {
        this.f165371c = interfaceC23603L5;
        HashSet hashSet = new HashSet();
        for (ModuleClientEntryPoint moduleClientEntryPoint : this.f165370b) {
            try {
                moduleClientEntryPoint.initClientSide(interfaceC23603L5);
            } catch (Throwable th) {
                m145549a(moduleClientEntryPoint.getIdentifier(), "initClientSide", th);
                hashSet.add(moduleClientEntryPoint);
            }
        }
        this.f165370b.removeAll(hashSet);
    }

    /* JADX INFO: renamed from: a */
    public final void m145553a(@NotNull ModuleClientEntryPoint<Object> moduleClientEntryPoint) {
        this.f165370b.add(moduleClientEntryPoint);
    }

    /* JADX INFO: renamed from: b */
    public final void m145554b() {
        for (ModuleClientEntryPoint moduleClientEntryPoint : this.f165370b) {
            try {
                moduleClientEntryPoint.onActivated();
            } catch (Throwable th) {
                m145549a(moduleClientEntryPoint.getIdentifier(), "onActivated", th);
            }
        }
    }
}
