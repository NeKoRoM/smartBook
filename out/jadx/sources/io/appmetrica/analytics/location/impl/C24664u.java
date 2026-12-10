package io.appmetrica.analytics.location.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable;
import io.appmetrica.analytics.coreapi.internal.permission.PermissionResolutionStrategy;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import io.appmetrica.analytics.location.impl.C24664u;
import io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.location.impl.u */
/* JADX INFO: loaded from: classes12.dex */
public class C24664u implements LastKnownLocationExtractor {

    /* JADX INFO: renamed from: a */
    public final Context f166145a;

    /* JADX INFO: renamed from: b */
    public final PermissionResolutionStrategy f166146b;

    /* JADX INFO: renamed from: c */
    public final LocationListener f166147c;

    /* JADX INFO: renamed from: d */
    public final String f166148d;

    public C24664u(@NotNull Context context, @NotNull PermissionResolutionStrategy permissionResolutionStrategy, @NotNull LocationListener locationListener, @NotNull String str) {
        this.f166145a = context;
        this.f166146b = permissionResolutionStrategy;
        this.f166147c = locationListener;
        this.f166148d = str;
    }

    /* JADX INFO: renamed from: a */
    public static final Location m146034a(C24664u c24664u, LocationManager locationManager) {
        return locationManager.getLastKnownLocation(c24664u.f166148d);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Context m146035a() {
        return this.f166145a;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final LocationListener m146036b() {
        return this.f166147c;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final PermissionResolutionStrategy m146037c() {
        return this.f166146b;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final String m146038d() {
        return this.f166148d;
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractor
    @SuppressLint({"MissingPermission"})
    public final void updateLastKnownLocation() {
        if (this.f166146b.hasNecessaryPermissions(this.f166145a)) {
            Location location = (Location) SystemServiceUtils.accessSystemServiceByNameSafely(this.f166145a, "location", "getting last known location for provider " + this.f166148d, "location manager", new FunctionWithThrowable() { // from class: b2.c
                @Override // io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable
                public final Object apply(Object obj) {
                    return C24664u.m146034a(this.f49674a, (LocationManager) obj);
                }
            });
            if (location != null) {
                this.f166147c.onLocationChanged(location);
            }
        }
    }
}
