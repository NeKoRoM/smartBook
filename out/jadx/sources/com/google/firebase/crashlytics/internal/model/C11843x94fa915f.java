package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application_ProcessDetails */
/* JADX INFO: loaded from: classes4.dex */
final class C11843x94fa915f extends CrashlyticsReport.Session.Event.Application.ProcessDetails {

    /* JADX INFO: renamed from: a */
    private final String f89750a;

    /* JADX INFO: renamed from: b */
    private final int f89751b;

    /* JADX INFO: renamed from: c */
    private final int f89752c;

    /* JADX INFO: renamed from: d */
    private final boolean f89753d;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application_ProcessDetails$Builder */
    /* JADX INFO: loaded from: classes2.dex */
    static final class Builder extends CrashlyticsReport.Session.Event.Application.ProcessDetails.Builder {

        /* JADX INFO: renamed from: a */
        private String f89754a;

        /* JADX INFO: renamed from: b */
        private int f89755b;

        /* JADX INFO: renamed from: c */
        private int f89756c;

        /* JADX INFO: renamed from: d */
        private boolean f89757d;

        /* JADX INFO: renamed from: e */
        private byte f89758e;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.ProcessDetails.Builder
        /* JADX INFO: renamed from: a */
        public CrashlyticsReport.Session.Event.Application.ProcessDetails mo83382a() {
            String str;
            if (this.f89758e == 7 && (str = this.f89754a) != null) {
                return new C11843x94fa915f(str, this.f89755b, this.f89756c, this.f89757d);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f89754a == null) {
                sb.append(" processName");
            }
            if ((this.f89758e & 1) == 0) {
                sb.append(" pid");
            }
            if ((this.f89758e & 2) == 0) {
                sb.append(" importance");
            }
            if ((this.f89758e & 4) == 0) {
                sb.append(" defaultProcess");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.ProcessDetails.Builder
        /* JADX INFO: renamed from: b */
        public CrashlyticsReport.Session.Event.Application.ProcessDetails.Builder mo83383b(boolean z2) {
            this.f89757d = z2;
            this.f89758e = (byte) (this.f89758e | 4);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.ProcessDetails.Builder
        /* JADX INFO: renamed from: c */
        public CrashlyticsReport.Session.Event.Application.ProcessDetails.Builder mo83384c(int i3) {
            this.f89756c = i3;
            this.f89758e = (byte) (this.f89758e | 2);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.ProcessDetails.Builder
        /* JADX INFO: renamed from: d */
        public CrashlyticsReport.Session.Event.Application.ProcessDetails.Builder mo83385d(int i3) {
            this.f89755b = i3;
            this.f89758e = (byte) (this.f89758e | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.ProcessDetails.Builder
        /* JADX INFO: renamed from: e */
        public CrashlyticsReport.Session.Event.Application.ProcessDetails.Builder mo83386e(String str) {
            if (str == null) {
                throw new NullPointerException("Null processName");
            }
            this.f89754a = str;
            return this;
        }
    }

    private C11843x94fa915f(String str, int i3, int i4, boolean z2) {
        this.f89750a = str;
        this.f89751b = i3;
        this.f89752c = i4;
        this.f89753d = z2;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.ProcessDetails
    /* JADX INFO: renamed from: b */
    public int mo83378b() {
        return this.f89752c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.ProcessDetails
    /* JADX INFO: renamed from: c */
    public int mo83379c() {
        return this.f89751b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.ProcessDetails
    /* JADX INFO: renamed from: d */
    public String mo83380d() {
        return this.f89750a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.ProcessDetails
    /* JADX INFO: renamed from: e */
    public boolean mo83381e() {
        return this.f89753d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.Event.Application.ProcessDetails)) {
            return false;
        }
        CrashlyticsReport.Session.Event.Application.ProcessDetails processDetails = (CrashlyticsReport.Session.Event.Application.ProcessDetails) obj;
        return this.f89750a.equals(processDetails.mo83380d()) && this.f89751b == processDetails.mo83379c() && this.f89752c == processDetails.mo83378b() && this.f89753d == processDetails.mo83381e();
    }

    public int hashCode() {
        return ((((((this.f89750a.hashCode() ^ 1000003) * 1000003) ^ this.f89751b) * 1000003) ^ this.f89752c) * 1000003) ^ (this.f89753d ? 1231 : 1237);
    }

    public String toString() {
        return "ProcessDetails{processName=" + this.f89750a + ", pid=" + this.f89751b + ", importance=" + this.f89752c + ", defaultProcess=" + this.f89753d + "}";
    }
}
