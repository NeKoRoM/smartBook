package com.dynatrace.android.agent.conf;

/* JADX INFO: loaded from: classes8.dex */
public final class RageTapConfiguration {

    /* JADX INFO: renamed from: e */
    static final RageTapConfiguration f68656e = m61146a().m61155e();

    /* JADX INFO: renamed from: a */
    private final int f68657a;

    /* JADX INFO: renamed from: b */
    private final int f68658b;

    /* JADX INFO: renamed from: c */
    private final int f68659c;

    /* JADX INFO: renamed from: d */
    private final int f68660d;

    /* JADX INFO: loaded from: classes11.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private int f68661a = 100;

        /* JADX INFO: renamed from: b */
        private int f68662b = 100;

        /* JADX INFO: renamed from: c */
        private int f68663c = 300;

        /* JADX INFO: renamed from: d */
        private int f68664d = 3;

        /* JADX INFO: renamed from: e */
        public RageTapConfiguration m61155e() {
            return new RageTapConfiguration(this);
        }

        /* JADX INFO: renamed from: f */
        public Builder m61156f(int i3) {
            this.f68662b = i3;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public Builder m61157g(int i3) {
            this.f68664d = i3;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public Builder m61158h(int i3) {
            this.f68661a = i3;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public Builder m61159i(int i3) {
            this.f68663c = i3;
            return this;
        }
    }

    private RageTapConfiguration(Builder builder) {
        this.f68657a = builder.f68661a;
        this.f68658b = builder.f68662b;
        this.f68659c = builder.f68663c;
        this.f68660d = builder.f68664d;
    }

    /* JADX INFO: renamed from: a */
    public static Builder m61146a() {
        return new Builder();
    }

    /* JADX INFO: renamed from: b */
    public int m61147b() {
        return this.f68658b;
    }

    /* JADX INFO: renamed from: c */
    public int m61148c() {
        return this.f68660d;
    }

    /* JADX INFO: renamed from: d */
    public int m61149d() {
        return this.f68657a;
    }

    /* JADX INFO: renamed from: e */
    public int m61150e() {
        return this.f68659c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || RageTapConfiguration.class != obj.getClass()) {
            return false;
        }
        RageTapConfiguration rageTapConfiguration = (RageTapConfiguration) obj;
        return this.f68657a == rageTapConfiguration.f68657a && this.f68658b == rageTapConfiguration.f68658b && this.f68659c == rageTapConfiguration.f68659c && this.f68660d == rageTapConfiguration.f68660d;
    }

    public int hashCode() {
        return (((((this.f68657a * 31) + this.f68658b) * 31) + this.f68659c) * 31) + this.f68660d;
    }

    public String toString() {
        return "RageTapConfiguration{tapDuration=" + this.f68657a + ", dispersionRadius=" + this.f68658b + ", timespanDifference=" + this.f68659c + ", minimumNumberOfTaps=" + this.f68660d + '}';
    }
}
