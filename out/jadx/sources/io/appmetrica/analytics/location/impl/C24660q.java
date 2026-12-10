package io.appmetrica.analytics.location.impl;

import android.content.Context;
import android.location.LocationListener;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreapi.internal.system.PermissionExtractor;
import io.appmetrica.analytics.coreutils.internal.permission.SinglePermissionStrategy;
import io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractor;
import io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProvider;
import io.appmetrica.analytics.locationapi.internal.LocationReceiver;
import io.appmetrica.analytics.locationapi.internal.LocationReceiverProvider;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.location.impl.q */
/* JADX INFO: loaded from: classes8.dex */
public final class C24660q implements LastKnownLocationExtractorProvider, LocationReceiverProvider {

    /* JADX INFO: renamed from: a */
    public final String f166136a = "location-passive-provider";

    /* JADX INFO: renamed from: b */
    public C24661r f166137b;

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C24661r m146029a(@NotNull Context context, @NotNull PermissionExtractor permissionExtractor, @NotNull IHandlerExecutor iHandlerExecutor, @NotNull LocationListener locationListener) {
        return m146031c(context, permissionExtractor, iHandlerExecutor, locationListener);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final C24661r m146030b(@NotNull Context context, @NotNull PermissionExtractor permissionExtractor, @NotNull IHandlerExecutor iHandlerExecutor, @NotNull LocationListener locationListener) {
        return m146031c(context, permissionExtractor, iHandlerExecutor, locationListener);
    }

    /* JADX INFO: renamed from: c */
    public final synchronized C24661r m146031c(Context context, PermissionExtractor permissionExtractor, IHandlerExecutor iHandlerExecutor, LocationListener locationListener) {
        C24661r c24661r;
        try {
            if (this.f166137b == null) {
                this.f166137b = new C24661r(context, iHandlerExecutor.getLooper(), new SinglePermissionStrategy(permissionExtractor, "android.permission.ACCESS_FINE_LOCATION"), locationListener);
            }
            c24661r = this.f166137b;
            if (c24661r == null) {
                Intrinsics.m151734B("passiveProviderLocationReceiver");
                c24661r = null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return c24661r;
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProvider
    public final LastKnownLocationExtractor getExtractor(Context context, PermissionExtractor permissionExtractor, IHandlerExecutor iHandlerExecutor, LocationListener locationListener) {
        return m146031c(context, permissionExtractor, iHandlerExecutor, locationListener);
    }

    @Override // io.appmetrica.analytics.locationapi.internal.Identifiable
    @NotNull
    public final String getIdentifier() {
        return this.f166136a;
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LocationReceiverProvider
    public final LocationReceiver getLocationReceiver(Context context, PermissionExtractor permissionExtractor, IHandlerExecutor iHandlerExecutor, LocationListener locationListener) {
        return m146031c(context, permissionExtractor, iHandlerExecutor, locationListener);
    }
}
