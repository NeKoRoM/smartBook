package com.google.firebase.crashlytics.internal.common;

/* JADX INFO: loaded from: classes13.dex */
final class AutoValue_InstallIdProvider_InstallIds extends InstallIdProvider.InstallIds {

    /* JADX INFO: renamed from: a */
    private final String f89141a;

    /* JADX INFO: renamed from: b */
    private final String f89142b;

    /* JADX INFO: renamed from: c */
    private final String f89143c;

    AutoValue_InstallIdProvider_InstallIds(String str, String str2, String str3) {
        if (str == null) {
            throw new NullPointerException("Null crashlyticsInstallId");
        }
        this.f89141a = str;
        this.f89142b = str2;
        this.f89143c = str3;
    }

    @Override // com.google.firebase.crashlytics.internal.common.InstallIdProvider.InstallIds
    /* JADX INFO: renamed from: c */
    public String mo82729c() {
        return this.f89141a;
    }

    @Override // com.google.firebase.crashlytics.internal.common.InstallIdProvider.InstallIds
    /* JADX INFO: renamed from: d */
    public String mo82730d() {
        return this.f89143c;
    }

    @Override // com.google.firebase.crashlytics.internal.common.InstallIdProvider.InstallIds
    /* JADX INFO: renamed from: e */
    public String mo82731e() {
        return this.f89142b;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InstallIdProvider.InstallIds)) {
            return false;
        }
        InstallIdProvider.InstallIds installIds = (InstallIdProvider.InstallIds) obj;
        if (this.f89141a.equals(installIds.mo82729c()) && ((str = this.f89142b) != null ? str.equals(installIds.mo82731e()) : installIds.mo82731e() == null)) {
            String str2 = this.f89143c;
            if (str2 == null) {
                if (installIds.mo82730d() == null) {
                    return true;
                }
            } else if (str2.equals(installIds.mo82730d())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f89141a.hashCode() ^ 1000003) * 1000003;
        String str = this.f89142b;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f89143c;
        return iHashCode2 ^ (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "InstallIds{crashlyticsInstallId=" + this.f89141a + ", firebaseInstallationId=" + this.f89142b + ", firebaseAuthenticationToken=" + this.f89143c + "}";
    }
}
