package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: loaded from: classes8.dex */
final class AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment extends CrashlyticsReport.Session.Event.RolloutAssignment {

    /* JADX INFO: renamed from: a */
    private final CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant f89774a;

    /* JADX INFO: renamed from: b */
    private final String f89775b;

    /* JADX INFO: renamed from: c */
    private final String f89776c;

    /* JADX INFO: renamed from: d */
    private final long f89777d;

    /* JADX INFO: loaded from: classes13.dex */
    static final class Builder extends CrashlyticsReport.Session.Event.RolloutAssignment.Builder {

        /* JADX INFO: renamed from: a */
        private CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant f89778a;

        /* JADX INFO: renamed from: b */
        private String f89779b;

        /* JADX INFO: renamed from: c */
        private String f89780c;

        /* JADX INFO: renamed from: d */
        private long f89781d;

        /* JADX INFO: renamed from: e */
        private byte f89782e;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.RolloutAssignment.Builder
        /* JADX INFO: renamed from: a */
        public CrashlyticsReport.Session.Event.RolloutAssignment mo83407a() {
            CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant rolloutVariant;
            String str;
            String str2;
            if (this.f89782e == 1 && (rolloutVariant = this.f89778a) != null && (str = this.f89779b) != null && (str2 = this.f89780c) != null) {
                return new AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment(rolloutVariant, str, str2, this.f89781d);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f89778a == null) {
                sb.append(" rolloutVariant");
            }
            if (this.f89779b == null) {
                sb.append(" parameterKey");
            }
            if (this.f89780c == null) {
                sb.append(" parameterValue");
            }
            if ((1 & this.f89782e) == 0) {
                sb.append(" templateVersion");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.RolloutAssignment.Builder
        /* JADX INFO: renamed from: b */
        public CrashlyticsReport.Session.Event.RolloutAssignment.Builder mo83408b(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterKey");
            }
            this.f89779b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.RolloutAssignment.Builder
        /* JADX INFO: renamed from: c */
        public CrashlyticsReport.Session.Event.RolloutAssignment.Builder mo83409c(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterValue");
            }
            this.f89780c = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.RolloutAssignment.Builder
        /* JADX INFO: renamed from: d */
        public CrashlyticsReport.Session.Event.RolloutAssignment.Builder mo83410d(CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant rolloutVariant) {
            if (rolloutVariant == null) {
                throw new NullPointerException("Null rolloutVariant");
            }
            this.f89778a = rolloutVariant;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.RolloutAssignment.Builder
        /* JADX INFO: renamed from: e */
        public CrashlyticsReport.Session.Event.RolloutAssignment.Builder mo83411e(long j3) {
            this.f89781d = j3;
            this.f89782e = (byte) (this.f89782e | 1);
            return this;
        }
    }

    private AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment(CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant rolloutVariant, String str, String str2, long j3) {
        this.f89774a = rolloutVariant;
        this.f89775b = str;
        this.f89776c = str2;
        this.f89777d = j3;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.RolloutAssignment
    /* JADX INFO: renamed from: b */
    public String mo83403b() {
        return this.f89775b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.RolloutAssignment
    /* JADX INFO: renamed from: c */
    public String mo83404c() {
        return this.f89776c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.RolloutAssignment
    /* JADX INFO: renamed from: d */
    public CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant mo83405d() {
        return this.f89774a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.RolloutAssignment
    /* JADX INFO: renamed from: e */
    public long mo83406e() {
        return this.f89777d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.Event.RolloutAssignment)) {
            return false;
        }
        CrashlyticsReport.Session.Event.RolloutAssignment rolloutAssignment = (CrashlyticsReport.Session.Event.RolloutAssignment) obj;
        return this.f89774a.equals(rolloutAssignment.mo83405d()) && this.f89775b.equals(rolloutAssignment.mo83403b()) && this.f89776c.equals(rolloutAssignment.mo83404c()) && this.f89777d == rolloutAssignment.mo83406e();
    }

    public int hashCode() {
        int iHashCode = (((((this.f89774a.hashCode() ^ 1000003) * 1000003) ^ this.f89775b.hashCode()) * 1000003) ^ this.f89776c.hashCode()) * 1000003;
        long j3 = this.f89777d;
        return iHashCode ^ ((int) (j3 ^ (j3 >>> 32)));
    }

    public String toString() {
        return "RolloutAssignment{rolloutVariant=" + this.f89774a + ", parameterKey=" + this.f89775b + ", parameterValue=" + this.f89776c + ", templateVersion=" + this.f89777d + "}";
    }
}
