package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import com.google.firebase.sessions.api.SessionSubscriber;

/* JADX INFO: loaded from: classes.dex */
public class CrashlyticsAppQualitySessionsSubscriber implements SessionSubscriber {

    /* JADX INFO: renamed from: a */
    private final DataCollectionArbiter f89173a;

    /* JADX INFO: renamed from: b */
    private final CrashlyticsAppQualitySessionsStore f89174b;

    public CrashlyticsAppQualitySessionsSubscriber(DataCollectionArbiter dataCollectionArbiter, FileStore fileStore) {
        this.f89173a = dataCollectionArbiter;
        this.f89174b = new CrashlyticsAppQualitySessionsStore(fileStore);
    }

    @Override // com.google.firebase.sessions.api.SessionSubscriber
    /* JADX INFO: renamed from: a */
    public boolean mo82789a() {
        return this.f89173a.m82922d();
    }

    @Override // com.google.firebase.sessions.api.SessionSubscriber
    /* JADX INFO: renamed from: b */
    public SessionSubscriber.Name mo82790b() {
        return SessionSubscriber.Name.CRASHLYTICS;
    }

    @Override // com.google.firebase.sessions.api.SessionSubscriber
    /* JADX INFO: renamed from: c */
    public void mo82791c(SessionSubscriber.SessionDetails sessionDetails) {
        Logger.m82701f().m82702b("App Quality Sessions session changed: " + sessionDetails);
        this.f89174b.m82787h(sessionDetails.getSessionId());
    }

    /* JADX INFO: renamed from: d */
    public String m82792d(String str) {
        return this.f89174b.m82786c(str);
    }

    /* JADX INFO: renamed from: e */
    public void m82793e(String str) {
        this.f89174b.m82788i(str);
    }
}
