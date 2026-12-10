package io.appmetrica.analytics.coreutils.internal.cache;

/* JADX INFO: renamed from: io.appmetrica.analytics.coreutils.internal.cache.a */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC23298a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ LocationDataCacheUpdateScheduler f162809a;

    public RunnableC23298a(LocationDataCacheUpdateScheduler locationDataCacheUpdateScheduler) {
        this.f162809a = locationDataCacheUpdateScheduler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f162809a.f162805b.updateLastKnown();
    }
}
