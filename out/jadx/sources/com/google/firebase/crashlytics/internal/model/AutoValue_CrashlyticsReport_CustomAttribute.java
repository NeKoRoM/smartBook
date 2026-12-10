package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: loaded from: classes2.dex */
final class AutoValue_CrashlyticsReport_CustomAttribute extends CrashlyticsReport.CustomAttribute {

    /* JADX INFO: renamed from: a */
    private final String f89596a;

    /* JADX INFO: renamed from: b */
    private final String f89597b;

    /* JADX INFO: loaded from: classes6.dex */
    static final class Builder extends CrashlyticsReport.CustomAttribute.Builder {

        /* JADX INFO: renamed from: a */
        private String f89598a;

        /* JADX INFO: renamed from: b */
        private String f89599b;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.CustomAttribute.Builder
        /* JADX INFO: renamed from: a */
        public CrashlyticsReport.CustomAttribute mo83219a() {
            String str;
            String str2 = this.f89598a;
            if (str2 != null && (str = this.f89599b) != null) {
                return new AutoValue_CrashlyticsReport_CustomAttribute(str2, str);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f89598a == null) {
                sb.append(" key");
            }
            if (this.f89599b == null) {
                sb.append(" value");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.CustomAttribute.Builder
        /* JADX INFO: renamed from: b */
        public CrashlyticsReport.CustomAttribute.Builder mo83220b(String str) {
            if (str == null) {
                throw new NullPointerException("Null key");
            }
            this.f89598a = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.CustomAttribute.Builder
        /* JADX INFO: renamed from: c */
        public CrashlyticsReport.CustomAttribute.Builder mo83221c(String str) {
            if (str == null) {
                throw new NullPointerException("Null value");
            }
            this.f89599b = str;
            return this;
        }
    }

    private AutoValue_CrashlyticsReport_CustomAttribute(String str, String str2) {
        this.f89596a = str;
        this.f89597b = str2;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.CustomAttribute
    /* JADX INFO: renamed from: b */
    public String mo83217b() {
        return this.f89596a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.CustomAttribute
    /* JADX INFO: renamed from: c */
    public String mo83218c() {
        return this.f89597b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.CustomAttribute)) {
            return false;
        }
        CrashlyticsReport.CustomAttribute customAttribute = (CrashlyticsReport.CustomAttribute) obj;
        return this.f89596a.equals(customAttribute.mo83217b()) && this.f89597b.equals(customAttribute.mo83218c());
    }

    public int hashCode() {
        return ((this.f89596a.hashCode() ^ 1000003) * 1000003) ^ this.f89597b.hashCode();
    }

    public String toString() {
        return "CustomAttribute{key=" + this.f89596a + ", value=" + this.f89597b + "}";
    }
}
