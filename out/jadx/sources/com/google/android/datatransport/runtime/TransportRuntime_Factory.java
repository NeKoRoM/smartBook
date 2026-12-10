package com.google.android.datatransport.runtime;

import com.google.android.datatransport.runtime.dagger.internal.DaggerGenerated;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.QualifierMetadata;
import com.google.android.datatransport.runtime.dagger.internal.ScopeMetadata;
import com.google.android.datatransport.runtime.scheduling.Scheduler;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkInitializer;
import com.google.android.datatransport.runtime.time.Clock;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes14.dex */
@QualifierMetadata
@ScopeMetadata
@DaggerGenerated
public final class TransportRuntime_Factory implements Factory<TransportRuntime> {

    /* JADX INFO: renamed from: a */
    private final Provider f73048a;

    /* JADX INFO: renamed from: b */
    private final Provider f73049b;

    /* JADX INFO: renamed from: c */
    private final Provider f73050c;

    /* JADX INFO: renamed from: d */
    private final Provider f73051d;

    /* JADX INFO: renamed from: e */
    private final Provider f73052e;

    public TransportRuntime_Factory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.f73048a = provider;
        this.f73049b = provider2;
        this.f73050c = provider3;
        this.f73051d = provider4;
        this.f73052e = provider5;
    }

    /* JADX INFO: renamed from: a */
    public static TransportRuntime_Factory m66824a(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        return new TransportRuntime_Factory(provider, provider2, provider3, provider4, provider5);
    }

    /* JADX INFO: renamed from: c */
    public static TransportRuntime m66825c(Clock clock, Clock clock2, Scheduler scheduler, Uploader uploader, WorkInitializer workInitializer) {
        return new TransportRuntime(clock, clock2, scheduler, uploader, workInitializer);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TransportRuntime get() {
        return m66825c((Clock) this.f73048a.get(), (Clock) this.f73049b.get(), (Scheduler) this.f73050c.get(), (Uploader) this.f73051d.get(), (WorkInitializer) this.f73052e.get());
    }
}
