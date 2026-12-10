package com.dynatrace.android.agent.conf;

import com.json.mediationsdk.utils.IronSourceConstants;

/* JADX INFO: loaded from: classes8.dex */
public class ServerConfiguration {

    /* JADX INFO: renamed from: o */
    private static final Status f68674o = Status.OK;

    /* JADX INFO: renamed from: a */
    private final int f68675a;

    /* JADX INFO: renamed from: b */
    private final boolean f68676b;

    /* JADX INFO: renamed from: c */
    private final SessionSplitConfiguration f68677c;

    /* JADX INFO: renamed from: d */
    private final int f68678d;

    /* JADX INFO: renamed from: e */
    private final int f68679e;

    /* JADX INFO: renamed from: f */
    private final RageTapConfiguration f68680f;

    /* JADX INFO: renamed from: g */
    private final int f68681g;

    /* JADX INFO: renamed from: h */
    private final int f68682h;

    /* JADX INFO: renamed from: i */
    private final ReplayConfiguration f68683i;

    /* JADX INFO: renamed from: j */
    private final int f68684j;

    /* JADX INFO: renamed from: k */
    private final int f68685k;

    /* JADX INFO: renamed from: l */
    private final boolean f68686l;

    /* JADX INFO: renamed from: m */
    private final Status f68687m;

    /* JADX INFO: renamed from: n */
    private final long f68688n;

    /* JADX INFO: loaded from: classes5.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private int f68689a;

        /* JADX INFO: renamed from: b */
        private boolean f68690b;

        /* JADX INFO: renamed from: c */
        private SessionSplitConfiguration f68691c;

        /* JADX INFO: renamed from: d */
        private int f68692d;

        /* JADX INFO: renamed from: e */
        private int f68693e;

        /* JADX INFO: renamed from: f */
        private RageTapConfiguration f68694f;

        /* JADX INFO: renamed from: g */
        private int f68695g;

        /* JADX INFO: renamed from: h */
        private int f68696h;

        /* JADX INFO: renamed from: i */
        private ReplayConfiguration f68697i;

        /* JADX INFO: renamed from: j */
        private int f68698j;

        /* JADX INFO: renamed from: k */
        private int f68699k;

        /* JADX INFO: renamed from: l */
        private boolean f68700l;

        /* JADX INFO: renamed from: m */
        private Status f68701m;

        /* JADX INFO: renamed from: n */
        private long f68702n;

        public Builder() {
            this.f68689a = IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED;
            this.f68690b = true;
            this.f68691c = SessionSplitConfiguration.f68709c;
            this.f68692d = 120;
            this.f68693e = 0;
            this.f68694f = RageTapConfiguration.f68656e;
            this.f68695g = 1;
            this.f68696h = 100;
            this.f68697i = ReplayConfiguration.f68665e;
            this.f68698j = 1;
            this.f68699k = 1;
            this.f68700l = false;
            this.f68701m = ServerConfiguration.f68674o;
            this.f68702n = 0L;
        }

        public Builder(ServerConfiguration serverConfiguration, boolean z2) {
            this.f68689a = serverConfiguration.f68675a;
            this.f68690b = serverConfiguration.f68676b;
            this.f68691c = serverConfiguration.f68677c;
            this.f68692d = serverConfiguration.f68678d;
            this.f68693e = serverConfiguration.f68679e;
            this.f68694f = serverConfiguration.f68680f;
            this.f68695g = serverConfiguration.f68681g;
            this.f68696h = serverConfiguration.f68682h;
            this.f68697i = serverConfiguration.f68683i.m61168i().m61173e();
            this.f68702n = serverConfiguration.f68688n;
            if (z2) {
                this.f68698j = 1;
                this.f68699k = 1;
                this.f68700l = false;
                this.f68701m = ServerConfiguration.f68674o;
                return;
            }
            this.f68698j = serverConfiguration.f68684j;
            this.f68699k = serverConfiguration.f68685k;
            this.f68700l = serverConfiguration.f68686l;
            this.f68701m = serverConfiguration.f68687m;
        }

        /* JADX INFO: renamed from: A */
        public Builder m61226A(Status status) {
            this.f68701m = status;
            return this;
        }

        /* JADX INFO: renamed from: B */
        public Builder m61227B(boolean z2) {
            this.f68700l = z2;
            return this;
        }

        /* JADX INFO: renamed from: C */
        public Builder m61228C(long j3) {
            this.f68702n = j3;
            return this;
        }

        /* JADX INFO: renamed from: D */
        public Builder m61229D(int i3) {
            this.f68696h = i3;
            return this;
        }

        /* JADX INFO: renamed from: o */
        public ServerConfiguration m61230o() {
            return new ServerConfiguration(this);
        }

        /* JADX INFO: renamed from: p */
        public Builder m61231p(int i3) {
            this.f68695g = i3;
            return this;
        }

        /* JADX INFO: renamed from: q */
        public Builder m61232q() {
            this.f68695g = 0;
            return this;
        }

        /* JADX INFO: renamed from: r */
        public Builder m61233r(int i3) {
            this.f68689a = i3;
            return this;
        }

