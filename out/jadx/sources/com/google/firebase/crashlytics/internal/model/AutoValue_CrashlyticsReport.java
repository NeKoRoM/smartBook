package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: loaded from: classes12.dex */
final class AutoValue_CrashlyticsReport extends CrashlyticsReport {

    /* JADX INFO: renamed from: b */
    private final String f89546b;

    /* JADX INFO: renamed from: c */
    private final String f89547c;

    /* JADX INFO: renamed from: d */
    private final int f89548d;

    /* JADX INFO: renamed from: e */
    private final String f89549e;

    /* JADX INFO: renamed from: f */
    private final String f89550f;

    /* JADX INFO: renamed from: g */
    private final String f89551g;

    /* JADX INFO: renamed from: h */
    private final String f89552h;

    /* JADX INFO: renamed from: i */
    private final String f89553i;

    /* JADX INFO: renamed from: j */
    private final String f89554j;

    /* JADX INFO: renamed from: k */
    private final CrashlyticsReport.Session f89555k;

    /* JADX INFO: renamed from: l */
    private final CrashlyticsReport.FilesPayload f89556l;

    /* JADX INFO: renamed from: m */
    private final CrashlyticsReport.ApplicationExitInfo f89557m;

    /* JADX INFO: loaded from: classes7.dex */
    static final class Builder extends CrashlyticsReport.Builder {

        /* JADX INFO: renamed from: a */
        private String f89558a;

        /* JADX INFO: renamed from: b */
        private String f89559b;

        /* JADX INFO: renamed from: c */
        private int f89560c;

        /* JADX INFO: renamed from: d */
        private String f89561d;

        /* JADX INFO: renamed from: e */
        private String f89562e;

        /* JADX INFO: renamed from: f */
        private String f89563f;

        /* JADX INFO: renamed from: g */
        private String f89564g;

        /* JADX INFO: renamed from: h */
        private String f89565h;

        /* JADX INFO: renamed from: i */
        private String f89566i;

        /* JADX INFO: renamed from: j */
        private CrashlyticsReport.Session f89567j;

        /* JADX INFO: renamed from: k */
        private CrashlyticsReport.FilesPayload f89568k;

        /* JADX INFO: renamed from: l */
        private CrashlyticsReport.ApplicationExitInfo f89569l;

        /* JADX INFO: renamed from: m */
        private byte f89570m;

        Builder() {
        }

