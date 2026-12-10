package io.appmetrica.analytics.location.impl;

import android.content.Context;
import android.location.Location;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreapi.internal.system.PermissionExtractor;
import io.appmetrica.analytics.coreutils.internal.cache.LocationDataCacheUpdateScheduler;
import io.appmetrica.analytics.locationapi.internal.ILastKnownUpdater;
import io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractor;
import io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProvider;
import io.appmetrica.analytics.locationapi.internal.LocationControllerObserver;
import io.appmetrica.analytics.locationapi.internal.LocationReceiver;
import io.appmetrica.analytics.locationapi.internal.LocationReceiverProvider;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: io.appmetrica.analytics.location.impl.k */
/* JADX INFO: loaded from: classes6.dex */
public final class C24654k implements ILastKnownUpdater, LocationControllerObserver {

    /* JADX INFO: renamed from: a */
    public final Context f166113a;

    /* JADX INFO: renamed from: b */
    public final PermissionExtractor f166114b;

    /* JADX INFO: renamed from: c */
    public final C24659p f166115c;

    /* JADX INFO: renamed from: d */
    public final IHandlerExecutor f166116d;

    /* JADX INFO: renamed from: e */
    public final C24657n f166117e;

    /* JADX INFO: renamed from: f */
    public final LocationDataCacheUpdateScheduler f166118f;

    /* JADX INFO: renamed from: g */
    public boolean f166119g;

    /* JADX INFO: renamed from: h */
    public final HashMap f166120h = new HashMap();

    /* JADX INFO: renamed from: i */
    public final HashMap f166121i = new HashMap();

    public C24654k(@NonNull Context context, @NonNull PermissionExtractor permissionExtractor, @NonNull IHandlerExecutor iHandlerExecutor, @NonNull C24659p c24659p) {
        this.f166113a = context;
        this.f166115c = c24659p;
        this.f166114b = permissionExtractor;
        this.f166116d = iHandlerExecutor;
        this.f166117e = new C24657n(c24659p);
        LocationDataCacheUpdateScheduler locationDataCacheUpdateScheduler = new LocationDataCacheUpdateScheduler(iHandlerExecutor, this, c24659p.m146028a(), "loc");
        this.f166118f = locationDataCacheUpdateScheduler;
        c24659p.m146028a().setUpdateScheduler(locationDataCacheUpdateScheduler);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Location m146017a() {
        return (Location) this.f166115c.f166132b.getData();
    }

    @AnyThread
    /* JADX INFO: renamed from: a */
    public final void m146018a(@NonNull C24652i c24652i) {
        this.f166116d.execute(new RunnableC24653j(this, c24652i));
    }

    @AnyThread
    /* JADX INFO: renamed from: a */
    public final synchronized void m146019a(@NonNull LastKnownLocationExtractorProvider lastKnownLocationExtractorProvider) {
        LastKnownLocationExtractor extractor = lastKnownLocationExtractorProvider.getExtractor(this.f166113a, this.f166114b, this.f166116d, this.f166117e);
        this.f166120h.put(lastKnownLocationExtractorProvider.getIdentifier(), extractor);
        if (this.f166119g) {
            extractor.updateLastKnownLocation();
        }
    }

    @AnyThread
    /* JADX INFO: renamed from: a */
    public final synchronized void m146020a(@NonNull LocationReceiverProvider locationReceiverProvider) {
        try {
            LocationReceiver locationReceiver = locationReceiverProvider.getLocationReceiver(this.f166113a, this.f166114b, this.f166116d, this.f166117e);
            LocationReceiver locationReceiver2 = (LocationReceiver) this.f166121i.put(locationReceiverProvider.getIdentifier(), locationReceiver);
            if (this.f166119g) {
                if (locationReceiver2 != null) {
                    locationReceiver2.stopLocationUpdates();
                }
                locationReceiver.startLocationUpdates();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m146021b() {
        try {
            this.f166118f.startUpdates();
            Iterator it = this.f166121i.values().iterator();
            while (it.hasNext()) {
                ((LocationReceiver) it.next()).startLocationUpdates();
            }
            updateLastKnown();
        } catch (Throwable th) {
            throw th;
        }
    }

    @AnyThread
    /* JADX INFO: renamed from: b */
    public final synchronized void m146022b(@NonNull LastKnownLocationExtractorProvider lastKnownLocationExtractorProvider) {
        this.f166120h.remove(lastKnownLocationExtractorProvider.getIdentifier());
    }

    @AnyThread
    /* JADX INFO: renamed from: b */
    public final synchronized void m146023b(@NonNull LocationReceiverProvider locationReceiverProvider) {
        LocationReceiver locationReceiver = (LocationReceiver) this.f166121i.remove(locationReceiverProvider.getIdentifier());
        if (locationReceiver != null && this.f166119g) {
            locationReceiver.stopLocationUpdates();
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m146024c() {
        this.f166118f.stopUpdates();
        Iterator it = this.f166121i.values().iterator();
        while (it.hasNext()) {
            ((LocationReceiver) it.next()).stopLocationUpdates();
        }
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LocationControllerObserver
    public final synchronized void startLocationTracking() {
        if (!this.f166119g) {
            this.f166119g = true;
            m146021b();
        }
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LocationControllerObserver
    public final synchronized void stopLocationTracking() {
        if (this.f166119g) {
            this.f166119g = false;
            m146024c();
        }
    }

    @Override // io.appmetrica.analytics.locationapi.internal.ILastKnownUpdater
    public final synchronized void updateLastKnown() {
        Iterator it = this.f166120h.values().iterator();
        while (it.hasNext()) {
            ((LastKnownLocationExtractor) it.next()).updateLastKnownLocation();
        }
    }
}
