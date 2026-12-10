package io.appmetrica.analytics.impl;

import android.location.Location;
import android.os.Bundle;
import com.json.C14170v8;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreapi.internal.control.Toggle;
import io.appmetrica.analytics.coreapi.internal.identifiers.SdkIdentifiers;
import io.appmetrica.analytics.coreapi.internal.permission.PermissionStrategy;
import io.appmetrica.analytics.modulesapi.internal.common.AskForPermissionStrategyModuleProvider;
import io.appmetrica.analytics.modulesapi.internal.service.ClientConfigProvider;
import io.appmetrica.analytics.modulesapi.internal.service.LocationServiceExtension;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleLocationSourcesServiceController;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleServiceEntryPoint;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleServicesDatabase;
import io.appmetrica.analytics.modulesapi.internal.service.RemoteConfigExtensionConfiguration;
import io.appmetrica.analytics.modulesapi.internal.service.ServiceContext;
import io.appmetrica.analytics.modulesapi.internal.service.event.ModuleEventServiceHandlerFactory;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ExceptionsKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Aj */
/* JADX INFO: loaded from: classes8.dex */
public final class C23349Aj implements InterfaceC23342Ac, InterfaceC24272ll, AskForPermissionStrategyModuleProvider {

    /* JADX INFO: renamed from: a */
    public final String f162962a = "rp";

    /* JADX INFO: renamed from: b */
    public final CopyOnWriteArrayList f162963b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c */
    public volatile AskForPermissionStrategyModuleProvider f162964c = new C23362B7();