        /* JADX INFO: renamed from: s */
        public Builder m61234s(int i3) {
            this.f68693e = i3;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public Builder m61235t(int i3) {
            this.f68698j = i3;
            return this;
        }

        /* JADX INFO: renamed from: u */
        public Builder m61236u(RageTapConfiguration rageTapConfiguration) {
            this.f68694f = rageTapConfiguration;
            return this;
        }

        /* JADX INFO: renamed from: v */
        public Builder m61237v(ReplayConfiguration replayConfiguration) {
            this.f68697i = replayConfiguration;
            return this;
        }

        /* JADX INFO: renamed from: w */
        public Builder m61238w(boolean z2) {
            this.f68690b = z2;
            return this;
        }

        /* JADX INFO: renamed from: x */
        public Builder m61239x(int i3) {
            this.f68692d = i3;
            return this;
        }

        /* JADX INFO: renamed from: y */
        public Builder m61240y(int i3) {
            this.f68699k = i3;
            return this;
        }

        /* JADX INFO: renamed from: z */
        public Builder m61241z(SessionSplitConfiguration sessionSplitConfiguration) {
            this.f68691c = sessionSplitConfiguration;
            return this;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public enum Status {
        OK,
        ERROR
    }

    private ServerConfiguration(Builder builder) {
        this.f68675a = builder.f68689a;
        this.f68676b = builder.f68690b;
        this.f68677c = builder.f68691c;
        this.f68678d = builder.f68692d;
        this.f68679e = builder.f68693e;
        this.f68680f = builder.f68694f;
        this.f68681g = builder.f68695g;
        this.f68682h = builder.f68696h;
        this.f68683i = builder.f68697i;
        this.f68684j = builder.f68698j;
        this.f68685k = builder.f68699k;
        this.f68686l = builder.f68700l;
        this.f68688n = builder.f68702n;
        this.f68687m = builder.f68701m;
    }

    /* JADX INFO: renamed from: p */
    public static Builder m61193p() {
        return new Builder();
    }

    /* JADX INFO: renamed from: A */
    public int m61194A() {
        return this.f68682h;
    }

    /* JADX INFO: renamed from: B */
    public boolean m61195B() {
        return this.f68679e > 0;
    }

    /* JADX INFO: renamed from: C */
    public boolean m61196C() {
        return this.f68681g == 1;
    }

    /* JADX INFO: renamed from: D */
    public boolean m61197D() {
        return this.f68676b;
    }

    /* JADX INFO: renamed from: E */
    public boolean m61198E() {
        return this.f68686l;
    }

    /* JADX INFO: renamed from: F */
    public long m61199F() {
        return (((long) this.f68675a) * 1024) - 5;
    }

    /* JADX INFO: renamed from: G */
    public Builder m61200G() {
        return m61201H(false);
    }

    /* JADX INFO: renamed from: H */
    public Builder m61201H(boolean z2) {
        return new Builder(this, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ServerConfiguration serverConfiguration = (ServerConfiguration) obj;
        return this.f68675a == serverConfiguration.f68675a && this.f68676b == serverConfiguration.f68676b && this.f68677c.equals(serverConfiguration.f68677c) && this.f68678d == serverConfiguration.f68678d && this.f68679e == serverConfiguration.f68679e && this.f68680f.equals(serverConfiguration.f68680f) && this.f68681g == serverConfiguration.f68681g && this.f68682h == serverConfiguration.f68682h && this.f68683i.equals(serverConfiguration.f68683i) && this.f68684j == serverConfiguration.f68684j && this.f68685k == serverConfiguration.f68685k && this.f68686l == serverConfiguration.f68686l && this.f68688n == serverConfiguration.f68688n && this.f68687m == serverConfiguration.f68687m;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((this.f68675a * 31) + (this.f68676b ? 1 : 0)) * 31) + this.f68677c.hashCode()) * 31) + this.f68678d) * 31) + this.f68679e) * 31) + this.f68680f.hashCode()) * 31) + this.f68681g) * 31) + this.f68682h) * 31) + this.f68683i.hashCode()) * 31) + this.f68684j) * 31) + this.f68685k) * 31) + (this.f68686l ? 1 : 0)) * 31) + this.f68687m.hashCode()) * 31;
        long j3 = this.f68688n;
        return iHashCode + ((int) (j3 ^ (j3 >>> 32)));
    }

    /* JADX INFO: renamed from: q */
    public int m61202q() {
        return this.f68675a;
    }

    /* JADX INFO: renamed from: r */
    public int m61203r() {
        return this.f68679e;
    }

    /* JADX INFO: renamed from: s */
    public int m61204s() {
        return this.f68684j;
    }

    /* JADX INFO: renamed from: t */
    public RageTapConfiguration m61205t() {
        return this.f68680f;
    }

    public String toString() {
        return "ServerConfiguration{maxBeaconSizeKb=" + this.f68675a + ", selfmonitoring=" + this.f68676b + ", sessionSplitConfiguration=" + this.f68677c + ", sendIntervalSec=" + this.f68678d + ", maxCachedCrashesCount=" + this.f68679e + ", rageTapConfiguration=" + this.f68680f + ", capture=" + this.f68681g + ", trafficControlPercentage=" + this.f68682h + ", replayConfiguration=" + this.f68683i + ", multiplicity=" + this.f68684j + ", serverId=" + this.f68685k + ", switchServer=" + this.f68686l + ", status=" + this.f68687m + ", timestamp=" + this.f68688n + '}';
    }

    /* JADX INFO: renamed from: u */
    public ReplayConfiguration m61206u() {
        return this.f68683i;
    }

    /* JADX INFO: renamed from: v */
    public int m61207v() {
        return this.f68678d;
    }

    /* JADX INFO: renamed from: w */
    public int m61208w() {
        return this.f68685k;
    }

    /* JADX INFO: renamed from: x */
    public SessionSplitConfiguration m61209x() {
        return this.f68677c;
    }

    /* JADX INFO: renamed from: y */
    public Status m61210y() {
        return this.f68687m;
    }

    /* JADX INFO: renamed from: z */
    public long m61211z() {
        return this.f68688n;
    }
}
