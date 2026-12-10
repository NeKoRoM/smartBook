package com.google.firebase.crashlytics.internal.model;

import java.util.List;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread */
/* JADX INFO: loaded from: classes.dex */
final class C11841x7e3e3ebd extends CrashlyticsReport.Session.Event.Application.Execution.Thread {

    /* JADX INFO: renamed from: a */
    private final String f89732a;

    /* JADX INFO: renamed from: b */
    private final int f89733b;

    /* JADX INFO: renamed from: c */
    private final List f89734c;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread$Builder */
    /* JADX INFO: loaded from: classes10.dex */
    static final class Builder extends CrashlyticsReport.Session.Event.Application.Execution.Thread.Builder {

        /* JADX INFO: renamed from: a */
        private String f89735a;

        /* JADX INFO: renamed from: b */
        private int f89736b;

        /* JADX INFO: renamed from: c */
        private List f89737c;

        /* JADX INFO: renamed from: d */
        private byte f89738d;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Builder
        /* JADX INFO: renamed from: a */
        public CrashlyticsReport.Session.Event.Application.Execution.Thread mo83363a() {
            String str;
            List list;
            if (this.f89738d == 1 && (str = this.f89735a) != null && (list = this.f89737c) != null) {
                return new C11841x7e3e3ebd(str, this.f89736b, list);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f89735a == null) {
                sb.append(" name");
            }
            if ((1 & this.f89738d) == 0) {
                sb.append(" importance");
            }
            if (this.f89737c == null) {
                sb.append(" frames");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Builder
        /* JADX INFO: renamed from: b */
        public CrashlyticsReport.Session.Event.Application.Execution.Thread.Builder mo83364b(List list) {
            if (list == null) {
                throw new NullPointerException("Null frames");
            }
            this.f89737c = list;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Builder
        /* JADX INFO: renamed from: c */
        public CrashlyticsReport.Session.Event.Application.Execution.Thread.Builder mo83365c(int i3) {
            this.f89736b = i3;
            this.f89738d = (byte) (this.f89738d | 1);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread.Builder
        /* JADX INFO: renamed from: d */
        public CrashlyticsReport.Session.Event.Application.Execution.Thread.Builder mo83366d(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.f89735a = str;
            return this;
        }
    }

    private C11841x7e3e3ebd(String str, int i3, List list) {
        this.f89732a = str;
        this.f89733b = i3;
        this.f89734c = list;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread
    /* JADX INFO: renamed from: b */
    public List mo83360b() {
        return this.f89734c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread
    /* JADX INFO: renamed from: c */
    public int mo83361c() {
        return this.f89733b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.Application.Execution.Thread
    /* JADX INFO: renamed from: d */
    public String mo83362d() {
        return this.f89732a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.Session.Event.Application.Execution.Thread)) {
            return false;
        }
        CrashlyticsReport.Session.Event.Application.Execution.Thread thread = (CrashlyticsReport.Session.Event.Application.Execution.Thread) obj;
        return this.f89732a.equals(thread.mo83362d()) && this.f89733b == thread.mo83361c() && this.f89734c.equals(thread.mo83360b());
    }

    public int hashCode() {
        return ((((this.f89732a.hashCode() ^ 1000003) * 1000003) ^ this.f89733b) * 1000003) ^ this.f89734c.hashCode();
    }

    public String toString() {
        return "Thread{name=" + this.f89732a + ", importance=" + this.f89733b + ", frames=" + this.f89734c + "}";
    }
}
