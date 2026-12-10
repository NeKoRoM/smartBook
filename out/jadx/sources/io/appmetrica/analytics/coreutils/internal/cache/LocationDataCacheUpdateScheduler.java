package io.appmetrica.analytics.coreutils.internal.cache;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.cache.CacheUpdateScheduler;
import io.appmetrica.analytics.coreapi.internal.cache.UpdateConditionsChecker;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.locationapi.internal.ILastKnownUpdater;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes13.dex */
public class LocationDataCacheUpdateScheduler implements CacheUpdateScheduler {

    /* JADX INFO: renamed from: a */
    private final ICommonExecutor f162804a;

    /* JADX INFO: renamed from: b */
    private final ILastKnownUpdater f162805b;

    /* JADX INFO: renamed from: c */
    private final UpdateConditionsChecker f162806c;

    /* JADX INFO: renamed from: d */
    private final RunnableC23298a f162807d = new RunnableC23298a(this);

    /* JADX INFO: renamed from: e */
    private final RunnableC23299b f162808e = new RunnableC23299b(this);

    public LocationDataCacheUpdateScheduler(@NonNull ICommonExecutor iCommonExecutor, @NonNull ILastKnownUpdater iLastKnownUpdater, @NonNull UpdateConditionsChecker updateConditionsChecker, @NonNull String str) {
        this.f162804a = iCommonExecutor;
        this.f162805b = iLastKnownUpdater;
        this.f162806c = updateConditionsChecker;
        String.format("[LocationDataCacheUpdateScheduler-%s]", str);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.cache.CacheUpdateScheduler
    public void onStateUpdated() {
        this.f162804a.remove(this.f162807d);
        this.f162804a.executeDelayed(this.f162807d, 90L, TimeUnit.SECONDS);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.cache.CacheUpdateScheduler
    public void scheduleUpdateIfNeededNow() {
        this.f162804a.execute(this.f162808e);
    }

    public void startUpdates() {
        onStateUpdated();
    }

    public void stopUpdates() {
        this.f162804a.remove(this.f162807d);
        this.f162804a.remove(this.f162808e);
    }
}
