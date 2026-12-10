package com.google.firebase.crashlytics.internal.model;

import java.util.List;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception */
/* JADX INFO: loaded from: classes12.dex */
final class C11839xc2f5febc extends CrashlyticsReport.Session.Event.Application.Execution.Exception {

    /* JADX INFO: renamed from: a */
    private final String f89714a;

    /* JADX INFO: renamed from: b */
    private final String f89715b;

    /* JADX INFO: renamed from: c */
    private final List f89716c;

    /* JADX INFO: renamed from: d */
    private final CrashlyticsReport.Session.Event.Application.Execution.Exception f89717d;

    /* JADX INFO: renamed from: e */
    private final int f89718e;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception$Builder */
    /* JADX INFO: loaded from: classes8.dex */
    static final class Builder extends CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder {

        /* JADX INFO: renamed from: a */
        private String f89719a;

        /* JADX INFO: renamed from: b */
        private String f89720b;

        /* JADX INFO: renamed from: c */
        private List f89721c;

        /* JADX INFO: renamed from: d */
        private CrashlyticsReport.Session.Event.Application.Execution.Exception f89722d;

        /* JADX INFO: renamed from: e */
        private int f89723e;

        /* JADX INFO: renamed from: f */
        private byte f89724f;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder
        /* JADX INFO: renamed from: a */
        public CrashlyticsReport.Session.Event.Application.Execution.Exception mo83347a() {
            String str;
            List list;
            if (this.f89724f == 1 && (str = this.f89719a) != null && (list = this.f89721c) != null) {
                return new C11839xc2f5febc(str, this.f89720b, list, this.f89722d, this.f89723e);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f89719a == null) {
                sb.append(" type");
            }
            if (this.f89721c == null) {
                sb.append(" frames");
            }
            if ((1 & this.f89724f) == 0) {
                sb.append(" overflowCount");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder
        /* JADX INFO: renamed from: b */
        public CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder mo83348b(CrashlyticsReport.Session.Event.Application.Execution.Exception exception) {
            this.f89722d = exception;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder
        /* JADX INFO: renamed from: c */
        public CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder mo83349c(List list) {
            if (list == null) {
                throw new NullPointerException("Null frames");
            }
            this.f89721c = list;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder
        /* JADX INFO: renamed from: d */
        public CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder mo83350d(int i3) {
            this.f89723e = i3;
            this.f89724f = (byte) (this.f89724f | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder
        /* JADX INFO: renamed from: e */
        public CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder mo83351e(String str) {
            this.f89720b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder
        /* JADX INFO: renamed from: f */
        public CrashlyticsReport.Session.Event.Application.Execution.Exception.Builder mo83352f(String str) {
            if (str == null) {
                throw new NullPointerException("Null type");
            }
            this.f89719a = str;
            return this;
        }
    }

    private C11839xc2f5febc(String str, String str2, List list, CrashlyticsReport.Session.Event.Application.Execution.Exception exception, int i3) {
        this.f89714a = str;
        this.f89715b = str2;
        this.f89716c = list;
        this.f89717d = exception;
        this.f89718e = i3;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception
    /* JADX INFO: renamed from: b */
    public CrashlyticsReport.Session.Event.Application.Execution.Exception mo83342b() {
        return this.f89717d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception
    /* JADX INFO: renamed from: c */
    public List mo83343c() {
        return this.f89716c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception
    /* JADX INFO: renamed from: d */
    public int mo83344d() {
        return this.f89718e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception
    /* JADX INFO: renamed from: e */
    public String mo83345e() {
        return this.f89715b;
    }

    public boolean equals(Object obj) {
        String str;
        CrashlyticsReport.Session.Event.Application.Execution.Exception exception;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.Event.Application.Execution.Exception)) {
            return false;
        }
        CrashlyticsReport.Session.Event.Application.Execution.Exception exception2 = (CrashlyticsReport.Session.Event.Application.Execution.Exception) obj;
        return this.f89714a.equals(exception2.mo83346f()) && ((str = this.f89715b) != null ? str.equals(exception2.mo83345e()) : exception2.mo83345e() == null) && this.f89716c.equals(exception2.mo83343c()) && ((exception = this.f89717d) != null ? exception.equals(exception2.mo83342b()) : exception2.mo83342b() == null) && this.f89718e == exception2.mo83344d();
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Exception
    /* JADX INFO: renamed from: f */
    public String mo83346f() {
        return this.f89714a;
    }

    public int hashCode() {
        int iHashCode = (this.f89714a.hashCode() ^ 1000003) * 1000003;
        String str = this.f89715b;
        int iHashCode2 = (((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f89716c.hashCode()) * 1000003;
        CrashlyticsReport.Session.Event.Application.Execution.Exception exception = this.f89717d;
        return ((iHashCode2 ^ (exception != null ? exception.hashCode() : 0)) * 1000003) ^ this.f89718e;
    }

    public String toString() {
        return "Exception{type=" + this.f89714a + ", reason=" + this.f89715b + ", frames=" + this.f89716c + ", causedBy=" + this.f89717d + ", overflowCount=" + this.f89718e + "}";
    }
}
