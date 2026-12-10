package com.google.firebase.crashlytics.internal.analytics;

import android.os.Bundle;
import com.google.firebase.crashlytics.internal.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class UnavailableAnalyticsEventLogger implements AnalyticsEventLogger {
    @Override // com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger
    /* JADX INFO: renamed from: a */
    public void mo82675a(String str, Bundle bundle) {
        Logger.m82701f().m82702b("Skipping logging Crashlytics event to Firebase, no Firebase Analytics");
    }
}
