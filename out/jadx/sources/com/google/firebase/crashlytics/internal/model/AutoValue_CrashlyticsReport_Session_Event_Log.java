package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: loaded from: classes12.dex */
final class AutoValue_CrashlyticsReport_Session_Event_Log extends CrashlyticsReport.Session.Event.Log {

    /* JADX INFO: renamed from: a */
    private final String f89772a;

    /* JADX INFO: loaded from: classes10.dex */
    static final class Builder extends CrashlyticsReport.Session.Event.Log.Builder {

        /* JADX INFO: renamed from: a */
        private String f89773a;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Log.Builder
        /* JADX INFO: renamed from: a */
        public CrashlyticsReport.Session.Event.Log mo83401a() {
            String str = this.f89773a;
            if (str != null) {
                return new AutoValue_CrashlyticsReport_Session_Event_Log(str);
            }
            throw new IllegalStateException("Missing required properties: content");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Log.Builder
        /* JADX INFO: renamed from: b */
        public CrashlyticsReport.Session.Event.Log.Builder mo83402b(String str) {
            if (str == null) {
                throw new NullPointerException("Null content");
            }
            this.f89773a = str;
            return this;
        }
    }

    private AutoValue_CrashlyticsReport_Session_Event_Log(String str) {
        this.f89772a = str;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Log
    /* JADX INFO: renamed from: b */
    public String mo83400b() {
        return this.f89772a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.Session.Event.Log) {
            return this.f89772a.equals(((CrashlyticsReport.Session.Event.Log) obj).mo83400b());
        }
        return false;
    }

    public int hashCode() {
        return this.f89772a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Log{content=" + this.f89772a + "}";
    }
}
