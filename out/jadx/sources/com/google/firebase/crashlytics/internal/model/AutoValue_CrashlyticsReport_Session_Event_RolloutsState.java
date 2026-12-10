package com.google.firebase.crashlytics.internal.model;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
final class AutoValue_CrashlyticsReport_Session_Event_RolloutsState extends CrashlyticsReport.Session.Event.RolloutsState {

    /* JADX INFO: renamed from: a */
    private final List f89787a;

    /* JADX INFO: loaded from: classes.dex */
    static final class Builder extends CrashlyticsReport.Session.Event.RolloutsState.Builder {

        /* JADX INFO: renamed from: a */
        private List f89788a;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.RolloutsState.Builder
        /* JADX INFO: renamed from: a */
        public CrashlyticsReport.Session.Event.RolloutsState mo83418a() {
            List list = this.f89788a;
            if (list != null) {
                return new AutoValue_CrashlyticsReport_Session_Event_RolloutsState(list);
            }
            throw new IllegalStateException("Missing required properties: rolloutAssignments");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.RolloutsState.Builder
        /* JADX INFO: renamed from: b */
        public CrashlyticsReport.Session.Event.RolloutsState.Builder mo83419b(List list) {
            if (list == null) {
                throw new NullPointerException("Null rolloutAssignments");
            }
            this.f89788a = list;
            return this;
        }
    }

    private AutoValue_CrashlyticsReport_Session_Event_RolloutsState(List list) {
        this.f89787a = list;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.RolloutsState
    /* JADX INFO: renamed from: b */
    public List mo83417b() {
        return this.f89787a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.Session.Event.RolloutsState) {
            return this.f89787a.equals(((CrashlyticsReport.Session.Event.RolloutsState) obj).mo83417b());
        }
        return false;
    }

    public int hashCode() {
        return this.f89787a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "RolloutsState{rolloutAssignments=" + this.f89787a + "}";
    }
}
