package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: loaded from: classes6.dex */
final class AutoValue_CrashlyticsReport_Session_User extends CrashlyticsReport.Session.User {

    /* JADX INFO: renamed from: a */
    private final String f89798a;

    /* JADX INFO: loaded from: classes5.dex */
    static final class Builder extends CrashlyticsReport.Session.User.Builder {

        /* JADX INFO: renamed from: a */
        private String f89799a;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.User.Builder
        /* JADX INFO: renamed from: a */
        public CrashlyticsReport.Session.User mo83430a() {
            String str = this.f89799a;
            if (str != null) {
                return new AutoValue_CrashlyticsReport_Session_User(str);
            }
            throw new IllegalStateException("Missing required properties: identifier");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.User.Builder
        /* JADX INFO: renamed from: b */
        public CrashlyticsReport.Session.User.Builder mo83431b(String str) {
            if (str == null) {
                throw new NullPointerException("Null identifier");
            }
            this.f89799a = str;
            return this;
        }
    }

    private AutoValue_CrashlyticsReport_Session_User(String str) {
        this.f89798a = str;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.User
    /* JADX INFO: renamed from: b */
    public String mo83429b() {
        return this.f89798a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.Session.User) {
            return this.f89798a.equals(((CrashlyticsReport.Session.User) obj).mo83429b());
        }
        return false;
    }

    public int hashCode() {
        return this.f89798a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "User{identifier=" + this.f89798a + "}";
    }
}
