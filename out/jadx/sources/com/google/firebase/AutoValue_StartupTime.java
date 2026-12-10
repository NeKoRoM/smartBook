package com.google.firebase;

/* JADX INFO: loaded from: classes12.dex */
final class AutoValue_StartupTime extends StartupTime {

    /* JADX INFO: renamed from: a */
    private final long f88747a;

    /* JADX INFO: renamed from: b */
    private final long f88748b;

    /* JADX INFO: renamed from: c */
    private final long f88749c;

    AutoValue_StartupTime(long j3, long j4, long j5) {
        this.f88747a = j3;
        this.f88748b = j4;
        this.f88749c = j5;
    }

    @Override // com.google.firebase.StartupTime
    /* JADX INFO: renamed from: b */
    public long mo82257b() {
        return this.f88748b;
    }

    @Override // com.google.firebase.StartupTime
    /* JADX INFO: renamed from: c */
    public long mo82258c() {
        return this.f88747a;
    }

    @Override // com.google.firebase.StartupTime
    /* JADX INFO: renamed from: d */
    public long mo82259d() {
        return this.f88749c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StartupTime)) {
            return false;
        }
        StartupTime startupTime = (StartupTime) obj;
        return this.f88747a == startupTime.mo82258c() && this.f88748b == startupTime.mo82257b() && this.f88749c == startupTime.mo82259d();
    }

    public int hashCode() {
        long j3 = this.f88747a;
        long j4 = this.f88748b;
        int i3 = (((((int) (j3 ^ (j3 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j4 ^ (j4 >>> 32)))) * 1000003;
        long j5 = this.f88749c;
        return ((int) ((j5 >>> 32) ^ j5)) ^ i3;
    }

    public String toString() {
        return "StartupTime{epochMillis=" + this.f88747a + ", elapsedRealtime=" + this.f88748b + ", uptimeMillis=" + this.f88749c + "}";
    }
}
