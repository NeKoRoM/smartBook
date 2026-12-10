package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application_Execution_BinaryImage */
/* JADX INFO: loaded from: classes11.dex */
final class C11838xfe724d07 extends CrashlyticsReport.Session.Event.Application.Execution.BinaryImage {

    /* JADX INFO: renamed from: a */
    private final long f89705a;

    /* JADX INFO: renamed from: b */
    private final long f89706b;

    /* JADX INFO: renamed from: c */
    private final String f89707c;

    /* JADX INFO: renamed from: d */
    private final String f89708d;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application_Execution_BinaryImage$Builder */
    /* JADX INFO: loaded from: classes2.dex */
    static final class Builder extends CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.Builder {

        /* JADX INFO: renamed from: a */
        private long f89709a;

        /* JADX INFO: renamed from: b */
        private long f89710b;

        /* JADX INFO: renamed from: c */
        private String f89711c;

        /* JADX INFO: renamed from: d */
        private String f89712d;

        /* JADX INFO: renamed from: e */
        private byte f89713e;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.Builder
        /* JADX INFO: renamed from: a */
        public CrashlyticsReport.Session.Event.Application.Execution.BinaryImage mo83337a() {
            String str;
            if (this.f89713e == 3 && (str = this.f89711c) != null) {
                return new C11838xfe724d07(this.f89709a, this.f89710b, str, this.f89712d);
            }
            StringBuilder sb = new StringBuilder();
            if ((this.f89713e & 1) == 0) {
                sb.append(" baseAddress");
            }
            if ((this.f89713e & 2) == 0) {
                sb.append(" size");
            }
            if (this.f89711c == null) {
                sb.append(" name");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.Builder
        /* JADX INFO: renamed from: b */
        public CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.Builder mo83338b(long j3) {
            this.f89709a = j3;
            this.f89713e = (byte) (this.f89713e | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.Builder
        /* JADX INFO: renamed from: c */
        public CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.Builder mo83339c(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.f89711c = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.Builder
        /* JADX INFO: renamed from: d */
        public CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.Builder mo83340d(long j3) {
            this.f89710b = j3;
            this.f89713e = (byte) (this.f89713e | 2);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.Builder
        /* JADX INFO: renamed from: e */
        public CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.Builder mo83341e(String str) {
            this.f89712d = str;
            return this;
        }
    }

    private C11838xfe724d07(long j3, long j4, String str, String str2) {
        this.f89705a = j3;
        this.f89706b = j4;
        this.f89707c = str;
        this.f89708d = str2;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.BinaryImage
    /* JADX INFO: renamed from: b */
    public long mo83333b() {
        return this.f89705a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.BinaryImage
    /* JADX INFO: renamed from: c */
    public String mo83334c() {
        return this.f89707c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.BinaryImage
    /* JADX INFO: renamed from: d */
    public long mo83335d() {
        return this.f89706b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.BinaryImage
    /* JADX INFO: renamed from: e */
    public String mo83336e() {
        return this.f89708d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.Event.Application.Execution.BinaryImage)) {
            return false;
        }
        CrashlyticsReport.Session.Event.Application.Execution.BinaryImage binaryImage = (CrashlyticsReport.Session.Event.Application.Execution.BinaryImage) obj;
        if (this.f89705a == binaryImage.mo83333b() && this.f89706b == binaryImage.mo83335d() && this.f89707c.equals(binaryImage.mo83334c())) {
            String str = this.f89708d;
            if (str == null) {
                if (binaryImage.mo83336e() == null) {
                    return true;
                }
            } else if (str.equals(binaryImage.mo83336e())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j3 = this.f89705a;
        long j4 = this.f89706b;
        int iHashCode = (((((((int) (j3 ^ (j3 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j4 >>> 32) ^ j4))) * 1000003) ^ this.f89707c.hashCode()) * 1000003;
        String str = this.f89708d;
        return (str == null ? 0 : str.hashCode()) ^ iHashCode;
    }

    public String toString() {
        return "BinaryImage{baseAddress=" + this.f89705a + ", size=" + this.f89706b + ", name=" + this.f89707c + ", uuid=" + this.f89708d + "}";
    }
}
