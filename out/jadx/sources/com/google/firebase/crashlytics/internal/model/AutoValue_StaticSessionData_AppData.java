package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.crashlytics.internal.DevelopmentPlatformProvider;

/* JADX INFO: loaded from: classes13.dex */
final class AutoValue_StaticSessionData_AppData extends StaticSessionData.AppData {

    /* JADX INFO: renamed from: a */
    private final String f89803a;

    /* JADX INFO: renamed from: b */
    private final String f89804b;

    /* JADX INFO: renamed from: c */
    private final String f89805c;

    /* JADX INFO: renamed from: d */
    private final String f89806d;

    /* JADX INFO: renamed from: e */
    private final int f89807e;

    /* JADX INFO: renamed from: f */
    private final DevelopmentPlatformProvider f89808f;

    AutoValue_StaticSessionData_AppData(String str, String str2, String str3, String str4, int i3, DevelopmentPlatformProvider developmentPlatformProvider) {
        if (str == null) {
            throw new NullPointerException("Null appIdentifier");
        }
        this.f89803a = str;
        if (str2 == null) {
            throw new NullPointerException("Null versionCode");
        }
        this.f89804b = str2;
        if (str3 == null) {
            throw new NullPointerException("Null versionName");
        }
        this.f89805c = str3;
        if (str4 == null) {
            throw new NullPointerException("Null installUuid");
        }
        this.f89806d = str4;
        this.f89807e = i3;
        if (developmentPlatformProvider == null) {
            throw new NullPointerException("Null developmentPlatformProvider");
        }
        this.f89808f = developmentPlatformProvider;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.AppData
    /* JADX INFO: renamed from: a */
    public String mo83435a() {
        return this.f89803a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.AppData
    /* JADX INFO: renamed from: c */
    public int mo83436c() {
        return this.f89807e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.AppData
    /* JADX INFO: renamed from: d */
    public DevelopmentPlatformProvider mo83437d() {
        return this.f89808f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.AppData
    /* JADX INFO: renamed from: e */
    public String mo83438e() {
        return this.f89806d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StaticSessionData.AppData)) {
            return false;
        }
        StaticSessionData.AppData appData = (StaticSessionData.AppData) obj;
        return this.f89803a.equals(appData.mo83435a()) && this.f89804b.equals(appData.mo83439f()) && this.f89805c.equals(appData.mo83440g()) && this.f89806d.equals(appData.mo83438e()) && this.f89807e == appData.mo83436c() && this.f89808f.equals(appData.mo83437d());
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.AppData
    /* JADX INFO: renamed from: f */
    public String mo83439f() {
        return this.f89804b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.AppData
    /* JADX INFO: renamed from: g */
    public String mo83440g() {
        return this.f89805c;
    }

    public int hashCode() {
        return ((((((((((this.f89803a.hashCode() ^ 1000003) * 1000003) ^ this.f89804b.hashCode()) * 1000003) ^ this.f89805c.hashCode()) * 1000003) ^ this.f89806d.hashCode()) * 1000003) ^ this.f89807e) * 1000003) ^ this.f89808f.hashCode();
    }

    public String toString() {
        return "AppData{appIdentifier=" + this.f89803a + ", versionCode=" + this.f89804b + ", versionName=" + this.f89805c + ", installUuid=" + this.f89806d + ", deliveryMechanism=" + this.f89807e + ", developmentPlatformProvider=" + this.f89808f + "}";
    }
}
