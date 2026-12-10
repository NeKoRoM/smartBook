package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.File;

/* JADX INFO: loaded from: classes9.dex */
final class AutoValue_CrashlyticsReportWithSessionId extends CrashlyticsReportWithSessionId {

    /* JADX INFO: renamed from: a */
    private final CrashlyticsReport f89138a;

    /* JADX INFO: renamed from: b */
    private final String f89139b;

    /* JADX INFO: renamed from: c */
    private final File f89140c;

    AutoValue_CrashlyticsReportWithSessionId(CrashlyticsReport crashlyticsReport, String str, File file) {
        if (crashlyticsReport == null) {
            throw new NullPointerException("Null report");
        }
        this.f89138a = crashlyticsReport;
        if (str == null) {
            throw new NullPointerException("Null sessionId");
        }
        this.f89139b = str;
        if (file == null) {
            throw new NullPointerException("Null reportFile");
        }
        this.f89140c = file;
    }

    @Override // com.google.firebase.crashlytics.internal.common.CrashlyticsReportWithSessionId
    /* JADX INFO: renamed from: b */
    public CrashlyticsReport mo82726b() {
        return this.f89138a;
    }

    @Override // com.google.firebase.crashlytics.internal.common.CrashlyticsReportWithSessionId
    /* JADX INFO: renamed from: c */
    public File mo82727c() {
        return this.f89140c;
    }

    @Override // com.google.firebase.crashlytics.internal.common.CrashlyticsReportWithSessionId
    /* JADX INFO: renamed from: d */
    public String mo82728d() {
        return this.f89139b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReportWithSessionId)) {
            return false;
        }
        CrashlyticsReportWithSessionId crashlyticsReportWithSessionId = (CrashlyticsReportWithSessionId) obj;
        return this.f89138a.equals(crashlyticsReportWithSessionId.mo82726b()) && this.f89139b.equals(crashlyticsReportWithSessionId.mo82728d()) && this.f89140c.equals(crashlyticsReportWithSessionId.mo82727c());
    }

    public int hashCode() {
        return ((((this.f89138a.hashCode() ^ 1000003) * 1000003) ^ this.f89139b.hashCode()) * 1000003) ^ this.f89140c.hashCode();
    }

    public String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.f89138a + ", sessionId=" + this.f89139b + ", reportFile=" + this.f89140c + "}";
    }
}
