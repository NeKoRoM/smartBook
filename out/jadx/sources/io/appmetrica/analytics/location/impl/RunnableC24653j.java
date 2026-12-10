package io.appmetrica.analytics.location.impl;

import io.appmetrica.analytics.locationapi.internal.CacheArguments;

/* JADX INFO: renamed from: io.appmetrica.analytics.location.impl.j */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC24653j implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24652i f166111a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24654k f166112b;

    public RunnableC24653j(C24654k c24654k, C24652i c24652i) {
        this.f166112b = c24654k;
        this.f166111a = c24652i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C24659p c24659p = this.f166112b.f166115c;
        C24652i c24652i = this.f166111a;
        c24659p.f166131a = c24652i;
        CacheArguments cacheArguments = c24652i.f166110b;
        c24659p.f166132b.updateCacheControl(cacheArguments.getRefreshPeriod(), cacheArguments.getOutdatedTimeInterval());
    }
}
