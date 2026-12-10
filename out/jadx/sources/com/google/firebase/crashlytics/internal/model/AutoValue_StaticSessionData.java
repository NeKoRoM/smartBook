package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: loaded from: classes.dex */
final class AutoValue_StaticSessionData extends StaticSessionData {

    /* JADX INFO: renamed from: a */
    private final StaticSessionData.AppData f89800a;

    /* JADX INFO: renamed from: b */
    private final StaticSessionData.OsData f89801b;

    /* JADX INFO: renamed from: c */
    private final StaticSessionData.DeviceData f89802c;

    AutoValue_StaticSessionData(StaticSessionData.AppData appData, StaticSessionData.OsData osData, StaticSessionData.DeviceData deviceData) {
        if (appData == null) {
            throw new NullPointerException("Null appData");
        }
        this.f89800a = appData;
        if (osData == null) {
            throw new NullPointerException("Null osData");
        }
        this.f89801b = osData;
        if (deviceData == null) {
            throw new NullPointerException("Null deviceData");
        }
        this.f89802c = deviceData;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData
    /* JADX INFO: renamed from: a */
    public StaticSessionData.AppData mo83432a() {
        return this.f89800a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData
    /* JADX INFO: renamed from: c */
    public StaticSessionData.DeviceData mo83433c() {
        return this.f89802c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData
    /* JADX INFO: renamed from: d */
    public StaticSessionData.OsData mo83434d() {
        return this.f89801b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StaticSessionData)) {
            return false;
        }
        StaticSessionData staticSessionData = (StaticSessionData) obj;
        return this.f89800a.equals(staticSessionData.mo83432a()) && this.f89801b.equals(staticSessionData.mo83434d()) && this.f89802c.equals(staticSessionData.mo83433c());
    }

    public int hashCode() {
        return ((((this.f89800a.hashCode() ^ 1000003) * 1000003) ^ this.f89801b.hashCode()) * 1000003) ^ this.f89802c.hashCode();
    }

    public String toString() {
        return "StaticSessionData{appData=" + this.f89800a + ", osData=" + this.f89801b + ", deviceData=" + this.f89802c + "}";
    }
}
