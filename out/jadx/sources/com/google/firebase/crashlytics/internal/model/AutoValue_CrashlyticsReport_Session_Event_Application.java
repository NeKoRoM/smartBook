package com.google.firebase.crashlytics.internal.model;

import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
final class AutoValue_CrashlyticsReport_Session_Event_Application extends CrashlyticsReport.Session.Event.Application {

    /* JADX INFO: renamed from: a */
    private final CrashlyticsReport.Session.Event.Application.Execution f89680a;

    /* JADX INFO: renamed from: b */
    private final List f89681b;

    /* JADX INFO: renamed from: c */
    private final List f89682c;

    /* JADX INFO: renamed from: d */
    private final Boolean f89683d;

    /* JADX INFO: renamed from: e */
    private final CrashlyticsReport.Session.Event.Application.ProcessDetails f89684e;

    /* JADX INFO: renamed from: f */
    private final List f89685f;

    /* JADX INFO: renamed from: g */
    private final int f89686g;

    /* JADX INFO: loaded from: classes13.dex */
    static final class Builder extends CrashlyticsReport.Session.Event.Application.Builder {

        /* JADX INFO: renamed from: a */
        private CrashlyticsReport.Session.Event.Application.Execution f89687a;

        /* JADX INFO: renamed from: b */
        private List f89688b;

        /* JADX INFO: renamed from: c */
        private List f89689c;

        /* JADX INFO: renamed from: d */
        private Boolean f89690d;

        /* JADX INFO: renamed from: e */
        private CrashlyticsReport.Session.Event.Application.ProcessDetails f89691e;

        /* JADX INFO: renamed from: f */
        private List f89692f;

        /* JADX INFO: renamed from: g */
        private int f89693g;

        /* JADX INFO: renamed from: h */
        private byte f89694h;

        Builder() {
        }

