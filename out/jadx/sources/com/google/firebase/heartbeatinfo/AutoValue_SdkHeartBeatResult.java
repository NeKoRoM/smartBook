package com.google.firebase.heartbeatinfo;

/* JADX INFO: loaded from: classes6.dex */
final class AutoValue_SdkHeartBeatResult extends SdkHeartBeatResult {

    /* JADX INFO: renamed from: b */
    private final String f90973b;

    /* JADX INFO: renamed from: c */
    private final long f90974c;

    @Override // com.google.firebase.heartbeatinfo.SdkHeartBeatResult
    /* JADX INFO: renamed from: b */
    public long mo85032b() {
        return this.f90974c;
    }

    @Override // com.google.firebase.heartbeatinfo.SdkHeartBeatResult
    /* JADX INFO: renamed from: c */
    public String mo85033c() {
        return this.f90973b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SdkHeartBeatResult)) {
            return false;
        }
        SdkHeartBeatResult sdkHeartBeatResult = (SdkHeartBeatResult) obj;
        return this.f90973b.equals(sdkHeartBeatResult.mo85033c()) && this.f90974c == sdkHeartBeatResult.mo85032b();
    }

    public int hashCode() {
        int iHashCode = (this.f90973b.hashCode() ^ 1000003) * 1000003;
        long j3 = this.f90974c;
        return iHashCode ^ ((int) (j3 ^ (j3 >>> 32)));
    }

    public String toString() {
        return "SdkHeartBeatResult{sdkName=" + this.f90973b + ", millis=" + this.f90974c + "}";
    }
}
