package com.google.android.datatransport.runtime;

import android.content.Context;
import com.google.android.datatransport.runtime.backends.CreationContextFactory_Factory;
import com.google.android.datatransport.runtime.backends.MetadataBackendRegistry_Factory;
import com.google.android.datatransport.runtime.dagger.internal.DaggerGenerated;
import com.google.android.datatransport.runtime.dagger.internal.DoubleCheck;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.InstanceFactory;
import com.google.android.datatransport.runtime.dagger.internal.Preconditions;
import com.google.android.datatransport.runtime.scheduling.DefaultScheduler_Factory;
import com.google.android.datatransport.runtime.scheduling.SchedulingConfigModule_ConfigFactory;
import com.google.android.datatransport.runtime.scheduling.SchedulingModule_WorkSchedulerFactory;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader_Factory;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkInitializer_Factory;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStoreModule_DbNameFactory;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStoreModule_PackageNameFactory;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStoreModule_SchemaVersionFactory;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStoreModule_StoreConfigFactory;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore_Factory;
import com.google.android.datatransport.runtime.scheduling.persistence.SchemaManager_Factory;
import com.google.android.datatransport.runtime.time.TimeModule_EventClockFactory;
import com.google.android.datatransport.runtime.time.TimeModule_UptimeClockFactory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
@DaggerGenerated
final class DaggerTransportRuntimeComponent {

    /* JADX INFO: loaded from: classes.dex */
    private static final class Builder implements TransportRuntimeComponent.Builder {

        /* JADX INFO: renamed from: a */
        private Context f73014a;

        private Builder() {
        }

        @Override // com.google.android.datatransport.runtime.TransportRuntimeComponent.Builder
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Builder mo66785a(Context context) {
            this.f73014a = (Context) Preconditions.m66859b(context);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.TransportRuntimeComponent.Builder
        public TransportRuntimeComponent build() {
            Preconditions.m66858a(this.f73014a, Context.class);
            return new TransportRuntimeComponentImpl(this.f73014a);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static final class TransportRuntimeComponentImpl extends TransportRuntimeComponent {

        /* JADX INFO: renamed from: b */
        private final TransportRuntimeComponentImpl f73015b;

        /* JADX INFO: renamed from: c */
        private Provider f73016c;

        /* JADX INFO: renamed from: d */
        private Provider f73017d;

        /* JADX INFO: renamed from: f */
        private Provider f73018f;

        /* JADX INFO: renamed from: g */
        private Provider f73019g;

        /* JADX INFO: renamed from: h */
        private Provider f73020h;

        /* JADX INFO: renamed from: i */
        private Provider f73021i;

        /* JADX INFO: renamed from: j */
        private Provider f73022j;

        /* JADX INFO: renamed from: k */
        private Provider f73023k;

        /* JADX INFO: renamed from: l */
        private Provider f73024l;

        /* JADX INFO: renamed from: m */
        private Provider f73025m;

        /* JADX INFO: renamed from: n */
        private Provider f73026n;

        /* JADX INFO: renamed from: o */
        private Provider f73027o;

        /* JADX INFO: renamed from: p */
        private Provider f73028p;

        private TransportRuntimeComponentImpl(Context context) {
            this.f73015b = this;
            m66787c(context);
        }

        /* JADX INFO: renamed from: c */
        private void m66787c(Context context) {
            this.f73016c = DoubleCheck.m66855a(ExecutionModule_ExecutorFactory.m66802a());
            Factory factoryM66857a = InstanceFactory.m66857a(context);
            this.f73017d = factoryM66857a;
            CreationContextFactory_Factory creationContextFactory_FactoryM66845a = CreationContextFactory_Factory.m66845a(factoryM66857a, TimeModule_EventClockFactory.m67136a(), TimeModule_UptimeClockFactory.m67140a());
            this.f73018f = creationContextFactory_FactoryM66845a;
            this.f73019g = DoubleCheck.m66855a(MetadataBackendRegistry_Factory.m66852a(this.f73017d, creationContextFactory_FactoryM66845a));
            this.f73020h = SchemaManager_Factory.m67130a(this.f73017d, EventStoreModule_DbNameFactory.m67019a(), EventStoreModule_SchemaVersionFactory.m67026a());
            this.f73021i = DoubleCheck.m66855a(EventStoreModule_PackageNameFactory.m67023a(this.f73017d));
            this.f73022j = DoubleCheck.m66855a(SQLiteEventStore_Factory.m67109a(TimeModule_EventClockFactory.m67136a(), TimeModule_UptimeClockFactory.m67140a(), EventStoreModule_StoreConfigFactory.m67030a(), this.f73020h, this.f73021i));
            SchedulingConfigModule_ConfigFactory schedulingConfigModule_ConfigFactoryM66919b = SchedulingConfigModule_ConfigFactory.m66919b(TimeModule_EventClockFactory.m67136a());
            this.f73023k = schedulingConfigModule_ConfigFactoryM66919b;
            SchedulingModule_WorkSchedulerFactory schedulingModule_WorkSchedulerFactoryM66922a = SchedulingModule_WorkSchedulerFactory.m66922a(this.f73017d, this.f73022j, schedulingConfigModule_ConfigFactoryM66919b, TimeModule_UptimeClockFactory.m67140a());
            this.f73024l = schedulingModule_WorkSchedulerFactoryM66922a;
            Provider provider = this.f73016c;
            Provider provider2 = this.f73019g;
            Provider provider3 = this.f73022j;
            this.f73025m = DefaultScheduler_Factory.m66914a(provider, provider2, schedulingModule_WorkSchedulerFactoryM66922a, provider3, provider3);
            Provider provider4 = this.f73017d;
            Provider provider5 = this.f73019g;
            Provider provider6 = this.f73022j;
            this.f73026n = Uploader_Factory.m66977a(provider4, provider5, provider6, this.f73024l, this.f73016c, provider6, TimeModule_EventClockFactory.m67136a(), TimeModule_UptimeClockFactory.m67140a(), this.f73022j);
            Provider provider7 = this.f73016c;
            Provider provider8 = this.f73022j;
            this.f73027o = WorkInitializer_Factory.m66985a(provider7, provider8, this.f73024l, provider8);
            this.f73028p = DoubleCheck.m66855a(TransportRuntime_Factory.m66824a(TimeModule_EventClockFactory.m67136a(), TimeModule_UptimeClockFactory.m67140a(), this.f73025m, this.f73026n, this.f73027o));
        }

        @Override // com.google.android.datatransport.runtime.TransportRuntimeComponent
        /* JADX INFO: renamed from: a */
        EventStore mo66788a() {
            return (EventStore) this.f73022j.get();
        }

        @Override // com.google.android.datatransport.runtime.TransportRuntimeComponent
        /* JADX INFO: renamed from: b */
        TransportRuntime mo66789b() {
            return (TransportRuntime) this.f73028p.get();
        }
    }

    /* JADX INFO: renamed from: a */
    public static TransportRuntimeComponent.Builder m66784a() {
        return new Builder();
    }
}
