package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: loaded from: classes3.dex */
final class AutoValue_CrashlyticsReport_Session_Event extends CrashlyticsReport.Session.Event {

    /* JADX INFO: renamed from: a */
    private final long f89667a;

    /* JADX INFO: renamed from: b */
    private final String f89668b;

    /* JADX INFO: renamed from: c */
    private final CrashlyticsReport.Session.Event.Application f89669c;

    /* JADX INFO: renamed from: d */
    private final CrashlyticsReport.Session.Event.Device f89670d;

    /* JADX INFO: renamed from: e */
    private final CrashlyticsReport.Session.Event.Log f89671e;

    /* JADX INFO: renamed from: f */
    private final CrashlyticsReport.Session.Event.RolloutsState f89672f;

    /* JADX INFO: loaded from: classes6.dex */
    static final class Builder extends CrashlyticsReport.Session.Event.Builder {

        /* JADX INFO: renamed from: a */
        private long f89673a;

        /* JADX INFO: renamed from: b */
        private String f89674b;

        /* JADX INFO: renamed from: c */
        private CrashlyticsReport.Session.Event.Application f89675c;

        /* JADX INFO: renamed from: d */
        private CrashlyticsReport.Session.Event.Device f89676d;

        /* JADX INFO: renamed from: e */
        private CrashlyticsReport.Session.Event.Log f89677e;

        /* JADX INFO: renamed from: f */
        private CrashlyticsReport.Session.Event.RolloutsState f89678f;

        /* JADX INFO: renamed from: g */
        private byte f89679g;

        Builder() {
        }

        private Builder(CrashlyticsReport.Session.Event event) {
            this.f89673a = event.mo83296f();
            this.f89674b = event.mo83297g();
            this.f89675c = event.mo83292b();
            this.f89676d = event.mo83293c();
            this.f89677e = event.mo83294d();
            this.f89678f = event.mo83295e();
            this.f89679g = (byte) 1;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder
        /* JADX INFO: renamed from: a */
        public CrashlyticsReport.Session.Event mo83299a() {
            String str;
            CrashlyticsReport.Session.Event.Application application;
            CrashlyticsReport.Session.Event.Device device;
            if (this.f89679g == 1 && (str = this.f89674b) != null && (application = this.f89675c) != null && (device = this.f89676d) != null) {
                return new AutoValue_CrashlyticsReport_Session_Event(this.f89673a, str, application, device, this.f89677e, this.f89678f);
            }
            StringBuilder sb = new StringBuilder();
            if ((1 & this.f89679g) == 0) {
                sb.append(" timestamp");
            }
            if (this.f89674b == null) {
                sb.append(" type");
            }
            if (this.f89675c == null) {
                sb.append(" app");
            }
            if (this.f89676d == null) {
                sb.append(" device");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder
        /* JADX INFO: renamed from: b */
        public CrashlyticsReport.Session.Event.Builder mo83300b(CrashlyticsReport.Session.Event.Application application) {
            if (application == null) {
                throw new NullPointerException("Null app");
            }
            this.f89675c = application;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder
        /* JADX INFO: renamed from: c */
        public CrashlyticsReport.Session.Event.Builder mo83301c(CrashlyticsReport.Session.Event.Device device) {
            if (device == null) {
                throw new NullPointerException("Null device");
            }
            this.f89676d = device;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder
        /* JADX INFO: renamed from: d */
        public CrashlyticsReport.Session.Event.Builder mo83302d(CrashlyticsReport.Session.Event.Log log) {
            this.f89677e = log;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder
        /* JADX INFO: renamed from: e */
        public CrashlyticsReport.Session.Event.Builder mo83303e(CrashlyticsReport.Session.Event.RolloutsState rolloutsState) {
            this.f89678f = rolloutsState;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder
        /* JADX INFO: renamed from: f */
        public CrashlyticsReport.Session.Event.Builder mo83304f(long j3) {
            this.f89673a = j3;
            this.f89679g = (byte) (this.f89679g | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Builder
        /* JADX INFO: renamed from: g */
        public CrashlyticsReport.Session.Event.Builder mo83305g(String str) {
            if (str == null) {
                throw new NullPointerException("Null type");
            }
            this.f89674b = str;
            return this;
        }
    }

    private AutoValue_CrashlyticsReport_Session_Event(long j3, String str, CrashlyticsReport.Session.Event.Application application, CrashlyticsReport.Session.Event.Device device, CrashlyticsReport.Session.Event.Log log, CrashlyticsReport.Session.Event.RolloutsState rolloutsState) {
        this.f89667a = j3;
        this.f89668b = str;
        this.f89669c = application;
        this.f89670d = device;
        this.f89671e = log;
        this.f89672f = rolloutsState;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event
    /* JADX INFO: renamed from: b */
    public CrashlyticsReport.Session.Event.Application mo83292b() {
        return this.f89669c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event
    /* JADX INFO: renamed from: c */
    public CrashlyticsReport.Session.Event.Device mo83293c() {
        return this.f89670d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event
    /* JADX INFO: renamed from: d */
    public CrashlyticsReport.Session.Event.Log mo83294d() {
        return this.f89671e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event
    /* JADX INFO: renamed from: e */
    public CrashlyticsReport.Session.Event.RolloutsState mo83295e() {
        return this.f89672f;
    }

    public boolean equals(Object obj) {
        CrashlyticsReport.Session.Event.Log log;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.Event)) {
            return false;
        }
        CrashlyticsReport.Session.Event event = (CrashlyticsReport.Session.Event) obj;
        if (this.f89667a == event.mo83296f() && this.f89668b.equals(event.mo83297g()) && this.f89669c.equals(event.mo83292b()) && this.f89670d.equals(event.mo83293c()) && ((log = this.f89671e) != null ? log.equals(event.mo83294d()) : event.mo83294d() == null)) {
            CrashlyticsReport.Session.Event.RolloutsState rolloutsState = this.f89672f;
            if (rolloutsState == null) {
                if (event.mo83295e() == null) {
                    return true;
                }
            } else if (rolloutsState.equals(event.mo83295e())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event
    /* JADX INFO: renamed from: f */
    public long mo83296f() {
        return this.f89667a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event
    /* JADX INFO: renamed from: g */
    public String mo83297g() {
        return this.f89668b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event
    /* JADX INFO: renamed from: h */
    public CrashlyticsReport.Session.Event.Builder mo83298h() {
        return new Builder(this);
    }

    public int hashCode() {
        long j3 = this.f89667a;
        int iHashCode = (((((((((int) (j3 ^ (j3 >>> 32))) ^ 1000003) * 1000003) ^ this.f89668b.hashCode()) * 1000003) ^ this.f89669c.hashCode()) * 1000003) ^ this.f89670d.hashCode()) * 1000003;
        CrashlyticsReport.Session.Event.Log log = this.f89671e;
        int iHashCode2 = (iHashCode ^ (log == null ? 0 : log.hashCode())) * 1000003;
        CrashlyticsReport.Session.Event.RolloutsState rolloutsState = this.f89672f;
        return iHashCode2 ^ (rolloutsState != null ? rolloutsState.hashCode() : 0);
    }

    public String toString() {
        return "Event{timestamp=" + this.f89667a + ", type=" + this.f89668b + ", app=" + this.f89669c + ", device=" + this.f89670d + ", log=" + this.f89671e + ", rollouts=" + this.f89672f + "}";
    }
}
