package com.google.firebase.installations;

/* JADX INFO: loaded from: classes12.dex */
final class AutoValue_InstallationTokenResult extends InstallationTokenResult {

    /* JADX INFO: renamed from: a */
    private final String f90992a;

    /* JADX INFO: renamed from: b */
    private final long f90993b;

    /* JADX INFO: renamed from: c */
    private final long f90994c;

    /* JADX INFO: loaded from: classes9.dex */
    static final class Builder extends InstallationTokenResult.Builder {

        /* JADX INFO: renamed from: a */
        private String f90995a;

        /* JADX INFO: renamed from: b */
        private Long f90996b;

        /* JADX INFO: renamed from: c */
        private Long f90997c;

        Builder() {
        }

        @Override // com.google.firebase.installations.InstallationTokenResult.Builder
        /* JADX INFO: renamed from: a */
        public InstallationTokenResult mo85075a() {
            String str = "";
            if (this.f90995a == null) {
                str = " token";
            }
            if (this.f90996b == null) {
                str = str + " tokenExpirationTimestamp";
            }
            if (this.f90997c == null) {
                str = str + " tokenCreationTimestamp";
            }
            if (str.isEmpty()) {
                return new AutoValue_InstallationTokenResult(this.f90995a, this.f90996b.longValue(), this.f90997c.longValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.installations.InstallationTokenResult.Builder
        /* JADX INFO: renamed from: b */
        public InstallationTokenResult.Builder mo85076b(String str) {
            if (str == null) {
                throw new NullPointerException("Null token");
            }
            this.f90995a = str;
            return this;
        }

        @Override // com.google.firebase.installations.InstallationTokenResult.Builder
        /* JADX INFO: renamed from: c */
        public InstallationTokenResult.Builder mo85077c(long j3) {
            this.f90997c = Long.valueOf(j3);
            return this;
        }

        @Override // com.google.firebase.installations.InstallationTokenResult.Builder
        /* JADX INFO: renamed from: d */
        public InstallationTokenResult.Builder mo85078d(long j3) {
            this.f90996b = Long.valueOf(j3);
            return this;
        }
    }

    private AutoValue_InstallationTokenResult(String str, long j3, long j4) {
        this.f90992a = str;
        this.f90993b = j3;
        this.f90994c = j4;
    }

    @Override // com.google.firebase.installations.InstallationTokenResult
    /* JADX INFO: renamed from: b */
    public String mo85072b() {
        return this.f90992a;
    }

    @Override // com.google.firebase.installations.InstallationTokenResult
    /* JADX INFO: renamed from: c */
    public long mo85073c() {
        return this.f90994c;
    }

    @Override // com.google.firebase.installations.InstallationTokenResult
    /* JADX INFO: renamed from: d */
    public long mo85074d() {
        return this.f90993b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InstallationTokenResult)) {
            return false;
        }
        InstallationTokenResult installationTokenResult = (InstallationTokenResult) obj;
        return this.f90992a.equals(installationTokenResult.mo85072b()) && this.f90993b == installationTokenResult.mo85074d() && this.f90994c == installationTokenResult.mo85073c();
    }

    public int hashCode() {
        int iHashCode = (this.f90992a.hashCode() ^ 1000003) * 1000003;
        long j3 = this.f90993b;
        long j4 = this.f90994c;
        return ((iHashCode ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003) ^ ((int) (j4 ^ (j4 >>> 32)));
    }

    public String toString() {
        return "InstallationTokenResult{token=" + this.f90992a + ", tokenExpirationTimestamp=" + this.f90993b + ", tokenCreationTimestamp=" + this.f90994c + "}";
    }
}
