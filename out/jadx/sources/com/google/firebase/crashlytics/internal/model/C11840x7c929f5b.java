package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Signal */
/* JADX INFO: loaded from: classes5.dex */
final class C11840x7c929f5b extends CrashlyticsReport.Session.Event.Application.Execution.Signal {

    /* JADX INFO: renamed from: a */
    private final String f89725a;

    /* JADX INFO: renamed from: b */
    private final String f89726b;

    /* JADX INFO: renamed from: c */
    private final long f89727c;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Signal$Builder */
    /* JADX INFO: loaded from: classes6.dex */
    static final class Builder extends CrashlyticsReport.Session.Event.Application.Execution.Signal.Builder {

        /* JADX INFO: renamed from: a */
        private String f89728a;

        /* JADX INFO: renamed from: b */
        private String f89729b;

        /* JADX INFO: renamed from: c */
        private long f89730c;

        /* JADX INFO: renamed from: d */
        private byte f89731d;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Signal.Builder
        /* JADX INFO: renamed from: a */
        public CrashlyticsReport.Session.Event.Application.Execution.Signal mo83356a() {
            String str;
            String str2;
            if (this.f89731d == 1 && (str = this.f89728a) != null && (str2 = this.f89729b) != null) {
                return new C11840x7c929f5b(str, str2, this.f89730c);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f89728a == null) {
                sb.append(" name");
            }
            if (this.f89729b == null) {
                sb.append(" code");
            }
            if ((1 & this.f89731d) == 0) {
                sb.append(" address");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Signal.Builder
        /* JADX INFO: renamed from: b */
        public CrashlyticsReport.Session.Event.Application.Execution.Signal.Builder mo83357b(long j3) {
            this.f89730c = j3;
            this.f89731d = (byte) (this.f89731d | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Signal.Builder
        /* JADX INFO: renamed from: c */
        public CrashlyticsReport.Session.Event.Application.Execution.Signal.Builder mo83358c(String str) {
            if (str == null) {
                throw new NullPointerException("Null code");
            }
            this.f89729b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Signal.Builder
        /* JADX INFO: renamed from: d */
        public CrashlyticsReport.Session.Event.Application.Execution.Signal.Builder mo83359d(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.f89728a = str;
            return this;
        }
    }

    private C11840x7c929f5b(String str, String str2, long j3) {
        this.f89725a = str;
        this.f89726b = str2;
        this.f89727c = j3;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Signal
    /* JADX INFO: renamed from: b */
    public long mo83353b() {
        return this.f89727c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Signal
    /* JADX INFO: renamed from: c */
    public String mo83354c() {
        return this.f89726b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Signal
    /* JADX INFO: renamed from: d */
    public String mo83355d() {
        return this.f89725a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.Event.Application.Execution.Signal)) {
            return false;
        }
        CrashlyticsReport.Session.Event.Application.Execution.Signal signal = (CrashlyticsReport.Session.Event.Application.Execution.Signal) obj;
        return this.f89725a.equals(signal.mo83355d()) && this.f89726b.equals(signal.mo83354c()) && this.f89727c == signal.mo83353b();
    }

    public int hashCode() {
        int iHashCode = (((this.f89725a.hashCode() ^ 1000003) * 1000003) ^ this.f89726b.hashCode()) * 1000003;
        long j3 = this.f89727c;
        return iHashCode ^ ((int) (j3 ^ (j3 >>> 32)));
    }

    public String toString() {
        return "Signal{name=" + this.f89725a + ", code=" + this.f89726b + ", address=" + this.f89727c + "}";
    }
}
