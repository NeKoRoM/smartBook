package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_CrashlyticsReport_Session_OperatingSystem extends CrashlyticsReport.Session.OperatingSystem {

    /* JADX INFO: renamed from: a */
    private final int f89789a;

    /* JADX INFO: renamed from: b */
    private final String f89790b;

    /* JADX INFO: renamed from: c */
    private final String f89791c;

    /* JADX INFO: renamed from: d */
    private final boolean f89792d;

    /* JADX INFO: loaded from: classes11.dex */
    static final class Builder extends CrashlyticsReport.Session.OperatingSystem.Builder {

        /* JADX INFO: renamed from: a */
        private int f89793a;

        /* JADX INFO: renamed from: b */
        private String f89794b;

        /* JADX INFO: renamed from: c */
        private String f89795c;

        /* JADX INFO: renamed from: d */
        private boolean f89796d;

        /* JADX INFO: renamed from: e */
        private byte f89797e;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem.Builder
        /* JADX INFO: renamed from: a */
        public CrashlyticsReport.Session.OperatingSystem mo83424a() {
            String str;
            String str2;
            if (this.f89797e == 3 && (str = this.f89794b) != null && (str2 = this.f89795c) != null) {
                return new AutoValue_CrashlyticsReport_Session_OperatingSystem(this.f89793a, str, str2, this.f89796d);
            }
            StringBuilder sb = new StringBuilder();
            if ((this.f89797e & 1) == 0) {
                sb.append(" platform");
            }
            if (this.f89794b == null) {
                sb.append(" version");
            }
            if (this.f89795c == null) {
                sb.append(" buildVersion");
            }
            if ((this.f89797e & 2) == 0) {
                sb.append(" jailbroken");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem.Builder
        /* JADX INFO: renamed from: b */
        public CrashlyticsReport.Session.OperatingSystem.Builder mo83425b(String str) {
            if (str == null) {
                throw new NullPointerException("Null buildVersion");
            }
            this.f89795c = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem.Builder
        /* JADX INFO: renamed from: c */
        public CrashlyticsReport.Session.OperatingSystem.Builder mo83426c(boolean z2) {
            this.f89796d = z2;
            this.f89797e = (byte) (this.f89797e | 2);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem.Builder
        /* JADX INFO: renamed from: d */
        public CrashlyticsReport.Session.OperatingSystem.Builder mo83427d(int i3) {
            this.f89793a = i3;
            this.f89797e = (byte) (this.f89797e | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem.Builder
        /* JADX INFO: renamed from: e */
        public CrashlyticsReport.Session.OperatingSystem.Builder mo83428e(String str) {
            if (str == null) {
                throw new NullPointerException("Null version");
            }
            this.f89794b = str;
            return this;
        }
    }

    private AutoValue_CrashlyticsReport_Session_OperatingSystem(int i3, String str, String str2, boolean z2) {
        this.f89789a = i3;
        this.f89790b = str;
        this.f89791c = str2;
        this.f89792d = z2;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem
    /* JADX INFO: renamed from: b */
    public String mo83420b() {
        return this.f89791c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem
    /* JADX INFO: renamed from: c */
    public int mo83421c() {
        return this.f89789a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem
    /* JADX INFO: renamed from: d */
    public String mo83422d() {
        return this.f89790b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.OperatingSystem
    /* JADX INFO: renamed from: e */
    public boolean mo83423e() {
        return this.f89792d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.OperatingSystem)) {
            return false;
        }
        CrashlyticsReport.Session.OperatingSystem operatingSystem = (CrashlyticsReport.Session.OperatingSystem) obj;
        return this.f89789a == operatingSystem.mo83421c() && this.f89790b.equals(operatingSystem.mo83422d()) && this.f89791c.equals(operatingSystem.mo83420b()) && this.f89792d == operatingSystem.mo83423e();
    }

    public int hashCode() {
        return ((((((this.f89789a ^ 1000003) * 1000003) ^ this.f89790b.hashCode()) * 1000003) ^ this.f89791c.hashCode()) * 1000003) ^ (this.f89792d ? 1231 : 1237);
    }

    public String toString() {
        return "OperatingSystem{platform=" + this.f89789a + ", version=" + this.f89790b + ", buildVersion=" + this.f89791c + ", jailbroken=" + this.f89792d + "}";
    }
}
