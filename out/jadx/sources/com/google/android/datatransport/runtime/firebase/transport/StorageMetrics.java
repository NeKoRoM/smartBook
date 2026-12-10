package com.google.android.datatransport.runtime.firebase.transport;

/* JADX INFO: loaded from: classes10.dex */
public final class StorageMetrics {

    /* JADX INFO: renamed from: c */
    private static final StorageMetrics f73117c = new Builder().m66892a();

    /* JADX INFO: renamed from: a */
    private final long f73118a;

    /* JADX INFO: renamed from: b */
    private final long f73119b;

    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private long f73120a = 0;

        /* JADX INFO: renamed from: b */
        private long f73121b = 0;

        Builder() {
        }

        /* JADX INFO: renamed from: a */
        public StorageMetrics m66892a() {
            return new StorageMetrics(this.f73120a, this.f73121b);
        }

        /* JADX INFO: renamed from: b */
        public Builder m66893b(long j3) {
            this.f73120a = j3;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public Builder m66894c(long j3) {
            this.f73121b = j3;
            return this;
        }
    }

    StorageMetrics(long j3, long j4) {
        this.f73118a = j3;
        this.f73119b = j4;
    }

    /* JADX INFO: renamed from: c */
    public static Builder m66889c() {
        return new Builder();
    }

    /* JADX INFO: renamed from: a */
    public long m66890a() {
        return this.f73118a;
    }

    /* JADX INFO: renamed from: b */
    public long m66891b() {
        return this.f73119b;
    }
}
