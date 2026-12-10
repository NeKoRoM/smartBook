package com.google.firebase.crashlytics;

import android.os.Bundle;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.analytics.AnalyticsEventReceiver;
import java.util.Locale;

/* JADX INFO: loaded from: classes12.dex */
class CrashlyticsAnalyticsListener implements AnalyticsConnector.AnalyticsConnectorListener {

    /* JADX INFO: renamed from: a */
    private AnalyticsEventReceiver f89094a;

    /* JADX INFO: renamed from: b */
    private AnalyticsEventReceiver f89095b;

    CrashlyticsAnalyticsListener() {
    }

    /* JADX INFO: renamed from: b */
    private static void m82660b(AnalyticsEventReceiver analyticsEventReceiver, String str, Bundle bundle) {
        if (analyticsEventReceiver == null) {
            return;
        }
        analyticsEventReceiver.onEvent(str, bundle);
    }

    /* JADX INFO: renamed from: c */
    private void m82661c(String str, Bundle bundle) {
        m82660b("clx".equals(bundle.getString("_o")) ? this.f89094a : this.f89095b, str, bundle);
    }

    @Override // com.google.firebase.analytics.connector.AnalyticsConnector.AnalyticsConnectorListener
    /* JADX INFO: renamed from: a */
    public void mo82357a(int i3, Bundle bundle) {
        String string;
        Logger.m82701f().m82708i(String.format(Locale.US, "Analytics listener received message. ID: %d, Extras: %s", Integer.valueOf(i3), bundle));
        if (bundle == null || (string = bundle.getString("name")) == null) {
            return;
        }
        Bundle bundle2 = bundle.getBundle("params");
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        m82661c(string, bundle2);
    }

    /* JADX INFO: renamed from: d */
    public void m82662d(AnalyticsEventReceiver analyticsEventReceiver) {
        this.f89095b = analyticsEventReceiver;
    }

    /* JADX INFO: renamed from: e */
    public void m82663e(AnalyticsEventReceiver analyticsEventReceiver) {
        this.f89094a = analyticsEventReceiver;
    }
}
