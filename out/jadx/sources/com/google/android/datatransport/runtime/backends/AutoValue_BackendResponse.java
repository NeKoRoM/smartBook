package com.google.android.datatransport.runtime.backends;

/* JADX INFO: loaded from: classes10.dex */
final class AutoValue_BackendResponse extends BackendResponse {

    /* JADX INFO: renamed from: a */
    private final BackendResponse.Status f73057a;

    /* JADX INFO: renamed from: b */
    private final long f73058b;

    AutoValue_BackendResponse(BackendResponse.Status status, long j3) {
        if (status == null) {
            throw new NullPointerException("Null status");
        }
        this.f73057a = status;
        this.f73058b = j3;
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendResponse
    /* JADX INFO: renamed from: b */
    public long mo66832b() {
        return this.f73058b;
    }

    @Override // com.google.android.datatransport.runtime.backends.BackendResponse
    /* JADX INFO: renamed from: c */
    public BackendResponse.Status mo66833c() {
        return this.f73057a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BackendResponse)) {
            return false;
        }
        BackendResponse backendResponse = (BackendResponse) obj;
        return this.f73057a.equals(backendResponse.mo66833c()) && this.f73058b == backendResponse.mo66832b();
    }

    public int hashCode() {
        int iHashCode = (this.f73057a.hashCode() ^ 1000003) * 1000003;
        long j3 = this.f73058b;
        return iHashCode ^ ((int) (j3 ^ (j3 >>> 32)));
    }

    public String toString() {
        return "BackendResponse{status=" + this.f73057a + ", nextRequestWaitMillis=" + this.f73058b + "}";
    }
}