    @Override // io.appmetrica.analytics.impl.InterfaceC23342Ac
    @NotNull
    /* JADX INFO: renamed from: a */
    public final List<ModuleServicesDatabase> mo143939a() {
        Object objValueOf;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList<ModuleServiceEntryPoint> copyOnWriteArrayList = this.f162963b;
        ArrayList arrayList2 = new ArrayList();
        for (ModuleServiceEntryPoint moduleServiceEntryPoint : copyOnWriteArrayList) {
            try {
                ModuleServicesDatabase moduleServicesDatabase = moduleServiceEntryPoint.getModuleServicesDatabase();
                objValueOf = moduleServicesDatabase != null ? Boolean.valueOf(arrayList.add(moduleServicesDatabase)) : null;
            } catch (Throwable th) {
                hashSet.add(moduleServiceEntryPoint);
                String identifier = moduleServiceEntryPoint.getIdentifier();
                C24110fj c24110fj = AbstractC23472Fi.f163245a;
                Map mapG = MapsKt.m151196g(TuplesKt.m150704a(identifier, MapsKt.m151196g(TuplesKt.m150704a("db", ExceptionsKt.m150663b(th)))));
                c24110fj.getClass();
                c24110fj.m145146a(new C24057dj("service_module_errors", mapG));
                objValueOf = Unit.f175455a;
            }
            if (objValueOf != null) {
                arrayList2.add(objValueOf);
            }
        }
        this.f162963b.removeAll(hashSet);
        return arrayList;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24272ll
    /* JADX INFO: renamed from: a */
    public final void mo143955a(@NotNull C24139gl c24139gl) {
        SdkIdentifiers sdkIdentifiers = new SdkIdentifiers(c24139gl.m145222e(), c24139gl.m145218a(), c24139gl.m145219b());
        C24000bg c24000bg = new C24000bg(c24139gl.m145220c(), c24139gl.m145221d());
        for (ModuleServiceEntryPoint moduleServiceEntryPoint : this.f162963b) {
            RemoteConfigExtensionConfiguration remoteConfigExtensionConfiguration = moduleServiceEntryPoint.getRemoteConfigExtensionConfiguration();
            if (remoteConfigExtensionConfiguration != null) {
                remoteConfigExtensionConfiguration.getRemoteConfigUpdateListener().onRemoteConfigUpdated(new C24634zj(sdkIdentifiers, c24000bg, c24139gl.f164895B.get(moduleServiceEntryPoint.getIdentifier())));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final void m143956a(@NotNull ModuleServiceEntryPoint<Object> moduleServiceEntryPoint) {
        this.f162963b.add(moduleServiceEntryPoint);
        if (Intrinsics.m151739e(this.f162962a, moduleServiceEntryPoint.getIdentifier()) && (moduleServiceEntryPoint instanceof AskForPermissionStrategyModuleProvider)) {
            this.f162964c = (AskForPermissionStrategyModuleProvider) moduleServiceEntryPoint;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m143957a(@NotNull ServiceContext serviceContext, @NotNull C24139gl c24139gl) {
        HashSet hashSet = new HashSet();
        for (ModuleServiceEntryPoint moduleServiceEntryPoint : this.f162963b) {
            try {
                moduleServiceEntryPoint.initServiceSide(serviceContext, new C24634zj(new SdkIdentifiers(c24139gl.f164900d, c24139gl.f164897a, c24139gl.f164898b), new C24000bg(c24139gl.f164918v, c24139gl.f164917u), c24139gl.f164895B.get(moduleServiceEntryPoint.getIdentifier())));
                ModuleEventServiceHandlerFactory moduleEventServiceHandlerFactory = moduleServiceEntryPoint.getModuleEventServiceHandlerFactory();
                if (moduleEventServiceHandlerFactory != null) {
                    C23442Ec c23442Ec = C24235ka.f165164C.f165186t;
                    String identifier = moduleServiceEntryPoint.getIdentifier();
                    synchronized (c23442Ec) {
                        try {
                            c23442Ec.f163165a.put(identifier, moduleEventServiceHandlerFactory);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } else {
                    continue;
                }
            } catch (Throwable th2) {
                String identifier2 = moduleServiceEntryPoint.getIdentifier();
                C24110fj c24110fj = AbstractC23472Fi.f163245a;
                Map mapG = MapsKt.m151196g(TuplesKt.m150704a(identifier2, MapsKt.m151196g(TuplesKt.m150704a(C14170v8.a.f103990e, ExceptionsKt.m150663b(th2)))));
                c24110fj.getClass();
                c24110fj.m145146a(new C24057dj("service_module_errors", mapG));
                hashSet.add(moduleServiceEntryPoint);
            }
        }
        this.f162963b.removeAll(hashSet);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23342Ac
    @NotNull
    /* JADX INFO: renamed from: b */
    public final Map<String, C23538Ic> mo143940b() {
        CopyOnWriteArrayList<ModuleServiceEntryPoint> copyOnWriteArrayList = this.f162963b;
        ArrayList arrayList = new ArrayList();
        for (ModuleServiceEntryPoint moduleServiceEntryPoint : copyOnWriteArrayList) {
            RemoteConfigExtensionConfiguration remoteConfigExtensionConfiguration = moduleServiceEntryPoint.getRemoteConfigExtensionConfiguration();
            Pair pairM150704a = remoteConfigExtensionConfiguration != null ? TuplesKt.m150704a(moduleServiceEntryPoint.getIdentifier(), new C23538Ic(remoteConfigExtensionConfiguration)) : null;
            if (pairM150704a != null) {
                arrayList.add(pairM150704a);
            }
        }
        return MapsKt.m151221z(arrayList);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23342Ac
    @NotNull
    /* JADX INFO: renamed from: c */
    public final Map<String, Integer> mo143941c() {
        List listN;
        Map<String, Integer> blocks;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f162963b;
        ArrayList arrayList = new ArrayList();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            RemoteConfigExtensionConfiguration remoteConfigExtensionConfiguration = ((ModuleServiceEntryPoint) it.next()).getRemoteConfigExtensionConfiguration();
            if (remoteConfigExtensionConfiguration == null || (blocks = remoteConfigExtensionConfiguration.getBlocks()) == null || (listN = MapsKt.m151223H(blocks)) == null) {
                listN = CollectionsKt.m151042n();
            }
            CollectionsKt.m151060E(arrayList, listN);
        }
        return MapsKt.m151221z(arrayList);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23342Ac
    @NotNull
    /* JADX INFO: renamed from: d */
    public final List<Consumer<Location>> mo143942d() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f162963b;
        ArrayList arrayList = new ArrayList();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            LocationServiceExtension locationServiceExtension = ((ModuleServiceEntryPoint) it.next()).getLocationServiceExtension();
            Consumer<Location> locationConsumer = locationServiceExtension != null ? locationServiceExtension.getLocationConsumer() : null;
            if (locationConsumer != null) {
                arrayList.add(locationConsumer);
            }
        }
        return arrayList;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23342Ac
    @Nullable
    /* JADX INFO: renamed from: e */
    public final ModuleLocationSourcesServiceController mo143943e() {
        ModuleLocationSourcesServiceController locationSourcesController;
        Iterator it = this.f162963b.iterator();
        do {
            locationSourcesController = null;
            if (!it.hasNext()) {
                break;
            }
            LocationServiceExtension locationServiceExtension = ((ModuleServiceEntryPoint) it.next()).getLocationServiceExtension();
            if (locationServiceExtension != null) {
                locationSourcesController = locationServiceExtension.getLocationSourcesController();
            }
        } while (locationSourcesController == null);
        return locationSourcesController;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23342Ac
    @Nullable
    /* JADX INFO: renamed from: f */
    public final Toggle mo143944f() {
        Toggle locationControllerAppStateToggle;
        Iterator it = this.f162963b.iterator();
        do {
            locationControllerAppStateToggle = null;
            if (!it.hasNext()) {
                break;
            }
            LocationServiceExtension locationServiceExtension = ((ModuleServiceEntryPoint) it.next()).getLocationServiceExtension();
            if (locationServiceExtension != null) {
                locationControllerAppStateToggle = locationServiceExtension.getLocationControllerAppStateToggle();
            }
        } while (locationControllerAppStateToggle == null);
        return locationControllerAppStateToggle;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23342Ac
    @NotNull
    /* JADX INFO: renamed from: g */
    public final List<String> mo143945g() {
        List<String> listN;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f162963b;
        ArrayList arrayList = new ArrayList();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            RemoteConfigExtensionConfiguration remoteConfigExtensionConfiguration = ((ModuleServiceEntryPoint) it.next()).getRemoteConfigExtensionConfiguration();
            if (remoteConfigExtensionConfiguration == null || (listN = remoteConfigExtensionConfiguration.getFeatures()) == null) {
                listN = CollectionsKt.m151042n();
            }
            CollectionsKt.m151060E(arrayList, listN);
        }
        return arrayList;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.AskForPermissionStrategyModuleProvider
    @NotNull
    public final PermissionStrategy getAskForPermissionStrategy() {
        return this.f162964c.getAskForPermissionStrategy();
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public final Bundle m143958h() {
        Bundle bundle = new Bundle();
        for (ModuleServiceEntryPoint moduleServiceEntryPoint : this.f162963b) {
            ClientConfigProvider clientConfigProvider = moduleServiceEntryPoint.getClientConfigProvider();
            Bundle configBundleForClient = clientConfigProvider != null ? clientConfigProvider.getConfigBundleForClient() : null;
            if (configBundleForClient != null) {
                bundle.putBundle(moduleServiceEntryPoint.getIdentifier(), configBundleForClient);
            }
        }
        return bundle;
    }
}
