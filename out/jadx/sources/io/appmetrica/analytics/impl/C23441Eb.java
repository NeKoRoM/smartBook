package io.appmetrica.analytics.impl;

import android.content.Context;
import android.location.Location;
import io.appmetrica.analytics.coreapi.internal.system.PermissionExtractor;
import io.appmetrica.analytics.locationapi.internal.CacheArguments;
import io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProvider;
import io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProviderFactory;
import io.appmetrica.analytics.locationapi.internal.LocationClient;
import io.appmetrica.analytics.locationapi.internal.LocationControllerObserver;
import io.appmetrica.analytics.locationapi.internal.LocationFilter;
import io.appmetrica.analytics.locationapi.internal.LocationReceiverProvider;
import io.appmetrica.analytics.locationapi.internal.LocationReceiverProviderFactory;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleLocationSourcesServiceController;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Eb */
/* JADX INFO: loaded from: classes14.dex */
public final class C23441Eb implements InterfaceC23416Db, InterfaceC24272ll {

    /* JADX INFO: renamed from: a */
    public final Context f163158a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC23513Hb f163159b;

    /* JADX INFO: renamed from: c */
    public final LocationClient f163160c;

    /* JADX INFO: renamed from: d */
    public final C24505uk f163161d;

    /* JADX INFO: renamed from: e */
    public final C23349Aj f163162e;

    /* JADX INFO: renamed from: f */
    public final LastKnownLocationExtractorProviderFactory f163163f;

    /* JADX INFO: renamed from: g */
    public final LocationReceiverProviderFactory f163164g;

    public C23441Eb(@NotNull Context context, @NotNull InterfaceC23513Hb interfaceC23513Hb, @NotNull LocationClient locationClient) {
        this.f163158a = context;
        this.f163159b = interfaceC23513Hb;
        this.f163160c = locationClient;
        C23633Mb c23633Mb = new C23633Mb();
        this.f163161d = new C24505uk(new C24386q5(c23633Mb, C24235ka.m145367h().m145381m().getAskForPermissionStrategy()));
        this.f163162e = C24235ka.m145367h().m145381m();
        ((C23585Kb) interfaceC23513Hb).m144301a(c23633Mb, true);
        ((C23585Kb) interfaceC23513Hb).m144301a(locationClient, true);
        this.f163163f = locationClient.getLastKnownExtractorProviderFactory();
        this.f163164g = locationClient.getLocationReceiverProviderFactory();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C24505uk m144100a() {
        return this.f163161d;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24272ll
    /* JADX INFO: renamed from: a */
    public final void mo143955a(@NotNull C24139gl c24139gl) {
        C24488u3 c24488u3 = c24139gl.f164921y;
        if (c24488u3 != null) {
            long j3 = c24488u3.f165810a;
            this.f163160c.updateCacheArguments(new CacheArguments(j3, ((long) 2) * j3));
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23416Db
    /* JADX INFO: renamed from: a */
    public final void mo144073a(@NotNull Object obj) {
        ((C23585Kb) this.f163159b).m144304b(obj);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23416Db
    /* JADX INFO: renamed from: a */
    public final void mo144074a(boolean z2) {
        ((C23585Kb) this.f163159b).m144303a(z2);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23416Db
    /* JADX INFO: renamed from: b */
    public final void mo144075b(@NotNull Object obj) {
        ((C23585Kb) this.f163159b).m144302a(obj);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.LocationServiceApi
    @NotNull
    public final LastKnownLocationExtractorProviderFactory getLastKnownExtractorProviderFactory() {
        return this.f163163f;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23416Db, io.appmetrica.analytics.modulesapi.internal.service.LocationServiceApi
    @Nullable
    public final Location getLocation() {
        return this.f163160c.getLocation();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.LocationServiceApi
    @NotNull
    public final LocationReceiverProviderFactory getLocationReceiverProviderFactory() {
        return this.f163164g;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.LocationServiceApi
    public final PermissionExtractor getPermissionExtractor() {
        return this.f163161d;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23416Db
    public final void init() {
        this.f163160c.init(this.f163158a, this.f163161d, C24235ka.f165164C.f165170d.m145895c(), this.f163162e.mo143942d());
        ModuleLocationSourcesServiceController moduleLocationSourcesServiceControllerMo143943e = this.f163162e.mo143943e();
        if (moduleLocationSourcesServiceControllerMo143943e != null) {
            moduleLocationSourcesServiceControllerMo143943e.init();
        } else {
            LocationClient locationClient = this.f163160c;
            locationClient.registerLocationSource(locationClient.getLastKnownExtractorProviderFactory().getGplLastKnownLocationExtractorProvider());
            LocationClient locationClient2 = this.f163160c;
            locationClient2.registerLocationSource(locationClient2.getLastKnownExtractorProviderFactory().getNetworkLastKnownLocationExtractorProvider());
        }
        ((C23585Kb) this.f163159b).m144300a(this.f163162e.mo143944f());
        C24235ka.f165164C.f165187u.m145332a(this);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.LocationServiceApi
    public final void registerControllerObserver(@NotNull LocationControllerObserver locationControllerObserver) {
        ((C23585Kb) this.f163159b).m144301a(locationControllerObserver, true);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.LocationServiceApi
    public final void registerSource(@NotNull LastKnownLocationExtractorProvider lastKnownLocationExtractorProvider) {
        this.f163160c.registerLocationSource(lastKnownLocationExtractorProvider);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.LocationServiceApi
    public final void registerSource(@NotNull LocationReceiverProvider locationReceiverProvider) {
        this.f163160c.registerLocationSource(locationReceiverProvider);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.LocationServiceApi
    public final void unregisterSource(@NotNull LastKnownLocationExtractorProvider lastKnownLocationExtractorProvider) {
        this.f163160c.unregisterLocationSource(lastKnownLocationExtractorProvider);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.LocationServiceApi
    public final void unregisterSource(@NotNull LocationReceiverProvider locationReceiverProvider) {
        this.f163160c.unregisterLocationSource(locationReceiverProvider);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.LocationServiceApi
    public final void updateLocationFilter(@NotNull LocationFilter locationFilter) {
        this.f163160c.updateLocationFilter(locationFilter);
    }
}
