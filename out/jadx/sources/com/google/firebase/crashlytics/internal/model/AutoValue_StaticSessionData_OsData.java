package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: loaded from: classes14.dex */
final class AutoValue_StaticSessionData_OsData extends StaticSessionData.OsData {

    /* JADX INFO: renamed from: a */
    private final String f89818a;

    /* JADX INFO: renamed from: b */
    private final String f89819b;

    /* JADX INFO: renamed from: c */
    private final boolean f89820c;

    AutoValue_StaticSessionData_OsData(String str, String str2, boolean z2) {
        if (str == null) {
            throw new NullPointerException("Null osRelease");
        }
        this.f89818a = str;
        if (str2 == null) {
            throw new NullPointerException("Null osCodeName");
        }
        this.f89819b = str2;
        this.f89820c = z2;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.OsData
    /* JADX INFO: renamed from: b */
    public boolean mo83450b() {
        return this.f89820c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.OsData
    /* JADX INFO: renamed from: c */
    public String mo83451c() {
        return this.f89819b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.StaticSessionData.OsData
    /* JADX INFO: renamed from: d */
    public String mo83452d() {
        return this.f89818a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StaticSessionData.OsData)) {
            return false;
        }
        StaticSessionData.OsData osData = (StaticSessionData.OsData) obj;
        return this.f89818a.equals(osData.mo83452d()) && this.f89819b.equals(osData.mo83451c()) && this.f89820c == osData.mo83450b();
    }

    public int hashCode() {
        return ((((this.f89818a.hashCode() ^ 1000003) * 1000003) ^ this.f89819b.hashCode()) * 1000003) ^ (this.f89820c ? 1231 : 1237);
    }

    public String toString() {
        return "OsData{osRelease=" + this.f89818a + ", osCodeName=" + this.f89819b + ", isRooted=" + this.f89820c + "}";
    }
}
