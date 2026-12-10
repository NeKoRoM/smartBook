package com.google.android.datatransport.cct.internal;

/* JADX INFO: loaded from: classes.dex */
final class AutoValue_NetworkConnectionInfo extends NetworkConnectionInfo {

    /* JADX INFO: renamed from: a */
    private final NetworkConnectionInfo.NetworkType f72888a;

    /* JADX INFO: renamed from: b */
    private final NetworkConnectionInfo.MobileSubtype f72889b;

    /* JADX INFO: loaded from: classes2.dex */
    static final class Builder extends NetworkConnectionInfo.Builder {

        /* JADX INFO: renamed from: a */
        private NetworkConnectionInfo.NetworkType f72890a;

        /* JADX INFO: renamed from: b */
        private NetworkConnectionInfo.MobileSubtype f72891b;

        Builder() {
        }

        @Override // com.google.android.datatransport.cct.internal.NetworkConnectionInfo.Builder
        /* JADX INFO: renamed from: a */
        public NetworkConnectionInfo mo66714a() {
            return new AutoValue_NetworkConnectionInfo(this.f72890a, this.f72891b);
        }

        @Override // com.google.android.datatransport.cct.internal.NetworkConnectionInfo.Builder
        /* JADX INFO: renamed from: b */
        public NetworkConnectionInfo.Builder mo66715b(NetworkConnectionInfo.MobileSubtype mobileSubtype) {
            this.f72891b = mobileSubtype;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.NetworkConnectionInfo.Builder
        /* JADX INFO: renamed from: c */
        public NetworkConnectionInfo.Builder mo66716c(NetworkConnectionInfo.NetworkType networkType) {
            this.f72890a = networkType;
            return this;
        }
    }

    private AutoValue_NetworkConnectionInfo(NetworkConnectionInfo.NetworkType networkType, NetworkConnectionInfo.MobileSubtype mobileSubtype) {
        this.f72888a = networkType;
        this.f72889b = mobileSubtype;
    }

    @Override // com.google.android.datatransport.cct.internal.NetworkConnectionInfo
    /* JADX INFO: renamed from: b */
    public NetworkConnectionInfo.MobileSubtype mo66712b() {
        return this.f72889b;
    }

    @Override // com.google.android.datatransport.cct.internal.NetworkConnectionInfo
    /* JADX INFO: renamed from: c */
    public NetworkConnectionInfo.NetworkType mo66713c() {
        return this.f72888a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NetworkConnectionInfo)) {
            return false;
        }
        NetworkConnectionInfo networkConnectionInfo = (NetworkConnectionInfo) obj;
        NetworkConnectionInfo.NetworkType networkType = this.f72888a;
        if (networkType != null ? networkType.equals(networkConnectionInfo.mo66713c()) : networkConnectionInfo.mo66713c() == null) {
            NetworkConnectionInfo.MobileSubtype mobileSubtype = this.f72889b;
            if (mobileSubtype == null) {
                if (networkConnectionInfo.mo66712b() == null) {
                    return true;
                }
            } else if (mobileSubtype.equals(networkConnectionInfo.mo66712b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        NetworkConnectionInfo.NetworkType networkType = this.f72888a;
        int iHashCode = ((networkType == null ? 0 : networkType.hashCode()) ^ 1000003) * 1000003;
        NetworkConnectionInfo.MobileSubtype mobileSubtype = this.f72889b;
        return iHashCode ^ (mobileSubtype != null ? mobileSubtype.hashCode() : 0);
    }

    public String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f72888a + ", mobileSubtype=" + this.f72889b + "}";
    }
}
