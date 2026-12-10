package com.google.firebase.installations.remote;

/* JADX INFO: loaded from: classes2.dex */
final class AutoValue_InstallationResponse extends InstallationResponse {

    /* JADX INFO: renamed from: a */
    private final String f91071a;

    /* JADX INFO: renamed from: b */
    private final String f91072b;

    /* JADX INFO: renamed from: c */
    private final String f91073c;

    /* JADX INFO: renamed from: d */
    private final TokenResult f91074d;

    /* JADX INFO: renamed from: e */
    private final InstallationResponse.ResponseCode f91075e;

    /* JADX INFO: loaded from: classes13.dex */
    static final class Builder extends InstallationResponse.Builder {

        /* JADX INFO: renamed from: a */
        private String f91076a;

        /* JADX INFO: renamed from: b */
        private String f91077b;

        /* JADX INFO: renamed from: c */
        private String f91078c;

        /* JADX INFO: renamed from: d */
        private TokenResult f91079d;

        /* JADX INFO: renamed from: e */
        private InstallationResponse.ResponseCode f91080e;

        Builder() {
        }

        @Override // com.google.firebase.installations.remote.InstallationResponse.Builder
        /* JADX INFO: renamed from: a */
        public InstallationResponse mo85177a() {
            return new AutoValue_InstallationResponse(this.f91076a, this.f91077b, this.f91078c, this.f91079d, this.f91080e);
        }

        @Override // com.google.firebase.installations.remote.InstallationResponse.Builder
        /* JADX INFO: renamed from: b */
        public InstallationResponse.Builder mo85178b(TokenResult tokenResult) {
            this.f91079d = tokenResult;
            return this;
        }

        @Override // com.google.firebase.installations.remote.InstallationResponse.Builder
        /* JADX INFO: renamed from: c */
        public InstallationResponse.Builder mo85179c(String str) {
            this.f91077b = str;
            return this;
        }

        @Override // com.google.firebase.installations.remote.InstallationResponse.Builder
        /* JADX INFO: renamed from: d */
        public InstallationResponse.Builder mo85180d(String str) {
            this.f91078c = str;
            return this;
        }

        @Override // com.google.firebase.installations.remote.InstallationResponse.Builder
        /* JADX INFO: renamed from: e */
        public InstallationResponse.Builder mo85181e(InstallationResponse.ResponseCode responseCode) {
            this.f91080e = responseCode;
            return this;
        }

        @Override // com.google.firebase.installations.remote.InstallationResponse.Builder
        /* JADX INFO: renamed from: f */
        public InstallationResponse.Builder mo85182f(String str) {
            this.f91076a = str;
            return this;
        }
    }

    private AutoValue_InstallationResponse(String str, String str2, String str3, TokenResult tokenResult, InstallationResponse.ResponseCode responseCode) {
        this.f91071a = str;
        this.f91072b = str2;
        this.f91073c = str3;
        this.f91074d = tokenResult;
        this.f91075e = responseCode;
    }

    @Override // com.google.firebase.installations.remote.InstallationResponse
    /* JADX INFO: renamed from: b */
    public TokenResult mo85172b() {
        return this.f91074d;
    }

    @Override // com.google.firebase.installations.remote.InstallationResponse
    /* JADX INFO: renamed from: c */
    public String mo85173c() {
        return this.f91072b;
    }

    @Override // com.google.firebase.installations.remote.InstallationResponse
    /* JADX INFO: renamed from: d */
    public String mo85174d() {
        return this.f91073c;
    }

    @Override // com.google.firebase.installations.remote.InstallationResponse
    /* JADX INFO: renamed from: e */
    public InstallationResponse.ResponseCode mo85175e() {
        return this.f91075e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InstallationResponse)) {
            return false;
        }
        InstallationResponse installationResponse = (InstallationResponse) obj;
        String str = this.f91071a;
        if (str != null ? str.equals(installationResponse.mo85176f()) : installationResponse.mo85176f() == null) {
            String str2 = this.f91072b;
            if (str2 != null ? str2.equals(installationResponse.mo85173c()) : installationResponse.mo85173c() == null) {
                String str3 = this.f91073c;
                if (str3 != null ? str3.equals(installationResponse.mo85174d()) : installationResponse.mo85174d() == null) {
                    TokenResult tokenResult = this.f91074d;
                    if (tokenResult != null ? tokenResult.equals(installationResponse.mo85172b()) : installationResponse.mo85172b() == null) {
                        InstallationResponse.ResponseCode responseCode = this.f91075e;
                        if (responseCode == null) {
                            if (installationResponse.mo85175e() == null) {
                                return true;
                            }
                        } else if (responseCode.equals(installationResponse.mo85175e())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.firebase.installations.remote.InstallationResponse
    /* JADX INFO: renamed from: f */
    public String mo85176f() {
        return this.f91071a;
    }

    public int hashCode() {
        String str = this.f91071a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.f91072b;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f91073c;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        TokenResult tokenResult = this.f91074d;
        int iHashCode4 = (iHashCode3 ^ (tokenResult == null ? 0 : tokenResult.hashCode())) * 1000003;
        InstallationResponse.ResponseCode responseCode = this.f91075e;
        return iHashCode4 ^ (responseCode != null ? responseCode.hashCode() : 0);
    }

    public String toString() {
        return "InstallationResponse{uri=" + this.f91071a + ", fid=" + this.f91072b + ", refreshToken=" + this.f91073c + ", authToken=" + this.f91074d + ", responseCode=" + this.f91075e + "}";
    }
}
