package io.appmetrica.analytics.location.impl;

import android.content.Context;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Looper;
import io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable;
import io.appmetrica.analytics.coreapi.internal.permission.PermissionResolutionStrategy;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import io.appmetrica.analytics.location.impl.C24661r;
import io.appmetrica.analytics.locationapi.internal.LocationReceiver;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.location.impl.r */
/* JADX INFO: loaded from: classes14.dex */
public final class C24661r extends C24664u implements LocationReceiver {

    /* JADX INFO: renamed from: e */
    public final Looper f166138e;

    /* JADX INFO: renamed from: f */
    public final long f166139f;

    public C24661r(@NotNull Context context, @NotNull Looper looper, @NotNull PermissionResolutionStrategy permissionResolutionStrategy, @NotNull LocationListener locationListener) {
        super(context, permissionResolutionStrategy, locationListener, "passive");
        this.f166138e = looper;
        this.f166139f = TimeUnit.SECONDS.toMillis(1L);
    }

    /* JADX INFO: renamed from: a */
    public static final Unit m146032a(C24661r c24661r, LocationManager locationManager) {
        locationManager.requestLocationUpdates(c24661r.f166148d, c24661r.f166139f, 0.0f, c24661r.f166147c, c24661r.f166138e);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: b */
    public static final Unit m146033b(C24661r c24661r, LocationManager locationManager) {
        locationManager.removeUpdates(c24661r.f166147c);
        return Unit.f175455a;
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LocationReceiver
    public final void startLocationUpdates() {
        if (this.f166146b.hasNecessaryPermissions(this.f166145a)) {
            SystemServiceUtils.accessSystemServiceByNameSafely(this.f166145a, "location", "request location updates for " + this.f166148d + " provider", "location manager", new FunctionWithThrowable() { // from class: b2.b
                @Override // io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable
                public final Object apply(Object obj) {
                    return C24661r.m146032a(this.f49673a, (LocationManager) obj);
                }
            });
        }
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LocationReceiver
    public final void stopLocationUpdates() {
        SystemServiceUtils.accessSystemServiceByNameSafely(this.f166145a, "location", "stop location updates for passive provider", "location manager", new FunctionWithThrowable() { // from class: b2.a
            @Override // io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable
            public final Object apply(Object obj) {
                return C24661r.m146033b(this.f49672a, (LocationManager) obj);
            }
        });
    }
}
