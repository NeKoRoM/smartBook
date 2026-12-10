package com.google.android.datatransport.runtime.scheduling.persistence;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_EventStoreConfig extends EventStoreConfig {

    /* JADX INFO: renamed from: b */
    private final long f73220b;

    /* JADX INFO: renamed from: c */
    private final int f73221c;

    /* JADX INFO: renamed from: d */
    private final int f73222d;

    /* JADX INFO: renamed from: e */
    private final long f73223e;

    /* JADX INFO: renamed from: f */
    private final int f73224f;

    /* JADX INFO: loaded from: classes13.dex */
    static final class Builder extends EventStoreConfig.Builder {

        /* JADX INFO: renamed from: a */
        private Long f73225a;

        /* JADX INFO: renamed from: b */
        private Integer f73226b;

        /* JADX INFO: renamed from: c */
        private Integer f73227c;

        /* JADX INFO: renamed from: d */
        private Long f73228d;

        /* JADX INFO: renamed from: e */
        private Integer f73229e;

        Builder() {
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig.Builder
        /* JADX INFO: renamed from: a */
        EventStoreConfig mo66993a() {
            String str = "";
            if (this.f73225a == null) {
                str = " maxStorageSizeInBytes";
            }
            if (this.f73226b == null) {
                str = str + " loadBatchSize";
            }
            if (this.f73227c == null) {
                str = str + " criticalSectionEnterTimeoutMs";
            }
            if (this.f73228d == null) {
                str = str + " eventCleanUpAge";
            }
            if (this.f73229e == null) {
                str = str + " maxBlobByteSizePerRow";
            }
            if (str.isEmpty()) {
                return new AutoValue_EventStoreConfig(this.f73225a.longValue(), this.f73226b.intValue(), this.f73227c.intValue(), this.f73228d.longValue(), this.f73229e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig.Builder
        /* JADX INFO: renamed from: b */
        EventStoreConfig.Builder mo66994b(int i3) {
            this.f73227c = Integer.valueOf(i3);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig.Builder
        /* JADX INFO: renamed from: c */
        EventStoreConfig.Builder mo66995c(long j3) {
            this.f73228d = Long.valueOf(j3);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig.Builder
        /* JADX INFO: renamed from: d */
        EventStoreConfig.Builder mo66996d(int i3) {
            this.f73226b = Integer.valueOf(i3);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig.Builder
        /* JADX INFO: renamed from: e */
        EventStoreConfig.Builder mo66997e(int i3) {
            this.f73229e = Integer.valueOf(i3);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig.Builder
        /* JADX INFO: renamed from: f */
        EventStoreConfig.Builder mo66998f(long j3) {
            this.f73225a = Long.valueOf(j3);
            return this;
        }
    }

    private AutoValue_EventStoreConfig(long j3, int i3, int i4, long j4, int i5) {
        this.f73220b = j3;
        this.f73221c = i3;
        this.f73222d = i4;
        this.f73223e = j4;
        this.f73224f = i5;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig
    /* JADX INFO: renamed from: b */
    int mo66988b() {
        return this.f73222d;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig
    /* JADX INFO: renamed from: c */
    long mo66989c() {
        return this.f73223e;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig
    /* JADX INFO: renamed from: d */
    int mo66990d() {
        return this.f73221c;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig
    /* JADX INFO: renamed from: e */
    int mo66991e() {
        return this.f73224f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EventStoreConfig)) {
            return false;
        }
        EventStoreConfig eventStoreConfig = (EventStoreConfig) obj;
        return this.f73220b == eventStoreConfig.mo66992f() && this.f73221c == eventStoreConfig.mo66990d() && this.f73222d == eventStoreConfig.mo66988b() && this.f73223e == eventStoreConfig.mo66989c() && this.f73224f == eventStoreConfig.mo66991e();
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.EventStoreConfig
    /* JADX INFO: renamed from: f */
    long mo66992f() {
        return this.f73220b;
    }

    public int hashCode() {
        long j3 = this.f73220b;
        int i3 = (((((((int) (j3 ^ (j3 >>> 32))) ^ 1000003) * 1000003) ^ this.f73221c) * 1000003) ^ this.f73222d) * 1000003;
        long j4 = this.f73223e;
        return this.f73224f ^ ((i3 ^ ((int) ((j4 >>> 32) ^ j4))) * 1000003);
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.f73220b + ", loadBatchSize=" + this.f73221c + ", criticalSectionEnterTimeoutMs=" + this.f73222d + ", eventCleanUpAge=" + this.f73223e + ", maxBlobByteSizePerRow=" + this.f73224f + "}";
    }
}
