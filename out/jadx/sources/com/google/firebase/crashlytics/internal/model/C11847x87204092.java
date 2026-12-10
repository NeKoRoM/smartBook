package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment_RolloutVariant */
/* JADX INFO: loaded from: classes2.dex */
final class C11847x87204092 extends CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant {

    /* JADX INFO: renamed from: a */
    private final String f89783a;

    /* JADX INFO: renamed from: b */
    private final String f89784b;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment_RolloutVariant$Builder */
    /* JADX INFO: loaded from: classes3.dex */
    static final class Builder extends CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant.Builder {

        /* JADX INFO: renamed from: a */
        private String f89785a;

        /* JADX INFO: renamed from: b */
        private String f89786b;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant.Builder
        /* JADX INFO: renamed from: a */
        public CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant mo83414a() {
            String str;
            String str2 = this.f89785a;
            if (str2 != null && (str = this.f89786b) != null) {
                return new C11847x87204092(str2, str);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f89785a == null) {
                sb.append(" rolloutId");
            }
            if (this.f89786b == null) {
                sb.append(" variantId");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant.Builder
        /* JADX INFO: renamed from: b */
        public CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant.Builder mo83415b(String str) {
            if (str == null) {
                throw new NullPointerException("Null rolloutId");
            }
            this.f89785a = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant.Builder
        /* JADX INFO: renamed from: c */
        public CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant.Builder mo83416c(String str) {
            if (str == null) {
                throw new NullPointerException("Null variantId");
            }
            this.f89786b = str;
            return this;
        }
    }

    private C11847x87204092(String str, String str2) {
        this.f89783a = str;
        this.f89784b = str2;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant
    /* JADX INFO: renamed from: b */
    public String mo83412b() {
        return this.f89783a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant
    /* JADX INFO: renamed from: c */
    public String mo83413c() {
        return this.f89784b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant)) {
            return false;
        }
        CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant rolloutVariant = (CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant) obj;
        return this.f89783a.equals(rolloutVariant.mo83412b()) && this.f89784b.equals(rolloutVariant.mo83413c());
    }

    public int hashCode() {
        return ((this.f89783a.hashCode() ^ 1000003) * 1000003) ^ this.f89784b.hashCode();
    }

    public String toString() {
        return "RolloutVariant{rolloutId=" + this.f89783a + ", variantId=" + this.f89784b + "}";
    }
}
