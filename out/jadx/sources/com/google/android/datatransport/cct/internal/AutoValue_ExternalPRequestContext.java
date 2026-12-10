package com.google.android.datatransport.cct.internal;

/* JADX INFO: loaded from: classes12.dex */
final class AutoValue_ExternalPRequestContext extends ExternalPRequestContext {

    /* JADX INFO: renamed from: a */
    private final Integer f72851a;

    /* JADX INFO: loaded from: classes9.dex */
    static final class Builder extends ExternalPRequestContext.Builder {

        /* JADX INFO: renamed from: a */
        private Integer f72852a;

        Builder() {
        }

        @Override // com.google.android.datatransport.cct.internal.ExternalPRequestContext.Builder
        /* JADX INFO: renamed from: a */
        public ExternalPRequestContext mo66672a() {
            return new AutoValue_ExternalPRequestContext(this.f72852a);
        }

        @Override // com.google.android.datatransport.cct.internal.ExternalPRequestContext.Builder
        /* JADX INFO: renamed from: b */
        public ExternalPRequestContext.Builder mo66673b(Integer num) {
            this.f72852a = num;
            return this;
        }
    }

    private AutoValue_ExternalPRequestContext(Integer num) {
        this.f72851a = num;
    }

    @Override // com.google.android.datatransport.cct.internal.ExternalPRequestContext
    /* JADX INFO: renamed from: b */
    public Integer mo66671b() {
        return this.f72851a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ExternalPRequestContext)) {
            return false;
        }
        Integer num = this.f72851a;
        Integer numMo66671b = ((ExternalPRequestContext) obj).mo66671b();
        if (num == null) {
            return numMo66671b == null;
        }
        return num.equals(numMo66671b);
    }

    public int hashCode() {
        Integer num = this.f72851a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "ExternalPRequestContext{originAssociatedProductId=" + this.f72851a + "}";
    }
}
