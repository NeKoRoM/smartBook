package com.google.firebase.crashlytics.internal.model;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
final class AutoValue_CrashlyticsReport_Session extends CrashlyticsReport.Session {

    /* JADX INFO: renamed from: a */
    private final String f89608a;

    /* JADX INFO: renamed from: b */
    private final String f89609b;

    /* JADX INFO: renamed from: c */
    private final String f89610c;

    /* JADX INFO: renamed from: d */
    private final long f89611d;

    /* JADX INFO: renamed from: e */
    private final Long f89612e;

    /* JADX INFO: renamed from: f */
    private final boolean f89613f;

    /* JADX INFO: renamed from: g */
    private final CrashlyticsReport.Session.Application f89614g;

    /* JADX INFO: renamed from: h */
    private final CrashlyticsReport.Session.User f89615h;

    /* JADX INFO: renamed from: i */
    private final CrashlyticsReport.Session.OperatingSystem f89616i;

    /* JADX INFO: renamed from: j */
    private final CrashlyticsReport.Session.Device f89617j;

    /* JADX INFO: renamed from: k */
    private final List f89618k;

    /* JADX INFO: renamed from: l */
    private final int f89619l;

    /* JADX INFO: loaded from: classes2.dex */
    static final class Builder extends CrashlyticsReport.Session.Builder {

        /* JADX INFO: renamed from: a */
        private String f89620a;

        /* JADX INFO: renamed from: b */
        private String f89621b;

        /* JADX INFO: renamed from: c */
        private String f89622c;

        /* JADX INFO: renamed from: d */
        private long f89623d;

        /* JADX INFO: renamed from: e */
        private Long f89624e;

        /* JADX INFO: renamed from: f */
        private boolean f89625f;

        /* JADX INFO: renamed from: g */
        private CrashlyticsReport.Session.Application f89626g;

        /* JADX INFO: renamed from: h */
        private CrashlyticsReport.Session.User f89627h;

        /* JADX INFO: renamed from: i */
        private CrashlyticsReport.Session.OperatingSystem f89628i;

        /* JADX INFO: renamed from: j */
        private CrashlyticsReport.Session.Device f89629j;

        /* JADX INFO: renamed from: k */
        private List f89630k;

        /* JADX INFO: renamed from: l */
        private int f89631l;

        /* JADX INFO: renamed from: m */
        private byte f89632m;

        Builder() {
        }

