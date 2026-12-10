package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class nm0 implements io0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ko0 f155955a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final LocationManager f155956b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final yw1 f155957c;

    public nm0(@NotNull Context context, @NotNull ko0 locationSelector) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(locationSelector, "locationSelector");
        this.f155955a = locationSelector;
        Object systemService = context.getApplicationContext().getSystemService("location");
        LocationManager locationManager = systemService instanceof LocationManager ? (LocationManager) systemService : null;
        this.f155956b = locationManager;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this.f155957c = new yw1(applicationContext, locationManager);
    }

    @Override // com.yandex.mobile.ads.impl.io0
    @Nullable
    /* JADX INFO: renamed from: a */
    public final Location mo136124a() {
        List<String> allProviders;
        try {
            LocationManager locationManager = this.f155956b;
            allProviders = locationManager != null ? locationManager.getAllProviders() : null;
        } catch (Throwable unused) {
            dl0.m135498c(new Object[0]);
        }
        if (allProviders == null) {
            return null;
        }
        List listC = CollectionsKt.m151031c();
        Iterator<String> it = allProviders.iterator();
        while (it.hasNext()) {
            Location locationM143354a = this.f155957c.m143354a(it.next());
            if (locationM143354a != null) {
                listC.add(locationM143354a);
            }
        }
        return this.f155955a.m138295a(CollectionsKt.m151029a(listC));
    }
}
