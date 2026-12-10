package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.permission.PermissionStrategy;
import io.appmetrica.analytics.locationapi.internal.LocationControllerObserver;
import java.util.List;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Mb */
/* JADX INFO: loaded from: classes13.dex */
public final class C23633Mb implements PermissionStrategy, LocationControllerObserver {

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final C23609Lb f163573b = new C23609Lb();

    /* JADX INFO: renamed from: c */
    public static final List f163574c = CollectionsKt.m151045q("android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION");

    /* JADX INFO: renamed from: a */
    public volatile boolean f163575a;

    @Override // io.appmetrica.analytics.coreapi.internal.permission.PermissionStrategy
    public final boolean forbidUsePermission(@NotNull String str) {
        if (f163574c.contains(str)) {
            return !this.f163575a;
        }
        return false;
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LocationControllerObserver
    public final void startLocationTracking() {
        this.f163575a = true;
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LocationControllerObserver
    public final void stopLocationTracking() {
        this.f163575a = false;
    }

    @NotNull
    public final String toString() {
        return "LocationFlagStrategy(enabled=" + this.f163575a + ", locationPermissions=" + f163574c + ')';
    }
}
