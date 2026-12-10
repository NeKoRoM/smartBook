package com.google.android.datatransport.runtime.firebase.transport;

/* JADX INFO: loaded from: classes2.dex */
public final class GlobalMetrics {

    /* JADX INFO: renamed from: b */
    private static final GlobalMetrics f73095b = new Builder().m66875a();

    /* JADX INFO: renamed from: a */
    private final StorageMetrics f73096a;

    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private StorageMetrics f73097a = null;

        Builder() {
        }

        /* JADX INFO: renamed from: a */
        public GlobalMetrics m66875a() {
            return new GlobalMetrics(this.f73097a);
        }

        /* JADX INFO: renamed from: b */
        public Builder m66876b(StorageMetrics storageMetrics) {
            this.f73097a = storageMetrics;
            return this;
        }
    }

    GlobalMetrics(StorageMetrics storageMetrics) {
        this.f73096a = storageMetrics;
    }

    /* JADX INFO: renamed from: b */
    public static Builder m66873b() {
        return new Builder();
    }

    /* JADX INFO: renamed from: a */
    public StorageMetrics m66874a() {
        return this.f73096a;
    }
}
