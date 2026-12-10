package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.dagger.internal.DaggerGenerated;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.QualifierMetadata;
import com.google.android.datatransport.runtime.dagger.internal.ScopeMetadata;
import com.google.android.datatransport.runtime.time.Clock;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes12.dex */
@QualifierMetadata
@ScopeMetadata
@DaggerGenerated
public final class SQLiteEventStore_Factory implements Factory<SQLiteEventStore> {

    /* JADX INFO: renamed from: a */
    private final Provider f73246a;

    /* JADX INFO: renamed from: b */
    private final Provider f73247b;

    /* JADX INFO: renamed from: c */
    private final Provider f73248c;

    /* JADX INFO: renamed from: d */
    private final Provider f73249d;

    /* JADX INFO: renamed from: e */
    private final Provider f73250e;

    public SQLiteEventStore_Factory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.f73246a = provider;
        this.f73247b = provider2;
        this.f73248c = provider3;
        this.f73249d = provider4;
        this.f73250e = provider5;
    }

    /* JADX INFO: renamed from: a */
    public static SQLiteEventStore_Factory m67109a(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        return new SQLiteEventStore_Factory(provider, provider2, provider3, provider4, provider5);
    }

    /* JADX INFO: renamed from: c */
    public static SQLiteEventStore m67110c(Clock clock, Clock clock2, Object obj, Object obj2, Provider provider) {
        return new SQLiteEventStore(clock, clock2, (EventStoreConfig) obj, (SchemaManager) obj2, provider);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public SQLiteEventStore get() {
        return m67110c((Clock) this.f73246a.get(), (Clock) this.f73247b.get(), this.f73248c.get(), this.f73249d.get(), this.f73250e);
    }
}
