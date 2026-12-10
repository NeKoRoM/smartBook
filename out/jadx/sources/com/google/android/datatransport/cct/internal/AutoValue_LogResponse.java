package com.google.android.datatransport.cct.internal;

/* JADX INFO: loaded from: classes12.dex */
final class AutoValue_LogResponse extends LogResponse {

    /* JADX INFO: renamed from: a */
    private final long f72887a;

    AutoValue_LogResponse(long j3) {
        this.f72887a = j3;
    }

    @Override // com.google.android.datatransport.cct.internal.LogResponse
    /* JADX INFO: renamed from: c */
    public long mo66711c() {
        return this.f72887a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof LogResponse) && this.f72887a == ((LogResponse) obj).mo66711c();
    }

    public int hashCode() {
        long j3 = this.f72887a;
        return 1000003 ^ ((int) (j3 ^ (j3 >>> 32)));
    }

    public String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.f72887a + "}";
    }
}
