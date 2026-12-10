package com.google.android.play.core.install;

/* JADX INFO: loaded from: classes11.dex */
final class zza extends InstallState {

    /* JADX INFO: renamed from: a */
    private final int f85636a;

    /* JADX INFO: renamed from: b */
    private final long f85637b;

    /* JADX INFO: renamed from: c */
    private final long f85638c;

    /* JADX INFO: renamed from: d */
    private final int f85639d;

    /* JADX INFO: renamed from: e */
    private final String f85640e;

    zza(int i3, long j3, long j4, int i4, String str) {
        this.f85636a = i3;
        this.f85637b = j3;
        this.f85638c = j4;
        this.f85639d = i4;
        if (str == null) {
            throw new NullPointerException("Null packageName");
        }
        this.f85640e = str;
    }

    @Override // com.google.android.play.core.install.InstallState
    /* JADX INFO: renamed from: a */
    public final long mo79003a() {
        return this.f85637b;
    }

    @Override // com.google.android.play.core.install.InstallState
    /* JADX INFO: renamed from: b */
    public final int mo79004b() {
        return this.f85639d;
    }

    @Override // com.google.android.play.core.install.InstallState
    /* JADX INFO: renamed from: c */
    public final int mo79005c() {
        return this.f85636a;
    }

    @Override // com.google.android.play.core.install.InstallState
    /* JADX INFO: renamed from: d */
    public final String mo79006d() {
        return this.f85640e;
    }

    @Override // com.google.android.play.core.install.InstallState
    /* JADX INFO: renamed from: e */
    public final long mo79007e() {
        return this.f85638c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof InstallState) {
            InstallState installState = (InstallState) obj;
            if (this.f85636a == installState.mo79005c() && this.f85637b == installState.mo79003a() && this.f85638c == installState.mo79007e() && this.f85639d == installState.mo79004b() && this.f85640e.equals(installState.mo79006d())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i3 = this.f85636a ^ 1000003;
        long j3 = this.f85637b;
        long j4 = this.f85638c;
        return (((((((i3 * 1000003) ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003) ^ ((int) ((j4 >>> 32) ^ j4))) * 1000003) ^ this.f85639d) * 1000003) ^ this.f85640e.hashCode();
    }

    public final String toString() {
        return "InstallState{installStatus=" + this.f85636a + ", bytesDownloaded=" + this.f85637b + ", totalBytesToDownload=" + this.f85638c + ", installErrorCode=" + this.f85639d + ", packageName=" + this.f85640e + "}";
    }
}
