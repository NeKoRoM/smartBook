package com.google.firebase.crashlytics.internal.model;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_CrashlyticsReport_Session_Event_Application_Execution extends CrashlyticsReport.Session.Event.Application.Execution {

    /* JADX INFO: renamed from: a */
    private final List f89695a;

    /* JADX INFO: renamed from: b */
    private final CrashlyticsReport.Session.Event.Application.Execution.Exception f89696b;

    /* JADX INFO: renamed from: c */
    private final CrashlyticsReport.ApplicationExitInfo f89697c;

    /* JADX INFO: renamed from: d */
    private final CrashlyticsReport.Session.Event.Application.Execution.Signal f89698d;

    /* JADX INFO: renamed from: e */
    private final List f89699e;

    /* JADX INFO: loaded from: classes12.dex */
    static final class Builder extends CrashlyticsReport.Session.Event.Application.Execution.Builder {

        /* JADX INFO: renamed from: a */
        private List f89700a;

        /* JADX INFO: renamed from: b */
        private CrashlyticsReport.Session.Event.Application.Execution.Exception f89701b;

        /* JADX INFO: renamed from: c */
        private CrashlyticsReport.ApplicationExitInfo f89702c;

        /* JADX INFO: renamed from: d */
        private CrashlyticsReport.Session.Event.Application.Execution.Signal f89703d;

        /* JADX INFO: renamed from: e */
        private List f89704e;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Builder
        /* JADX INFO: renamed from: a */
        public CrashlyticsReport.Session.Event.Application.Execution mo83327a() {
            List list;
            CrashlyticsReport.Session.Event.Application.Execution.Signal signal = this.f89703d;
            if (signal != null && (list = this.f89704e) != null) {
                return new AutoValue_CrashlyticsReport_Session_Event_Application_Execution(this.f89700a, this.f89701b, this.f89702c, signal, list);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f89703d == null) {
                sb.append(" signal");
            }
            if (this.f89704e == null) {
                sb.append(" binaries");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Builder
        /* JADX INFO: renamed from: b */
        public CrashlyticsReport.Session.Event.Application.Execution.Builder mo83328b(CrashlyticsReport.ApplicationExitInfo applicationExitInfo) {
            this.f89702c = applicationExitInfo;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Builder
        /* JADX INFO: renamed from: c */
        public CrashlyticsReport.Session.Event.Application.Execution.Builder mo83329c(List list) {
            if (list == null) {
                throw new NullPointerException("Null binaries");
            }
            this.f89704e = list;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Builder
        /* JADX INFO: renamed from: d */
        public CrashlyticsReport.Session.Event.Application.Execution.Builder mo83330d(CrashlyticsReport.Session.Event.Application.Execution.Exception exception) {
            this.f89701b = exception;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Builder
        /* JADX INFO: renamed from: e */
        public CrashlyticsReport.Session.Event.Application.Execution.Builder mo83331e(CrashlyticsReport.Session.Event.Application.Execution.Signal signal) {
            if (signal == null) {
                throw new NullPointerException("Null signal");
            }
            this.f89703d = signal;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Builder
        /* JADX INFO: renamed from: f */
        public CrashlyticsReport.Session.Event.Application.Execution.Builder mo83332f(List list) {
            this.f89700a = list;
            return this;
        }
    }

    private AutoValue_CrashlyticsReport_Session_Event_Application_Execution(List list, CrashlyticsReport.Session.Event.Application.Execution.Exception exception, CrashlyticsReport.ApplicationExitInfo applicationExitInfo, CrashlyticsReport.Session.Event.Application.Execution.Signal signal, List list2) {
        this.f89695a = list;
        this.f89696b = exception;
        this.f89697c = applicationExitInfo;
        this.f89698d = signal;
        this.f89699e = list2;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution
    /* JADX INFO: renamed from: b */
    public CrashlyticsReport.ApplicationExitInfo mo83322b() {
        return this.f89697c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution
    /* JADX INFO: renamed from: c */
    public List mo83323c() {
        return this.f89699e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution
    /* JADX INFO: renamed from: d */
    public CrashlyticsReport.Session.Event.Application.Execution.Exception mo83324d() {
        return this.f89696b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution
    /* JADX INFO: renamed from: e */
    public CrashlyticsReport.Session.Event.Application.Execution.Signal mo83325e() {
        return this.f89698d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.Event.Application.Execution)) {
            return false;
        }
        CrashlyticsReport.Session.Event.Application.Execution execution = (CrashlyticsReport.Session.Event.Application.Execution) obj;
        List list = this.f89695a;
        if (list != null ? list.equals(execution.mo83326f()) : execution.mo83326f() == null) {
            CrashlyticsReport.Session.Event.Application.Execution.Exception exception = this.f89696b;
            if (exception != null ? exception.equals(execution.mo83324d()) : execution.mo83324d() == null) {
                CrashlyticsReport.ApplicationExitInfo applicationExitInfo = this.f89697c;
                if (applicationExitInfo != null ? applicationExitInfo.equals(execution.mo83322b()) : execution.mo83322b() == null) {
                    if (this.f89698d.equals(execution.mo83325e()) && this.f89699e.equals(execution.mo83323c())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution
    /* JADX INFO: renamed from: f */
    public List mo83326f() {
        return this.f89695a;
    }

    public int hashCode() {
        List list = this.f89695a;
        int iHashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        CrashlyticsReport.Session.Event.Application.Execution.Exception exception = this.f89696b;
        int iHashCode2 = (iHashCode ^ (exception == null ? 0 : exception.hashCode())) * 1000003;
        CrashlyticsReport.ApplicationExitInfo applicationExitInfo = this.f89697c;
        return ((((iHashCode2 ^ (applicationExitInfo != null ? applicationExitInfo.hashCode() : 0)) * 1000003) ^ this.f89698d.hashCode()) * 1000003) ^ this.f89699e.hashCode();
    }

    public String toString() {
        return "Execution{threads=" + this.f89695a + ", exception=" + this.f89696b + ", appExitInfo=" + this.f89697c + ", signal=" + this.f89698d + ", binaries=" + this.f89699e + "}";
    }
}
