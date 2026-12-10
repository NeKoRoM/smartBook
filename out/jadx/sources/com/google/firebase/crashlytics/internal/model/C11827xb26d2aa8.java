package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_ApplicationExitInfo_BuildIdMappingForArch */
/* JADX INFO: loaded from: classes11.dex */
final class C11827xb26d2aa8 extends CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch {

    /* JADX INFO: renamed from: a */
    private final String f89590a;

    /* JADX INFO: renamed from: b */
    private final String f89591b;

    /* JADX INFO: renamed from: c */
    private final String f89592c;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_ApplicationExitInfo_BuildIdMappingForArch$Builder */
    /* JADX INFO: loaded from: classes6.dex */
    static final class Builder extends CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch.Builder {

        /* JADX INFO: renamed from: a */
        private String f89593a;

        /* JADX INFO: renamed from: b */
        private String f89594b;

        /* JADX INFO: renamed from: c */
        private String f89595c;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch.Builder
        /* JADX INFO: renamed from: a */
        public CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch mo83213a() {
            String str;
            String str2;
            String str3 = this.f89593a;
            if (str3 != null && (str = this.f89594b) != null && (str2 = this.f89595c) != null) {
                return new C11827xb26d2aa8(str3, str, str2);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f89593a == null) {
                sb.append(" arch");
            }
            if (this.f89594b == null) {
                sb.append(" libraryName");
            }
            if (this.f89595c == null) {
                sb.append(" buildId");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch.Builder
        /* JADX INFO: renamed from: b */
        public CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch.Builder mo83214b(String str) {
            if (str == null) {
                throw new NullPointerException("Null arch");
            }
            this.f89593a = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch.Builder
        /* JADX INFO: renamed from: c */
        public CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch.Builder mo83215c(String str) {
            if (str == null) {
                throw new NullPointerException("Null buildId");
            }
            this.f89595c = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch.Builder
        /* JADX INFO: renamed from: d */
        public CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch.Builder mo83216d(String str) {
            if (str == null) {
                throw new NullPointerException("Null libraryName");
            }
            this.f89594b = str;
            return this;
        }
    }

    private C11827xb26d2aa8(String str, String str2, String str3) {
        this.f89590a = str;
        this.f89591b = str2;
        this.f89592c = str3;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch
    /* JADX INFO: renamed from: b */
    public String mo83210b() {
        return this.f89590a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch
    /* JADX INFO: renamed from: c */
    public String mo83211c() {
        return this.f89592c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch
    /* JADX INFO: renamed from: d */
    public String mo83212d() {
        return this.f89591b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch)) {
            return false;
        }
        CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch buildIdMappingForArch = (CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch) obj;
        return this.f89590a.equals(buildIdMappingForArch.mo83210b()) && this.f89591b.equals(buildIdMappingForArch.mo83212d()) && this.f89592c.equals(buildIdMappingForArch.mo83211c());
    }

    public int hashCode() {
        return ((((this.f89590a.hashCode() ^ 1000003) * 1000003) ^ this.f89591b.hashCode()) * 1000003) ^ this.f89592c.hashCode();
    }

    public String toString() {
        return "BuildIdMappingForArch{arch=" + this.f89590a + ", libraryName=" + this.f89591b + ", buildId=" + this.f89592c + "}";
    }
}
