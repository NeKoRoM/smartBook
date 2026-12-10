package com.dynatrace.android.agent.conf;

/* JADX INFO: loaded from: classes12.dex */
public final class SessionSplitConfiguration {

    /* JADX INFO: renamed from: c */
    static final SessionSplitConfiguration f68709c = m61258a().m61265c();

    /* JADX INFO: renamed from: a */
    private final int f68710a;

    /* JADX INFO: renamed from: b */
    private final int f68711b;

    /* JADX INFO: loaded from: classes9.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private int f68712a = 360;

        /* JADX INFO: renamed from: b */
        private int f68713b = 600;

        /* JADX INFO: renamed from: c */
        public SessionSplitConfiguration m61265c() {
            return new SessionSplitConfiguration(this);
        }

        /* JADX INFO: renamed from: d */
        public Builder m61266d(int i3) {
            this.f68713b = i3;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public Builder m61267e(int i3) {
            this.f68712a = i3;
            return this;
        }
    }

    private SessionSplitConfiguration(Builder builder) {
        this.f68710a = builder.f68712a;
        this.f68711b = builder.f68713b;
    }

    /* JADX INFO: renamed from: a */
    public static Builder m61258a() {
        return new Builder();
    }

    /* JADX INFO: renamed from: b */
    public long m61259b() {
        return ((long) this.f68711b) * 1000;
    }

    /* JADX INFO: renamed from: c */
    public long m61260c() {
        return this.f68711b;
    }

    /* JADX INFO: renamed from: d */
    public long m61261d() {
        return this.f68710a;
    }

    /* JADX INFO: renamed from: e */
    public long m61262e() {
        return ((long) (this.f68710a * 60)) * 1000;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SessionSplitConfiguration.class != obj.getClass()) {
            return false;
        }
        SessionSplitConfiguration sessionSplitConfiguration = (SessionSplitConfiguration) obj;
        return this.f68710a == sessionSplitConfiguration.f68710a && this.f68711b == sessionSplitConfiguration.f68711b;
    }

    public int hashCode() {
        return (this.f68710a * 31) + this.f68711b;
    }

    public String toString() {
        return "SessionSplitConfiguration{maxSessionDuration=" + this.f68710a + ", inactivityTimeout=" + this.f68711b + '}';
    }
}