        private Builder(CrashlyticsReport.Session.Event.Application application) {
            this.f89687a = application.mo83310f();
            this.f89688b = application.mo83309e();
            this.f89689c = application.mo83311g();
            this.f89690d = application.mo83307c();
            this.f89691e = application.mo83308d();
            this.f89692f = application.mo83306b();
            this.f89693g = application.mo83312h();
            this.f89694h = (byte) 1;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Builder
        /* JADX INFO: renamed from: a */
        public CrashlyticsReport.Session.Event.Application mo83314a() {
            CrashlyticsReport.Session.Event.Application.Execution execution;
            if (this.f89694h == 1 && (execution = this.f89687a) != null) {
                return new AutoValue_CrashlyticsReport_Session_Event_Application(execution, this.f89688b, this.f89689c, this.f89690d, this.f89691e, this.f89692f, this.f89693g);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f89687a == null) {
                sb.append(" execution");
            }
            if ((1 & this.f89694h) == 0) {
                sb.append(" uiOrientation");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Builder
        /* JADX INFO: renamed from: b */
        public CrashlyticsReport.Session.Event.Application.Builder mo83315b(List list) {
            this.f89692f = list;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Builder
        /* JADX INFO: renamed from: c */
        public CrashlyticsReport.Session.Event.Application.Builder mo83316c(Boolean bool) {
            this.f89690d = bool;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Builder
        /* JADX INFO: renamed from: d */
        public CrashlyticsReport.Session.Event.Application.Builder mo83317d(CrashlyticsReport.Session.Event.Application.ProcessDetails processDetails) {
            this.f89691e = processDetails;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Builder
        /* JADX INFO: renamed from: e */
        public CrashlyticsReport.Session.Event.Application.Builder mo83318e(List list) {
            this.f89688b = list;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Builder
        /* JADX INFO: renamed from: f */
        public CrashlyticsReport.Session.Event.Application.Builder mo83319f(CrashlyticsReport.Session.Event.Application.Execution execution) {
            if (execution == null) {
                throw new NullPointerException("Null execution");
            }
            this.f89687a = execution;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Builder
        /* JADX INFO: renamed from: g */
        public CrashlyticsReport.Session.Event.Application.Builder mo83320g(List list) {
            this.f89689c = list;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Builder
        /* JADX INFO: renamed from: h */
        public CrashlyticsReport.Session.Event.Application.Builder mo83321h(int i3) {
            this.f89693g = i3;
            this.f89694h = (byte) (this.f89694h | 1);
            return this;
        }
    }

    private AutoValue_CrashlyticsReport_Session_Event_Application(CrashlyticsReport.Session.Event.Application.Execution execution, List list, List list2, Boolean bool, CrashlyticsReport.Session.Event.Application.ProcessDetails processDetails, List list3, int i3) {
        this.f89680a = execution;
        this.f89681b = list;
        this.f89682c = list2;
        this.f89683d = bool;
        this.f89684e = processDetails;
        this.f89685f = list3;
        this.f89686g = i3;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application
    /* JADX INFO: renamed from: b */
    public List mo83306b() {
        return this.f89685f;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application
    /* JADX INFO: renamed from: c */
    public Boolean mo83307c() {
        return this.f89683d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application
    /* JADX INFO: renamed from: d */
    public CrashlyticsReport.Session.Event.Application.ProcessDetails mo83308d() {
        return this.f89684e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application
    /* JADX INFO: renamed from: e */
    public List mo83309e() {
        return this.f89681b;
    }

    public boolean equals(Object obj) {
        List list;
        List list2;
        Boolean bool;
        CrashlyticsReport.Session.Event.Application.ProcessDetails processDetails;
        List list3;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.Event.Application)) {
            return false;
        }
        CrashlyticsReport.Session.Event.Application application = (CrashlyticsReport.Session.Event.Application) obj;
        return this.f89680a.equals(application.mo83310f()) && ((list = this.f89681b) != null ? list.equals(application.mo83309e()) : application.mo83309e() == null) && ((list2 = this.f89682c) != null ? list2.equals(application.mo83311g()) : application.mo83311g() == null) && ((bool = this.f89683d) != null ? bool.equals(application.mo83307c()) : application.mo83307c() == null) && ((processDetails = this.f89684e) != null ? processDetails.equals(application.mo83308d()) : application.mo83308d() == null) && ((list3 = this.f89685f) != null ? list3.equals(application.mo83306b()) : application.mo83306b() == null) && this.f89686g == application.mo83312h();
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application
    /* JADX INFO: renamed from: f */
    public CrashlyticsReport.Session.Event.Application.Execution mo83310f() {
        return this.f89680a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application
    /* JADX INFO: renamed from: g */
    public List mo83311g() {
        return this.f89682c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application
    /* JADX INFO: renamed from: h */
    public int mo83312h() {
        return this.f89686g;
    }

    public int hashCode() {
        int iHashCode = (this.f89680a.hashCode() ^ 1000003) * 1000003;
        List list = this.f89681b;
        int iHashCode2 = (iHashCode ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List list2 = this.f89682c;
        int iHashCode3 = (iHashCode2 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        Boolean bool = this.f89683d;
        int iHashCode4 = (iHashCode3 ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        CrashlyticsReport.Session.Event.Application.ProcessDetails processDetails = this.f89684e;
        int iHashCode5 = (iHashCode4 ^ (processDetails == null ? 0 : processDetails.hashCode())) * 1000003;
        List list3 = this.f89685f;
        return ((iHashCode5 ^ (list3 != null ? list3.hashCode() : 0)) * 1000003) ^ this.f89686g;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application
    /* JADX INFO: renamed from: i */
    public CrashlyticsReport.Session.Event.Application.Builder mo83313i() {
        return new Builder(this);
    }

    public String toString() {
        return "Application{execution=" + this.f89680a + ", customAttributes=" + this.f89681b + ", internalKeys=" + this.f89682c + ", background=" + this.f89683d + ", currentProcessDetails=" + this.f89684e + ", appProcessDetails=" + this.f89685f + ", uiOrientation=" + this.f89686g + "}";
    }
}
