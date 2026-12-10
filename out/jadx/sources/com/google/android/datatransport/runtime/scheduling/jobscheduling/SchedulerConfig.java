package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobInfo;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.time.Clock;
import com.google.auto.value.AutoValue;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@AutoValue
public abstract class SchedulerConfig {

    /* JADX INFO: loaded from: classes5.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private Clock f73159a;

        /* JADX INFO: renamed from: b */
        private Map f73160b = new HashMap();

        /* JADX INFO: renamed from: a */
        public Builder m66951a(Priority priority, ConfigValue configValue) {
            this.f73160b.put(priority, configValue);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public SchedulerConfig m66952b() {
            if (this.f73159a == null) {
                throw new NullPointerException("missing required property: clock");
            }
            if (this.f73160b.keySet().size() < Priority.values().length) {
                throw new IllegalStateException("Not all priorities have been configured");
            }
            Map map = this.f73160b;
            this.f73160b = new HashMap();
            return SchedulerConfig.m66945d(this.f73159a, map);
        }

        /* JADX INFO: renamed from: c */
        public Builder m66953c(Clock clock) {
            this.f73159a = clock;
            return this;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @AutoValue
    public static abstract class ConfigValue {

        /* JADX INFO: loaded from: classes5.dex */
        @AutoValue.Builder
        public static abstract class Builder {
            /* JADX INFO: renamed from: a */
            public abstract ConfigValue mo66935a();

            /* JADX INFO: renamed from: b */
            public abstract Builder mo66936b(long j3);

            /* JADX INFO: renamed from: c */
            public abstract Builder mo66937c(Set set);

            /* JADX INFO: renamed from: d */
            public abstract Builder mo66938d(long j3);
        }

        /* JADX INFO: renamed from: a */
        public static Builder m66954a() {
            return new AutoValue_SchedulerConfig_ConfigValue.Builder().mo66937c(Collections.emptySet());
        }

        /* JADX INFO: renamed from: b */
        abstract long mo66932b();

        /* JADX INFO: renamed from: c */
        abstract Set mo66933c();

        /* JADX INFO: renamed from: d */
        abstract long mo66934d();
    }

    /* JADX INFO: loaded from: classes.dex */
    public enum Flag {
        NETWORK_UNMETERED,
        DEVICE_IDLE,
        DEVICE_CHARGING
    }

    /* JADX INFO: renamed from: a */
    private long m66943a(int i3, long j3) {
        int i4 = i3 - 1;
        return (long) (Math.pow(3.0d, i4) * j3 * Math.max(1.0d, Math.log(10000.0d) / Math.log((j3 > 1 ? j3 : 2L) * ((long) i4))));
    }

    /* JADX INFO: renamed from: b */
    public static Builder m66944b() {
        return new Builder();
    }

    /* JADX INFO: renamed from: d */
    static SchedulerConfig m66945d(Clock clock, Map map) {
        return new AutoValue_SchedulerConfig(clock, map);
    }

    /* JADX INFO: renamed from: f */
    public static SchedulerConfig m66946f(Clock clock) {
        return m66944b().m66951a(Priority.DEFAULT, ConfigValue.m66954a().mo66936b(30000L).mo66938d(86400000L).mo66935a()).m66951a(Priority.HIGHEST, ConfigValue.m66954a().mo66936b(1000L).mo66938d(86400000L).mo66935a()).m66951a(Priority.VERY_LOW, ConfigValue.m66954a().mo66936b(86400000L).mo66938d(86400000L).mo66937c(m66947i(Flag.DEVICE_IDLE)).mo66935a()).m66953c(clock).m66952b();
    }

    /* JADX INFO: renamed from: i */
    private static Set m66947i(Object... objArr) {
        return Collections.unmodifiableSet(new HashSet(Arrays.asList(objArr)));
    }

    /* JADX INFO: renamed from: j */
    private void m66948j(JobInfo.Builder builder, Set set) {
        if (set.contains(Flag.NETWORK_UNMETERED)) {
            builder.setRequiredNetworkType(2);
        } else {
            builder.setRequiredNetworkType(1);
        }
        if (set.contains(Flag.DEVICE_CHARGING)) {
            builder.setRequiresCharging(true);
        }
        if (set.contains(Flag.DEVICE_IDLE)) {
            builder.setRequiresDeviceIdle(true);
        }
    }

    /* JADX INFO: renamed from: c */
    public JobInfo.Builder m66949c(JobInfo.Builder builder, Priority priority, long j3, int i3) {
        builder.setMinimumLatency(m66950g(priority, j3, i3));
        m66948j(builder, ((ConfigValue) mo66931h().get(priority)).mo66933c());
        return builder;
    }

    /* JADX INFO: renamed from: e */
    abstract Clock mo66930e();

    /* JADX INFO: renamed from: g */
    public long m66950g(Priority priority, long j3, int i3) {
        long jMo67133a = j3 - mo66930e().mo67133a();
        ConfigValue configValue = (ConfigValue) mo66931h().get(priority);
        return Math.min(Math.max(m66943a(i3, configValue.mo66932b()), jMo67133a), configValue.mo66934d());
    }

    /* JADX INFO: renamed from: h */
    abstract Map mo66931h();
}
