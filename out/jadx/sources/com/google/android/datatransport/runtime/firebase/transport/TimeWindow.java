package com.google.android.datatransport.runtime.firebase.transport;

/* JADX INFO: loaded from: classes.dex */
public final class TimeWindow {

    /* JADX INFO: renamed from: c */
    private static final TimeWindow f73122c = new Builder().m66898a();

    /* JADX INFO: renamed from: a */
    private final long f73123a;

    /* JADX INFO: renamed from: b */
    private final long f73124b;

    /* JADX INFO: loaded from: classes7.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private long f73125a = 0;

        /* JADX INFO: renamed from: b */
        private long f73126b = 0;

        Builder() {
        }

        /* JADX INFO: renamed from: a */
        public TimeWindow m66898a() {
            return new TimeWindow(this.f73125a, this.f73126b);
        }

        /* JADX INFO: renamed from: b */
        public Builder m66899b(long j3) {
            this.f73126b = j3;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public Builder m66900c(long j3) {
            this.f73125a = j3;
            return this;
        }
    }

    TimeWindow(long j3, long j4) {
        this.f73123a = j3;
        this.f73124b = j4;
    }

    /* JADX INFO: renamed from: c */
    public static Builder m66895c() {
        return new Builder();
    }

    /* JADX INFO: renamed from: a */
    public long m66896a() {
        return this.f73124b;
    }

    /* JADX INFO: renamed from: b */
    public long m66897b() {
        return this.f73123a;
    }
}
