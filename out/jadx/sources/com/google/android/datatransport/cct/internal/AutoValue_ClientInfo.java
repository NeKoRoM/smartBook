package com.google.android.datatransport.cct.internal;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_ClientInfo extends ClientInfo {

    /* JADX INFO: renamed from: a */
    private final ClientInfo.ClientType f72839a;

    /* JADX INFO: renamed from: b */
    private final AndroidClientInfo f72840b;

    /* JADX INFO: loaded from: classes.dex */
    static final class Builder extends ClientInfo.Builder {

        /* JADX INFO: renamed from: a */
        private ClientInfo.ClientType f72841a;

        /* JADX INFO: renamed from: b */
        private AndroidClientInfo f72842b;

        Builder() {
        }

        @Override // com.google.android.datatransport.cct.internal.ClientInfo.Builder
        /* JADX INFO: renamed from: a */
        public ClientInfo mo66658a() {
            return new AutoValue_ClientInfo(this.f72841a, this.f72842b);
        }

        @Override // com.google.android.datatransport.cct.internal.ClientInfo.Builder
        /* JADX INFO: renamed from: b */
        public ClientInfo.Builder mo66659b(AndroidClientInfo androidClientInfo) {
            this.f72842b = androidClientInfo;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.ClientInfo.Builder
        /* JADX INFO: renamed from: c */
        public ClientInfo.Builder mo66660c(ClientInfo.ClientType clientType) {
            this.f72841a = clientType;
            return this;
        }
    }

    private AutoValue_ClientInfo(ClientInfo.ClientType clientType, AndroidClientInfo androidClientInfo) {
        this.f72839a = clientType;
        this.f72840b = androidClientInfo;
    }

    @Override // com.google.android.datatransport.cct.internal.ClientInfo
    /* JADX INFO: renamed from: b */
    public AndroidClientInfo mo66656b() {
        return this.f72840b;
    }

    @Override // com.google.android.datatransport.cct.internal.ClientInfo
    /* JADX INFO: renamed from: c */
    public ClientInfo.ClientType mo66657c() {
        return this.f72839a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ClientInfo)) {
            return false;
        }
        ClientInfo clientInfo = (ClientInfo) obj;
        ClientInfo.ClientType clientType = this.f72839a;
        if (clientType != null ? clientType.equals(clientInfo.mo66657c()) : clientInfo.mo66657c() == null) {
            AndroidClientInfo androidClientInfo = this.f72840b;
            if (androidClientInfo == null) {
                if (clientInfo.mo66656b() == null) {
                    return true;
                }
            } else if (androidClientInfo.equals(clientInfo.mo66656b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        ClientInfo.ClientType clientType = this.f72839a;
        int iHashCode = ((clientType == null ? 0 : clientType.hashCode()) ^ 1000003) * 1000003;
        AndroidClientInfo androidClientInfo = this.f72840b;
        return iHashCode ^ (androidClientInfo != null ? androidClientInfo.hashCode() : 0);
    }

    public String toString() {
        return "ClientInfo{clientType=" + this.f72839a + ", androidClientInfo=" + this.f72840b + "}";
    }
}
