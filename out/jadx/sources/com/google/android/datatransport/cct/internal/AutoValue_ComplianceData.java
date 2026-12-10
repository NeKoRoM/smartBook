package com.google.android.datatransport.cct.internal;

/* JADX INFO: loaded from: classes6.dex */
final class AutoValue_ComplianceData extends ComplianceData {

    /* JADX INFO: renamed from: a */
    private final ExternalPrivacyContext f72843a;

    /* JADX INFO: renamed from: b */
    private final ComplianceData.ProductIdOrigin f72844b;

    /* JADX INFO: loaded from: classes11.dex */
    static final class Builder extends ComplianceData.Builder {

        /* JADX INFO: renamed from: a */
        private ExternalPrivacyContext f72845a;

        /* JADX INFO: renamed from: b */
        private ComplianceData.ProductIdOrigin f72846b;

        Builder() {
        }

        @Override // com.google.android.datatransport.cct.internal.ComplianceData.Builder
        /* JADX INFO: renamed from: a */
        public ComplianceData mo66663a() {
            return new AutoValue_ComplianceData(this.f72845a, this.f72846b);
        }

        @Override // com.google.android.datatransport.cct.internal.ComplianceData.Builder
        /* JADX INFO: renamed from: b */
        public ComplianceData.Builder mo66664b(ExternalPrivacyContext externalPrivacyContext) {
            this.f72845a = externalPrivacyContext;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.ComplianceData.Builder
        /* JADX INFO: renamed from: c */
        public ComplianceData.Builder mo66665c(ComplianceData.ProductIdOrigin productIdOrigin) {
            this.f72846b = productIdOrigin;
            return this;
        }
    }

    private AutoValue_ComplianceData(ExternalPrivacyContext externalPrivacyContext, ComplianceData.ProductIdOrigin productIdOrigin) {
        this.f72843a = externalPrivacyContext;
        this.f72844b = productIdOrigin;
    }

    @Override // com.google.android.datatransport.cct.internal.ComplianceData
    /* JADX INFO: renamed from: b */
    public ExternalPrivacyContext mo66661b() {
        return this.f72843a;
    }

    @Override // com.google.android.datatransport.cct.internal.ComplianceData
    /* JADX INFO: renamed from: c */
    public ComplianceData.ProductIdOrigin mo66662c() {
        return this.f72844b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ComplianceData)) {
            return false;
        }
        ComplianceData complianceData = (ComplianceData) obj;
        ExternalPrivacyContext externalPrivacyContext = this.f72843a;
        if (externalPrivacyContext != null ? externalPrivacyContext.equals(complianceData.mo66661b()) : complianceData.mo66661b() == null) {
            ComplianceData.ProductIdOrigin productIdOrigin = this.f72844b;
            if (productIdOrigin == null) {
                if (complianceData.mo66662c() == null) {
                    return true;
                }
            } else if (productIdOrigin.equals(complianceData.mo66662c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        ExternalPrivacyContext externalPrivacyContext = this.f72843a;
        int iHashCode = ((externalPrivacyContext == null ? 0 : externalPrivacyContext.hashCode()) ^ 1000003) * 1000003;
        ComplianceData.ProductIdOrigin productIdOrigin = this.f72844b;
        return iHashCode ^ (productIdOrigin != null ? productIdOrigin.hashCode() : 0);
    }

    public String toString() {
        return "ComplianceData{privacyContext=" + this.f72843a + ", productIdOrigin=" + this.f72844b + "}";
    }
}