        private Builder(CrashlyticsReport.Session session) {
            this.f89620a = session.mo83237g();
            this.f89621b = session.mo83239i();
            this.f89622c = session.mo83233c();
            this.f89623d = session.mo83241l();
            this.f89624e = session.mo83235e();
            this.f89625f = session.mo83243n();
            this.f89626g = session.mo83232b();
            this.f89627h = session.mo83242m();
            this.f89628i = session.mo83240k();
            this.f89629j = session.mo83234d();
            this.f89630k = session.mo83236f();
            this.f89631l = session.mo83238h();
            this.f89632m = (byte) 7;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        /* JADX INFO: renamed from: a */
        public CrashlyticsReport.Session mo83245a() {
            String str;
            String str2;
            CrashlyticsReport.Session.Application application;
            if (this.f89632m == 7 && (str = this.f89620a) != null && (str2 = this.f89621b) != null && (application = this.f89626g) != null) {
                return new AutoValue_CrashlyticsReport_Session(str, str2, this.f89622c, this.f89623d, this.f89624e, this.f89625f, application, this.f89627h, this.f89628i, this.f89629j, this.f89630k, this.f89631l);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f89620a == null) {
                sb.append(" generator");
            }
            if (this.f89621b == null) {
                sb.append(" identifier");
            }
            if ((this.f89632m & 1) == 0) {
                sb.append(" startedAt");
            }
            if ((this.f89632m & 2) == 0) {
                sb.append(" crashed");
            }
            if (this.f89626g == null) {
                sb.append(" app");
            }
            if ((this.f89632m & 4) == 0) {
                sb.append(" generatorType");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        /* JADX INFO: renamed from: b */
        public CrashlyticsReport.Session.Builder mo83246b(CrashlyticsReport.Session.Application application) {
            if (application == null) {
                throw new NullPointerException("Null app");
            }
            this.f89626g = application;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        /* JADX INFO: renamed from: c */
        public CrashlyticsReport.Session.Builder mo83247c(String str) {
            this.f89622c = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        /* JADX INFO: renamed from: d */
        public CrashlyticsReport.Session.Builder mo83248d(boolean z2) {
            this.f89625f = z2;
            this.f89632m = (byte) (this.f89632m | 2);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        /* JADX INFO: renamed from: e */
        public CrashlyticsReport.Session.Builder mo83249e(CrashlyticsReport.Session.Device device) {
            this.f89629j = device;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        /* JADX INFO: renamed from: f */
        public CrashlyticsReport.Session.Builder mo83250f(Long l2) {
            this.f89624e = l2;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        /* JADX INFO: renamed from: g */
        public CrashlyticsReport.Session.Builder mo83251g(List list) {
            this.f89630k = list;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        /* JADX INFO: renamed from: h */
        public CrashlyticsReport.Session.Builder mo83252h(String str) {
            if (str == null) {
                throw new NullPointerException("Null generator");
            }
            this.f89620a = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        /* JADX INFO: renamed from: i */
        public CrashlyticsReport.Session.Builder mo83253i(int i3) {
            this.f89631l = i3;
            this.f89632m = (byte) (this.f89632m | 4);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        /* JADX INFO: renamed from: j */
        public CrashlyticsReport.Session.Builder mo83254j(String str) {
            if (str == null) {
                throw new NullPointerException("Null identifier");
            }
            this.f89621b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        /* JADX INFO: renamed from: l */
        public CrashlyticsReport.Session.Builder mo83255l(CrashlyticsReport.Session.OperatingSystem operatingSystem) {
            this.f89628i = operatingSystem;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        /* JADX INFO: renamed from: m */
        public CrashlyticsReport.Session.Builder mo83256m(long j3) {
            this.f89623d = j3;
            this.f89632m = (byte) (this.f89632m | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Builder
        /* JADX INFO: renamed from: n */
        public CrashlyticsReport.Session.Builder mo83257n(CrashlyticsReport.Session.User user) {
            this.f89627h = user;
            return this;
        }
    }

    private AutoValue_CrashlyticsReport_Session(String str, String str2, String str3, long j3, Long l2, boolean z2, CrashlyticsReport.Session.Application application, CrashlyticsReport.Session.User user, CrashlyticsReport.Session.OperatingSystem operatingSystem, CrashlyticsReport.Session.Device device, List list, int i3) {
        this.f89608a = str;
        this.f89609b = str2;
        this.f89610c = str3;
        this.f89611d = j3;
        this.f89612e = l2;
        this.f89613f = z2;
        this.f89614g = application;
        this.f89615h = user;
        this.f89616i = operatingSystem;
        this.f89617j = device;
        this.f89618k = list;
        this.f89619l = i3;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    /* JADX INFO: renamed from: b */
    public CrashlyticsReport.Session.Application mo83232b() {
        return this.f89614g;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    /* JADX INFO: renamed from: c */
    public String mo83233c() {
        return this.f89610c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    /* JADX INFO: renamed from: d */
    public CrashlyticsReport.Session.Device mo83234d() {
        return this.f89617j;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    /* JADX INFO: renamed from: e */
    public Long mo83235e() {
        return this.f89612e;
    }

    public boolean equals(Object obj) {
        String str;
        Long l2;
        CrashlyticsReport.Session.User user;
        CrashlyticsReport.Session.OperatingSystem operatingSystem;
        CrashlyticsReport.Session.Device device;
        List list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session)) {
            return false;
        }
        CrashlyticsReport.Session session = (CrashlyticsReport.Session) obj;
        return this.f89608a.equals(session.mo83237g()) && this.f89609b.equals(session.mo83239i()) && ((str = this.f89610c) != null ? str.equals(session.mo83233c()) : session.mo83233c() == null) && this.f89611d == session.mo83241l() && ((l2 = this.f89612e) != null ? l2.equals(session.mo83235e()) : session.mo83235e() == null) && this.f89613f == session.mo83243n() && this.f89614g.equals(session.mo83232b()) && ((user = this.f89615h) != null ? user.equals(session.mo83242m()) : session.mo83242m() == null) && ((operatingSystem = this.f89616i) != null ? operatingSystem.equals(session.mo83240k()) : session.mo83240k() == null) && ((device = this.f89617j) != null ? device.equals(session.mo83234d()) : session.mo83234d() == null) && ((list = this.f89618k) != null ? list.equals(session.mo83236f()) : session.mo83236f() == null) && this.f89619l == session.mo83238h();
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    /* JADX INFO: renamed from: f */
    public List mo83236f() {
        return this.f89618k;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    /* JADX INFO: renamed from: g */
    public String mo83237g() {
        return this.f89608a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    /* JADX INFO: renamed from: h */
    public int mo83238h() {
        return this.f89619l;
    }

    public int hashCode() {
        int iHashCode = (((this.f89608a.hashCode() ^ 1000003) * 1000003) ^ this.f89609b.hashCode()) * 1000003;
        String str = this.f89610c;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j3 = this.f89611d;
        int i3 = (((iHashCode ^ iHashCode2) * 1000003) ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003;
        Long l2 = this.f89612e;
        int iHashCode3 = (((((i3 ^ (l2 == null ? 0 : l2.hashCode())) * 1000003) ^ (this.f89613f ? 1231 : 1237)) * 1000003) ^ this.f89614g.hashCode()) * 1000003;
        CrashlyticsReport.Session.User user = this.f89615h;
        int iHashCode4 = (iHashCode3 ^ (user == null ? 0 : user.hashCode())) * 1000003;
        CrashlyticsReport.Session.OperatingSystem operatingSystem = this.f89616i;
        int iHashCode5 = (iHashCode4 ^ (operatingSystem == null ? 0 : operatingSystem.hashCode())) * 1000003;
        CrashlyticsReport.Session.Device device = this.f89617j;
        int iHashCode6 = (iHashCode5 ^ (device == null ? 0 : device.hashCode())) * 1000003;
        List list = this.f89618k;
        return ((iHashCode6 ^ (list != null ? list.hashCode() : 0)) * 1000003) ^ this.f89619l;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    /* JADX INFO: renamed from: i */
    public String mo83239i() {
        return this.f89609b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    /* JADX INFO: renamed from: k */
    public CrashlyticsReport.Session.OperatingSystem mo83240k() {
        return this.f89616i;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    /* JADX INFO: renamed from: l */
    public long mo83241l() {
        return this.f89611d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    /* JADX INFO: renamed from: m */
    public CrashlyticsReport.Session.User mo83242m() {
        return this.f89615h;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    /* JADX INFO: renamed from: n */
    public boolean mo83243n() {
        return this.f89613f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session
    /* JADX INFO: renamed from: o */
    public CrashlyticsReport.Session.Builder mo83244o() {
        return new Builder(this);
    }

    public String toString() {
        return "Session{generator=" + this.f89608a + ", identifier=" + this.f89609b + ", appQualitySessionId=" + this.f89610c + ", startedAt=" + this.f89611d + ", endedAt=" + this.f89612e + ", crashed=" + this.f89613f + ", app=" + this.f89614g + ", user=" + this.f89615h + ", os=" + this.f89616i + ", device=" + this.f89617j + ", events=" + this.f89618k + ", generatorType=" + this.f89619l + "}";
    }
}
