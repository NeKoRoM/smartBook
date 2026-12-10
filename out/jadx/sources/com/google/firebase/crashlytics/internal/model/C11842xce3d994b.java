package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame */
/* JADX INFO: loaded from: classes6.dex */
final class C11842xce3d994b extends CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame {

    /* JADX INFO: renamed from: a */
    private final long f89739a;

    /* JADX INFO: renamed from: b */
    private final String f89740b;

    /* JADX INFO: renamed from: c */
    private final String f89741c;

    /* JADX INFO: renamed from: d */
    private final long f89742d;

    /* JADX INFO: renamed from: e */
    private final int f89743e;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame$Builder */
    /* JADX INFO: loaded from: classes13.dex */
    static final class Builder extends CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder {

        /* JADX INFO: renamed from: a */
        private long f89744a;

        /* JADX INFO: renamed from: b */
        private String f89745b;

        /* JADX INFO: renamed from: c */
        private String f89746c;

        /* JADX INFO: renamed from: d */
        private long f89747d;

        /* JADX INFO: renamed from: e */
        private int f89748e;

        /* JADX INFO: renamed from: f */
        private byte f89749f;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder
        /* JADX INFO: renamed from: a */
        public CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame mo83372a() {
            String str;
            if (this.f89749f == 7 && (str = this.f89745b) != null) {
                return new C11842xce3d994b(this.f89744a, str, this.f89746c, this.f89747d, this.f89748e);
            }
            StringBuilder sb = new StringBuilder();
            if ((this.f89749f & 1) == 0) {
                sb.append(" pc");
            }
            if (this.f89745b == null) {
                sb.append(" symbol");
            }
            if ((this.f89749f & 2) == 0) {
                sb.append(" offset");
            }
            if ((this.f89749f & 4) == 0) {
                sb.append(" importance");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder
        /* JADX INFO: renamed from: b */
        public CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder mo83373b(String str) {
            this.f89746c = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder
        /* JADX INFO: renamed from: c */
        public CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder mo83374c(int i3) {
            this.f89748e = i3;
            this.f89749f = (byte) (this.f89749f | 4);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder
        /* JADX INFO: renamed from: d */
        public CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder mo83375d(long j3) {
            this.f89747d = j3;
            this.f89749f = (byte) (this.f89749f | 2);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder
        /* JADX INFO: renamed from: e */
        public CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder mo83376e(long j3) {
            this.f89744a = j3;
            this.f89749f = (byte) (this.f89749f | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder
        /* JADX INFO: renamed from: f */
        public CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.Builder mo83377f(String str) {
            if (str == null) {
                throw new NullPointerException("Null symbol");
            }
            this.f89745b = str;
            return this;
        }
    }

    private C11842xce3d994b(long j3, String str, String str2, long j4, int i3) {
        this.f89739a = j3;
        this.f89740b = str;
        this.f89741c = str2;
        this.f89742d = j4;
        this.f89743e = i3;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame
    /* JADX INFO: renamed from: b */
    public String mo83367b() {
        return this.f89741c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame
    /* JADX INFO: renamed from: c */
    public int mo83368c() {
        return this.f89743e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame
    /* JADX INFO: renamed from: d */
    public long mo83369d() {
        return this.f89742d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame
    /* JADX INFO: renamed from: e */
    public long mo83370e() {
        return this.f89739a;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame)) {
            return false;
        }
        CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame frame = (CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame) obj;
        return this.f89739a == frame.mo83370e() && this.f89740b.equals(frame.mo83371f()) && ((str = this.f89741c) != null ? str.equals(frame.mo83367b()) : frame.mo83367b() == null) && this.f89742d == frame.mo83369d() && this.f89743e == frame.mo83368c();
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame
    /* JADX INFO: renamed from: f */
    public String mo83371f() {
        return this.f89740b;
    }

    public int hashCode() {
        long j3 = this.f89739a;
        int iHashCode = (((((int) (j3 ^ (j3 >>> 32))) ^ 1000003) * 1000003) ^ this.f89740b.hashCode()) * 1000003;
        String str = this.f89741c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j4 = this.f89742d;
        return this.f89743e ^ ((iHashCode2 ^ ((int) ((j4 >>> 32) ^ j4))) * 1000003);
    }

    public String toString() {
        return "Frame{pc=" + this.f89739a + ", symbol=" + this.f89740b + ", file=" + this.f89741c + ", offset=" + this.f89742d + ", importance=" + this.f89743e + "}";
    }
}