        private Builder(CrashlyticsReport crashlyticsReport) {
            this.f89558a = crashlyticsReport.mo83175m();
            this.f89559b = crashlyticsReport.mo83171i();
            this.f89560c = crashlyticsReport.mo83174l();
            this.f89561d = crashlyticsReport.mo83172j();
            this.f89562e = crashlyticsReport.mo83170h();
            this.f89563f = crashlyticsReport.mo83169g();
            this.f89564g = crashlyticsReport.mo83166d();
            this.f89565h = crashlyticsReport.mo83167e();
            this.f89566i = crashlyticsReport.mo83168f();
            this.f89567j = crashlyticsReport.mo83176n();
            this.f89568k = crashlyticsReport.mo83173k();
            this.f89569l = crashlyticsReport.mo83165c();
            this.f89570m = (byte) 1;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        /* JADX INFO: renamed from: a */
        public CrashlyticsReport mo83178a() {
            if (this.f89570m == 1 && this.f89558a != null && this.f89559b != null && this.f89561d != null && this.f89565h != null && this.f89566i != null) {
                return new AutoValue_CrashlyticsReport(this.f89558a, this.f89559b, this.f89560c, this.f89561d, this.f89562e, this.f89563f, this.f89564g, this.f89565h, this.f89566i, this.f89567j, this.f89568k, this.f89569l);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f89558a == null) {
                sb.append(" sdkVersion");
            }
            if (this.f89559b == null) {
                sb.append(" gmpAppId");
            }
            if ((1 & this.f89570m) == 0) {
                sb.append(" platform");
            }
            if (this.f89561d == null) {
                sb.append(" installationUuid");
            }
            if (this.f89565h == null) {
                sb.append(" buildVersion");
            }
            if (this.f89566i == null) {
                sb.append(" displayVersion");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        /* JADX INFO: renamed from: b */
        public CrashlyticsReport.Builder mo83179b(CrashlyticsReport.ApplicationExitInfo applicationExitInfo) {
            this.f89569l = applicationExitInfo;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        /* JADX INFO: renamed from: c */
        public CrashlyticsReport.Builder mo83180c(String str) {
            this.f89564g = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        /* JADX INFO: renamed from: d */
        public CrashlyticsReport.Builder mo83181d(String str) {
            if (str == null) {
                throw new NullPointerException("Null buildVersion");
            }
            this.f89565h = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        /* JADX INFO: renamed from: e */
        public CrashlyticsReport.Builder mo83182e(String str) {
            if (str == null) {
                throw new NullPointerException("Null displayVersion");
            }
            this.f89566i = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        /* JADX INFO: renamed from: f */
        public CrashlyticsReport.Builder mo83183f(String str) {
            this.f89563f = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        /* JADX INFO: renamed from: g */
        public CrashlyticsReport.Builder mo83184g(String str) {
            this.f89562e = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        /* JADX INFO: renamed from: h */
        public CrashlyticsReport.Builder mo83185h(String str) {
            if (str == null) {
                throw new NullPointerException("Null gmpAppId");
            }
            this.f89559b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        /* JADX INFO: renamed from: i */
        public CrashlyticsReport.Builder mo83186i(String str) {
            if (str == null) {
                throw new NullPointerException("Null installationUuid");
            }
            this.f89561d = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        /* JADX INFO: renamed from: j */
        public CrashlyticsReport.Builder mo83187j(CrashlyticsReport.FilesPayload filesPayload) {
            this.f89568k = filesPayload;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        /* JADX INFO: renamed from: k */
        public CrashlyticsReport.Builder mo83188k(int i3) {
            this.f89560c = i3;
            this.f89570m = (byte) (this.f89570m | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        /* JADX INFO: renamed from: l */
        public CrashlyticsReport.Builder mo83189l(String str) {
            if (str == null) {
                throw new NullPointerException("Null sdkVersion");
            }
            this.f89558a = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Builder
        /* JADX INFO: renamed from: m */
        public CrashlyticsReport.Builder mo83190m(CrashlyticsReport.Session session) {
            this.f89567j = session;
            return this;
        }
    }

    private AutoValue_CrashlyticsReport(String str, String str2, int i3, String str3, String str4, String str5, String str6, String str7, String str8, CrashlyticsReport.Session session, CrashlyticsReport.FilesPayload filesPayload, CrashlyticsReport.ApplicationExitInfo applicationExitInfo) {
        this.f89546b = str;
        this.f89547c = str2;
        this.f89548d = i3;
        this.f89549e = str3;
        this.f89550f = str4;
        this.f89551g = str5;
        this.f89552h = str6;
        this.f89553i = str7;
        this.f89554j = str8;
        this.f89555k = session;
        this.f89556l = filesPayload;
        this.f89557m = applicationExitInfo;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    /* JADX INFO: renamed from: c */
    public CrashlyticsReport.ApplicationExitInfo mo83165c() {
        return this.f89557m;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    /* JADX INFO: renamed from: d */
    public String mo83166d() {
        return this.f89552h;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    /* JADX INFO: renamed from: e */
    public String mo83167e() {
        return this.f89553i;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        CrashlyticsReport.Session session;
        CrashlyticsReport.FilesPayload filesPayload;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport)) {
            return false;
        }
        CrashlyticsReport crashlyticsReport = (CrashlyticsReport) obj;
        if (this.f89546b.equals(crashlyticsReport.mo83175m()) && this.f89547c.equals(crashlyticsReport.mo83171i()) && this.f89548d == crashlyticsReport.mo83174l() && this.f89549e.equals(crashlyticsReport.mo83172j()) && ((str = this.f89550f) != null ? str.equals(crashlyticsReport.mo83170h()) : crashlyticsReport.mo83170h() == null) && ((str2 = this.f89551g) != null ? str2.equals(crashlyticsReport.mo83169g()) : crashlyticsReport.mo83169g() == null) && ((str3 = this.f89552h) != null ? str3.equals(crashlyticsReport.mo83166d()) : crashlyticsReport.mo83166d() == null) && this.f89553i.equals(crashlyticsReport.mo83167e()) && this.f89554j.equals(crashlyticsReport.mo83168f()) && ((session = this.f89555k) != null ? session.equals(crashlyticsReport.mo83176n()) : crashlyticsReport.mo83176n() == null) && ((filesPayload = this.f89556l) != null ? filesPayload.equals(crashlyticsReport.mo83173k()) : crashlyticsReport.mo83173k() == null)) {
            CrashlyticsReport.ApplicationExitInfo applicationExitInfo = this.f89557m;
            if (applicationExitInfo == null) {
                if (crashlyticsReport.mo83165c() == null) {
                    return true;
                }
            } else if (applicationExitInfo.equals(crashlyticsReport.mo83165c())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    /* JADX INFO: renamed from: f */
    public String mo83168f() {
        return this.f89554j;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    /* JADX INFO: renamed from: g */
    public String mo83169g() {
        return this.f89551g;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    /* JADX INFO: renamed from: h */
    public String mo83170h() {
        return this.f89550f;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f89546b.hashCode() ^ 1000003) * 1000003) ^ this.f89547c.hashCode()) * 1000003) ^ this.f89548d) * 1000003) ^ this.f89549e.hashCode()) * 1000003;
        String str = this.f89550f;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f89551g;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f89552h;
        int iHashCode4 = (((((iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003) ^ this.f89553i.hashCode()) * 1000003) ^ this.f89554j.hashCode()) * 1000003;
        CrashlyticsReport.Session session = this.f89555k;
        int iHashCode5 = (iHashCode4 ^ (session == null ? 0 : session.hashCode())) * 1000003;
        CrashlyticsReport.FilesPayload filesPayload = this.f89556l;
        int iHashCode6 = (iHashCode5 ^ (filesPayload == null ? 0 : filesPayload.hashCode())) * 1000003;
        CrashlyticsReport.ApplicationExitInfo applicationExitInfo = this.f89557m;
        return iHashCode6 ^ (applicationExitInfo != null ? applicationExitInfo.hashCode() : 0);
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    /* JADX INFO: renamed from: i */
    public String mo83171i() {
        return this.f89547c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    /* JADX INFO: renamed from: j */
    public String mo83172j() {
        return this.f89549e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    /* JADX INFO: renamed from: k */
    public CrashlyticsReport.FilesPayload mo83173k() {
        return this.f89556l;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    /* JADX INFO: renamed from: l */
    public int mo83174l() {
        return this.f89548d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    /* JADX INFO: renamed from: m */
    public String mo83175m() {
        return this.f89546b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    /* JADX INFO: renamed from: n */
    public CrashlyticsReport.Session mo83176n() {
        return this.f89555k;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport
    /* JADX INFO: renamed from: o */
    protected CrashlyticsReport.Builder mo83177o() {
        return new Builder(this);
    }

    public String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.f89546b + ", gmpAppId=" + this.f89547c + ", platform=" + this.f89548d + ", installationUuid=" + this.f89549e + ", firebaseInstallationId=" + this.f89550f + ", firebaseAuthenticationToken=" + this.f89551g + ", appQualitySessionId=" + this.f89552h + ", buildVersion=" + this.f89553i + ", displayVersion=" + this.f89554j + ", session=" + this.f89555k + ", ndkPayload=" + this.f89556l + ", appExitInfo=" + this.f89557m + "}";
    }
}
