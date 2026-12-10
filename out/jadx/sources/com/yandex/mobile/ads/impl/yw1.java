package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import java.util.HashSet;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class yw1 {

    /* JADX INFO: renamed from: c */
    @NotNull
    private static final HashSet f161602c = new HashSet(CollectionsKt.m151033e("gps"));

    /* JADX INFO: renamed from: d */
    @NotNull
    private static final HashSet f161603d = new HashSet(CollectionsKt.m151045q("gps", "passive"));

    /* JADX INFO: renamed from: a */
    @Nullable
    private final LocationManager f161604a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final va1 f161605b;

    public /* synthetic */ yw1(Context context, LocationManager locationManager) {
        this(context, locationManager, new va1(context));
    }

    public yw1(@NotNull Context context, @Nullable LocationManager locationManager, @NotNull va1 permissionExtractor) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(permissionExtractor, "permissionExtractor");
        this.f161604a = locationManager;
        this.f161605b = permissionExtractor;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Location m143354a(@NotNull String locationProvider) {
        Intrinsics.m151744j(locationProvider, "locationProvider");
        boolean zM141967a = this.f161605b.m141967a();
        boolean zM141968b = this.f161605b.m141968b();
        boolean zContains = f161602c.contains(locationProvider);
        if (f161603d.contains(locationProvider)) {
            if (zContains || !zM141967a || !zM141968b) {
                return null;
            }
        } else if (zContains || !zM141967a) {
            return null;
        }
        try {
            LocationManager locationManager = this.f161604a;
            if (locationManager == null) {
                return null;
            }
            Location lastKnownLocation = locationManager.getLastKnownLocation(locationProvider);
            dl0.m135495a(locationProvider, lastKnownLocation);
            return lastKnownLocation;
        } catch (Throwable unused) {
            dl0.m135497b(new Object[0]);
            return null;
        }
    }
}
