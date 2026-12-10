package com.google.firebase.installations.remote;

/* JADX INFO: loaded from: classes14.dex */
final class AutoValue_TokenResult extends TokenResult {

    /* JADX INFO: renamed from: a */
    private final String f91081a;

    /* JADX INFO: renamed from: b */
    private final long f91082b;

    /* JADX INFO: renamed from: c */
    private final TokenResult.ResponseCode f91083c;

    /* JADX INFO: loaded from: classes.dex */
    static final class Builder extends TokenResult.Builder {

        /* JADX INFO: renamed from: a */
        private String f91084a;

        /* JADX INFO: renamed from: b */
        private Long f91085b;

        /* JADX INFO: renamed from: c */
        private TokenResult.ResponseCode f91086c;

        Builder() {
        }

        @Override // com.google.firebase.installations.remote.TokenResult.Builder
        /* JADX INFO: renamed from: a */
        public TokenResult mo85186a() {
            String str = "";
            if (this.f91085b == null) {
                str = " tokenExpirationTimestamp";
            }
            if (str.isEmpty()) {
                return new AutoValue_TokenResult(this.f91084a, this.f91085b.longValue(), this.f91086c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.installations.remote.TokenResult.Builder
        /* JADX INFO: renamed from: b */
        public TokenResult.Builder mo85187b(TokenResult.ResponseCode responseCode) {
            this.f91086c = responseCode;
            return this;
        }

        @Override // com.google.firebase.installations.remote.TokenResult.Builder
        /* JADX INFO: renamed from: c */
        public TokenResult.Builder mo85188c(String str) {
            this.f91084a = str;
            return this;
        }

        @Override // com.google.firebase.installations.remote.TokenResult.Builder
        /* JADX INFO: renamed from: d */
        public TokenResult.Builder mo85189d(long j3) {
            this.f91085b = Long.valueOf(j3);
            return this;
        }
    }

    private AutoValue_TokenResult(String str, long j3, TokenResult.ResponseCode responseCode) {
        this.f91081a = str;
        this.f91082b = j3;
        this.f91083c = responseCode;
    }

    @Override // com.google.firebase.installations.remote.TokenResult
    /* JADX INFO: renamed from: b */
    public TokenResult.ResponseCode mo85183b() {
        return this.f91083c;
    }

    @Override // com.google.firebase.installations.remote.TokenResult
    /* JADX INFO: renamed from: c */
    public String mo85184c() {
        return this.f91081a;
    }

    @Override // com.google.firebase.installations.remote.TokenResult
    /* JADX INFO: renamed from: d */
    public long mo85185d() {
        return this.f91082b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TokenResult)) {
            return false;
        }
        TokenResult tokenResult = (TokenResult) obj;
        String str = this.f91081a;
        if (str != null ? str.equals(tokenResult.mo85184c()) : tokenResult.mo85184c() == null) {
            if (this.f91082b == tokenResult.mo85185d()) {
                TokenResult.ResponseCode responseCode = this.f91083c;
                if (responseCode == null) {
                    if (tokenResult.mo85183b() == null) {
                        return true;
                    }
                } else if (responseCode.equals(tokenResult.mo85183b())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f91081a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j3 = this.f91082b;
        int i3 = (((iHashCode ^ 1000003) * 1000003) ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003;
        TokenResult.ResponseCode responseCode = this.f91083c;
        return i3 ^ (responseCode != null ? responseCode.hashCode() : 0);
    }

    public String toString() {
        return "TokenResult{token=" + this.f91081a + ", tokenExpirationTimestamp=" + this.f91082b + ", responseCode=" + this.f91083c + "}";
    }
}
