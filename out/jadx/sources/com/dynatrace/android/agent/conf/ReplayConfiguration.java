package com.dynatrace.android.agent.conf;

/* JADX INFO: loaded from: classes11.dex */
public final class ReplayConfiguration {

    /* JADX INFO: renamed from: e */
    static final ReplayConfiguration f68665e = m61164e().m61173e();

    /* JADX INFO: renamed from: a */
    private final boolean f68666a;

    /* JADX INFO: renamed from: b */
    private final int f68667b;

    /* JADX INFO: renamed from: c */
    private final int f68668c;

    /* JADX INFO: renamed from: d */
    private final int f68669d;

    /* JADX INFO: loaded from: classes13.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private boolean f68670a;

        /* JADX INFO: renamed from: b */
        private int f68671b;

        /* JADX INFO: renamed from: c */
        private int f68672c;

        /* JADX INFO: renamed from: d */
        private int f68673d;

        public Builder() {
            this.f68670a = false;
            this.f68671b = 0;
            this.f68672c = 1;
            this.f68673d = 0;
        }

        public Builder(ReplayConfiguration replayConfiguration) {
            this.f68670a = replayConfiguration.f68666a;
            this.f68671b = replayConfiguration.f68667b;
            this.f68672c = replayConfiguration.f68668c;
            this.f68673d = replayConfiguration.f68669d;
        }

        /* JADX INFO: renamed from: e */
        public ReplayConfiguration m61173e() {
            return new ReplayConfiguration(this);
        }

        /* JADX INFO: renamed from: f */
        public Builder m61174f(boolean z2) {
            this.f68670a = z2;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public Builder m61175g(int i3) {
            this.f68672c = i3;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public Builder m61176h(int i3) {
            this.f68671b = i3;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public Builder m61177i(int i3) {
            this.f68673d = i3;
            return this;
        }
    }

    private ReplayConfiguration(Builder builder) {
        this.f68666a = builder.f68670a;
        this.f68667b = builder.f68671b;
        this.f68668c = builder.f68672c;
        this.f68669d = builder.f68673d;
    }

    /* JADX INFO: renamed from: e */
    public static Builder m61164e() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ReplayConfiguration.class == obj.getClass()) {
            ReplayConfiguration replayConfiguration = (ReplayConfiguration) obj;
            if (this.f68666a == replayConfiguration.f68666a && this.f68667b == replayConfiguration.f68667b && this.f68668c == replayConfiguration.f68668c && this.f68669d == replayConfiguration.f68669d) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public int m61165f() {
        return this.f68668c;
    }

    /* JADX INFO: renamed from: g */
    public int m61166g() {
        return this.f68667b;
    }

    /* JADX INFO: renamed from: h */
    public boolean m61167h() {
        return this.f68666a;
    }

    public int hashCode() {
        int i3 = (this.f68666a ? 1 : 0) * 31;
        int i4 = this.f68667b;
        return ((((i3 + (i4 ^ (i4 >>> 32))) * 31) + this.f68668c) * 31) + this.f68669d;
    }

    /* JADX INFO: renamed from: i */
    public Builder m61168i() {
        return new Builder(this);
    }

    public String toString() {
        return "ReplayConfiguration{capture=" + this.f68666a + ", retentionTime=" + this.f68667b + ", protocolVersion=" + this.f68668c + ", selfMonitoring=" + this.f68669d + '}';
    }
}
