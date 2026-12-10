package com.google.firebase.crashlytics.internal.model;

import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
final class AutoValue_CrashlyticsReport_FilesPayload extends CrashlyticsReport.FilesPayload {

    /* JADX INFO: renamed from: a */
    private final List f89600a;

    /* JADX INFO: renamed from: b */
    private final String f89601b;

    /* JADX INFO: loaded from: classes.dex */
    static final class Builder extends CrashlyticsReport.FilesPayload.Builder {

        /* JADX INFO: renamed from: a */
        private List f89602a;

        /* JADX INFO: renamed from: b */
        private String f89603b;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.Builder
        /* JADX INFO: renamed from: a */
        public CrashlyticsReport.FilesPayload mo83224a() {
            List list = this.f89602a;
            if (list != null) {
                return new AutoValue_CrashlyticsReport_FilesPayload(list, this.f89603b);
            }
            throw new IllegalStateException("Missing required properties: files");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.Builder
        /* JADX INFO: renamed from: b */
        public CrashlyticsReport.FilesPayload.Builder mo83225b(List list) {
            if (list == null) {
                throw new NullPointerException("Null files");
            }
            this.f89602a = list;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.Builder
        /* JADX INFO: renamed from: c */
        public CrashlyticsReport.FilesPayload.Builder mo83226c(String str) {
            this.f89603b = str;
            return this;
        }
    }

    private AutoValue_CrashlyticsReport_FilesPayload(List list, String str) {
        this.f89600a = list;
        this.f89601b = str;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload
    /* JADX INFO: renamed from: b */
    public List mo83222b() {
        return this.f89600a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload
    /* JADX INFO: renamed from: c */
    public String mo83223c() {
        return this.f89601b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.FilesPayload)) {
            return false;
        }
        CrashlyticsReport.FilesPayload filesPayload = (CrashlyticsReport.FilesPayload) obj;
        if (this.f89600a.equals(filesPayload.mo83222b())) {
            String str = this.f89601b;
            if (str == null) {
                if (filesPayload.mo83223c() == null) {
                    return true;
                }
            } else if (str.equals(filesPayload.mo83223c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f89600a.hashCode() ^ 1000003) * 1000003;
        String str = this.f89601b;
        return iHashCode ^ (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "FilesPayload{files=" + this.f89600a + ", orgId=" + this.f89601b + "}";
    }
}
