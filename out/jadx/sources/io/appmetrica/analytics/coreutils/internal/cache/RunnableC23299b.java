package io.appmetrica.analytics.coreutils.internal.cache;

/* JADX INFO: renamed from: io.appmetrica.analytics.coreutils.internal.cache.b */
/* JADX INFO: loaded from: classes8.dex */
public final class RunnableC23299b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ LocationDataCacheUpdateScheduler f162810a;

    public RunnableC23299b(LocationDataCacheUpdateScheduler locationDataCacheUpdateScheduler) {
        this.f162810a = locationDataCacheUpdateScheduler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f162810a.f162806c.shouldUpdate()) {
            this.f162810a.f162807d.f162809a.f162805b.updateLastKnown();
        }
    }
}
