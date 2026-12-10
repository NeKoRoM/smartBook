package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: loaded from: classes11.dex */
final class AutoValue_CrashlyticsReport_Session_Application extends CrashlyticsReport.Session.Application {

    /* JADX INFO: renamed from: a */
    private final String f89633a;

    /* JADX INFO: renamed from: b */
    private final String f89634b;

    /* JADX INFO: renamed from: c */
    private final String f89635c;

    /* JADX INFO: renamed from: d */
    private final CrashlyticsReport.Session.Application.Organization f89636d;

    /* JADX INFO: renamed from: e */
    private final String f89637e;

    /* JADX INFO: renamed from: f */
    private final String f89638f;

    /* JADX INFO: renamed from: g */
    private final String f89639g;

    /* JADX INFO: loaded from: classes8.dex */
    static final class Builder extends CrashlyticsReport.Session.Application.Builder {

        /* JADX INFO: renamed from: a */
        private String f89640a;

        /* JADX INFO: renamed from: b */
        private String f89641b;

        /* JADX INFO: renamed from: c */
        private String f89642c;

        /* JADX INFO: renamed from: d */
        private CrashlyticsReport.Session.Application.Organization f89643d;

        /* JADX INFO: renamed from: e */
        private String f89644e;

        /* JADX INFO: renamed from: f */
        private String f89645f;

        /* JADX INFO: renamed from: g */
        private String f89646g;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder
        /* JADX INFO: renamed from: a */
        public CrashlyticsReport.Session.Application mo83265a() {
            String str;
            String str2 = this.f89640a;
            if (str2 != null && (str = this.f89641b) != null) {
                return new AutoValue_CrashlyticsReport_Session_Application(str2, str, this.f89642c, this.f89643d, this.f89644e, this.f89645f, this.f89646g);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f89640a == null) {
                sb.append(" identifier");
            }
            if (this.f89641b == null) {
                sb.append(" version");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder
        /* JADX INFO: renamed from: b */
        public CrashlyticsReport.Session.Application.Builder mo83266b(String str) {
            this.f89645f = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder
        /* JADX INFO: renamed from: c */
        public CrashlyticsReport.Session.Application.Builder mo83267c(String str) {
            this.f89646g = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder
        /* JADX INFO: renamed from: d */
        public CrashlyticsReport.Session.Application.Builder mo83268d(String str) {
            this.f89642c = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder
        /* JADX INFO: renamed from: e */
        public CrashlyticsReport.Session.Application.Builder mo83269e(String str) {
            if (str == null) {
                throw new NullPointerException("Null identifier");
            }
            this.f89640a = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder
        /* JADX INFO: renamed from: f */
        public CrashlyticsReport.Session.Application.Builder mo83270f(String str) {
            this.f89644e = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Builder
        /* JADX INFO: renamed from: g */
        public CrashlyticsReport.Session.Application.Builder mo83271g(String str) {
            if (str == null) {
                throw new NullPointerException("Null version");
            }
            this.f89641b = str;
            return this;
        }
    }

    private AutoValue_CrashlyticsReport_Session_Application(String str, String str2, String str3, CrashlyticsReport.Session.Application.Organization organization, String str4, String str5, String str6) {
        this.f89633a = str;
        this.f89634b = str2;
        this.f89635c = str3;
        this.f89636d = organization;
        this.f89637e = str4;
        this.f89638f = str5;
        this.f89639g = str6;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application
    /* JADX INFO: renamed from: b */
    public String mo83258b() {
        return this.f89638f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application
    /* JADX INFO: renamed from: c */
    public String mo83259c() {
        return this.f89639g;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application
    /* JADX INFO: renamed from: d */
    public String mo83260d() {
        return this.f89635c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application
    /* JADX INFO: renamed from: e */
    public String mo83261e() {
        return this.f89633a;
    }

    public boolean equals(Object obj) {
        String str;
        CrashlyticsReport.Session.Application.Organization organization;
        String str2;
        String str3;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.Application)) {
            return false;
        }
        CrashlyticsReport.Session.Application application = (CrashlyticsReport.Session.Application) obj;
        if (this.f89633a.equals(application.mo83261e()) && this.f89634b.equals(application.mo83264h()) && ((str = this.f89635c) != null ? str.equals(application.mo83260d()) : application.mo83260d() == null) && ((organization = this.f89636d) != null ? organization.equals(application.mo83263g()) : application.mo83263g() == null) && ((str2 = this.f89637e) != null ? str2.equals(application.mo83262f()) : application.mo83262f() == null) && ((str3 = this.f89638f) != null ? str3.equals(application.mo83258b()) : application.mo83258b() == null)) {
            String str4 = this.f89639g;
            if (str4 == null) {
                if (application.mo83259c() == null) {
                    return true;
                }
            } else if (str4.equals(application.mo83259c())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application
    /* JADX INFO: renamed from: f */
    public String mo83262f() {
        return this.f89637e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application
    /* JADX INFO: renamed from: g */
    public CrashlyticsReport.Session.Application.Organization mo83263g() {
        return this.f89636d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application
    /* JADX INFO: renamed from: h */
    public String mo83264h() {
        return this.f89634b;
    }

    public int hashCode() {
        int iHashCode = (((this.f89633a.hashCode() ^ 1000003) * 1000003) ^ this.f89634b.hashCode()) * 1000003;
        String str = this.f89635c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        CrashlyticsReport.Session.Application.Organization organization = this.f89636d;
        int iHashCode3 = (iHashCode2 ^ (organization == null ? 0 : organization.hashCode())) * 1000003;
        String str2 = this.f89637e;
        int iHashCode4 = (iHashCode3 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f89638f;
        int iHashCode5 = (iHashCode4 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.f89639g;
        return iHashCode5 ^ (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "Application{identifier=" + this.f89633a + ", version=" + this.f89634b + ", displayVersion=" + this.f89635c + ", organization=" + this.f89636d + ", installationUuid=" + this.f89637e + ", developmentPlatform=" + this.f89638f + ", developmentPlatformVersion=" + this.f89639g + "}";
    }
}
