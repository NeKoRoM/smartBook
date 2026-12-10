package com.google.android.datatransport.cct.internal;

/* JADX INFO: loaded from: classes2.dex */
final class AutoValue_ExternalPrivacyContext extends ExternalPrivacyContext {

    /* JADX INFO: renamed from: a */
    private final ExternalPRequestContext f72853a;

    /* JADX INFO: loaded from: classes3.dex */
    static final class Builder extends ExternalPrivacyContext.Builder {

        /* JADX INFO: renamed from: a */
        private ExternalPRequestContext f72854a;

        Builder() {
        }

        @Override // com.google.android.datatransport.cct.internal.ExternalPrivacyContext.Builder
        /* JADX INFO: renamed from: a */
        public ExternalPrivacyContext mo66675a() {
            return new AutoValue_ExternalPrivacyContext(this.f72854a);
        }

        @Override // com.google.android.datatransport.cct.internal.ExternalPrivacyContext.Builder
        /* JADX INFO: renamed from: b */
        public ExternalPrivacyContext.Builder mo66676b(ExternalPRequestContext externalPRequestContext) {
            this.f72854a = externalPRequestContext;
            return this;
        }
    }

    private AutoValue_ExternalPrivacyContext(ExternalPRequestContext externalPRequestContext) {
        this.f72853a = externalPRequestContext;
    }

    @Override // com.google.android.datatransport.cct.internal.ExternalPrivacyContext
    /* JADX INFO: renamed from: b */
    public ExternalPRequestContext mo66674b() {
        return this.f72853a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ExternalPrivacyContext)) {
            return false;
        }
        ExternalPRequestContext externalPRequestContext = this.f72853a;
        ExternalPRequestContext externalPRequestContextMo66674b = ((ExternalPrivacyContext) obj).mo66674b();
        if (externalPRequestContext == null) {
            return externalPRequestContextMo66674b == null;
        }
        return externalPRequestContext.equals(externalPRequestContextMo66674b);
    }

    public int hashCode() {
        ExternalPRequestContext externalPRequestContext = this.f72853a;
        return (externalPRequestContext == null ? 0 : externalPRequestContext.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "ExternalPrivacyContext{prequest=" + this.f72853a + "}";
    }
}
