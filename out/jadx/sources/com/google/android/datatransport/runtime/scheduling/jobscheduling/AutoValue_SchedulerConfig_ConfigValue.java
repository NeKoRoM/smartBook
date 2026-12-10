package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_SchedulerConfig_ConfigValue extends SchedulerConfig.ConfigValue {

    /* JADX INFO: renamed from: a */
    private final long f73150a;

    /* JADX INFO: renamed from: b */
    private final long f73151b;

    /* JADX INFO: renamed from: c */
    private final Set f73152c;

    /* JADX INFO: loaded from: classes.dex */
    static final class Builder extends SchedulerConfig.ConfigValue.Builder {

        /* JADX INFO: renamed from: a */
        private Long f73153a;

        /* JADX INFO: renamed from: b */
        private Long f73154b;

        /* JADX INFO: renamed from: c */
        private Set f73155c;

        Builder() {
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue.Builder
        /* JADX INFO: renamed from: a */
        public SchedulerConfig.ConfigValue mo66935a() {
            String str = "";
            if (this.f73153a == null) {
                str = " delta";
            }
            if (this.f73154b == null) {
                str = str + " maxAllowedDelay";
            }
            if (this.f73155c == null) {
                str = str + " flags";
            }
            if (str.isEmpty()) {
                return new AutoValue_SchedulerConfig_ConfigValue(this.f73153a.longValue(), this.f73154b.longValue(), this.f73155c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue.Builder
        /* JADX INFO: renamed from: b */
        public SchedulerConfig.ConfigValue.Builder mo66936b(long j3) {
            this.f73153a = Long.valueOf(j3);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue.Builder
        /* JADX INFO: renamed from: c */
        public SchedulerConfig.ConfigValue.Builder mo66937c(Set set) {
            if (set == null) {
                throw new NullPointerException("Null flags");
            }
            this.f73155c = set;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue.Builder
        /* JADX INFO: renamed from: d */
        public SchedulerConfig.ConfigValue.Builder mo66938d(long j3) {
            this.f73154b = Long.valueOf(j3);
            return this;
        }
    }

    private AutoValue_SchedulerConfig_ConfigValue(long j3, long j4, Set set) {
        this.f73150a = j3;
        this.f73151b = j4;
        this.f73152c = set;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue
    /* JADX INFO: renamed from: b */
    long mo66932b() {
        return this.f73150a;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue
    /* JADX INFO: renamed from: c */
    Set mo66933c() {
        return this.f73152c;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue
    /* JADX INFO: renamed from: d */
    long mo66934d() {
        return this.f73151b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SchedulerConfig.ConfigValue)) {
            return false;
        }
        SchedulerConfig.ConfigValue configValue = (SchedulerConfig.ConfigValue) obj;
        return this.f73150a == configValue.mo66932b() && this.f73151b == configValue.mo66934d() && this.f73152c.equals(configValue.mo66933c());
    }

    public int hashCode() {
        long j3 = this.f73150a;
        int i3 = (((int) (j3 ^ (j3 >>> 32))) ^ 1000003) * 1000003;
        long j4 = this.f73151b;
        return this.f73152c.hashCode() ^ ((i3 ^ ((int) ((j4 >>> 32) ^ j4))) * 1000003);
    }

    public String toString() {
        return "ConfigValue{delta=" + this.f73150a + ", maxAllowedDelay=" + this.f73151b + ", flags=" + this.f73152c + "}";
    }
}
