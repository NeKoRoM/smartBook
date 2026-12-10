package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: loaded from: classes13.dex */
final class AutoValue_CrashlyticsReport_Session_Application_Organization extends CrashlyticsReport.Session.Application.Organization {

    /* JADX INFO: renamed from: a */
    private final String f89647a;

    static final class Builder extends CrashlyticsReport.Session.Application.Organization.Builder {
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Application.Organization
    /* JADX INFO: renamed from: a */
    public String mo83272a() {
        return this.f89647a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.Session.Application.Organization) {
            return this.f89647a.equals(((CrashlyticsReport.Session.Application.Organization) obj).mo83272a());
        }
        return false;
    }

    public int hashCode() {
        return this.f89647a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Organization{clsId=" + this.f89647a + "}";
    }
}
